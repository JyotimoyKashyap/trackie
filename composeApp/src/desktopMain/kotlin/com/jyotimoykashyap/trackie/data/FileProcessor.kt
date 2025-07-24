package com.jyotimoykashyap.trackie.data


import com.jyotimoykashyap.trackie.util.Logger
import java.io.File


private const val LOG_FILE_DOESNT_EXIST = "Storage is inaccessible at this moment"

private val logFile: File? by lazy {
    try {
        val homeDir = System.getProperty("user.home")
        val appDir = File(homeDir, ".TrackieApp")
        if (!appDir.exists()) {
            appDir.mkdirs()
        }
        File(appDir, "dateentrylogs.json")
    } catch (e: Exception) {
        throw e
    }
}

actual fun readJsonFromStorage(): String? {
    return if (logFile?.exists() == true) logFile?.readText() else null
}

actual fun writeJsonToStorage(jsonString: String) {
    // The 'let' block only executes if logFile is NOT null.
    logFile?.let { file ->
        try {
            file.parentFile?.mkdirs()
            file.writeText(jsonString)
        } catch (e: Exception) {
            // Log the I/O error if writing fails
            Logger.warn("Failed to write to log file.", e)
        }
    } ?: run {
        // This block runs if logFile IS null.
        Logger.error(LOG_FILE_DOESNT_EXIST)
    }
}