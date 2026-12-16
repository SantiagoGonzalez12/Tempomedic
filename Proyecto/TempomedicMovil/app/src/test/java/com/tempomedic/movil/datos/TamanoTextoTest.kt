package com.tempomedic.movil.datos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TamanoTextoTest {

    @Test
    fun escalasDisponiblesCumplenProgresionAccesible() {
        val opciones = TamanoTexto.entries
        assertEquals(3, opciones.size)
        assertEquals(1.0f, TamanoTexto.NORMAL.escala, 0.001f)
        assertEquals(1.15f, TamanoTexto.GRANDE.escala, 0.001f)
        assertEquals(1.3f, TamanoTexto.MUY_GRANDE.escala, 0.001f)
        assertTrue(TamanoTexto.NORMAL.escala < TamanoTexto.GRANDE.escala)
        assertTrue(TamanoTexto.GRANDE.escala < TamanoTexto.MUY_GRANDE.escala)
    }

    @Test
    fun etiquetasVisiblesEnEspanolCoincidenConRequisitos() {
        assertEquals("Normal", TamanoTexto.NORMAL.texto)
        assertEquals("Grande", TamanoTexto.GRANDE.texto)
        assertEquals("Muy grande", TamanoTexto.MUY_GRANDE.texto)
    }
}