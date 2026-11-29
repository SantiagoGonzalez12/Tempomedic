package com.tempomedic.movil.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

/** Pruebas de las reglas de validación compartidas por los componentes. */
class ValidadoresTest {

    private val centros = listOf("Hospital Virgen del Rocío", "Hospital Virgen Macarena", "Hospital San Lázaro")

    @Test
    fun correo() {
        assertTrue(Validadores.esCorreoValido("ana@correo.com"))
        assertTrue(Validadores.esCorreoValido("  ana.lopez+cita@sas.junta.es "))
        assertFalse(Validadores.esCorreoValido("ana@correo"))
        assertFalse(Validadores.esCorreoValido("anacorreo.com"))
        assertFalse(Validadores.esCorreoValido(""))
    }

    @Test
    fun password() {
        assertTrue(Validadores.esPasswordValida("secreto1"))
        assertFalse(Validadores.esPasswordValida("abc"))
        assertFalse(Validadores.esPasswordValida("con espacio"))
        assertTrue(Validadores.coincidenPasswords("secreto1", "secreto1"))
        assertFalse(Validadores.coincidenPasswords("secreto1", "secreto2"))
        assertFalse(Validadores.coincidenPasswords("", ""))
    }

    @Test
    fun pin() {
        assertTrue(Validadores.esPinCompleto("1234"))
        assertFalse(Validadores.esPinCompleto("123"))
        assertFalse(Validadores.esPinCompleto("12a4"))
    }

    @Test
    fun fecha() {
        assertEquals("15/12", Validadores.formatearFecha("1512"))
        assertEquals("15/12/2026", Validadores.formatearFecha("15122026"))
        assertEquals("15/12/2026", Validadores.formatearFecha("15/12/2026999"))
        assertEquals(LocalDate.of(2026, 12, 15), Validadores.parsearFecha("15122026"))
        assertEquals(LocalDate.of(2024, 2, 29), Validadores.parsearFecha("29022024"))
        assertNull("2025 no es bisiesto", Validadores.parsearFecha("29022025"))
        assertNull(Validadores.parsearFecha("31042026"))
        assertNull("fuera de rango", Validadores.parsearFecha("01011899"))
        assertNull(Validadores.parsearFecha("1512202"))
        assertEquals("03102026", Validadores.digitosDeFecha(LocalDate.of(2026, 10, 3)))
    }

    @Test
    fun hora() {
        assertEquals("08:3", Validadores.formatearHora("083"))
        assertEquals("08:30", Validadores.formatearHora("0830"))
        assertEquals(LocalTime.of(8, 30), Validadores.parsearHora("0830"))
        assertEquals(LocalTime.of(23, 59), Validadores.parsearHora("2359"))
        assertNull(Validadores.parsearHora("2400"))
        assertNull(Validadores.parsearHora("2599"))
        assertNull(Validadores.parsearHora("083"))
        assertEquals("0905", Validadores.digitosDeHora(LocalTime.of(9, 5)))
    }

    @Test
    fun centros() {
        assertEquals(3, Validadores.filtrarCentros("", centros).size)
        assertEquals(2, Validadores.filtrarCentros("virgen", centros).size)
        assertEquals(listOf("Hospital Virgen del Rocío"), Validadores.filtrarCentros("rocio", centros))
        assertEquals("Hospital Virgen Macarena", Validadores.centroSeleccionado("macarena", centros))
        assertEquals("Hospital San Lázaro", Validadores.centroSeleccionado("hospital san lazaro", centros))
        assertNull("varios resultados", Validadores.centroSeleccionado("virgen", centros))
        assertNull("ninguno", Validadores.centroSeleccionado("zzz", centros))
    }

    @Test
    fun hashEstable() {
        assertEquals(Validadores.hash("1234"), Validadores.hash("1234"))
        assertFalse(Validadores.hash("1234") == Validadores.hash("1235"))
        assertEquals(64, Validadores.hash("x").length)
    }
}
