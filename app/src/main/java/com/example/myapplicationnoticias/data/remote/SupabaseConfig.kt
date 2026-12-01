package com.example.myapplicationnoticias.data.remote

object SupabaseConfig {
    // Reemplazar con la URL y Anon Key de tu proyecto Supabase si deseas conectar con una instancia propia.
    var SUPABASE_URL: String = "https://adozafhddxbnlbmapwtz.supabase.co"
    var SUPABASE_ANON_KEY: String = ""

    fun isConfigured(): Boolean {
        return SUPABASE_URL.startsWith("https://") &&
                !SUPABASE_URL.contains("your-supabase-url") &&
                SUPABASE_ANON_KEY != "your-supabase-anon-key" &&
                SUPABASE_ANON_KEY.isNotBlank()
    }
}