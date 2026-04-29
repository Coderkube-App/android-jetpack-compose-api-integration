package com.composeapiintegration.app.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.Toast
import com.composeapiintegration.app.R

class Utils {

    companion object {

        const val api_key = "c9856d0cb57c3f14bf75bdc6c063b8f3"

        /**
         * this function is use for Toast
         * */
        fun debugToast(context: Context, message: String) {
            //if (BuildConfig.DEBUG) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            //}
        }

        /**
         * this function is use for check internet connection
         * */
        fun isConnect(context: Context): Boolean {
            var isConnected = false
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

            val capabilities =
                connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
            if (capabilities != null) {
                when {
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                        isConnected = true
                    }
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                        isConnected = true
                    }
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                        isConnected = true
                    }
                }
            }
            if (!isConnected) {
                debugToast(context, context.getString(R.string.check_internet))
            }
            return isConnected
        }


    }
}