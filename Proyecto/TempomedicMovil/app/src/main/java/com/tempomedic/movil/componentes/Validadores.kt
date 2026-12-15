package com.tempomedic.movil.componentes

import java.security.MessageDigest
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle

/**
 * Lógica de validación de los componentes de Tempomedic.
 *
 * Son las mismas reglas que la librería de escritorio (Correo, Password,
 * Fecha, Hora, Pin, BuscadorCentro), pero en Kotlin puro: sin Swing ni
 * Android, para que se puedan probar con JUnit y reutilizar en cualquier
 * interfaz.
 *
 * @author Equipo Tempomedic
 * @version 1.0
 */
object Validadores {

    /** Texto + @ + texto + . + al menos 2 letras. */
    private val REGEX_CORREO = Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")

    /** Longitud mínima de la contraseña. */
    const val LONGITUD_MINIMA_PASSWORD = 6

    /** Número de dígitos del PIN. */
    const val LONGITUD_PIN = 4

    /** Rango de años aceptado por el componente Fecha. */
    val RANGO_ANIOS = 1900..2100

    private val FORMATO_FECHA: DateTimeFormatter =
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)

    /** Comprueba el formato de un correo electrónico. */
    fun esCorreoValido(correo: String): Boolean = REGEX_CORREO.matches(correo.trim())

    /** Mínimo 6 caracteres y sin espacios. */
    fun esPasswordValida(password: String): Boolean =
        password.length >= LONGITUD_MINIMA_PASSWORD && ' ' !in password

    /** La repetición coincide con una contraseña original no vacía. */
    fun coincidenPasswords(original: String, repeticion: String): Boolean =
        original.isNotEmpty() && original == repeticion

    /** El PIN tiene exactamente 4 dígitos. */
    fun esPinCompleto(pin: String): Boolean =
        pin.length == LONGITUD_PIN && pin.all { it.isDigit() }

    // ------------------------------------------------------------------ fecha

    /**
     * Convierte los dígitos tecleados (ddMMaaaa) en el texto con barras.
     * Ej.: "1512" -> "15/12", "15122026" -> "15/12/2026".
     */
    fun formatearFecha(digitos: String): String {
        val d = digitos.filter { it.isDigit() }.take(8)
        return buildString {
            d.forEachIndexed { i, c ->
                if (i == 2 || i == 4) append('/')
                append(c)
            }
        }
    }

    /**
     * Devuelve la fecha si los 8 dígitos forman un día real del calendario
     * dentro de [RANGO_ANIOS]; si no, null.
     */
    fun parsearFecha(digitos: String): LocalDate? {
        if (digitos.length != 8 || !digitos.all { it.isDigit() }) return null
        return try {
            val fecha = LocalDate.parse(formatearFecha(digitos), FORMATO_FECHA)
            if (fecha.year in RANGO_ANIOS) fecha else null
        } catch (e: DateTimeParseException) {
            null
        }
    }

    fun esFechaValida(digitos: String): Boolean = parsearFecha(digitos) != null

    /** Pasa una fecha a los 8 dígitos que guarda el campo (ddMMaaaa). */
    fun digitosDeFecha(fecha: LocalDate): String =
        fecha.format(DateTimeFormatter.ofPattern("ddMMyyyy"))

    // ------------------------------------------------------------------- hora

    /** Convierte los dígitos tecleados (HHmm) en el texto con dos puntos. */
    fun formatearHora(digitos: String): String {
        val d = digitos.filter { it.isDigit() }.take(4)
        return if (d.length > 2) d.substring(0, 2) + ":" + d.substring(2) else d
    }

    /** Devuelve la hora si los 4 dígitos forman una hora entre 00:00 y 23:59. */
    fun parsearHora(digitos: String): LocalTime? {
        if (digitos.length != 4 || !digitos.all { it.isDigit() }) return null
        val h = digitos.substring(0, 2).toInt()
        val m = digitos.substring(2).toInt()
        return if (h in 0..23 && m in 0..59) LocalTime.of(h, m) else null
    }

    fun esHoraValida(digitos: String): Boolean = parsearHora(digitos) != null

    /** Pasa una hora a los 4 dígitos que guarda el campo (HHmm). */
    fun digitosDeHora(hora: LocalTime): String =
        hora.format(DateTimeFormatter.ofPattern("HHmm"))

    // ---------------------------------------------------------------- centros

    /** Centros que contienen el texto buscado (sin distinguir mayúsculas ni tildes). */
    fun filtrarCentros(texto: String, centros: List<String>): List<String> {
        val buscado = normalizar(texto)
        if (buscado.isEmpty()) return centros
        return centros.filter { normalizar(it).contains(buscado) }
    }

    /**
     * Centro que corresponde al texto: el que coincide exactamente o, si el
     * filtro deja un único resultado, ese. En otro caso null.
     */
    fun centroSeleccionado(texto: String, centros: List<String>): String? {
        val buscado = normalizar(texto)
        if (buscado.isEmpty()) return null
        centros.firstOrNull { normalizar(it) == buscado }?.let { return it }
        return filtrarCentros(texto, centros).singleOrNull()
    }

    private fun normalizar(s: String): String =
        java.text.Normalizer.normalize(s.trim().lowercase(), java.text.Normalizer.Form.NFD)
            .replace(Regex("\\p{M}+"), "")

    // ------------------------------------------------------------- seguridad

    /** Huella SHA-256 para no guardar contraseñas ni PIN en claro. */
    fun hash(texto: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(texto.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }

    // ---------------------------------------------------------- medicamentos

    /** El intervalo horario entre tomas debe ser estrictamente mayor que cero (1..24 h). */
    fun esIntervaloHorarioValido(intervaloHoras: Int?): Boolean =
        intervaloHoras != null && intervaloHoras in 1..24

    /** Parsea y valida un intervalo horario introducido como texto (admite signo negativo para detectarlo). */
    fun parsearIntervaloHorario(texto: String): Int? {
        val limpio = texto.trim()
        if (limpio.isEmpty()) return null
        val valor = limpio.toIntOrNull() ?: return null
        return if (esIntervaloHorarioValido(valor)) valor else null
    }

    /** Comprueba todos los campos obligatorios del alta de medicamento. */
    fun esMedicamentoValido(
        nombre: String,
        dosis: String,
        intervaloHoras: Int?,
        digitosHora: String
    ): Boolean =
        nombre.isNotBlank() &&
                dosis.isNotBlank() &&
                esIntervaloHorarioValido(intervaloHoras) &&
                esHoraValida(digitosHora)
}
