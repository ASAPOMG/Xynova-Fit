package com.gael.xynova

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.gael.xynova.data.repository.EjercicioRepository
import com.gael.xynova.utils.VideoResolver
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VideoRecursosTest {
    @Test
    fun elPaqueteIncluyeCadaVideoReferenciado() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.gael.xynova", context.packageName)
        val ejercicios = EjercicioRepository.obtenerTodosLosEjercicios()
        for (ejercicio in ejercicios) {
            val id = VideoResolver.getVideoResId(context, ejercicio.videoName)
            if (ejercicio.videoName.isBlank()) {
                assertEquals(0, id)
            } else {
                assertTrue(ejercicio.nombre, id != 0)
                context.resources.openRawResource(id).use {
                    assertTrue(ejercicio.nombre, it.read() != -1)
                }
            }
        }
    }
}
