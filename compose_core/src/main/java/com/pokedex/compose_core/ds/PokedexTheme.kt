package com.pokedex.compose_core.ds

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.pokedex.compose_core.common.ScaleIndication

private val DefaultPokedexTypography = PokedexTypography()

val LocalPokedexColorScheme = staticCompositionLocalOf { LightColorScheme }
val LocalPokedexTypeColors = staticCompositionLocalOf { LightTypeColors }
val LocalPokedexTypography = staticCompositionLocalOf { DefaultPokedexTypography }
val LocalPokedexDimens = staticCompositionLocalOf { AppDimens }

/**
 * Тема приложения Pokédex без `MaterialTheme` (решение 16.12).
 * Доступ к значениям — через [PokedexTheme], dimens — через [AppDimens].
 */
@Composable
fun PokedexTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typeColors = if (darkTheme) DarkTypeColors else LightTypeColors
    CompositionLocalProvider(
        LocalPokedexColorScheme provides colorScheme,
        LocalPokedexTypeColors provides typeColors,
        LocalPokedexTypography provides DefaultPokedexTypography,
        LocalPokedexDimens provides AppDimens,
        LocalIndication provides ScaleIndication,
        content = content,
    )
}

object PokedexTheme {
    @get:Composable
    val colors: PokedexColorScheme
        @ReadOnlyComposable get() = LocalPokedexColorScheme.current

    @get:Composable
    val typeColors: PokemonTypeColors
        @ReadOnlyComposable get() = LocalPokedexTypeColors.current

    @get:Composable
    val typography: PokedexTypography
        @ReadOnlyComposable get() = LocalPokedexTypography.current

    @get:Composable
    val dimens: AppDimens
        @ReadOnlyComposable get() = LocalPokedexDimens.current
}
