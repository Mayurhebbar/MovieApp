package com.example.paginglibrary2.presentation.ui

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import coil.compose.AsyncImage
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.ui.theme.PagingLibrary2Theme
import com.example.paginglibrary2.utils.Screen


@Composable
fun ColumnScope.SearchContent(
    navigationController: NavHostController,
    movieSearchState: LazyPagingItems<SearchEntity>,
    lazyListState: LazyListState,
    query: String
) {
    val context = LocalContext.current
    LaunchedEffect(movieSearchState.loadState) {
        if (movieSearchState.loadState.refresh is LoadState.Error) {
            Toast.makeText(
                context,
                "Error : ${(movieSearchState.loadState.refresh as LoadState.Error).error.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Box(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
    ) {
        if (movieSearchState.loadState.refresh is LoadState.Loading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else if (movieSearchState.loadState.refresh is LoadState.NotLoading && movieSearchState.itemCount == 0) {
            Text(
                text = if (query.isBlank()) "Start searching for movies" else "No movies found for your search.",
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                state = lazyListState,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    count = movieSearchState.itemCount,
                    key = movieSearchState.itemKey { it.imdbID }
                ) { index ->
                    val searchEntity = movieSearchState[index]
                    searchEntity?.let {
                        SearchItem(searchEntity = it, navigationController)
                    }
                }

                item {
                    when (movieSearchState.loadState.append) {
                        is LoadState.Loading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }

                        is LoadState.Error -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = "Failed to load more movies")
                                Button(onClick = { movieSearchState.retry() }) {
                                    Text(text = "Retry")
                                }
                            }
                        }

                        else -> {}
                    }
                }
            }
        }
    }
}

@Composable
fun SearchItem(searchEntity: SearchEntity, navigationController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .clickable {
                navigationController.navigate(Screen.Detail.createRoute(searchEntity.imdbID))
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Max)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            searchEntity.Poster?.let { poster ->
                AsyncImage(
                    modifier = Modifier
                        .weight(1f)
                        .height(150.dp),
                    model = poster,
                    contentDescription = "poster"
                )
            }

            Column(
                modifier = Modifier
                    .weight(3f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                searchEntity.Title?.let { title ->
                    Text(
                        text = title,
                        style =
                        TextStyle(
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(Modifier.height(16.dp))

                searchEntity.Type?.let { type ->
                    Text(
                        text = type,
                        style =
                        TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }

                Spacer(Modifier.height(16.dp))

                searchEntity.Year?.let { year ->
                    Text(
                        text = year,
                        style =
                        TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Normal
                        )
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun SearchItemPreview() {
    PagingLibrary2Theme {
        SearchItem(
            SearchEntity(
                Title = "Captain America: The First Avenger",
                Poster = "https://m.media-amazon.com/images/M/MV5BNzUyM2YyY2MtNzNlMS00MWU5LTgxNjAtNzZlNmI2NjU2NDZlXkEyXkFqcGc@._V1_QL75_UY562_CR8,0,380,562_.jpg",
                Type = "movie",
                Year = "2011",
                imdbID = "tt0458339"
            ),
            navigationController = rememberNavController()
        )
    }
}