package com.composeapiintegration.app.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.composeapiintegration.app.core.utils.AppUtils
import com.composeapiintegration.app.domain.entities.MovieDetailEntity
import com.composeapiintegration.app.domain.usecases.GetMovieDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.net.ConnectException
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    application: Application,
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase
) : AndroidViewModel(application) {

    private val _movieDetail = MutableStateFlow<MovieDetailEntity?>(null)
    val movieDetail: StateFlow<MovieDetailEntity?> = _movieDetail

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _isNetworkAvailable = MutableStateFlow(true)
    val isNetworkAvailable: StateFlow<Boolean> = _isNetworkAvailable

    fun fetchMovieDetails(movieId: String) {
        if (!AppUtils.isConnect(getApplication())) {
            _isNetworkAvailable.value = false
            _errorMessage.value = "No Internet Connection"
            return
        }

        _isNetworkAvailable.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            _isLoading.value = true
            getMovieDetailsUseCase(movieId).collect { result ->
                _isLoading.value = false
                result.onSuccess {
                    _movieDetail.value = it
                    _errorMessage.value = null
                }.onFailure {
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
