package com.composeapiintegration.app.data.models

import com.composeapiintegration.app.domain.entities.MovieDetailEntity
import com.composeapiintegration.app.domain.entities.MovieEntity

fun MovieDto.toEntity() = MovieEntity(
    id = id,
    title = originalTitle,
    releaseDate = releaseDate,
    voteAverage = voteAverage,
    overview = overview,
    backdropPath = backdropPath,
    posterPath = posterPath
)

fun MovieDetailDto.toEntity() = MovieDetailEntity(
    id = id,
    title = originalTitle,
    releaseDate = releaseDate,
    voteAverage = voteAverage,
    overview = overview,
    backdropPath = backdropPath,
    posterPath = posterPath,
    genres = genres.map { it.name },
    languages = spokenLanguages.map { it.name },
    productionCompanies = productionCompanies.map { it.name }
)
