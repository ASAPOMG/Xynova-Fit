# Xynova Fit

Aplicación Android para elegir una rutina, consultar la técnica de un ejercicio y completar un entrenamiento paso a paso. El catálogo y los videos están incluidos en la app y funcionan sin conexión.

**Kotlin · Jetpack Compose · Material 3 · AndroidX Media3**

## Prueba una rutina

1. Pulsa **Explorar rutinas** y abre **Rutinas → Pecho y Tríceps**.
2. Selecciona **Press de banca** y reproduce el [video del ejercicio](app/src/main/res/raw/press_plano.mp4).
3. Vuelve a la rutina y pulsa **Comenzar entrenamiento**. Consulta las series, repeticiones y descansos, avanza por los ejercicios y termina o repite la sesión.

El catálogo contiene **8 rutinas y 32 ejercicios**. Once ejercicios incluyen una demostración en video. También puedes probar el reto de sentadillas de 60 segundos, buscar alimentos por nombre y categoría o consultar las fichas de suplementos.

La demostración se abre sin cuenta. El perfil, el resumen y las estadísticas usan datos de ejemplo. El progreso de la sesión se gestiona en memoria y no se guarda como historial personal.

## Compilar

Usa JDK 17, Android SDK 36 y Build Tools 35.0.0. Gradle Wrapper descarga Gradle 8.13 y las dependencias en la primera compilación. Abre el proyecto en Android Studio o configura `ANDROID_HOME` para compilar desde la terminal.

```sh
git clone https://github.com/ASAPOMG/Xynova-Fit.git
cd Xynova-Fit
./gradlew testDebugUnitTest assembleDebug
```

En Windows usa `gradlew.bat`. El APK de depuración se genera en `app/build/outputs/apk/debug/app-debug.apk`. Para ejecutarlo desde Android Studio, selecciona un teléfono o emulador con Android 8.0 (API 26) o posterior y ejecuta el módulo `app`.

## Cómo está organizada

| Componente | Responsabilidad |
| --- | --- |
| [Catálogo](app/src/main/java/com/gael/xynova/data/datasource/EjercicioDataSource.kt) | Define cada ejercicio y el nombre opcional de su recurso de video. |
| [Repositorios](app/src/main/java/com/gael/xynova/data/repository) | Resuelven las relaciones entre rutinas y ejercicios, su orden y las búsquedas del catálogo. |
| [Navegación](app/src/main/java/com/gael/xynova/navigation/AppNavigation.kt) | Conecta las pantallas de Compose mediante identificadores de rutinas, ejercicios y suplementos. |
| [Sesión](app/src/main/java/com/gael/xynova/viewmodel/WorkoutSessionViewModel.kt) | Mantiene el ejercicio actual, el avance y el estado de finalización. |
| [Reproductor](app/src/main/java/com/gael/xynova/ui/video/ExerciseVideoPlayer.kt) | Abre recursos locales con ExoPlayer y libera el reproductor al salir de la composición. |

## Pruebas

Las [pruebas unitarias](app/src/test/java/com/gael/xynova/CatalogoTest.kt) comprueban los identificadores, el orden de cada rutina y la correspondencia entre el catálogo y los archivos MP4. Con un dispositivo conectado, `./gradlew connectedDebugAndroidTest` comprueba que Android puede localizar y abrir los recursos empaquetados.

Para añadir otro video, coloca el MP4 en [res/raw](app/src/main/res/raw), asigna el nombre sin extensión a `videoName` y actualiza el conteo esperado en las pruebas. Un nombre vacío indica que el ejercicio solo tiene instrucciones escritas.
