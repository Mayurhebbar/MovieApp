package com.example.paginglibrary2.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.RatingEntity
import com.example.paginglibrary2.ui.theme.PagingLibrary2Theme

@Composable
fun DetailMovieContent(movieDetail: MovieDetailEntity) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        movieDetail.Poster?.let { poster ->
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = poster,
                    contentDescription = movieDetail.Title,
                    modifier = Modifier
                        .height(150.dp)
                        .align(Alignment.Center)
                )
            }
        }

        Text(
            text = "Title : ${movieDetail.Title}",
            style = TextStyle(
                fontSize = 25.sp,
                fontWeight = FontWeight.W800
            )
        )

        Text(
            text = "Release Date : ${movieDetail.Released}",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.W400
            )
        )

        movieDetail.Runtime?.let {
            Text(
                text = "RunTime : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.Genre?.let {
            Text(
                text = "Movie Genre : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.Director?.let {
            Text(
                text = "Director : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.Writer?.let {
            Text(
                text = "Writer : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.Actors?.let {
            Text(
                text = "Actors : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.Awards?.let {
            Text(
                text = "Awards : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        }

        movieDetail.imdbRating?.let {
            Text(
                text = "Imdb Rating : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W600
                )
            )
        }

        movieDetail.BoxOffice?.let {
            Text(
                text = "BoxOffice Collections : $it",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W600
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailMovieContentPreview() {
    PagingLibrary2Theme {
        DetailMovieContent(
            movieDetail = MovieDetailEntity(
                Title = "Guardians of the Galaxy: Vol. 2",
                Released = "05 May 2017",
                Runtime = "136 min",
                Genre = "Action, Adventure, Comedy",
                Director = "James Gunn",
                Writer = "James Gunn, Dan Abnett, Andy Lanning",
                Actors = "Chris Pratt, Zoe Saldaña, Dave Bautista",
                Language = "English",
                Awards = "Nominated for 1 Oscar. 15 wins & 62 nominations total",
                Poster = "https://m.media-amazon.com/images/M/MV5BNWE5MGI3MDctMmU5Ni00YzI2LWEzMTQtZGIyZDA5MzQzNDBhXkEyXkFqcGc@._V1_QL75_UX380_CR0,1,380,562_.jpg",
                Ratings = listOf(
                    RatingEntity(Source = "Internet Movie Database", Value = "7.6/10"),
                    RatingEntity(Source = "Rotten Tomatoes", Value = "85%"),
                    RatingEntity(Source = "Metacritic", Value = "67/100")
                ),
                imdbRating = "7.6",
                imdbVotes = "828,114",
                imdbID = "tt3896198",
                Type = "movie",
                BoxOffice = "$389,813,101",
                Production = "N/A",
                Response = "True"
            )
        )
    }
}