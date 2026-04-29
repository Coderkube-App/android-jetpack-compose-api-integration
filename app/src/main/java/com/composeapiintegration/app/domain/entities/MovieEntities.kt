package com.composeapiintegration.app.domain.entities

data class MovieEntity(
    val id: Int,
    val title: String,
    val releaseDate: String,
    val voteAverage: Double,
    val overview: String,
    val backdropPath: String?,
    val posterPath: String?
)

data class MovieDetailEntity(
    val id: Int,
    val title: String,
    val releaseDate: String,
    val voteAverage: Double,
    val overview: String,
    val backdropPath: String?,
    val posterPath: String?,
    val genres: List<String>,
    val languages: List<String>,
    val productionCompanies: List<String>
)
