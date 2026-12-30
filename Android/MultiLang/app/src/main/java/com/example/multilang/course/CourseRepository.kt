package com.example.multilang.course

import android.content.res.AssetManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

/** Loads courses from assets/courses/<folder>, one file per part, and keeps them in memory. */
object CourseRepository {
    private val loaded = ConcurrentHashMap<String, Course>()

    fun cached(folder: String): Course? = loaded[folder]

    suspend fun load(assets: AssetManager, folder: String): Course =
        loaded[folder] ?: withContext(Dispatchers.IO) {
            val path = "courses/$folder"
            val parts = assets.list(path).orEmpty().map { file ->
                val text = assets.open("$path/$file").bufferedReader().use { it.readText() }
                CourseParser(file).parse(text)
            }
            Course(parts.sortedBy { it.number }).also { loaded[folder] = it }
        }
}
