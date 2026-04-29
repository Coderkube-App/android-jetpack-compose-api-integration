package com.composeapiintegration.app.presentation.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.composeapiintegration.app.R
import com.composeapiintegration.app.presentation.components.NoInternetScreen
import com.composeapiintegration.app.presentation.screens.MovieDetailScreen
import com.composeapiintegration.app.presentation.screens.MovieListScreen
import com.composeapiintegration.app.presentation.viewmodels.MovieDetailViewModel
import com.composeapiintegration.app.presentation.viewmodels.MovieListViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var title by remember { mutableStateOf("Movie List") }
    var showBackButton by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = MaterialTheme.colors.surface,
                elevation = 1.dp,
                title = {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.onSurface,
                            modifier = Modifier.align(Alignment.Center),
                            textAlign = TextAlign.Center
                        )
                    }
                },
                navigationIcon = if (showBackButton) {
                    {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Image(
                                painter = painterResource(id = R.drawable.outline_arrow_back_24),
                                contentDescription = "Back",
                                colorFilter = ColorFilter.tint(MaterialTheme.colors.onSurface)
                            )
                        }
                    }
                } else null,
                actions = {
                    if (showBackButton) {
                        Spacer(modifier = Modifier.width(68.dp))
                    } else {
                        Spacer(modifier = Modifier.width(16.dp)) // Balance the default title padding
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.MAIN_SCREEN,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.MAIN_SCREEN) {
                title = "Movie List"
                showBackButton = false
                val viewModel: MovieListViewModel = hiltViewModel()
                val movieList by viewModel.movieList.collectAsState()
                val error by viewModel.errorMessage.collectAsState()
                val isNetworkAvailable by viewModel.isNetworkAvailable.collectAsState()
                val isLoading by viewModel.isLoading.collectAsState()

                if (!isNetworkAvailable && movieList.isEmpty()) {
                    NoInternetScreen(onRetry = { viewModel.fetchMovieList() })
                } else {
                    Box(modifier = Modifier.fillMaxSize()) {
                        MovieListScreen(movieList, navController)
                        
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                        }
                    }
                }
                
                LaunchedEffect(error) {
                    error?.let { /* Optional: Show a snackbar or toast */ }
                }
            }
            
            composable(
                route = Routes.DETAIL_SCREEN,
                arguments = listOf(
                    navArgument("movieId") { type = NavType.IntType },
                    navArgument("releaseDate") { type = NavType.StringType },
                    navArgument("orignalTitle") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getInt("movieId")?.toString() ?: ""
                val movieTitle = backStackEntry.arguments?.getString("orignalTitle") ?: ""
                
                title = movieTitle
                showBackButton = true
                
                val viewModel: MovieDetailViewModel = hiltViewModel()
                val movieDetail by viewModel.movieDetail.collectAsState()
                val isNetworkAvailable by viewModel.isNetworkAvailable.collectAsState()
                val isLoading by viewModel.isLoading.collectAsState()
                
                LaunchedEffect(movieId) {
                    viewModel.fetchMovieDetails(movieId)
                }

                if (!isNetworkAvailable && movieDetail == null) {
                    NoInternetScreen(onRetry = { viewModel.fetchMovieDetails(movieId) })
                } else if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else {
                    movieDetail?.let {
                        MovieDetailScreen(it)
                    }
                }
            }
        }
    }
}
