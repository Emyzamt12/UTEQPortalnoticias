package com.example.myapplicationnoticias.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonPrimitive

@Serializable
data class Noticia(
    val id: JsonElement? = null,
    val categoria: String? = "Institucional",
    val titulo: String? = null,
    val titular: String? = null,
    @SerialName("imagen_url") val imagenUrl: String? = null,
    val imagen: String? = null,
    val portada: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val fecha: String? = null,
    val url: String? = null,
    val enlace: String? = null
) {
    val displayId: Long
        get() = id?.jsonPrimitive?.content?.toLongOrNull() ?: 0L

    val displayCategoria: String
        get() = (categoria ?: "Institucional")

    val displayTitulo: String
        get() = titulo ?: titular ?: "Noticia UTEQ"

    val displayImagen: String
        get() = (imagenUrl ?: imagen ?: portada ?: "").ifEmpty {
            "https://www.uteq.edu.ec/images/news/default.jpg"
        }

    val displayFecha: String
        get() = fechaPublicacion ?: fecha ?: "2025-07-09"

    val displayUrl: String
        get() = (url ?: enlace ?: "https://www.uteq.edu.ec").ifEmpty {
            "https://www.uteq.edu.ec"
        }
}