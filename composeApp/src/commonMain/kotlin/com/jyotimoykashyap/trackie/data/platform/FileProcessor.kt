package com.jyotimoykashyap.trackie.data.platform


expect class FileProcessor {
    fun writeJsonToStorage(jsonString: String)
    fun readJsonFromStorage(): String?
}