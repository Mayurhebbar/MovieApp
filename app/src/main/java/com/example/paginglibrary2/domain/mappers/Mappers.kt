package com.example.paginglibrary2.domain.mappers

import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.RatingEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.data.remote.model.MovieDetailDTO
import com.example.paginglibrary2.data.remote.model.RatingDTO
import com.example.paginglibrary2.data.remote.model.SearchDTO
import com.example.paginglibrary2.domain.model.MovieDetail
import com.example.paginglibrary2.domain.model.Rating

fun SearchDTO.toEntity() = SearchEntity(
    Poster = Poster,
    Title = Title,
    Type = Type,
    Year = Year,
    imdbID = imdbID
)

fun MovieDetailDTO.toDomain() = MovieDetail(
    Actors = Actors,
    Awards = Awards,
    BoxOffice = BoxOffice,
    Director = Director,
    Genre = Genre,
    Language = Language,
    Poster = Poster,
    Production = Production,
    Ratings = Ratings?.map { it.toDomain() },
    Released = Released,
    Response = Response,
    Runtime = Runtime,
    Title = Title,
    Type = Type,
    Writer = Writer,
    imdbID = imdbID,
    imdbRating = imdbRating,
    imdbVotes = imdbVotes
)

fun RatingDTO.toDomain() = Rating(
    Source = Source,
    Value = Value
)

fun MovieDetail.toEntity() = MovieDetailEntity(
    Actors = Actors,
    Awards = Awards,
    BoxOffice = BoxOffice,
    Director = Director,
    Genre = Genre,
    Language = Language,
    Poster = Poster,
    Production = Production,
    Ratings = Ratings?.map { it.toDomain() },
    Released = Released,
    Response = Response,
    Runtime = Runtime,
    Title = Title,
    Type = Type,
    Writer = Writer,
    imdbID = imdbID,
    imdbRating = imdbRating,
    imdbVotes = imdbVotes
)

fun Rating.toDomain() = RatingEntity(
    Source = Source,
    Value = Value
)