package com.composeapiintegration.app.repositories

import com.composeapiintegration.app.webService.ApiClient
import com.composeapiintegration.app.requestModel.MovieDetailRequestModel

//TODO MovieDetailRepository
object MovieDetailRepository {

    suspend fun movieDetails(movieDetailRequestModel: MovieDetailRequestModel, apikey: String) = ApiClient.getClient().movieDetails(
        movieDetailRequestModel.movieID!!,
        apikey
    )
}