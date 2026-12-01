package com.example.myapplicationnoticias.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonPrimitive

@Serializable
data class Revista(
    val id: JsonElement? = null,
    val titulo: String? = null,
    @SerialName("imagen_url") val imagenUrl: String? = null,
    val portada: String? = null,
    val imagen: String? = null,
    val anio: JsonElement? = null,
    val mes: JsonElement? = null,
    val url: String? = null,
    val enlace: String? = null
) {
    val displayId: Long
        get() = id?.jsonPrimitive?.content?.toLongOrNull() ?: 0L

    val displayTitulo: String
        get() = titulo ?: "Revista Mensual UTEQ"

    val displayImagen: String
        get() = (imagenUrl ?: portada ?: imagen ?: "").ifEmpty {
            "https://www.uteq.edu.ec/images/revistas/default.jpg"
        }

    val displayAnio: String
        get() = anio?.jsonPrimitive?.content ?: "2025"

    val displayMes: String
        get() = mes?.jsonPrimitive?.content ?: "General"

    val displayUrl: String
        get() = (url ?: enlace ?: "https://www.uteq.edu.ec").ifEmpty {
            "https://www.uteq.edu.ec"
        }
}