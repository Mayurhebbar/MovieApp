package com.example.paginglibrary2.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.paginglibrary2.presentation.viewmodel.MovieViewModel
import com.example.paginglibrary2.utils.Screen

@Composable
fun HomePage(
    movieViewModel: MovieViewModel, navController: NavHostController, home: Screen.Home
) {
    val lazyListState = rememberLazyListState()
    val query = movieViewModel.query.collectAsStateWithLifecycle()
    val movieSearchData = movieViewModel.movieSearchDetail.collectAsLazyPagingItems()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .systemBarsPadding(),
        topBar = {
            Toolbar(
                screen = home
            ) {
                navController.popBackStack()
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                value = query.value,
                onValueChange = {
                    movieViewModel.updateQuery(it)
                },
                placeholder = {
                    Text("Search Movies Here..")
                },
                trailingIcon = {
                    Icon(imageVector = Icons.Default.Search, contentDescription = "searchIcon")
                }
            )
            Spacer(Modifier.height(12.dp))
            SearchContent(
                navigationController = navController,
                movieSearchState = movieSearchData,
                lazyListState = lazyListState,
                query = query.value
            )
        }
    }
}