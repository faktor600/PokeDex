package com.pokedex.compose_core.ds

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.pokedex.core.PokemonTypeEnum

/**
 * Цвета одного типа покемона: заливка чипа/героя (`base`), текст и иконки на ней (`on`)
 * и мягкий фон-контейнер (`container`). Источник — `tokens.json` (секция `type`).
 */
@Immutable
data class TypeColor(
    val base: Color,
    val on: Color,
    val container: Color,
)

/**
 * Цвета всех типов покемонов. `base`/`on` не зависят от темы, `container` — зависят,
 * поэтому есть `LightTypeColors` и `DarkTypeColors`.
 */
@Immutable
class PokemonTypeColors(
    val normal: TypeColor,
    val fighting: TypeColor,
    val flying: TypeColor,
    val poison: TypeColor,
    val ground: TypeColor,
    val rock: TypeColor,
    val bug: TypeColor,
    val ghost: TypeColor,
    val steel: TypeColor,
    val fire: TypeColor,
    val water: TypeColor,
    val grass: TypeColor,
    val electric: TypeColor,
    val psychic: TypeColor,
    val ice: TypeColor,
    val dragon: TypeColor,
    val dark: TypeColor,
    val fairy: TypeColor,
    val stellar: TypeColor,
    val shadow: TypeColor,
    val unknown: TypeColor,
)

// stellar/shadow: дизайн ещё не готов (отдельная задача). base — из legacy,
// on/container — временные нейтральные заглушки до появления токенов type/stellar/* и type/shadow/*.
private val StellarPlaceholder = TypeColor(
    base = Color(0xFF40B5A5),
    on = Color(0xFF1D1D1D),
    container = Color(0xFFECECEC),
)

private val ShadowPlaceholder = TypeColor(
    base = Color(0xFF472E63),
    on = Color(0xFFFFFFFF),
    container = Color(0xFFECECEC),
)

val LightTypeColors = PokemonTypeColors(
    normal = TypeColor(Color(0xFFAAA67F), Color(0xFF1D1D1D), Color(0xFFF1F1EB)),
    fighting = TypeColor(Color(0xFFC12239), Color(0xFFFFFFFF), Color(0xFFF5DCDF)),
    flying = TypeColor(Color(0xFFA891EC), Color(0xFF1D1D1D), Color(0xFFF1EDFC)),
    poison = TypeColor(Color(0xFFA43E9E), Color(0xFFFFFFFF), Color(0xFFF0E0EF)),
    ground = TypeColor(Color(0xFFDEC16B), Color(0xFF1D1D1D), Color(0xFFFAF5E7)),
    rock = TypeColor(Color(0xFFB69E31), Color(0xFF1D1D1D), Color(0xFFF3EFDE)),
    bug = TypeColor(Color(0xFFA7B723), Color(0xFF1D1D1D), Color(0xFFF1F3DC)),
    ghost = TypeColor(Color(0xFF70559B), Color(0xFFFFFFFF), Color(0xFFE8E4EF)),
    steel = TypeColor(Color(0xFFB7B9D0), Color(0xFF1D1D1D), Color(0xFFF3F4F7)),
    fire = TypeColor(Color(0xFFF57D31), Color(0xFF1D1D1D), Color(0xFFFDEADE)),
    water = TypeColor(Color(0xFF6493EB), Color(0xFF1D1D1D), Color(0xFFE6EEFC)),
    grass = TypeColor(Color(0xFF74CB48), Color(0xFF1D1D1D), Color(0xFFE9F7E2)),
    electric = TypeColor(Color(0xFFF9CF30), Color(0xFF1D1D1D), Color(0xFFFEF7DE)),
    psychic = TypeColor(Color(0xFFFB5584), Color(0xFF1D1D1D), Color(0xFFFEE4EB)),
    ice = TypeColor(Color(0xFF9AD6DF), Color(0xFF1D1D1D), Color(0xFFEFF8FA)),
    dragon = TypeColor(Color(0xFF7037FF), Color(0xFFFFFFFF), Color(0xFFE8DFFF)),
    dark = TypeColor(Color(0xFF75574C), Color(0xFFFFFFFF), Color(0xFFE9E4E2)),
    fairy = TypeColor(Color(0xFFE69EAC), Color(0xFF1D1D1D), Color(0xFFFBEFF2)),
    stellar = StellarPlaceholder,
    shadow = ShadowPlaceholder,
    unknown = TypeColor(Color(0xFF8A8A8A), Color(0xFF1D1D1D), Color(0xFFECECEC)),
)

val DarkTypeColors = PokemonTypeColors(
    normal = TypeColor(Color(0xFFAAA67F), Color(0xFF1D1D1D), Color(0xFF36362F)),
    fighting = TypeColor(Color(0xFFC12239), Color(0xFFFFFFFF), Color(0xFF3C171E)),
    flying = TypeColor(Color(0xFFA891EC), Color(0xFF1D1D1D), Color(0xFF363149)),
    poison = TypeColor(Color(0xFFA43E9E), Color(0xFFFFFFFF), Color(0xFF351D37)),
    ground = TypeColor(Color(0xFFDEC16B), Color(0xFF1D1D1D), Color(0xFF433D2A)),
    rock = TypeColor(Color(0xFFB69E31), Color(0xFF1D1D1D), Color(0xFF39341C)),
    bug = TypeColor(Color(0xFFA7B723), Color(0xFF1D1D1D), Color(0xFF363A19)),
    ghost = TypeColor(Color(0xFF70559B), Color(0xFFFFFFFF), Color(0xFF292336)),
    steel = TypeColor(Color(0xFFB7B9D0), Color(0xFF1D1D1D), Color(0xFF3A3B43)),
    fire = TypeColor(Color(0xFFF57D31), Color(0xFF1D1D1D), Color(0xFF482C1C)),
    water = TypeColor(Color(0xFF6493EB), Color(0xFF1D1D1D), Color(0xFF263249)),
    grass = TypeColor(Color(0xFF74CB48), Color(0xFF1D1D1D), Color(0xFF2A3F22)),
    electric = TypeColor(Color(0xFFF9CF30), Color(0xFF1D1D1D), Color(0xFF49401C)),
    psychic = TypeColor(Color(0xFFFB5584), Color(0xFF1D1D1D), Color(0xFF4A2330)),
    ice = TypeColor(Color(0xFF9AD6DF), Color(0xFF1D1D1D), Color(0xFF334246)),
    dragon = TypeColor(Color(0xFF7037FF), Color(0xFFFFFFFF), Color(0xFF291C4E)),
    dark = TypeColor(Color(0xFF75574C), Color(0xFFFFFFFF), Color(0xFF2A2323)),
    fairy = TypeColor(Color(0xFFE69EAC), Color(0xFF1D1D1D), Color(0xFF45343A)),
    stellar = StellarPlaceholder.copy(container = Color(0xFF2F3032)),
    shadow = ShadowPlaceholder.copy(container = Color(0xFF2F3032)),
    unknown = TypeColor(Color(0xFF8A8A8A), Color(0xFF1D1D1D), Color(0xFF2F3032)),
)

@Composable
fun PokemonTypeEnum.toTypeColor(): TypeColor = when (this) {
    PokemonTypeEnum.NORMAL -> PokedexTheme.typeColors.normal
    PokemonTypeEnum.FIGHTING -> PokedexTheme.typeColors.fighting
    PokemonTypeEnum.FLYING -> PokedexTheme.typeColors.flying
    PokemonTypeEnum.POISON -> PokedexTheme.typeColors.poison
    PokemonTypeEnum.GROUND -> PokedexTheme.typeColors.ground
    PokemonTypeEnum.ROCK -> PokedexTheme.typeColors.rock
    PokemonTypeEnum.BUG -> PokedexTheme.typeColors.bug
    PokemonTypeEnum.GHOST -> PokedexTheme.typeColors.ghost
    PokemonTypeEnum.STEEL -> PokedexTheme.typeColors.steel
    PokemonTypeEnum.FIRE -> PokedexTheme.typeColors.fire
    PokemonTypeEnum.WATER -> PokedexTheme.typeColors.water
    PokemonTypeEnum.GRASS -> PokedexTheme.typeColors.grass
    PokemonTypeEnum.ELECTRIC -> PokedexTheme.typeColors.electric
    PokemonTypeEnum.PSYCHIC -> PokedexTheme.typeColors.psychic
    PokemonTypeEnum.ICE -> PokedexTheme.typeColors.ice
    PokemonTypeEnum.DRAGON -> PokedexTheme.typeColors.dragon
    PokemonTypeEnum.DARK -> PokedexTheme.typeColors.dark
    PokemonTypeEnum.FAIRY -> PokedexTheme.typeColors.fairy
    PokemonTypeEnum.STELLAR -> PokedexTheme.typeColors.stellar
    PokemonTypeEnum.SHADOW -> PokedexTheme.typeColors.shadow
    PokemonTypeEnum.UNKNOWN -> PokedexTheme.typeColors.unknown
}
