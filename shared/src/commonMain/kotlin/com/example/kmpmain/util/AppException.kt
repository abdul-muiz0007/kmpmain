package com.example.kmpmain.util

sealed class AppException(message: String?, cause: Throwable? = null) : Exception(message, cause) {

    class Network(cause: Throwable? = null) : AppException("No internet connection", cause)
    class Timeout(cause: Throwable? = null) : AppException("Request timed out", cause)
    class Http( cause: Throwable? = null) : AppException("Http error", cause)
    class Unknown(cause: Throwable? = null) : AppException("Unexpected error", cause)

}