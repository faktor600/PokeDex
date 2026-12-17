package com.pokedex.splash_screen.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.pokedex.compose_core.R
import com.pokedex.compose_core.di.daggerViewModel
import com.pokedex.compose_core.ds.PokedexTheme
import com.pokedex.splash_screen.state.SplashScreenUiState
import com.pokedex.splash_screen.viewModel.SplashScreenScreenIntent
import com.pokedex.splash_screen.viewModel.SplashScreenSideEffect
import com.pokedex.splash_screen.viewModel.SplashScreenViewModel

@Composable
fun SplashScreen(
    navigateToPokemonList: () -> Unit,
    navigateToWelcomeScreen: () -> Unit,
    viewModel: SplashScreenViewModel = daggerViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initialize()
    }

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                SplashScreenSideEffect.MoveToPokemonList -> navigateToPokemonList()

                SplashScreenSideEffect.MoveToWelcomeScreen -> navigateToWelcomeScreen()
            }
        }
    }

    SplashScreenContent(
        uiState = uiState,
        moveToNextScreen = {
            viewModel.handleIntent(SplashScreenScreenIntent.MoveToNextScreen)
        }
    )
}

@Composable
private fun SplashScreenContent(
    uiState: SplashScreenUiState,
    moveToNextScreen: () -> Unit
) {
    // TODO: PokedexTheme должна применяться один раз в MainContent (MainActivity),
    //  а не на каждом экране — убрать локальную обёртку после переноса.
    PokedexTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = PokedexTheme.colors.bgBrand
        ) { contentPaddings ->
            if (uiState is SplashScreenUiState.Ready) {
                val composition = rememberLottieComposition(
                    spec = LottieCompositionSpec.RawRes(R.raw.splash_short)
                )
                val progress by animateLottieCompositionAsState(
                    composition = composition.value,
                    iterations = 1
                )

                LaunchedEffect(progress) {
                    if (progress == 1f) {
                        moveToNextScreen()
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(contentPaddings),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.weight(1f))

                    LottieAnimation(
                        modifier = Modifier.weight(1f).fillMaxSize().scale(1.5f),
                        composition = composition.value,
                        progress = { progress }
                    )

                    Spacer(modifier = Modifier.height(PokedexTheme.dimens.spacing.xl))

                    Text(
                        text = stringResource(R.string.app_name),
                        style = PokedexTheme.typography.display,
                        color = PokedexTheme.colors.textOnBrand,
                    )

                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
@Preview
private fun SplashScreenContentPreview() {
    PokedexTheme {
        SplashScreenContent(
            uiState = SplashScreenUiState.Ready(),
            moveToNextScreen = {}
        )
    }
}
