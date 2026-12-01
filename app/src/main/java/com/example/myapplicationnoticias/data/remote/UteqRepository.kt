package com.example.myapplicationnoticias.data.remote

import com.example.myapplicationnoticias.data.model.Noticia
import com.example.myapplicationnoticias.data.model.Revista
import com.example.myapplicationnoticias.data.model.VideoYoutube
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UteqRepository {

    suspend fun getNoticias(): Result<List<Noticia>> = withContext(Dispatchers.IO) {
        try {
            if (SupabaseConfig.isConfigured()) {
                val list = try {
                    SupabaseClientProvider.client
                        .from("noticias")
                        .select()
                        .decodeList<Noticia>()
                } catch (e: Exception) {
                    emptyList()
                }
                if (list.isNotEmpty()) {
                    return@withContext Result.success(list.take(10))
                }
            }
            Result.success(getMockNoticias())
        } catch (e: Exception) {
            Result.success(getMockNoticias())
        }
    }

    suspend fun getVideos(): Result<List<VideoYoutube>> = withContext(Dispatchers.IO) {
        try {
            if (SupabaseConfig.isConfigured()) {
                val list = try {
                    SupabaseClientProvider.client
                        .from("videos_youtube")
                        .select()
                        .decodeList<VideoYoutube>()
                } catch (e: Exception) {
                    emptyList()
                }
                if (list.isNotEmpty()) {
                    return@withContext Result.success(list.take(10))
                }
            }
            Result.success(getMockVideos())
        } catch (e: Exception) {
            Result.success(getMockVideos())
        }
    }

    suspend fun getRevistas(): Result<List<Revista>> = withContext(Dispatchers.IO) {
        try {
            if (SupabaseConfig.isConfigured()) {
                val list = try {
                    SupabaseClientProvider.client
                        .from("revistas")
                        .select()
                        .decodeList<Revista>()
                } catch (e: Exception) {
                    emptyList()
                }
                if (list.isNotEmpty()) {
                    return@withContext Result.success(list.take(10))
                }
            }
            Result.success(getMockRevistas())
        } catch (e: Exception) {
            Result.success(getMockRevistas())
        }
    }

    // Datos institucionales de respaldo
    private fun getMockNoticias(): List<Noticia> {
        return listOf(
            Noticia(
                categoria = "Institucional",
                titulo = "Potencia tu futuro profesional: las ventajas de cursar una maestría en la UTEQ",
                imagenUrl = "https://www.uteq.edu.ec/images/news/graduacion2024.jpg",
                fechaPublicacion = "2025-07-09",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/potencia-futuro-profesional-ventajas-cursar-maestria-uteq"
            ),
            Noticia(
                categoria = "Académica",
                titulo = "UTEQ inaugura IV Cohorte de Maestría en Agronomía con mención en Producción Agrícola Sostenible",
                imagenUrl = "https://www.uteq.edu.ec/images/news/investigacion_agricola.jpg",
                fechaPublicacion = "2025-07-04",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/uteq-iv-cohorte-maestria-agronomia-mencion-produccion-agricola-sostenible"
            ),
            Noticia(
                categoria = "Investigación",
                titulo = "Investigadores UTEQ publican estudio sobre biotecnología agrícola en revista científica internacional",
                imagenUrl = "https://www.uteq.edu.ec/images/news/vinculacion_comunitaria.jpg",
                fechaPublicacion = "2025-06-28",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/investigadores-uteq-estudio-biotecnologia"
            ),
            Noticia(
                categoria = "Vinculación",
                titulo = "Estudiantes de la UTEQ ejecutan proyectos comunitarios en la provincia de Los Ríos",
                imagenUrl = "https://www.uteq.edu.ec/images/news/aniversario_uteq.jpg",
                fechaPublicacion = "2025-06-15",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/proyectos-vinculacion-los-rios"
            ),
            Noticia(
                categoria = "Institucional",
                titulo = "Autoridades de la UTEQ conmemoran aniversario institucional con sesión solemne",
                imagenUrl = "https://www.uteq.edu.ec/images/news/laboratorios_fci.jpg",
                fechaPublicacion = "2025-06-02",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/aniversario-institucional-uteq"
            ),
            Noticia(
                categoria = "Tecnología",
                titulo = "Facultad de Ciencias de la Ingeniería inaugura modernos laboratorios de software y datos",
                imagenUrl = "https://www.uteq.edu.ec/images/news/convenio_internacional.jpg",
                fechaPublicacion = "2025-05-20",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/laboratorios-tecnologia-fci"
            ),
            Noticia(
                categoria = "Internacional",
                titulo = "UTEQ firma convenio de cooperación académica con universidad internacional de España",
                imagenUrl = "https://www.uteq.edu.ec/images/news/feria_pis.jpg",
                fechaPublicacion = "2025-05-12",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/convenio-internacional-espana"
            ),
            Noticia(
                categoria = "Académica",
                titulo = "Se realiza la Feria Anual de Proyectos Integradores de Saberes UTEQ 2025",
                imagenUrl = "https://www.uteq.edu.ec/images/news/reforestacion_campus.jpg",
                fechaPublicacion = "2025-05-01",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/feria-integradora-saberes"
            ),
            Noticia(
                categoria = "Ambiente",
                titulo = "Comunidad universitaria participa en jornada de reforestación en el campus UTEQ",
                imagenUrl = "https://www.uteq.edu.ec/images/news/deportes_uteq.jpg",
                fechaPublicacion = "2025-04-22",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/jornada-reforestacion-ambiental"
            ),
            Noticia(
                categoria = "Deportes",
                titulo = "Selección deportiva UTEQ obtiene primeros lugares en juegos universitarios",
                imagenUrl = "https://www.uteq.edu.ec/images/news/festival_cultural.jpg",
                fechaPublicacion = "2025-04-10",
                url = "https://uteq.edu.ec/es/comunicacion/noticia/deportes-juegos-universitarios"
            )
        )
    }

    private fun getMockVideos(): List<VideoYoutube> {
        return listOf(
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #20",
                imagenUrl = "https://img.youtube.com/vi/dQw4w9WgXcQ/hqdefault.jpg",
                fechaPublicacion = "2025-07-09",
                url = "https://www.youtube.com/watch?v=dQw4w9WgXcQ"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #19",
                imagenUrl = "https://img.youtube.com/vi/3JZ_D3ELwOQ/hqdefault.jpg",
                fechaPublicacion = "2025-07-02",
                url = "https://www.youtube.com/watch?v=3JZ_D3ELwOQ"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #18",
                imagenUrl = "https://img.youtube.com/vi/L_jWHffIx5E/hqdefault.jpg",
                fechaPublicacion = "2025-06-25",
                url = "https://www.youtube.com/watch?v=L_jWHffIx5E"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #17",
                imagenUrl = "https://img.youtube.com/vi/fJ9rUzIMcZQ/hqdefault.jpg",
                fechaPublicacion = "2025-06-18",
                url = "https://www.youtube.com/watch?v=fJ9rUzIMcZQ"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #16",
                imagenUrl = "https://img.youtube.com/vi/kJQP7kiw5Fk/hqdefault.jpg",
                fechaPublicacion = "2025-06-11",
                url = "https://www.youtube.com/watch?v=kJQP7kiw5Fk"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #15",
                imagenUrl = "https://img.youtube.com/vi/9bZkp7q19f0/hqdefault.jpg",
                fechaPublicacion = "2025-06-04",
                url = "https://www.youtube.com/watch?v=9bZkp7q19f0"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #14",
                imagenUrl = "https://img.youtube.com/vi/OPf0YbXqDm0/hqdefault.jpg",
                fechaPublicacion = "2025-05-28",
                url = "https://www.youtube.com/watch?v=OPf0YbXqDm0"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #13",
                imagenUrl = "https://img.youtube.com/vi/RgKAFK5djSk/hqdefault.jpg",
                fechaPublicacion = "2025-05-21",
                url = "https://www.youtube.com/watch?v=RgKAFK5djSk"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #12",
                imagenUrl = "https://img.youtube.com/vi/CevxZvSJLk8/hqdefault.jpg",
                fechaPublicacion = "2025-05-14",
                url = "https://www.youtube.com/watch?v=CevxZvSJLk8"
            ),
            VideoYoutube(
                titulo = "Resumen Semanal UTEQ - Edición #11",
                imagenUrl = "https://img.youtube.com/vi/VbfpW0edwhU/hqdefault.jpg",
                fechaPublicacion = "2025-05-07",
                url = "https://www.youtube.com/watch?v=VbfpW0edwhU"
            )
        )
    }

    private fun getMockRevistas(): List<Revista> {
        return listOf(
            Revista(
                titulo = "Revista UTEQ Ciencia y Conocimiento - Edición Especial",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_mayo_2024.jpg",
                url = "https://uteq.edu.ec/revistas/julio2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Avances en Ciencia e Ingeniería",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_abril_2024.jpg",
                url = "https://uteq.edu.ec/revistas/junio2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Innovación y Sociedad",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_marzo_2024.jpg",
                url = "https://uteq.edu.ec/revistas/mayo2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Agropecuaria y Medio Ambiente",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_febrero_2024.jpg",
                url = "https://uteq.edu.ec/revistas/abril2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Edición Aniversario Institucional",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_enero_2024.jpg",
                url = "https://uteq.edu.ec/revistas/marzo2025.pdf"
            ),
            Revista(
                titulo = "Revista UTEQ Logros e Investigaciones",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_diciembre_2023.jpg",
                url = "https://uteq.edu.ec/revistas/febrero2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Edición Enero",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_noviembre_2023.jpg",
                url = "https://uteq.edu.ec/revistas/enero2025.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Cierre de Año",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_octubre_2023.jpg",
                url = "https://uteq.edu.ec/revistas/diciembre2024.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Edición Noviembre",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_septiembre_2023.jpg",
                url = "https://uteq.edu.ec/revistas/noviembre2024.pdf"
            ),
            Revista(
                titulo = "Revista Mensual UTEQ - Edición Octubre",
                imagenUrl = "https://www.uteq.edu.ec/images/revistas/revista_agosto_2023.jpg",
                url = "https://uteq.edu.ec/revistas/octubre2024.pdf"
            )
        )
    }
}