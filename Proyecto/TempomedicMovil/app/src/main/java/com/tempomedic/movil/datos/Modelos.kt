package com.tempomedic.movil.datos

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

/** Estados posibles de una toma (semáforo de la tarjeta de medicación). */
enum class EstadoToma(val texto: String) {
    PENDIENTE("Pendiente"),
    TOMADA("Tomada"),
    POSPUESTA("Pospuesta"),
    OMITIDA("Omitida")
}

/** Forma de avisar de cada toma. */
enum class TipoAviso(val texto: String) {
    NOTIFICACION("Notificación"),
    ALARMA("Alarma"),
    AMBOS("Ambos")
}

/** Pauta de tomas: cada cuántas horas se repite a lo largo del día. */
enum class Frecuencia(val texto: String, val horas: Int) {
    CADA_4_HORAS("Cada 4 horas", 4),
    CADA_6_HORAS("Cada 6 horas", 6),
    CADA_8_HORAS("Cada 8 horas", 8),
    CADA_12_HORAS("Cada 12 horas", 12),
    DIARIA("Diaria", 24)
}

private val HH_MM: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
private val DD_MM: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM")

fun LocalTime.texto(): String = format(HH_MM)
fun LocalDate.textoCorto(): String = format(DD_MM)

/** Medicamento dado de alta por el usuario. */
data class Medicamento(
    val id: Long,
    val nombre: String,
    val dosis: String,
    val intervaloHoras: Int,
    val primeraToma: LocalTime,
    val aviso: TipoAviso
) {
    /** Horas de toma de un día, desde la primera toma hasta medianoche. */
    fun horasDelDia(): List<LocalTime> {
        val inicio = primeraToma.toSecondOfDay() / 60
        val paso = intervaloHoras.coerceAtLeast(1) * 60
        return generateSequence(inicio) { it + paso }
            .takeWhile { it < 24 * 60 }
            .map { LocalTime.of(it / 60, it % 60) }
            .toList()
    }

    /** Siguiente toma a partir de [ahora] (hoy o, si ya pasaron todas, mañana). */
    fun proximaToma(ahora: LocalDateTime): LocalDateTime {
        val hoy = horasDelDia().firstOrNull { !it.isBefore(ahora.toLocalTime()) }
        return if (hoy != null) ahora.toLocalDate().atTime(hoy)
        else ahora.toLocalDate().plusDays(1).atTime(horasDelDia().first())
    }

    /** Texto de la pauta: "Cada 8 horas", "Cada 1 hora" o "Diaria · 09:00" si es 24 h. */
    fun textoPauta(): String = when (intervaloHoras) {
        24 -> "Diaria · ${primeraToma.texto()}"
        1 -> "Cada 1 hora"
        else -> "Cada $intervaloHoras horas"
    }

    /** "14:00" si es hoy, "mañana 09:00" si es mañana. */
    fun textoProximaToma(ahora: LocalDateTime): String {
        val proxima = proximaToma(ahora)
        return if (proxima.toLocalDate() == ahora.toLocalDate()) proxima.toLocalTime().texto()
        else "mañana ${proxima.toLocalTime().texto()}"
    }
}

/** Una toma concreta de hoy: medicamento + hora + estado. */
data class Toma(val medicamento: Medicamento, val hora: LocalTime, val estado: EstadoToma) {
    val clave: String get() = claveToma(medicamento.id, hora)
}

fun claveToma(idMedicamento: Long, hora: LocalTime): String = "$idMedicamento@${hora.texto()}"

/** Cita médica. */
data class Cita(
    val id: Long,
    val especialidad: String,
    val centro: String,
    val fecha: LocalDate,
    val hora: LocalTime
) {
    val momento: LocalDateTime get() = fecha.atTime(hora)
}

/** Tomas de hoy de todos los medicamentos, ordenadas por hora. */
fun tomasDelDia(medicamentos: List<Medicamento>, estados: Map<String, EstadoToma>): List<Toma> =
    medicamentos
        .flatMap { m -> m.horasDelDia().map { h -> Toma(m, h, estados[claveToma(m.id, h)] ?: EstadoToma.PENDIENTE) } }
        .sortedBy { it.hora }

/** Citas que aún no han pasado, de la más cercana a la más lejana. */
fun proximasCitas(citas: List<Cita>, ahora: LocalDateTime): List<Cita> =
    citas.filter { !it.momento.isBefore(ahora) }.sortedBy { it.momento }

object Catalogo {
    val ESPECIALIDADES = listOf(
        "Cardiología", "Dermatología", "Medicina general", "Traumatología",
        "Oftalmología", "Pediatría"
    )

    /** Mismos centros que el componente BuscadorCentro de escritorio. */
    val CENTROS = listOf(
        "Hospital Virgen del Rocío",
        "Hospital Virgen Macarena",
        "Hospital Quirónsalud Sagrado Corazón",
        "Hospital San Juan de Dios",
        "Hospital Duques del Infantado",
        "Hospital Doctor Muñoz Cariñanos",
        "Hospital Quirónsalud Infanta Luisa",
        "Hospital San Lázaro"
    )
}

/** Tamaño de texto elegido en Ajustes (se aplica como escala de fuente). */
enum class TamanoTexto(val texto: String, val escala: Float) {
    NORMAL("Normal", 1.0f),
    GRANDE("Grande", 1.15f),
    MUY_GRANDE("Muy grande", 1.3f)
}

/** Tema de la aplicación. */
enum class TemaApp(val texto: String) {
    CLARO("Claro"),
    OSCURO("Oscuro")
}
