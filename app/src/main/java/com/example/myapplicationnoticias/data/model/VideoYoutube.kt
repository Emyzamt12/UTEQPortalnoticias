package com.example.myapplicationnoticias.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonPrimitive

@Serializable
data class VideoYoutube(
    val id: JsonElement? = null,
    val titulo: String? = null,
    @SerialName("imagen_url") val imagenUrl: String? = null,
    val thumbnail: String? = null,
    val portada: String? = null,
    val imagen: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val fecha: String? = null,
    val url: String? = null,
    val enlace: String? = null
) {
    val displayId: Long
        get() = id?.jsonPrimitive?.content?.toLongOrNull() ?: 0L

    val displayTitulo: String
        get() = titulo ?: "Resumen Semanal UTEQ"

    val displayImagen: String
        get() {
            val explicitImg = imagenUrl ?: thumbnail ?: portada ?: imagen ?: ""
            if (explicitImg.isNotBlank()) return explicitImg

            val targetUrl = url ?: enlace ?: ""
            val videoId = when {
                targetUrl.contains("v=") -> targetUrl.substringAfter("v=").substringBefore("&")
                targetUrl.contains("youtu.be/") -> targetUrl.substringAfter("youtu.be/").substringBefore("?")
                else -> ""
            }
            if (videoId.isNotBlank()) {
                return "https://img.youtube.com/vi/$videoId/hqdefault.jpg"
            }
            return "https://img.youtube.com/vi/dQw4w9WgXcQ/hqdefault.jpg"
        }

    val displayFecha: String
        get() = fechaPublicacion ?: fecha ?: "2025-07-09"

    val displayUrl: String
        get() = (url ?: enlace ?: "https://www.youtube.com/@UTEQEC").ifEmpty {
            "https://www.youtube.com/@UTEQEC"
        }
}