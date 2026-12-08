# Proyecto_2_PrograMovil - Descubre Santa Rosa

Aplicación móvil turística completa desarrollada para promover la historia, cultura, tradiciones y atractivos turísticos de **Santa Rosa de Copán, Honduras** ("La Sultana de Occidente").

## Datos Generales
- **Nombre del Proyecto:** Proyecto_2_PrograMovil
- **Nombre de la Aplicación:** Descubre Santa Rosa
- **Eslogan:** Historia, cultura y tradición
- **Alumno:** Arnold Gerardo Alberto Alvarado
- **Asignatura:** Programación Móvil
- **Catedrático:** Ing. José Israel
- **Universidad:** Universidad Cristiana Evangélica Nuevo Milenio (UCENM)
- **Año:** 2026
- **Lenguaje:** Kotlin
- **Interfaz:** Jetpack Compose (Material 3)

---

## Características Principales
1. **Pantalla de Bienvenida:** Animación de entrada, eslogan, música instrumental de marimba hondureña (`MediaPlayer`) con control de volumen/silencio, y acceso directo al menú principal.
2. **Diseño Visual Colonial:** Paleta de colores inspirada en la arquitectura colonial (Verde Oscuro, Terracota, Crema, Dorado, Café), tarjetas redondeadas y adaptación perfecta a barras de sistema (`statusBarsPadding`, `navigationBarsPadding`).
3. **Menú Principal:** Cuadrícula interactiva de dos columnas con 10 secciones principales.
4. **Inicio:** Resumen histórico, importancia cultural y accesos rápidos.
5. **Turismo:** Tarjetas turísticas con buscador, opción de "Ver más", "Cómo llegar" y gestión de favoritos.
6. **Recorrido Virtual:** Experiencia interactiva para recorrer los principales atractivos con indicador de progreso.
7. **Eventos y Ferias:** Calendario de festividades con fechas verificadas y temporadas.
8. **Cultura e Identidad:** Información sobre arquitectura, literatura, tradición tabaquera y marimba.
9. **Tradiciones:** Costumbres religiosas, procesiones y alfombras de Semana Santa.
10. **Gastronomía:** Platos típicos como chanchita horneada, café de altura, atol chuco, ticucos y totopostes.
11. **Galería Fotográfica:** Cuadrícula categorizada con visor de imágenes en pantalla completa.
12. **Mapa y Ubicaciones:** Integración con Google Maps mediante Intents para navegación y rutas.
13. **Favoritos:** Almacenamiento local persistente mediante `SharedPreferences`.
14. **Música de Marimba:** Reproducción continua de audio en formato MP3 con manejo de ciclo de vida.
15. **Acerca de y Créditos:** Información institucional completa y fuentes bibliográficas.

---

## Tecnologías y Componentes Utilizados
- **Kotlin** & **Jetpack Compose** (Box, Row, Column, Card, Text, Button, LazyColumn, LazyVerticalGrid, etc.)
- **Material 3** Design System
- **MediaPlayer** para audio instrumental de marimba
- **SharedPreferences** para persistencia de favoritos
- **Intents** para geolocalización en mapas

---

## Instrucciones para Ejecutar la Aplicación
1. Clonar o abrir el repositorio en **Android Studio**.
2. Sincronizar el proyecto con Gradle (`Sync Project with Gradle Files`).
3. Conectar un dispositivo físico Android o iniciar un Emulador (API 24 o superior).
4. (Opcional) Agregar un archivo de audio `marimba.mp3` en `app/src/main/res/raw/` para habilitar la música de bienvenida.
5. Ejecutar la aplicación presionando el botón **Run ▶**.

---

## Recursos Multimedia Pendientes
- `app/src/main/res/raw/marimba.mp3` (Archivo de audio instrumental de marimba).
- Fotografías reales en `app/src/main/res/drawable/` (`catedral.jpg`, `parque_central.jpg`, `paseo_faroles.jpg`, etc.). *Nota: La aplicación incluye marcadores de posición y funciona correctamente sin requerir imágenes externas obligatorias en la compilación.*

---

## Instrucciones para Generar el APK
1. En Android Studio, ir al menú superior: **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Al finalizar la compilación, hacer clic en el enlace **locate** en la notificación para encontrar el archivo APK generado (`app-debug.apk`).
