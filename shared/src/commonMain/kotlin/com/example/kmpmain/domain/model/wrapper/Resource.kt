package com.example.kmpmain.domain.model.wrapper

import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@OptIn(ExperimentalJsExport::class)
@JsExport
sealed class Resource<T> {

    fun onSuccess(callback: (T) -> Unit): Resource<T> {
        if (this is Success<T>)
            callback(data)
        return this
    }

    fun onFail(callback: (Throwable) -> Unit): Resource<T> {
        if (this is Fail<T>)
            callback(throwable)
        return this
    }

    class Success<T>(val data: T) : Resource<T>()
    class Fail<T>(val throwable: Throwable) : Resource<T>()
}
