package com.composeapiintegration.app.domain.repositories

import com.composeapiintegration.app.domain.entities.MovieDetailEntity
import com.composeapiintegration.app.domain.entities.MovieEntity
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getMovieList(): Flow<Result<List<MovieEntity>>>
    suspend fun getMovieDetails(movieId: String): Flow<Result<MovieDetailEntity>>
}
