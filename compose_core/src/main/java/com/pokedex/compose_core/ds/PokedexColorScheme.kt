package com.pokedex.compose_core.ds

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Семантические цвета дизайн-системы Pokédex.
 *
 * Источник значений — `tokens.json` (коллекции `Color` / `Color (Dark)`).
 * Без `MaterialTheme` (решение 16.12). Имя токена `kebab-case` → поле `camelCase`
 * (`bg/brand` → `bgBrand`).
 */
@Immutable
class PokedexColorScheme(
    val bgBrand: Color,
    val textOnBrand: Color,
    val bgBrandSubtle: Color,
    val textOnBrandSubtle: Color,
    val bgAccent: Color,
    val textOnAccent: Color,
    val bgAccentSubtle: Color,
    val textOnAccentSubtle: Color,
    val bgScreen: Color,
    val bgSurfaceSunken: Color,
    val bgSurface: Color,
    val bgSurfaceRaised: Color,
    val bgCard: Color,
    val textDefault: Color,
    val textSubtle: Color,
    val iconSilhouette: Color,
    val borderDefault: Color,
    val borderSubtle: Color,
    val statusError: Color,
    val textOnError: Color,
    val decorAccent: Color,
    val overlayScrim: Color,
)

val LightColorScheme = PokedexColorScheme(
    bgBrand = Color(0xFFDC0A2D),
    textOnBrand = Color(0xFFFFFFFF),
    bgBrandSubtle = Color(0xFFFFDAD6),
    textOnBrandSubtle = Color(0xFF410004),
    bgAccent = Color(0xFF006493),
    textOnAccent = Color(0xFFFFFFFF),
    bgAccentSubtle = Color(0xFFCAE6FF),
    textOnAccentSubtle = Color(0xFF001E30),
    bgScreen = Color(0xFFFFFFFF),
    bgSurfaceSunken = Color(0xFFF7F7F7),
    bgSurface = Color(0xFFEFEFEF),
    bgSurfaceRaised = Color(0xFFE0E0E0),
    bgCard = Color(0xFFFFFFFF),
    textDefault = Color(0xFF1D1D1D),
    textSubtle = Color(0xFF5A5A5A),
    iconSilhouette = Color(0xFF8A8A8A),
    borderDefault = Color(0xFF8A8A8A),
    borderSubtle = Color(0xFFD0D0D0),
    statusError = Color(0xFFBA1A1A),
    textOnError = Color(0xFFFFFFFF),
    decorAccent = Color(0xFF28AAFD),
    overlayScrim = Color(0x52000000),
)

val DarkColorScheme = PokedexColorScheme(
    bgBrand = Color(0xFFDC0A2D),
    textOnBrand = Color(0xFFFFFFFF),
    bgBrandSubtle = Color(0xFF690005),
    textOnBrandSubtle = Color(0xFFFFDAD6),
    bgAccent = Color(0xFF99CBFF),
    textOnAccent = Color(0xFF003352),
    bgAccentSubtle = Color(0xFF004B70),
    textOnAccentSubtle = Color(0xFFCAE6FF),
    bgScreen = Color(0xFF121316),
    bgSurfaceSunken = Color(0xFF1A1C20),
    bgSurface = Color(0xFF1E2024),
    bgSurfaceRaised = Color(0xFF2A2D33),
    bgCard = Color(0xFF2A2D33),
    textDefault = Color(0xFFE3E3E6),
    textSubtle = Color(0xFFA9ADBA),
    iconSilhouette = Color(0xFF6E7280),
    borderDefault = Color(0xFF6E7280),
    borderSubtle = Color(0xFF454957),
    statusError = Color(0xFFFFB4AB),
    textOnError = Color(0xFF690005),
    decorAccent = Color(0xFF28AAFD),
    overlayScrim = Color(0x52000000),
)
