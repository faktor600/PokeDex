package com.pokedex.compose_core.ds

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Отступы дизайн-системы. Источник — `tokens.json` (секция `spacing`).
 */
@Immutable
data class Spacing(
    val xs: Dp = 4.dp,
    val s: Dp = 8.dp,
    val m: Dp = 12.dp,
    val l: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
    val screen: Dp = 16.dp,
)

/**
 * Радиусы дизайн-системы. Источник — `tokens.json` (секция `radius`).
 */
@Immutable
data class Radius(
    val xs: Dp = 4.dp,
    val s: Dp = 8.dp,
    val m: Dp = 12.dp,
    val l: Dp = 16.dp,
    val full: Dp = 999.dp,
)

/**
 * Размеры иконок. Источник — `tokens.json` (`icon-m` / `icon-s`).
 */
@Immutable
data class IconSize(
    val m: Dp = 24.dp,
    val s: Dp = 20.dp,
)

/**
 * Dimens дизайн-системы: отступы, радиусы, размеры иконок и платформенные размеры.
 * Источник — `tokens.json` (коллекции `Dimens` / `Platform`).
 */
object AppDimens {
    val spacing = Spacing()
    val radius = Radius()
    val icon = IconSize()

    // Platform (Android) — остаётся как есть
    val touchTarget: Dp = 48.dp
    val buttonHeight: Dp = 48.dp
    val topBar: Dp = 64.dp
    val statusBar: Dp = 24.dp
}
