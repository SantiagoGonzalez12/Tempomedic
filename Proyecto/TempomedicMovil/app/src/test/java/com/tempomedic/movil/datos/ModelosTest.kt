package com.tempomedic.movil.datos

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

/** Pruebas de la pauta de tomas y de la lista de citas. */
class ModelosTest {

    private fun med(id: Long, f: Frecuencia, h: Int, m: Int = 0) =
        Medicamento(id, "M$id", "1 mg", f, LocalTime.of(h, m), TipoAviso.NOTIFICACION)

    @Test
    fun horasDelDia() {
        assertEquals(
            listOf(LocalTime.of(6, 0), LocalTime.of(14, 0), LocalTime.of(22, 0)),
            med(1, Frecuencia.CADA_8_HORAS, 6).horasDelDia()
        )
        assertEquals(listOf(LocalTime.of(9, 0)), med(2, Frecuencia.DIARIA, 9).horasDelDia())
        assertEquals(listOf(LocalTime.of(21, 30)), med(3, Frecuencia.CADA_4_HORAS, 21, 30).horasDelDia())
    }

    @Test
    fun proximaToma() {
        val m = med(1, Frecuencia.CADA_8_HORAS, 6)
        val hoy = LocalDate.of(2026, 9, 28)
        assertEquals("14:00", m.textoProximaToma(hoy.atTime(10, 0)))
        assertEquals("14:00", m.textoProximaToma(hoy.atTime(14, 0)))
        assertEquals("mañana 06:00", m.textoProximaToma(hoy.atTime(22, 1)))
        assertEquals("Diaria · 09:00", med(2, Frecuencia.DIARIA, 9).textoPauta())
        assertEquals("Cada 8 horas", m.textoPauta())
    }

    @Test
    fun tomasOrdenadasConEstado() {
        val a = med(1, Frecuencia.DIARIA, 14)
        val b = med(2, Frecuencia.DIARIA, 9)
        val tomas = tomasDelDia(listOf(a, b), mapOf(claveToma(2, LocalTime.of(9, 0)) to EstadoToma.TOMADA))
        assertEquals(listOf(9, 14), tomas.map { it.hora.hour })
        assertEquals(EstadoToma.TOMADA, tomas[0].estado)
        assertEquals(EstadoToma.PENDIENTE, tomas[1].estado)
    }

    @Test
    fun proximasCitas() {
        val ahora = LocalDateTime.of(2026, 10, 3, 12, 0)
        val pasada = Cita(1, "A", "C", LocalDate.of(2026, 10, 3), LocalTime.of(10, 30))
        val luego = Cita(2, "B", "C", LocalDate.of(2026, 10, 15), LocalTime.of(9, 0))
        val pronto = Cita(3, "C", "C", LocalDate.of(2026, 10, 3), LocalTime.of(18, 0))
        assertEquals(listOf(3L, 2L), proximasCitas(listOf(pasada, luego, pronto), ahora).map { it.id })
    }
}
