package com.composeapiintegration.app.webService

import com.composeapiintegration.app.model.MovieDetailModel
import com.composeapiintegration.app.model.MovieList
import com.composeapiintegration.app.webService.ApiConstant.MOVIEDETAILS
import com.composeapiintegration.app.webService.ApiConstant.MOVIELIST
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiInterface {

    @GET(MOVIELIST)
    suspend fun movieList(
        @Query("api_key") apiKey:String
    ): Response<MovieList>

    @GET(MOVIEDETAILS)
    suspend fun movieDetails(
        @Path("movie_id") movieId:String,
        @Query("api_key") apiKey:String
    ): Response<MovieDetailModel>


}