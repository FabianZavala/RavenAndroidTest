# Hacker News

## Descripción
Esta es una aplicación Android que permite a los usuarios ver los artículos recientes publicados sobre Android en Hacker News. La app sigue la arquitectura **MVVM** y utiliza **Jetpack Compose** para la interfaz, **Hilt** para la inyección de dependencias y **Room** para almacenamiento local.

La aplicación soporta tanto **modo online** como **offline**, mostrando los artículos guardados previamente si no hay conexión.

---

## Historia de Usuario

Como cliente, quiero una aplicación Android para poder ver los artículos publicados en Hacker News.

### Criterios de aceptación
- Al inicio y al hacer pull-to-refresh, la app se conecta a la API:  
  [API Hacker News](http://hn.algolia.com/api/v1/search_by_date?query=android)  
  para obtener artículos recientes.
- Si la app se usa sin conexión, muestra los elementos descargados la última vez.
- Se puede deslizar un item de izquierda a derecha para eliminarlo con animación.
- Una vez eliminado un artículo, no debería volver a aparecer aunque se actualicen los datos.
- Al tocar un artículo, se muestra una **vista web** dentro de la app con el contenido del artículo.

---

## Tecnologías y Librerías
- Kotlin
- Jetpack Compose
- Hilt (Dependency Injection)
- Retrofit + Moshi
- Room Database
- Coroutines

---

## Funcionalidades
- Listado de noticias con LazyColumn y pull-to-refresh.
- Swipe-to-delete con animación.
- Navegación a detalle en WebView.
- Manejo de errores y estados de carga.
- Persistencia local para uso offline.

---

## Estructura del Proyecto
- `data/` → Repositorio, DAOs, API Service
- `domain/` → Modelos y casos de uso
- `ui/` → Pantallas Jetpack Compose
- `MainActivity.kt` → Host de navegación y TopAppBar

---

## APK
https://drive.google.com/file/d/1A8x8eVbEcQYJpcfwRRHwiiTRqcQgvlns/view?usp=sharing
