# Práctica Retrofit – PokeAPI (Manual Retrofit)

App Android (Kotlin, Jetpack Compose, MVVM) que consume APIs con Retrofit siguiendo el
"Manual paso a paso: consumir una API con Retrofit". Package: `com.upb.pokeapi`.

## Cómo ejecutarlo
1. Clonar el repositorio y abrirlo en Android Studio (Koala 2024.1 o superior, JDK 17).
2. Crear `local.properties` en la raíz (git lo ignora) con la clave de la API del curso:
   ```
   API_KEY=la-clave-que-te-entrego-el-docente
   ```
   (Android Studio agrega solo la línea `sdk.dir`.)
3. **Sync Now** y ejecutar la app en el emulador.

## Configuración aplicada (pasos 1, 2 y 13 del manual)
- `app/build.gradle.kts`: Retrofit 2.9.0, converter-gson 2.9.0, corrutinas 1.7.1, logging-interceptor 4.11.0,
  `buildConfig = true` y `buildConfigField` con `API_KEY` leída de `local.properties`.
- `settings.gradle.kts`: `google()` y `mavenCentral()`.
- `AndroidManifest.xml`: permiso `INTERNET`.
- `.gitignore`: incluye `local.properties`.
- `proguard-rules.pro`: `-keep` para los DTO.

## Qué archivo hace cada cosa

| Capa | Archivo |
|---|---|
| DTO | `data/remote/PokemonDtos.kt`, `PublicacionesApi.kt`, `DirectorioApi.kt` |
| Servicio (endpoints) | `PokeApiService.kt`, `PublicacionesService` y `DirectorioService` (en los archivos de arriba) |
| Instancia de Retrofit | `data/remote/FabricaRetrofit.kt`, `RetrofitClient.kt` |
| Mapeo DTO → modelo | `data/Mapeos.kt` |
| Repositorios | `data/PokemonRepository.kt`, `PublicacionesRepository.kt`, `DirectorioRepository.kt` |
| Modelo / utilidades | `model/`, `util/Resultado.kt`, `util/LlamarApi.kt` (try/catch del paso 8), `util/GsonExtras.kt` (segunda lectura) |
| ViewModel + pantalla | `ui/list`, `ui/detalle`, `ui/publicar`, `ui/directorio`, `ui/components/MensajeDeError.kt` |

## Ejercicios propuestos (dónde está cada uno)
1. **Detalle con `@Path`** → `ui/detalle/` + navegación `detalle/{nombre}` en `MainActivity`. Toca un pokémon en la lista.
2. **Cargar más con `offset`** → `cargarMas()` en `ListaPokemonViewModel`, botón al final de la lista.
3. **Formulario POST a JSONPlaceholder** → botón **POST** → muestra "Publicación creada con id 101".
4. **Logcat con `Level.BODY`** → ya está activo en `FabricaRetrofit`. Haz el POST, abre Logcat y filtra por `OkHttp`.
   Cabeceras que viajan en la petición: `Content-Type: application/json; charset=UTF-8` y `Content-Length`
   (OkHttp también agrega `Host`, `Connection`, `Accept-Encoding: gzip` y `User-Agent: okhttp/4.11.0`).
   En la respuesta llegan, por ejemplo, `Date`, `Content-Type`, `Location` y otras del servidor. Saca captura.
5. **Tres pruebas MockWebServer** → `app/src/test/.../ErroresTest.kt` (404, servidor caído, `data` vacía)
   + `PublicacionesTest.kt` (la del manual). Ejecuta: `.\gradlew.bat testDebugUnitTest`
6. **API del curso** → botón **API del curso**: `DirectorioApi.kt` (DTO, `RespuestaApi<T>`),
   `DirectorioRepository.kt` (apikey desde `BuildConfig.API_KEY`) y la segunda lectura de `contactos` en `Mapeos.kt`.

## Para probar
- Abre la app: aparece la lista de 20 pokemones.
- Modo avión → Reintentar: aparece "No hay conexión a internet..." con botón **Reintentar**.
- Si el directorio da **401/403**: revisa la `API_KEY` en `local.properties`.

## Preguntas de repaso (respuestas cortas)
1. Retrofit convierte la interfaz en llamadas HTTP; OkHttp hace la conexión; Gson convierte JSON ↔ objetos; las corrutinas esperan sin congelar la pantalla.
2. Sí compila, pero todas las peticiones fallan.
3. Para que la Vista y el ViewModel no dependan de internet; los errores se traducen en un solo lugar.
4. `@Query` agrega `?clave=valor` al final; `@Path` reemplaza `{x}` dentro de la ruta.
5. Retrofit pega la ruta a la baseUrl: sin `/` final da error, y con `/` al inicio de la ruta se pierde `/api/v2`.
6. Sin internet: `IOException`. Con 404: `HttpException` (`e.code()` = 404).
7. Une un campo `snake_case` del JSON con un nombre en Kotlin; si se omite, el campo queda en `null` sin error.
8. Se lee como `String` y luego se convierte con Gson + `TypeToken` (segunda lectura).
9. Porque `local.properties` no se sube a git; en el código cualquiera la vería en el repositorio.
10. Porque cancelar no es un error: si se atrapa, se rompe la cancelación de la corrutina.
