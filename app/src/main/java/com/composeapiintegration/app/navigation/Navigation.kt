package com.composeapiintegration.app.navigation

import android.content.Context
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.ContentAlpha
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ProvideTextStyle
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.composeapiintegration.app.ui.DisplayMoviesDetails
import com.composeapiintegration.app.utils.Constants.ROUTE_DETAIL_SCREEN
import com.composeapiintegration.app.utils.Constants.ROUTE_MAIN_SCREEN
import com.composeapiintegration.app.viewModel.MovieDetailViewModel
import com.composeapiintegration.app.viewModel.MovieListViewModel
import com.composeapiintegration.app.ui.MovieList
import com.composeapiintegration.app.model.MovieDetailModel
import com.composeapiintegration.app.model.MovieList
import com.composeapiintegration.app.R

/**This  Function is used to navigate between our all composables **/
@Composable
fun Navigation(context: Context) {

    val movieViewModel: MovieListViewModel = viewModel()

    movieViewModel.movieListCall()
    val movieDetailViewMOdel: MovieDetailViewModel = viewModel()

    var isDetailScreeen by remember {
        mutableStateOf(false)
    }
    val baseTitle = "Movies App"
    val (title, setTitle) = remember { mutableStateOf(baseTitle) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        TopAppBar(
            backgroundColor = Color.White, elevation = 8.dp, modifier = Modifier.fillMaxWidth()
        ) {
            Box(Modifier.height(102.dp)) {
                Row(
                    Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically
                ) {

                    ProvideTextStyle(value = MaterialTheme.typography.h6) {
                        CompositionLocalProvider(
                            LocalContentAlpha provides ContentAlpha.high,
                        ) {

                            Text(
                                modifier = Modifier.fillMaxWidth(),
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                text = title
                            )
                        }
                    }
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 60.dp)
                .background(Color.White)
        ) {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = ROUTE_MAIN_SCREEN) {
                composable(Screen.MainScreen.route) {
                    isDetailScreeen = false
                    Log.e("TAG", "Conversation: check data 2 : ${movieViewModel.movieListResponsenonlive} ")
                    MainScreen(
                        navController = navController,
                        movieViewModel.movieListResponsenonlive,
                        setTitle
                    )
                }
                composable(
                    route = "detail_screen/{movieId}/{releaseDate}/{orignalTitle}",
                    arguments = listOf(navArgument("movieId") {
                        type = NavType.IntType
                    }, navArgument("releaseDate") {
                        type = NavType.StringType
                    }, navArgument("orignalTitle") {
                        type = NavType.StringType
                    })
                ) { backStackEntry ->

                    DetailScreen(
                        context,
                        backStackEntry.arguments?.getInt("movieId")!!,
                        backStackEntry.arguments?.getString("releaseDate")!!,
                        backStackEntry.arguments?.getString("orignalTitle")!!,
                        setTitle,
                        movieDetailViewMOdel
                    )
                }
            }
        }
    }


}

/**This  Function is used to display our main movies screen **/
@Composable
fun MainScreen(
    navController: NavController, movieList: List<MovieList.Result>, setTitle: (String) -> Unit
) {
    setTitle(stringResource(R.string.movies_demo))
    Log.e("TAG", "Conversation: check data 1 : $movieList ")
    MovieList(movieList, navController)
}

/**This  Function is used to display our  moviesDetails screen **/
@Composable
fun DetailScreen(
    context: Context,
    id: Int,
    releaseDate: String,
    orignalTitle: String,
    setTitle: (String) -> Unit,
    movieDetailViewModel: MovieDetailViewModel
) {
    val movieDetail: State<MovieDetailModel> = movieDetailViewModel.moviePro.observeAsState(MovieDetailModel())

    movieDetail.value.let {
        LaunchedEffect(id) {
            movieDetailViewModel.movieID.value = id.toString()
            movieDetailViewModel.movieDetailCall()
            setTitle(orignalTitle)
        }
        if (movieDetailViewModel.movieDetailResponse.value != null) {
            val genresList: ArrayList<String> = ArrayList()
            val movieLanguageList: ArrayList<String> = ArrayList()
            val movieProductionList: ArrayList<String> = ArrayList()

            for (i in 0..<movieDetailViewModel.movieDetailResponse.value!!.genres.size) {
                genresList.add(movieDetailViewModel.movieDetailResponse.value!!.genres[i].name)
            }
            for (i in 0..<movieDetailViewModel.movieDetailResponse.value!!.spokenLanguages.size) {
                movieLanguageList.add(movieDetailViewModel.movieDetailResponse.value!!.spokenLanguages[i].name)
            }

            for (i in 0..<movieDetailViewModel.movieDetailResponse.value!!.productionCompanies.size) {
                movieProductionList.add(movieDetailViewModel.movieDetailResponse.value!!.productionCompanies[i].name)
            }

            movieDetailViewModel.movieGenres.value =
                genresList.toString().replace("[", "").replace("]", "")

            movieDetailViewModel.movieLanguages.value =
                movieLanguageList.toString().replace("[", "").replace("]", "")

            movieDetailViewModel.movieProduction.value =
                movieProductionList.toString().replace("[", "").replace("]", "")

            val rating = movieDetailViewModel.movieDetailResponse.value!!.voteAverage
            val description = movieDetailViewModel.movieDetailResponse.value!!.overview
            val genres = movieDetailViewModel.movieGenres.value!!
            val production = movieDetailViewModel.movieProduction.value!!
            val languages = movieDetailViewModel.movieLanguages.value!!

            DisplayMoviesDetails(
                id,
                orignalTitle,
                releaseDate,
                rating,
                genres,
                languages,
                production,
                description,
            )
        } else {
            // Toast.makeText(context, "Api Not Called yet", Toast.LENGTH_SHORT).show()
        }
    }


}

/**This  class is used for routing between composables **/
sealed class Screen(val route: String) {
    object MainScreen : Screen(ROUTE_MAIN_SCREEN)
    object DetailScreen : Screen(ROUTE_DETAIL_SCREEN)

}