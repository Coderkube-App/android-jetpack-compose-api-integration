package com.composeapiintegration.app.navigation

import android.content.Context
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.composeapiintegration.app.R
import com.composeapiintegration.app.model.MovieDetailModel
import com.composeapiintegration.app.model.MovieList
import com.composeapiintegration.app.ui.DisplayMoviesDetails
import com.composeapiintegration.app.ui.MovieList
import com.composeapiintegration.app.utils.Constants.ROUTE_DETAIL_SCREEN
import com.composeapiintegration.app.utils.Constants.ROUTE_MAIN_SCREEN
import com.composeapiintegration.app.utils.Utils
import com.composeapiintegration.app.viewModel.MovieDetailViewModel
import com.composeapiintegration.app.viewModel.MovieListViewModel

/**This  Function is used to navigate between our all composables **/
@Composable
fun Navigation(context: Context) {

    val movieViewModel: MovieListViewModel = viewModel()
    val errorMessage by movieViewModel.errorMessage.observeAsState()

    LaunchedEffect(errorMessage) {
        errorMessage?.let {
            Utils.debugToast(context, it)
        }
    }

    movieViewModel.movieListCall()
    val movieDetailViewMOdel: MovieDetailViewModel = viewModel()
    val detailErrorMessage by movieDetailViewMOdel.errorMessage.observeAsState()

    LaunchedEffect(detailErrorMessage) {
        detailErrorMessage?.let {
            Utils.debugToast(context, it)
        }
    }

    var isDetailScreeen by remember {
        mutableStateOf(false)
    }
    val baseTitle = "Movies App"
    val (title, setTitle) = remember { mutableStateOf(baseTitle) }
    val navController = rememberNavController()
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        TopAppBar(
            backgroundColor = MaterialTheme.colors.surface, elevation = 1.dp, modifier = Modifier.fillMaxWidth()
        ) {
            Box(Modifier.fillMaxSize()) {
                if (isDetailScreeen) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.align(Alignment.CenterStart)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.outline_arrow_back_24),
                            contentDescription = "Back",
                            colorFilter = ColorFilter.tint(MaterialTheme.colors.onSurface)
                        )
                    }
                }
                
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = title,
                    style = MaterialTheme.typography.h6,
                    color = MaterialTheme.colors.onSurface,
                    textAlign = TextAlign.Center
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 56.dp)
                .background(MaterialTheme.colors.background)
        ) {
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
                    isDetailScreeen = true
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
    setTitle("Movie List")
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
            val backdropPath = movieDetailViewModel.movieDetailResponse.value!!.backdropPath
            val posterPath = movieDetailViewModel.movieDetailResponse.value!!.posterPath

            DisplayMoviesDetails(
                id,
                orignalTitle,
                releaseDate,
                rating,
                genres,
                languages,
                production,
                description,
                backdropPath,
                posterPath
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