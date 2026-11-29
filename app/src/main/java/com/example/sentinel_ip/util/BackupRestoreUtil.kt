package com.example.sentinel_ip.util

import com.example.sentinel_ip.data.model.BookmarkedIp
import com.example.sentinel_ip.data.model.SearchHistoryItem
import com.google.gson.GsonBuilder

data class AppBackupData(
    val version: String = "3.4.0",
    val timestamp: Long = System.currentTimeMillis(),
    val bookmarks: List<BookmarkedIp> = emptyList(),
    val history: List<SearchHistoryItem> = emptyList()
)

object BackupRestoreUtil {

    private val gson = GsonBuilder().setPrettyPrinting().create()

    fun createBackupJson(bookmarks: List<BookmarkedIp>, history: List<SearchHistoryItem>): String {
        val backup = AppBackupData(
            bookmarks = bookmarks,
            history = history
        )
        return gson.toJson(backup)
    }

    fun parseBackupJson(jsonStr: String): AppBackupData? {
        return try {
            gson.fromJson(jsonStr, AppBackupData::class.java)
        } catch (_: Exception) {
            null
        }
    }
}
