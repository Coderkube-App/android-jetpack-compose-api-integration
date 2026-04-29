package com.composeapiintegration.app.core.network

object ApiConstant {
    /**
     * Endpoint to fetch the list of movies
     */
    const val MOVIELIST = "discover/movie"

    /**
     * Endpoint to fetch details of a specific movie
     * Note: {movie_id} is a path parameter
     */
    const val MOVIEDETAILS = "movie/{movie_id}"
}
