# NewsApp

NewsApp es una aplicación Android desarrollada con Jetpack Compose que muestra una lista de titulares de noticias obtenidos en tiempo real desde una API pública (NewsAPI). La app consume la API, procesa la respuesta JSON y presenta los titulares en una lista moderna y nativa, manejando estados de carga, éxito y error.

## ¿Qué hace esta app?

- Consulta las últimas noticias tecnológicas usando una API pública.
- Muestra los titulares en una lista sencilla y elegante.
- Indica visualmente el estado de carga y posibles errores de red.

## ¿Cómo ejecutar la aplicación?

1. Regístrate gratis en [NewsAPI.org](https://newsapi.org/) y consigue tu API key.
2. Abre el archivo `repository/NewsRepository.kt` y reemplaza `YOUR_API_KEY` por tu clave personal.
3. Abre el proyecto en Android Studio (recomendado) o VS Code con extensiones de Android/Kotlin.
4. Asegúrate de tener configurado el Android SDK en tu entorno.
5. Compila y ejecuta la app en un emulador o dispositivo físico.

## Estructura principal del código

- `MainActivity.kt`: Punto de entrada de la app.
- `ui/NewsScreen.kt`: Pantalla principal y lista de titulares.
- `model/NewsModels.kt`: Modelos de datos para el JSON.
- `network/NewsApiService.kt`: Interfaz de red con Retrofit.
- `repository/NewsRepository.kt`: Lógica de obtención de noticias.
- `viewmodel/NewsViewModel.kt`: Manejo de estados y lógica de UI.

---

Desarrollado con Jetpack Compose y Retrofit.
