# 📱 UTEQ Informa – Aplicación Android con ListView y Supabase

Aplicación móvil nativa para Android, desarrollada en **Kotlin**, que permite consultar información institucional de la **Universidad Técnica Estatal de Quevedo (UTEQ)**: noticias, videos de resúmenes semanales y revistas mensuales. Los datos se obtienen desde **Supabase** mediante su SDK para Kotlin y se muestran en `ListView` con adaptadores personalizados.

> **Autor:** _Tu nombre completo_
> **Asignatura:** _Nombre de la asignatura_
> **Docente:** _Nombre del docente_
> **Periodo académico:** _Periodo_

---
---

## 📸 Capturas de pantalla

| Noticias UTEQ | Videos UTEQ | Revista Mensual |
|:---:|:---:|:---:|
| ![Noticias](./capturas/Noticias.png.jpeg) | ![Videos](./capturas/Videos.png.jpeg) | ![Revistas](./capturas/Revistas.png.jpeg) |

---
## 📋 Funcionalidades

| Módulo | Tabla Supabase | Contenido por elemento | Orden |
|---|---|---|---|
| **Noticias UTEQ** | `noticias` | Categoría, titular, imagen de portada, fecha y enlace | Últimas 10, por fecha descendente |
| **Videos de resúmenes semanales** | `videos_youtube` | Título, portada, fecha y enlace al video | Últimos 10, por fecha descendente |
| **Revista Mensual UTEQ** | `revistas` | Portada (izquierda), título, año, mes y enlace (derecha) | Últimas 10, por año y mes descendente |

- Consumo de datos con el **SDK de Supabase para Kotlin** (`supabase-kt`).
- `ListView` con **adaptadores personalizados** (`BaseAdapter`) y *layouts* propios por módulo.
- Carga de imágenes desde Internet con **Glide**.
- Apertura de enlaces externos (noticia, video de YouTube, revista) mediante **`Intent`** (`ACTION_VIEW`).
- Interfaz basada en los diseños de referencia y los colores institucionales de la UTEQ.

---

## 🛠️ Tecnologías

- Android Studio
- Kotlin
- Supabase (PostgreSQL + API REST) con `supabase-kt` (módulo `postgrest-kt`)
- Ktor Client (motor HTTP requerido por `supabase-kt`)
- kotlinx.serialization
- Glide
- ListView + BaseAdapter

---

## 🗄️ Base de datos (Supabase)

Los scripts SQL están en la carpeta [`/supabase`](./supabase) de este repositorio.

### Tablas utilizadas

**`noticias`**: `id`, `titulo`, `categoria`, `fecha_publicacion`, `url`, `imagen`, `datos_api`

**`videos_youtube`**: `id`, `titulo`, `fecha_publicacion`, `url`, `imagen`, `datos_api`

**`revistas`**: `id`, `titulo`, `anio`, `mes`, `url`, `imagen`, `datos_api`

### Cómo crear la base de datos

1. Crea un proyecto en [supabase.com](https://supabase.com).
2. Abre **SQL Editor → New query** y ejecuta, **en este orden**:
   1. `supabase/01_uteq_tablas.sql`
   2. `supabase/uteq_insert_noticias_37.sql`
   3. `supabase/uteq_insert_videos_youtube_100.sql`
   4. `supabase/uteq_insert_revistas_70.sql`
3. Corrige la fecha errónea del primer video (año `0026` en lugar de `2026`):

   ```sql
   UPDATE public.videos_youtube
   SET fecha_publicacion = '2026-11-17'
   WHERE fecha_publicacion = '0026-11-17';
   ```
4. Verifica la carga: deben existir 37 noticias, 100 videos y 70 revistas.

### Seguridad

Las tablas tienen **Row Level Security (RLS)** activado y una política `lectura_publica` que permite únicamente `SELECT` al rol `anon`. La aplicación usa solo la clave pública (`anon key`); **nunca** se debe incluir la clave `service_role` en la app.

---

## ⚙️ Configuración del proyecto

1. Clona el repositorio:

   ```bash
   git clone https://github.com/TU_USUARIO/TU_REPOSITORIO.git
   ```
2. Abre el proyecto en **Android Studio**.
3. En el archivo `local.properties` (que no se sube a GitHub) agrega tus credenciales de Supabase:

   ```properties
   SUPABASE_URL=https://xxxxxxxx.supabase.co
   SUPABASE_ANON_KEY=tu_clave_anon_publica
   ```
4. Sincroniza Gradle y ejecuta la app en un emulador o dispositivo físico (se requiere conexión a Internet).

Los permisos necesarios en `AndroidManifest.xml` son:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

---

## 🗂️ Estructura del proyecto

```
app/src/main/
├── java/.../
│   ├── MainActivity.kt          # Navegación entre los tres módulos
│   ├── SupabaseClient.kt        # Configuración del cliente Supabase
│   ├── model/                   # Modelos @Serializable (Noticia, VideoYoutube, Revista)
│   ├── adapter/                 # Adaptadores personalizados del ListView
│   └── ui/                      # Activities / Fragments de cada listado
└── res/
    ├── layout/                  # Pantallas e items personalizados
    └── values/colors.xml        # Colores institucionales UTEQ
```


## 🚀 Cómo funciona

1. Al abrir cada pantalla se realiza una consulta al SDK de Supabase, por ejemplo:

   ```kotlin
   supabase.from("noticias").select {
       order("fecha_publicacion", Order.DESCENDING)
       limit(10)
   }.decodeList<Noticia>()
   ```
2. Los datos se pasan al adaptador personalizado, que infla el *layout* de cada elemento.
3. Glide descarga y muestra la imagen de portada.
4. Al tocar el enlace (o la portada, en videos) se lanza un `Intent` con `ACTION_VIEW` para abrir el navegador o la app de YouTube.

---

## ✅ Evidencias

- [x] Tres interfaces implementadas (noticias, videos y revistas)
- [x] Registros obtenidos desde Supabase
- [x] Imágenes cargadas con Glide
- [x] Enlaces externos abiertos con Intent
- [x] Capturas de pantalla en la carpeta `/capturas`
- [x] Código fuente publicado en GitHub

---

## 📄 Licencia

Proyecto con fines académicos. Los contenidos institucionales pertenecen a la Universidad Técnica Estatal de Quevedo.
