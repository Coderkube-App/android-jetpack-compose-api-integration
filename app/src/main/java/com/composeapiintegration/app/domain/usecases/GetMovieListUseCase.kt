package com.composeapiintegration.app.domain.usecases

import com.composeapiintegration.app.domain.entities.MovieEntity
import com.composeapiintegration.app.domain.repositories.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieListUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): Flow<Result<List<MovieEntity>>> {
        return repository.getMovieList()
    }
}
