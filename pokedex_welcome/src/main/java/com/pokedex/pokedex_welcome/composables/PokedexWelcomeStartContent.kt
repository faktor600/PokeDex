package com.pokedex.pokedex_welcome.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.pokedex.compose_core.components.PrimaryButton
import com.pokedex.compose_core.ds.PokedexTheme
import com.pokedex.pokedex_welcome.R

@Composable
internal fun PokedexWelcomeStartContent(
    onStartLoadClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xxl * 2))

        Text(
            text = stringResource(R.string.welcome_message_title),
            style = PokedexTheme.typography.headline,
            color = PokedexTheme.colors.textDefault,
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.s))

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.welcome_description),
            style = PokedexTheme.typography.bodyM,
            color = PokedexTheme.colors.textSubtle,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xl))

        PrimaryButton(
            text = stringResource(R.string.welcome_button_load),
            onClick = onStartLoadClick
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PokedexWelcomeStartContentPreview() {
    PokedexTheme {
        PokedexWelcomeStartContent(
            onStartLoadClick = {}
        )
    }
}
