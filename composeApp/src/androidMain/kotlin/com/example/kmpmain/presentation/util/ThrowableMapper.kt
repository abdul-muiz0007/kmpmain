package com.example.kmpmain.presentation.util

import android.content.Context
import android.net.http.HttpException
import android.util.Log
import android.widget.Toast
import com.example.kmpmain.R
import com.example.kmpmain.util.AppException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ThrowableMapper {

    fun Throwable.toAppException(): AppException =
        when (this) {
            is HttpException ->
                AppException.Http(this)
            is UnknownHostException ->
                AppException.Network(this)
            is SocketTimeoutException ->
                AppException.Timeout(this)
            else ->
                AppException.Unknown(this)
        }

    fun AppException.recover(context: Context) {
        Log.e("Error", this.stackTraceToString())
        when (this) {
            is AppException.Network -> Toast.makeText(
                context,
                context.getString(R.string.internet_error),
                Toast.LENGTH_SHORT
            ).show()
            is AppException.Http -> {
                if (this.localizedMessage == "retrofit2.HttpException: HTTP 401")
                    Toast.makeText(
                        context,
                        this.localizedMessage,
                        Toast.LENGTH_SHORT
                    ).show()
                else recoverFromCriticalException(context)
            }
            else -> recoverFromCriticalException(context)
        }
    }

    private fun recoverFromCriticalException(context: Context) {
        /*if (BuildConfig.DEBUG)
            AlertDialog.Builder(context)
                .setTitle(context.getString(R.string.oops))
                .setMessage(stackTraceToString())
                .setPositiveButton(context.getString(R.string.ok), null)
                .setCancelable(false)
                .show()
        else*/
            Toast.makeText(
                context,
                context.getString(R.string.server_error),
                Toast.LENGTH_SHORT
            ).show()
    }

}