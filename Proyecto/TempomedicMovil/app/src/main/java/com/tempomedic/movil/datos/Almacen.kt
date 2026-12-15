package com.tempomedic.movil.datos

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.LocalTime

/**
 * Guarda los datos de la app en el propio móvil (SharedPreferences).
 *
 * Es un almacenamiento local y sencillo para el prototipo: la cuenta (con la
 * contraseña y el PIN como huella SHA-256, nunca en claro), los ajustes, los
 * medicamentos, las citas y el estado de las tomas de hoy. Cuando exista el
 * backend con la base de datos, solo habrá que sustituir esta clase.
 */
class Almacen(context: Context) {

    private val prefs = context.getSharedPreferences("tempomedic", Context.MODE_PRIVATE)

    // ---------------------------------------------------------------- cuenta

    var correo: String?
        get() = prefs.getString(CORREO, null)
        set(v) = prefs.edit().putString(CORREO, v).apply()

    var hashPassword: String?
        get() = prefs.getString(HASH_PASSWORD, null)
        set(v) = prefs.edit().putString(HASH_PASSWORD, v).apply()

    var hashPin: String?
        get() = prefs.getString(HASH_PIN, null)
        set(v) = prefs.edit().putString(HASH_PIN, v).apply()

    var sesionIniciada: Boolean
        get() = prefs.getBoolean(SESION, false)
        set(v) = prefs.edit().putBoolean(SESION, v).apply()

    // --------------------------------------------------------------- ajustes

    var pedirPin: Boolean
        get() = prefs.getBoolean(PEDIR_PIN, false)
        set(v) = prefs.edit().putBoolean(PEDIR_PIN, v).apply()

    var biometria: Boolean
        get() = prefs.getBoolean(BIOMETRIA, false)
        set(v) = prefs.edit().putBoolean(BIOMETRIA, v).apply()

    var avisoPorDefecto: TipoAviso
        get() = enumGuardado(AVISO, TipoAviso.NOTIFICACION)
        set(v) = prefs.edit().putString(AVISO, v.name).apply()

    var tamanoTexto: TamanoTexto
        get() = enumGuardado(TAMANO, TamanoTexto.NORMAL)
        set(v) = prefs.edit().putString(TAMANO, v.name).apply()

    var tema: TemaApp
        get() = enumGuardado(TEMA, TemaApp.CLARO)
        set(v) = prefs.edit().putString(TEMA, v.name).apply()

    private inline fun <reified E : Enum<E>> enumGuardado(clave: String, porDefecto: E): E =
        prefs.getString(clave, null)?.let { nombre -> enumValues<E>().firstOrNull { it.name == nombre } } ?: porDefecto

    // ----------------------------------------------------------- medicamentos

    fun cargarMedicamentos(): List<Medicamento> = leerLista(MEDICAMENTOS) { o ->
        val horas = if (o.has("intervaloHoras")) {
            o.getInt("intervaloHoras")
        } else {
            // Compatibilidad con registros previos guardados con el enum Frecuencia
            Frecuencia.valueOf(o.getString("frecuencia")).horas
        }
        Medicamento(
            id = o.getLong("id"),
            nombre = o.getString("nombre"),
            dosis = o.getString("dosis"),
            intervaloHoras = horas,
            primeraToma = LocalTime.parse(o.getString("primeraToma")),
            aviso = TipoAviso.valueOf(o.getString("aviso"))
        )
    }

    fun guardarMedicamentos(lista: List<Medicamento>) = escribirLista(MEDICAMENTOS, lista) { m ->
        JSONObject()
            .put("id", m.id)
            .put("nombre", m.nombre)
            .put("dosis", m.dosis)
            .put("intervaloHoras", m.intervaloHoras)
            .put("primeraToma", m.primeraToma.toString())
            .put("aviso", m.aviso.name)
    }

    // ----------------------------------------------------------------- citas

    fun cargarCitas(): List<Cita> = leerLista(CITAS) { o ->
        Cita(
            id = o.getLong("id"),
            especialidad = o.getString("especialidad"),
            centro = o.getString("centro"),
            fecha = LocalDate.parse(o.getString("fecha")),
            hora = LocalTime.parse(o.getString("hora"))
        )
    }

    fun guardarCitas(lista: List<Cita>) = escribirLista(CITAS, lista) { c ->
        JSONObject()
            .put("id", c.id)
            .put("especialidad", c.especialidad)
            .put("centro", c.centro)
            .put("fecha", c.fecha.toString())
            .put("hora", c.hora.toString())
    }

    // ------------------------------------------------------ estados de toma

    /** Estados de las tomas de [dia] (clave "idMedicamento@HH:mm"). */
    fun cargarEstados(dia: LocalDate): Map<String, EstadoToma> {
        val json = prefs.getString(ESTADOS + dia, null) ?: return emptyMap()
        return try {
            val o = JSONObject(json)
            o.keys().asSequence().associateWith { EstadoToma.valueOf(o.getString(it)) }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    fun guardarEstados(dia: LocalDate, estados: Map<String, EstadoToma>) {
        val o = JSONObject()
        estados.forEach { (clave, estado) -> o.put(clave, estado.name) }
        // Solo se conserva el día actual
        val editor = prefs.edit()
        prefs.all.keys.filter { it.startsWith(ESTADOS) && it != ESTADOS + dia }.forEach { editor.remove(it) }
        editor.putString(ESTADOS + dia, o.toString()).apply()
    }

    /** Elimina la cuenta y todos los datos (Ajustes → Eliminar cuenta). */
    fun borrarTodo() = prefs.edit().clear().apply()

    // -------------------------------------------------------------- utilidades

    private fun <T> leerLista(clave: String, crear: (JSONObject) -> T): List<T> {
        val json = prefs.getString(clave, null) ?: return emptyList()
        return try {
            val array = JSONArray(json)
            (0 until array.length()).map { crear(array.getJSONObject(it)) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun <T> escribirLista(clave: String, lista: List<T>, aJson: (T) -> JSONObject) {
        val array = JSONArray()
        lista.forEach { array.put(aJson(it)) }
        prefs.edit().putString(clave, array.toString()).apply()
    }

    private companion object {
        const val CORREO = "correo"
        const val HASH_PASSWORD = "hash_password"
        const val HASH_PIN = "hash_pin"
        const val SESION = "sesion_iniciada"
        const val PEDIR_PIN = "pedir_pin"
        const val BIOMETRIA = "biometria"
        const val AVISO = "aviso_defecto"
        const val TAMANO = "tamano_texto"
        const val TEMA = "tema"
        const val MEDICAMENTOS = "medicamentos"
        const val CITAS = "citas"
        const val ESTADOS = "estados_"
    }
}
