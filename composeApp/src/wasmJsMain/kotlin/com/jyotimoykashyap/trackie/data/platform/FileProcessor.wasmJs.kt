package com.jyotimoykashyap.trackie.data.platform

import kotlinx.browser.window

actual class FileProcessor {
    private val STORAGE_KEY = "timeTrackerEntries"

    actual fun writeJsonToStorage(jsonString: String) {
        window.localStorage.setItem(STORAGE_KEY, jsonString)
    }

    actual fun readJsonFromStorage(): String? = window.localStorage.getItem(STORAGE_KEY)
}