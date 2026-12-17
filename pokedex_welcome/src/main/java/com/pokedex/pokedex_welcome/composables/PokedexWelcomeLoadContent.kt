package com.pokedex.pokedex_welcome.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pokedex.compose_core.ds.PokedexTheme
import com.pokedex.pokedex_welcome.R

@Composable
internal fun PokedexWelcomeLoadContent(
    percentText: String,
    progress: Float
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xxl * 2))

        Text(
            text = stringResource(R.string.welcome_loading_title),
            style = PokedexTheme.typography.headline,
            color = PokedexTheme.colors.textDefault,
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.s))

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.welcome_loading_description),
            style = PokedexTheme.typography.bodyM,
            color = PokedexTheme.colors.textSubtle,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xl))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.welcome_loading_progress_bar_title),
                style = PokedexTheme.typography.bodyM,
                color = PokedexTheme.colors.textSubtle
            )

            Text(
                text = percentText,
                style = PokedexTheme.typography.labelL,
                color = PokedexTheme.colors.textDefault
            )
        }

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.s))

        LinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            progress = { progress },
            gapSize = 0.dp,
            drawStopIndicator = {},
            color = PokedexTheme.colors.bgBrand,
            trackColor = PokedexTheme.colors.bgBrandSubtle
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PokedexWelcomeLoadContentPreview() {
    PokedexTheme {
        PokedexWelcomeLoadContent(
            percentText = "64%",
            progress = 0.64f
        )
    }
}
