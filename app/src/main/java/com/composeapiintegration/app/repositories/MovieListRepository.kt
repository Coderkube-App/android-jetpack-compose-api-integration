package com.composeapiintegration.app.repositories

import com.composeapiintegration.app.webService.ApiClient

object MovieListRepository {

    suspend fun movieListSelect(apikey: String) = ApiClient.getClient().movieList(
        apikey
    )
}
