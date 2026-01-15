package com.example.codigo_fuente.model.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URI
import javax.net.ssl.HttpsURLConnection

class urlRepository {

    suspend fun getCode(url: String): String = withContext(Dispatchers.IO) {
        val urlObj = URI.create(url).toURL()
        val conexion = urlObj.openConnection() as HttpsURLConnection

        try {
            conexion.requestMethod = "GET"
            conexion.connectTimeout = 1000
            conexion.readTimeout = 1000
            conexion.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)")
            conexion.inputStream.bufferedReader().use { it.readText() }
        } finally {
            conexion.disconnect()
        }
    }
}