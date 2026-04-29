package com.composeapiintegration.app.domain.usecases

import com.composeapiintegration.app.domain.entities.MovieDetailEntity
import com.composeapiintegration.app.domain.repositories.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieDetailsUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: String): Flow<Result<MovieDetailEntity>> {
        return repository.getMovieDetails(movieId)
    }
}
