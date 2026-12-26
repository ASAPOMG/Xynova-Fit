package com.gael.xynova

import com.gael.xynova.data.repository.EjercicioRepository
import com.gael.xynova.data.repository.RutinaEjercicioRepository
import com.gael.xynova.data.repository.RutinaRepository
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogoTest {
    private val ejercicios = EjercicioRepository.obtenerTodosLosEjercicios()
    private val rutinas = RutinaRepository.obtenerRutinas()
    private val relaciones = RutinaEjercicioRepository.relaciones

    @Test
    fun identificadoresUnicosYReferenciasValidas() {
        val ids = ejercicios.map { it.id }.toSet()
        val rutinasIds = rutinas.map { it.id }.toSet()
        assertEquals(32, ejercicios.size)
        assertEquals(8, rutinas.size)
        assertEquals(ejercicios.size, ids.size)
        assertEquals(rutinas.size, rutinasIds.size)
        assertTrue(relaciones.all { it.ejercicioId in ids && it.rutinaId in rutinasIds })
    }

    @Test
    fun cadaRutinaEntregaSusEjerciciosEnOrden() {
        for (rutina in rutinas) {
            val pasos = relaciones.filter { it.rutinaId == rutina.id }.sortedBy { it.orden }
            assertTrue(rutina.nombre, pasos.isNotEmpty())
            assertEquals((1..pasos.size).toList(), pasos.map { it.orden })
            val resultado = EjercicioRepository.obtenerEjerciciosPorRutina(rutina.id)
            assertEquals(pasos.map { it.ejercicioId }, resultado.map { it.id })
        }
    }

    @Test
    fun losVideosDelCatalogoCoincidenConLosArchivos() {
        val raw = File("src/main/res/raw").takeIf { it.isDirectory } ?: File("app/src/main/res/raw")
        val archivos = requireNotNull(raw.listFiles()).filter { it.extension == "mp4" }
        val referencias = ejercicios.map { it.videoName }.filter { it.isNotBlank() }
        assertEquals(11, archivos.size)
        assertTrue(archivos.all { it.length() > 0 })
        assertEquals(referencias.sorted(), archivos.map { it.nameWithoutExtension }.sorted())
    }
}
