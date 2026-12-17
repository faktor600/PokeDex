package com.pokedex.compose_core.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pokedex.compose_core.ds.PokedexTheme

/**
 * `button/primary` из дизайн-системы: высота 48, радиус 999, фон `bg/brand`,
 * подпись `label/l` цветом `text/on-brand`.
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(PokedexTheme.dimens.buttonHeight),
        shape = RoundedCornerShape(PokedexTheme.dimens.radius.full),
        colors = ButtonDefaults.buttonColors(
            containerColor = PokedexTheme.colors.bgBrand,
            contentColor = PokedexTheme.colors.textOnBrand
        )
    ) {
        Text(
            text = text,
            style = PokedexTheme.typography.labelL
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PrimaryButtonPreview() {
    PokedexTheme {
        PrimaryButton(text = "Load Pokedex data", onClick = {})
    }
}
