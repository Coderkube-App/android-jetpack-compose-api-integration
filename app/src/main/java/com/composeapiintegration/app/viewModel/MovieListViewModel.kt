package com.composeapiintegration.app.viewModel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.composeapiintegration.app.R
import com.composeapiintegration.app.model.MovieList
import com.composeapiintegration.app.repositories.MovieListRepository
import com.composeapiintegration.app.utils.Utils
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

//TODO MovieListViewModel
class MovieListViewModel(application: Application) : AndroidViewModel(application) {

    val movieListResponse = MutableLiveData<ArrayList<MovieList.Result>>()
    var movieListResponsenonlive: List<MovieList.Result> by mutableStateOf(listOf())
    val errorMessage = MutableLiveData<String>()
    var movieModel: MovieList? = null

    /**
     * this function is use for Api calling and check response
     * */
    fun movieListCall() {
        if (Utils.isConnect(getApplication())) {

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val response = MovieListRepository.movieListSelect(Utils.api_key)

                    withContext(Dispatchers.Main) {
                        movieModel = response.body()

                        if (response.isSuccessful) {
                            when (response.code()) {
                                200 -> {
                                    if (response.body() != null) {
                                        movieListResponse.value = movieModel?.results
                                        movieListResponsenonlive = movieModel?.results!!
                                    }
                                }
                            }
                        } else {
                            when (response.code()) {
                                401 -> {
                                    try {
                                        val errorBody = response.errorBody()!!.string()
                                        val gson = Gson()
                                        movieModel = gson.fromJson(errorBody, MovieList::class.java)
                                        if (errorBody.contains("status_message")) {
                                            setError(movieModel!!.statusMessage)
                                        }
                                    } catch (e: IOException) {
                                        e.printStackTrace()
                                    }
                                }
                                500 -> setError(R.string.server_error)
                                else -> setError(R.string.something_went_wrong)
                            }
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        setError(R.string.something_went_wrong)
                        e.printStackTrace()
                    }
                }
            }
        }
    }

    /**
     * this function is use for check error
     * */
    private fun setError(text: Any) {
        if (text is Int)
            errorMessage.postValue(getApplication<Application>().getString(text))
        else
            errorMessage.postValue(text.toString())
    }
}