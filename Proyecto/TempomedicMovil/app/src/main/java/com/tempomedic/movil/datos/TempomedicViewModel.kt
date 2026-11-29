package com.tempomedic.movil.datos

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.tempomedic.movil.componentes.Validadores
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

/**
 * Estado de la aplicación compartido por todas las pantallas.
 *
 * Las pantallas solo leen este estado y llaman a sus funciones; la lógica
 * (cuenta, PIN, medicamentos, citas, tomas y ajustes) vive aquí y se guarda
 * en [Almacen].
 */
class TempomedicViewModel(app: Application) : AndroidViewModel(app) {

    private val almacen = Almacen(app)

    // ---------------------------------------------------------------- cuenta
    var correo by mutableStateOf(almacen.correo)
        private set
    val cuentaCreada: Boolean get() = correo != null
    var sesionIniciada by mutableStateOf(almacen.sesionIniciada)
        private set

    /** La app arranca bloqueada si el usuario pidió PIN al abrirla. */
    var bloqueada by mutableStateOf(almacen.sesionIniciada && almacen.pedirPin && almacen.hashPin != null)
        private set

    // --------------------------------------------------------------- ajustes
    var avisoPorDefecto by mutableStateOf(almacen.avisoPorDefecto)
        private set
    var tamanoTexto by mutableStateOf(almacen.tamanoTexto)
        private set
    var tema by mutableStateOf(almacen.tema)
        private set
    var pedirPin by mutableStateOf(almacen.pedirPin)
        private set
    var biometria by mutableStateOf(almacen.biometria)
        private set
    var tienePin by mutableStateOf(almacen.hashPin != null)
        private set

    // ------------------------------------------------- medicamentos y citas
    val medicamentos = mutableStateListOf<Medicamento>().apply { addAll(almacen.cargarMedicamentos()) }
    val citas = mutableStateListOf<Cita>().apply { addAll(almacen.cargarCitas()) }

    private val hoy: LocalDate = LocalDate.now()
    private val estadosHoy = mutableStateMapOf<String, EstadoToma>().apply { putAll(almacen.cargarEstados(hoy)) }

    fun tomasDeHoy(): List<Toma> = tomasDelDia(medicamentos, estadosHoy)
    fun citasProximas(): List<Cita> = proximasCitas(citas, LocalDateTime.now())

    // ======================================================== acceso y cuenta

    /** Crea la cuenta en el móvil e inicia sesión. Carga datos de ejemplo. */
    fun crearCuenta(nuevoCorreo: String, password: String) {
        almacen.borrarTodo()
        almacen.correo = nuevoCorreo
        almacen.hashPassword = Validadores.hash(password)
        almacen.sesionIniciada = true
        correo = nuevoCorreo
        sesionIniciada = true
        bloqueada = false
        cargarAjustes()
        cargarDatosDeEjemplo()
    }

    /** @return null si todo va bien, o el mensaje de error que mostrar. */
    fun iniciarSesion(correoIntroducido: String, password: String): String? {
        val guardado = almacen.correo
            ?: return "No hay ninguna cuenta en este móvil. Crea una cuenta primero."
        if (!guardado.equals(correoIntroducido, ignoreCase = true) ||
            almacen.hashPassword != Validadores.hash(password)
        ) return "Correo o contraseña incorrectos."
        almacen.sesionIniciada = true
        sesionIniciada = true
        bloqueada = false
        return null
    }

    fun cerrarSesion() {
        almacen.sesionIniciada = false
        sesionIniciada = false
    }

    fun eliminarCuenta() {
        almacen.borrarTodo()
        correo = null
        sesionIniciada = false
        bloqueada = false
        medicamentos.clear()
        citas.clear()
        estadosHoy.clear()
        cargarAjustes()
    }

    /** Comprueba el PIN y, si es correcto, desbloquea la app. */
    fun desbloquearConPin(pin: String): Boolean {
        val ok = almacen.hashPin == Validadores.hash(pin)
        if (ok) bloqueada = false
        return ok
    }

    fun desbloquearConBiometria() {
        bloqueada = false
    }

    // ================================================================ ajustes

    fun cambiarAviso(v: TipoAviso) { almacen.avisoPorDefecto = v; avisoPorDefecto = v }
    fun cambiarTamano(v: TamanoTexto) { almacen.tamanoTexto = v; tamanoTexto = v }
    fun cambiarTema(v: TemaApp) { almacen.tema = v; tema = v }

    /** Activa "Pedir PIN al abrir" guardando el PIN nuevo. */
    fun activarPin(pin: String) {
        almacen.hashPin = Validadores.hash(pin)
        almacen.pedirPin = true
        tienePin = true
        pedirPin = true
    }

    /** Desactivar el PIN también desactiva la biometría (que lo usa de respaldo). */
    fun desactivarPin() {
        almacen.hashPin = null
        almacen.pedirPin = false
        almacen.biometria = false
        tienePin = false
        pedirPin = false
        biometria = false
    }

    fun cambiarBiometria(activa: Boolean) {
        val v = activa && pedirPin
        almacen.biometria = v
        biometria = v
    }

    private fun cargarAjustes() {
        avisoPorDefecto = almacen.avisoPorDefecto
        tamanoTexto = almacen.tamanoTexto
        tema = almacen.tema
        pedirPin = almacen.pedirPin
        biometria = almacen.biometria
        tienePin = almacen.hashPin != null
    }

    // =========================================================== medicamentos

    fun medicamento(id: Long): Medicamento? = medicamentos.firstOrNull { it.id == id }

    /** Alta (id = null) o edición de un medicamento. */
    fun guardarMedicamento(
        id: Long?, nombre: String, dosis: String, frecuencia: Frecuencia,
        primeraToma: LocalTime, aviso: TipoAviso
    ) {
        val nuevo = Medicamento(id ?: siguienteId(), nombre, dosis, frecuencia, primeraToma, aviso)
        val i = medicamentos.indexOfFirst { it.id == nuevo.id }
        if (i >= 0) medicamentos[i] = nuevo else medicamentos.add(nuevo)
        almacen.guardarMedicamentos(medicamentos)
    }

    fun eliminarMedicamento(id: Long) {
        medicamentos.removeAll { it.id == id }
        estadosHoy.keys.filter { it.startsWith("$id@") }.forEach { estadosHoy.remove(it) }
        almacen.guardarMedicamentos(medicamentos)
        almacen.guardarEstados(hoy, estadosHoy)
    }

    fun cambiarEstadoToma(toma: Toma, estado: EstadoToma) {
        if (estado == EstadoToma.PENDIENTE) estadosHoy.remove(toma.clave) else estadosHoy[toma.clave] = estado
        almacen.guardarEstados(hoy, estadosHoy)
    }

    // ================================================================== citas

    fun cita(id: Long): Cita? = citas.firstOrNull { it.id == id }

    fun guardarCita(id: Long?, especialidad: String, centro: String, fecha: LocalDate, hora: LocalTime) {
        val nueva = Cita(id ?: siguienteId(), especialidad, centro, fecha, hora)
        val i = citas.indexOfFirst { it.id == nueva.id }
        if (i >= 0) citas[i] = nueva else citas.add(nueva)
        almacen.guardarCitas(citas)
    }

    fun cancelarCita(id: Long) {
        citas.removeAll { it.id == id }
        almacen.guardarCitas(citas)
    }

    // ============================================================= utilidades

    private fun siguienteId(): Long =
        maxOf(medicamentos.maxOfOrNull { it.id } ?: 0L, citas.maxOfOrNull { it.id } ?: 0L) + 1

    /** Los mismos ejemplos que aparecen en los bocetos. */
    private fun cargarDatosDeEjemplo() {
        medicamentos.clear()
        medicamentos.addAll(
            listOf(
                Medicamento(1, "Paracetamol", "650 mg", Frecuencia.CADA_8_HORAS, LocalTime.of(6, 0), TipoAviso.NOTIFICACION),
                Medicamento(2, "Omeprazol", "20 mg", Frecuencia.DIARIA, LocalTime.of(9, 0), TipoAviso.NOTIFICACION),
                Medicamento(3, "Ibuprofeno", "400 mg", Frecuencia.CADA_12_HORAS, LocalTime.of(9, 0), TipoAviso.ALARMA)
            )
        )
        citas.clear()
        citas.addAll(
            listOf(
                Cita(4, "Cardiología", "Hospital Virgen del Rocío", hoy.plusDays(5), LocalTime.of(10, 30)),
                Cita(5, "Traumatología", "Hospital Virgen Macarena", hoy.plusDays(17), LocalTime.of(9, 0))
            )
        )
        estadosHoy.clear()
        almacen.guardarMedicamentos(medicamentos)
        almacen.guardarCitas(citas)
        almacen.guardarEstados(hoy, estadosHoy)
    }
}
