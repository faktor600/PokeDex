package com.pokedex.compose_core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pokedex.compose_core.R
import com.pokedex.compose_core.ds.PokedexTheme

/**
 * `header/brand` из дизайн-системы: цветной знак покебола, название приложения
 * и подпись «YOUR POKÉMON COMPANION». Покебол — брендовый ассет, не тонируется.
 */
@Composable
fun HeaderBrand(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xxl))

        Image(
            modifier = Modifier.size(48.dp),
            painter = painterResource(R.drawable.ic_brand_pokeball),
            contentDescription = null
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.m))

        Text(
            text = stringResource(R.string.app_name),
            style = PokedexTheme.typography.display,
            color = PokedexTheme.colors.textDefault
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.l))

        Text(
            text = stringResource(R.string.app_header_description),
            style = PokedexTheme.typography.bodyM,
            color = PokedexTheme.colors.textSubtle
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xl))
    }
}

@Composable
@Preview(showBackground = true)
private fun HeaderBrandPreview() {
    PokedexTheme {
        HeaderBrand()
    }
}
