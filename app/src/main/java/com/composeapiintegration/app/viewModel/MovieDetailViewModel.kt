package com.composeapiintegration.app.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.composeapiintegration.app.R
import com.composeapiintegration.app.model.MovieDetailModel
import com.composeapiintegration.app.repositories.MovieDetailRepository
import com.composeapiintegration.app.requestModel.MovieDetailRequestModel
import com.composeapiintegration.app.utils.Utils
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

//TODO MovieDetailViewModel

class MovieDetailViewModel(application: Application) : AndroidViewModel(application) {

    val errorMessage = MutableLiveData<String>()
    val movieID = MutableLiveData<String>()
    val movieGenres = MutableLiveData<String>()
    val movieLanguages = MutableLiveData<String>()
    val movieProduction = MutableLiveData<String>()
    val detailUser = MutableLiveData<MovieDetailRequestModel>()
    val movieDetailResponse = MutableLiveData<MovieDetailModel>()
    var movieDetailModel: MovieDetailModel? = null
    val moviePro: LiveData<MovieDetailModel> = movieDetailResponse




    /**
     * this function is use for Api calling and check response
     * */
    fun movieDetailCall() {
        if (Utils.isConnect(getApplication())) {

            detailUser.value = MovieDetailRequestModel(movieID.value!!)

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val response = MovieDetailRepository.movieDetails(detailUser.value!!, Utils.api_key)

                    withContext(Dispatchers.Main) {
                        movieDetailModel = response.body()

                        if (response.isSuccessful) {
                            when (response.code()) {
                                200 -> {
                                    if (response.body() != null) {
                                        movieDetailResponse.value = movieDetailModel
                                    }
                                }
                            }
                        } else {
                            when (response.code()) {
                                401 -> {
                                    try {
                                        val errorBody = response.errorBody()!!.string()
                                        val gson = Gson()
                                        movieDetailModel = gson.fromJson(errorBody, MovieDetailModel::class.java)
                                        if (errorBody.contains("status_message")) {
                                            setError(movieDetailModel!!.statusMessage)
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