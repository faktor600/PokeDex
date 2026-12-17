# CLAUDE.md

Этот файл даёт Claude Code (claude.ai/code) указания по работе с кодом в этом репозитории.

## Команды

В PowerShell используй `.\gradlew.bat`, в Bash `./gradlew`.

```
./gradlew :app:assembleDebug                 # собрать приложение
./gradlew :app:installDebug                  # установить на подключённое устройство
./gradlew lintDebug                          # lint Android-модулей
./gradlew test                               # все unit-тесты (Android- и JVM-модули)
./gradlew connectedDebugAndroidTest          # инструментальные тесты (нужно устройство)
```

Задача запуска тестов зависит от типа модуля:

```
./gradlew :pokemon_details:testDebugUnitTest --tests "com.pokedex.pokemon_details.ExampleUnitTest"   # Android-модуль
./gradlew :api_pokemon:test --tests "com.example.SomeTest"                                           # JVM-модуль
```

Сейчас в проекте есть только шаблонные тесты `Example*`.

## Архитектура

Многомодульное Compose-приложение, Pokédex на PokeAPI (`https://pokeapi.co/api/v2/`). Используются Dagger (через KSP, без Hilt), Navigation 3, Room 3 (пакет `androidx.room3`) и DataStore. Версии зависимостей лежат в `gradle/libs.versions.toml`. Зависимости всегда объявляй в `gradle/libs.versions.toml`, не хардкодь их в `build.gradle.kts` модуля.

### Модули

- `:core`, `:api_pokemon`, `:api_pokemon:dao`, `:core_database` — **чистые JVM-модули**, Android API в них использовать нельзя.
- `:compose_core` содержит тему (`theme/`), общие компоненты дизайн-системы (`components/`) и `daggerViewModel`.
- `:data_store` — Android-модуль, обёртка над Preferences DataStore.
- `:pokemon_list_feature`, `:pokemon_details`, `:pokedex_welcome`, `:splash_screen` — feature-модули. Друг от друга они не зависят.
- `:app` — единственный модуль, который видит все фичи. В нём `AppComponent`, back stack и сборка базы Room.

`:api_pokemon` разделён на `domain/` (интерфейс репозитория, модели, use case'ы) и `data/` (Retrofit API, ответы, мапперы, `internal`-реализация репозитория). Фичи вызывают use case'ы.

### Внедрение зависимостей

ViewModel создаются через map фабрик сабкомпонентов, а не напрямую:

1. У каждого экрана есть `@Subcomponent`, реализующий `ComponentWithViewModel<VM>`, с `Factory`, наследующей `ComponentFactory`.
2. `@Module` в том же файле кладёт эту фабрику `@IntoMap` с `@ClassKey(VM::class)`.
3. `AppComponent` подключает этот модуль и отдаёт map через `factoriesProvider()`.
4. `App` реализует `ComponentFactoryMapOwner` и отдаёт map, а composable получают ViewModel через `daggerViewModel()`, который читает map из application context.

Если ViewModel нет в map, `daggerViewModel()` падает в рантайме с «No ... found in map dependencies», а не на этапе компиляции.

Фичи, которым нужны данные о покемонах, добавляют `PokemonApiModule` в свой сабкомпонент. Он ставится на каждый сабкомпонент, поэтому `PokemonRepositoryImpl` не синглтон. Из-за этого его общее состояние (активные задачи, scope сохранения, семафор) живёт в `companion object`.

### Навигация

В пакете `route/` каждой фичи есть `@Serializable` маршрут `NavKey` и расширение `EntryProviderScope<NavKey>`, которое регистрирует entry и принимает навигационные колбэки лямбдами. `MainActivityContainer` в `app/.../MainActivity.kt` держит back stack и связывает эти колбэки, потому что фичи не могут ссылаться друг на друга.

### Добавление экрана-фичи

Создай модуль и добавь его в `settings.gradle.kts` и `app/build.gradle.kts`. Добавь файл `.gitignore` с `/build`. Добавь сабкомпонент и модуль фабрики, затем зарегистрируй их в `AppComponent`. Зарегистрируй entry provider в `MainActivityContainer`. UI экрана делай по разделу «Дизайн-система и Figma → Compose» ниже.

### Поток данных

Room — источник истины, UI читает из него:

1. **Первый запуск:** splash-экран проверяет настройку `isPokemonDataCachedFlow`. Если она false, welcome-экран скачивает все страницы пагинированного списка покемонов в Room как строки-заглушки и выставляет флаг.
2. **Строки-заглушки:** `PokemonEntity`, у которого `type` равен backend-строке `PokemonTypeEnum.UNKNOWN`, а `json` равен null, содержит только id и имя.
3. **Список:** `searchForPokemonsByNameOrId` возвращает `Flow` из Room. Заглушки эмитятся как `PokemonSearchItem.NotLoaded`, что заодно запускает фоновую загрузку. Сохранённая строка заставляет Flow переэмитить её как `LoadedPokemon`.
4. **Детали:** `getPokemon` ждёт задачу загрузки, отслеживаемую по id, затем декодирует полный ответ из сырого JSON в `PokemonEntity.json`. Одновременных загрузок не больше 20, это ограничивает семафор.
5. **Виды (species):** `getPokemonSpecies` читает `PokemonSpeciesEntity` (таблица `pokemon_species`, сырой ответ в `json`) через `PokemonSpeciesDao`. Если строки нет или её json больше не декодируется, он скачивает, сохраняет и возвращает species. Данные API храни сырым json, а не отдельными колонками, чтобы изменения моделей не требовали перезагрузки БД.
6. **Картинки:** когда приходит покемон (`savePokemonToDb`), репозиторий вызывает `ImagePrefetcher.prefetch(url)` (интерфейс в `:core`, реализация на Coil `CoilImagePrefetcher` в `:compose_core`, биндинг в `ImageModule` в `:app`). Он прогревает память и дисковый кэш Coil с `Size.ORIGINAL`. `prefetchPokemons` делает то же для уже загруженных строк при холодном старте. Для картинок покемонов используй `CachedAsyncImage` вместо `AsyncImage`: он синхронно читает memory cache Coil, поэтому закэшированные картинки показываются без плейсхолдера.

Схема БД: `AppDatabase` версии 2. Схемы экспортируются в `core_database/schemas/`; коммить их и при каждом повышении версии добавляй `@AutoMigration` в `AppDatabase` (или ручную `Migration`, если auto не справляется, например при переименованиях). Никогда не используй деструктивную миграцию: таблица `pokemon` хранит весь скачанный Pokédex.

### Соглашения по экранам

Пакеты фич: `di/`, `route/`, `screen/`, `state/`, `viewModel/`. ViewModel отдаёт `uiState` как `StateFlow`; большинство также принимают `*Intent` через `handleIntent` и эмитят `*SideEffect` через `SharedFlow`. `PokemonDetailsViewModel` вместо этого использует прямые методы, например `onNextClick`.

## Стиль кода

- Ресурсы другого модуля импортируй через `import`, а не пиши полное имя в коде: `import com.pokedex.compose_core.R`, дальше `R.raw.splash_short`, `R.string.app_name`.

## Дизайн-система

**Источник истины:** документ «Pokédex — Design System Reference»
https://claude.ai/code/artifact/ac38c086-147d-4622-becf-b552ed2c55fe

- Версионирование SemVer с альфа-суффиксом (`MAJOR.MINOR.PATCH-alpha.N`, сейчас `0.2.0-alpha.x`). Пока версия `0.x`, имена и значения токенов могут меняться без обратной совместимости.
- Каждый новый экран делается по этому документу. Если код или Figma расходятся с ним, уточни у пользователя, а не выбирай молча.
- Любое изменение дизайн-системы (токены, текстовые стили, эффекты, иконки, компоненты) нужно отразить в этом документе: обновить описание, поднять версию и добавить строку в журнал изменений.
- Планируется iOS-версия, поэтому токены платформенно-нейтральные: одни и те же имена для Android (Compose) и iOS (SwiftUI). Не завязывай токены на Material 3.

### Тема в коде

- Своя тема приложения `AppTheme` в `:compose_core/theme`, **без зависимости от `MaterialTheme`**. Не используй `MaterialTheme.colorScheme` / `MaterialTheme.typography` в экранах.
- Цвета: `AppTheme.colors.*` (например `AppTheme.colors.bgBrand`, `AppTheme.colors.textDefault`).
- Типографика: `AppTheme.typography.*` (например `AppTheme.typography.bodyS`, `AppTheme.typography.titleM`). Шрифт везде Poppins.
- Размеры: `AppDimens.*` (например `AppDimens.spaceM`, `AppDimens.radiusL`).
- Цвета типов покемонов: `PokemonTypeColors.<type>.base / .on / .container` (например `PokemonTypeColors.grass.base`).
- Никаких хардкод-цветов, `dp` и `sp` в экранах и компонентах: только токены темы.

### Figma

- Доступ через локальный плагин «Claude Talk to Figma» (инструменты `mcp__Claude_Talk_to_Figma__*`). Код канала меняется при каждом перезапуске плагина: спроси его у пользователя и подключись через `join_channel`.
- Страницы: **◆ Foundations** (токены), **◆ Icons** (иконки), **◆ Test · Pokédex List** (тестовый экран на токенах). Боевые экраны на странице 🗗 Screens пока держатся на старых стилях (Legacy).
- **Не изменяй существующие экраны в Figma без явного разрешения пользователя.**

Коллекции переменных Figma:

| Коллекция | Что в ней | В коде |
| --- | --- | --- |
| Primitives | Сырая палитра (`red/*`, `gray/*`, `type/*`…). Экраны напрямую к ней не привязываются | Не используется в экранах напрямую |
| Color / Color (Dark) | Семантические цвета, одинаковые имена в обеих коллекциях (light / dark) | `AppTheme.colors.*` |
| Dimens | `space/*`, `radius/*`, `size/icon*` | `AppDimens.*` |
| Platform / Platform (iOS) | Платформенные размеры: зона нажатия, кнопка, верхняя панель, статус-бар. Android берёт `Platform` | `AppDimens.*` (значения из `Platform`) |

Сопоставление имён: Figma-переменная `group/name-part` → camelCase в коде без слэшей и дефисов: `bg/brand` → `AppTheme.colors.bgBrand`, `text/on-brand` → `textOnBrand`, `space/m` → `AppDimens.spaceM`, `radius/l` → `AppDimens.radiusL`. Текстовые стили Figma (`display`, `headline`, `title/l|m|s`, `body/l|m|s`, `label/l|m|s`) → `AppTheme.typography.display`, `titleL`, `bodyS` и т. д.

### Figma → Compose

- Auto layout horizontal / vertical → `Row` / `Column`; gap → `Arrangement.spacedBy(AppDimens.*)`.
- Fill container → `fillMaxWidth()` / `weight(1f)`; Hug → `wrapContentSize()`.
- Corner radius → `RoundedCornerShape(AppDimens.radius*)`.
- Эффекты: `shadow/card` (карточки списка, в обеих темах) и `shadow/floating` (шиты, меню) → модификаторы тени из `:compose_core/theme`. Старые модификаторы `Modifier.dropShadow2dp` / `Modifier.dropShadow6dp` соответствуют legacy-стилям `Drop Shadow/2 dp` / `Drop Shadow/6 dp`; для нового UI используй тени по токенам `shadow/card` / `shadow/floating`, а если модификатора под токен ещё нет, уточни у пользователя, прежде чем добавлять.
- Inner shadow → `Modifier.innerShadow`.
- Figma-переменные → токены темы, сопоставляй по имени (см. выше). Если нужного токена нет, не придумывай значение: прочитай узел в Figma или спроси пользователя, прежде чем добавлять новый токен (и затем обнови документ дизайн-системы).

### Компоненты, иконки, экраны

- Компоненты дизайн-системы лежат в `:compose_core/components`. Сначала ищи там; новый компонент создавай, только согласовав с пользователем.
- Иконки: сетка 24 dp (маленький размер 20 dp), **только Material Symbols Rounded** (вес 400, FILL 0), другие наборы не смешивать. Экспорт как vector drawable в `:compose_core/res/drawable` с именем `ic_<name>` в snake_case, как в Material (`icon/arrow_back` → `ic_arrow_back`). Цвет задаётся через `tint` токеном темы, не hex в drawable.
- Покебол — бренд-ассет, а не иконка: `ic_pokeball_mono` (одноцветный, тонируется через `tint`, например `textOnBrand` в шапке) и `ic_pokeball_color` (фиксированные цвета бренда, без `tint`, не зависит от темы; иконка приложения, splash, иллюстрации).
- Каждый экран и компонент — stateless `@Composable` (state + лямбды), `modifier: Modifier = Modifier` первым опциональным параметром, `@Preview` для светлой и тёмной темы.
- Строки — в `strings.xml`, текст не хардкодить.
- Картинки покемонов — через `CachedAsyncImage` (Coil).
