package com.composeapiintegration.app.core.network

import com.composeapiintegration.app.core.network.ApiConstant.MOVIEDETAILS
import com.composeapiintegration.app.core.network.ApiConstant.MOVIELIST
import com.composeapiintegration.app.data.models.MovieDetailDto
import com.composeapiintegration.app.data.models.MovieListDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit interface defining the TMDB API endpoints.
 * // TODO: Use an OkHttp Interceptor to automatically append the API_KEY to all requests
 * // instead of passing it as a @Query parameter in every function.
 */
interface ApiService {

    /**
     * Fetches a list of movies based on the 'discover' criteria.
     */
    @GET(MOVIELIST)
    suspend fun getMovieList(
        @Query("api_key") apiKey: String
    ): Response<MovieListDto>

    /**
     * Fetches full details for a specific movie.
     */
    @GET(MOVIEDETAILS)
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: String,
        @Query("api_key") apiKey: String
    ): Response<MovieDetailDto>
}
