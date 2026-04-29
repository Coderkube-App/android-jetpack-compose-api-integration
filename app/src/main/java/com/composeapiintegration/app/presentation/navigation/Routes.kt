package com.composeapiintegration.app.presentation.navigation

object Routes {
    /**
     * Route for the main movie listing screen
     */
    const val MAIN_SCREEN = "main_screen"

    /**
     * Route for the movie details screen
     * Path parameters: movieId, releaseDate, orignalTitle
     */
    const val DETAIL_SCREEN = "detail_screen/{movieId}/{releaseDate}/{orignalTitle}"

    /**
     * Helper function to build the detail screen route with arguments
     */
    fun buildDetailRoute(movieId: Int, releaseDate: String, title: String): String {
        return "detail_screen/$movieId/$releaseDate/$title"
    }
}
