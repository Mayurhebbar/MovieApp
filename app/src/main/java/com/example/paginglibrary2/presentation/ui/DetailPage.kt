package com.example.paginglibrary2.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.paginglibrary2.presentation.viewmodel.MovieViewModel
import com.example.paginglibrary2.utils.MovieDetailState
import com.example.paginglibrary2.utils.Screen

@Composable
fun DetailPage(
    movieViewModel: MovieViewModel, navController: NavHostController,
    imdbID: String?,
    detail: Screen.Detail
) {
    imdbID?.let {
        LaunchedEffect(it) {
            movieViewModel.fetchMovieDetail(it)
        }

        val movieDetailState = movieViewModel.movieDetailState.collectAsStateWithLifecycle()
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
                .systemBarsPadding(),
            topBar = {
                Toolbar(
                    screen = detail
                ) {
                    navController.popBackStack()
                }
            }
        ) { paddingValues ->
            Column(modifier = Modifier.fillMaxSize().padding(paddingValues = paddingValues)) {
                when (val state = movieDetailState.value) {
                    MovieDetailState.Idle -> {
                        //do nothing
                    }

                    MovieDetailState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }

                    is MovieDetailState.MovieDetailSuccess -> {
                        if (state.movieDetailEntity == null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                            ) {
                                Text(
                                    text = "No movie detail found",
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        } else {
                            DetailMovieContent(state.movieDetailEntity)
                        }
                    }

                    is MovieDetailState.MovieDetailError -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            Text(
                                text = "No movie detail found : ${state.errorMessage}",
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                }
            }
        }
    }
}