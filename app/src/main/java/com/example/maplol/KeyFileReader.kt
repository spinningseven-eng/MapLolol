package com.example.maplol

import android.content.Context

/**
 * Читает API-ключ из текстового файла в assets.
 * Файл: app/src/main/assets/maplol_key.txt — только ключ одной строкой.
 */
object KeyFileReader {

    private const val FILE_NAME = "maplol_key.txt"

    fun read(context: Context): String = runCatching {
        context.assets.open(FILE_NAME)
            .bufferedReader()
            .use { it.readText().trim() }
    }.getOrElse { "" }
}