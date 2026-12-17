package com.pokedex.pokedex_welcome.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pokedex.compose_core.components.HeaderBrand
import com.pokedex.compose_core.di.daggerViewModel
import com.pokedex.compose_core.ds.PokedexTheme
import com.pokedex.pokedex_welcome.composables.PokedexWelcomeLoadContent
import com.pokedex.pokedex_welcome.composables.PokedexWelcomeLoadFailedContent
import com.pokedex.pokedex_welcome.composables.PokedexWelcomeLoadingEndedContent
import com.pokedex.pokedex_welcome.composables.PokedexWelcomeStartContent
import com.pokedex.pokedex_welcome.state.PokedexWelcomeUiState
import com.pokedex.pokedex_welcome.viewModel.PokedexWelcomeScreenIntent
import com.pokedex.pokedex_welcome.viewModel.PokedexWelcomeSideEffect
import com.pokedex.pokedex_welcome.viewModel.PokedexWelcomeViewModel

@Composable
internal fun PokedexWelcomeScreen(
    navigateToList: () -> Unit,
    viewModel: PokedexWelcomeViewModel = daggerViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.initialize()

        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                PokedexWelcomeSideEffect.MoveToPokemonList -> navigateToList.invoke()
            }
        }
    }

    PokedexWelcomeScreenContent(
        uiState = uiState,
        handleIntent = viewModel::handleIntent
    )
}

@Composable
private fun PokedexWelcomeScreenContent(
    uiState: PokedexWelcomeUiState,
    handleIntent: (intent: PokedexWelcomeScreenIntent) -> Unit
) {
    // TODO: PokedexTheme должна применяться один раз в MainContent (MainActivity),
    //  а не на каждом экране — убрать локальную обёртку после переноса.
    PokedexTheme {
        Scaffold(
            topBar = {
                HeaderBrand(
                    modifier = Modifier.windowInsetsPadding(
                        WindowInsets.statusBars
                    )
                )
            },
            containerColor = PokedexTheme.colors.bgScreen
        ) { contentPaddings ->
            Box(
                modifier = Modifier
                    .padding(contentPaddings)
                    .padding(
                        horizontal = PokedexTheme.dimens.spacing.xl
                    ),
            ) {
                when (uiState) {
                    is PokedexWelcomeUiState.Welcome -> {
                        PokedexWelcomeStartContent(
                            onStartLoadClick = {
                                handleIntent(PokedexWelcomeScreenIntent.MoveToDownloadDatabaseStep)
                            }
                        )
                    }

                    is PokedexWelcomeUiState.LoadingDatabase -> {
                        PokedexWelcomeLoadContent(
                            percentText = uiState.progressText,
                            progress = uiState.progress
                        )
                    }

                    is PokedexWelcomeUiState.DatabaseLoadedSuccessfully -> {
                        PokedexWelcomeLoadingEndedContent(
                            onStarClick = {
                                handleIntent(PokedexWelcomeScreenIntent.MoveToPokemonsList)
                            }
                        )
                    }

                    is PokedexWelcomeUiState.DatabaseLoadFailed -> {
                        PokedexWelcomeLoadFailedContent(
                            onRetryClick = {
                                handleIntent(PokedexWelcomeScreenIntent.MoveToDownloadDatabaseStep)
                            }
                        )
                    }
                }
            }
        }
    }
}

// --- PREVIEWS ---

@Preview(showBackground = true)
@Composable
private fun PreviewWelcomeState() {
    PokedexTheme {
        PokedexWelcomeScreenContent(
            uiState = PokedexWelcomeUiState.Welcome,
            handleIntent = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLoadingState() {
    PokedexTheme {
        PokedexWelcomeScreenContent(
            uiState = PokedexWelcomeUiState.LoadingDatabase(
                progress = 0.5f,
                progressText = "50%"
            ),
            handleIntent = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSuccessState() {
    PokedexTheme {
        PokedexWelcomeScreenContent(
            uiState = PokedexWelcomeUiState.DatabaseLoadedSuccessfully,
            handleIntent = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewFailedState() {
    PokedexTheme {
        PokedexWelcomeScreenContent(
            uiState = PokedexWelcomeUiState.DatabaseLoadFailed,
            handleIntent = {}
        )
    }
}
