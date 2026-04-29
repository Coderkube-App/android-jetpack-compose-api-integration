package com.composeapiintegration.app.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.composeapiintegration.app.core.utils.AppUtils
import com.composeapiintegration.app.domain.entities.MovieEntity
import com.composeapiintegration.app.domain.usecases.GetMovieListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.ConnectException
import java.net.UnknownHostException
import javax.inject.Inject

/**
 * ViewModel for the Movie List screen.
 * Handles fetching movie data and managing UI states like loading and errors.
 */
@HiltViewModel
class MovieListViewModel @Inject constructor(
    application: Application,
    private val getMovieListUseCase: GetMovieListUseCase
) : AndroidViewModel(application) {

    private val _movieList = MutableStateFlow<List<MovieEntity>>(emptyList())
    val movieList: StateFlow<List<MovieEntity>> = _movieList

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _isNetworkAvailable = MutableStateFlow(true)
    val isNetworkAvailable: StateFlow<Boolean> = _isNetworkAvailable

    init {
        fetchMovieList()
    }

    /**
     * Triggers the movie list fetching process.
     * Checks for network connectivity before making the request.
     * // TODO: Implement swipe-to-refresh logic by exposing a refresh method that forces a remote fetch.
     */
    fun fetchMovieList() {
        if (!AppUtils.isConnect(getApplication())) {
            _isNetworkAvailable.value = false
            _errorMessage.value = "No Internet Connection"
            return
        }
        
        _isNetworkAvailable.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            _isLoading.value = true
            getMovieListUseCase().collect { result ->
                _isLoading.value = false
                result.onSuccess {
                    _movieList.value = it
                    _errorMessage.value = null
                }.onFailure {
                    // Handle network-specific exceptions
                    if (it is UnknownHostException || it is ConnectException) {
                        _isNetworkAvailable.value = false
                    }
                    _errorMessage.value = it.message ?: "Something went wrong"
                }
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
