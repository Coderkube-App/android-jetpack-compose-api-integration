package com.composeapiintegration.app.data.repositories

import com.composeapiintegration.app.core.constants.AppConstants
import com.composeapiintegration.app.core.network.ApiService
import com.composeapiintegration.app.data.models.toEntity
import com.composeapiintegration.app.domain.entities.MovieDetailEntity
import com.composeapiintegration.app.domain.entities.MovieEntity
import com.composeapiintegration.app.domain.repositories.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Implementation of [MovieRepository] that fetches data from the remote [ApiService].
 * This class follows the Repository pattern to abstract the data source from the domain layer.
 */
class MovieRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : MovieRepository {

    /**
     * Fetches the list of movies from the TMDB API.
     * // TODO: Implement local caching using Room to support offline-first functionality.
     * // TODO: Add pagination support to load more movies as the user scrolls.
     */
    override suspend fun getMovieList(): Flow<Result<List<MovieEntity>>> = flow {
        try {
            val response = apiService.getMovieList(AppConstants.API_KEY)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Result.success(body.results.map { it.toEntity() }))
                } else {
                    emit(Result.failure(Exception("Response body is null")))
                }
            } else {
                // // TODO: Implement a custom ErrorMapper to provide more descriptive error messages based on response codes.
                emit(Result.failure(Exception("API Error: ${response.code()}")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    /**
     * Fetches detailed information for a specific movie by its ID.
     */
    override suspend fun getMovieDetails(movieId: String): Flow<Result<MovieDetailEntity>> = flow {
        try {
            val response = apiService.getMovieDetails(movieId, AppConstants.API_KEY)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Result.success(body.toEntity()))
                } else {
                    emit(Result.failure(Exception("Detail response body is null")))
                }
            } else {
                emit(Result.failure(Exception("API Error: ${response.code()}")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
