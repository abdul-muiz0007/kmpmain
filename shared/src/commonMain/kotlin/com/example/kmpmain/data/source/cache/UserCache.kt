package com.example.kmpmain.data.source.cache

object UserCache {

    private val map by lazy { HashMap<String, Any?>() }

    // Constants
    private const val TOKEN = "TOKEN"

    fun setToken(token: String?) {
        map[TOKEN] = token
    }

    fun getToken(): String? {
        return map[TOKEN] as String?
    }

}