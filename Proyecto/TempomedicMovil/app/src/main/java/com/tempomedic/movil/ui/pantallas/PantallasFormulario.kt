package com.tempomedic.movil.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.tempomedic.movil.componentes.BotonPrincipal
import com.tempomedic.movil.componentes.BuscadorCentro
import com.tempomedic.movil.componentes.CabeceraApp
import com.tempomedic.movil.componentes.CampoFecha
import com.tempomedic.movil.componentes.CampoHora
import com.tempomedic.movil.componentes.CampoTextoTempomedic
import com.tempomedic.movil.componentes.Desplegable
import com.tempomedic.movil.componentes.Enlace
import com.tempomedic.movil.componentes.SelectorOpciones
import com.tempomedic.movil.componentes.TituloSeccion
import com.tempomedic.movil.componentes.Validadores
import com.tempomedic.movil.datos.Catalogo
import com.tempomedic.movil.datos.Cita
import com.tempomedic.movil.datos.Frecuencia
import com.tempomedic.movil.datos.Medicamento
import com.tempomedic.movil.datos.TipoAviso
import java.time.LocalDate
import java.time.LocalTime

// -------------------------------------------- 07. Añadir / editar medicamento

@Composable
fun PantallaNuevoMedicamento(
    existente: Medicamento?,
    avisoPorDefecto: TipoAviso,
    onGuardar: (nombre: String, dosis: String, intervaloHoras: Int, primeraToma: LocalTime, aviso: TipoAviso) -> Unit,
    onVolver: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf(existente?.nombre ?: "") }
    var dosis by rememberSaveable { mutableStateOf(existente?.dosis ?: "") }
    var intervaloTexto by rememberSaveable { mutableStateOf(existente?.intervaloHoras?.toString() ?: "") }
    var hora by rememberSaveable { mutableStateOf(existente?.primeraToma?.let(Validadores::digitosDeHora) ?: "") }
    var aviso by rememberSaveable { mutableStateOf(existente?.aviso ?: avisoPorDefecto) }
    var intentado by rememberSaveable { mutableStateOf(false) }

    val intervaloValido = Validadores.parsearIntervaloHorario(intervaloTexto)

    fun guardar() {
        intentado = true
        val primeraToma = Validadores.parsearHora(hora)
        if (Validadores.esMedicamentoValido(nombre, dosis, intervaloValido, hora) &&
            intervaloValido != null && primeraToma != null
        ) {
            onGuardar(nombre.trim(), dosis.trim(), intervaloValido, primeraToma, aviso)
        }
    }

    PantallaDesplazable {
        CabeceraApp(if (existente == null) "Nuevo medicamento" else "Editar medicamento", onVolver = onVolver)
        CampoTextoTempomedic(
            valor = nombre,
            onValorChange = { nombre = it },
            etiqueta = "Nombre *",
            placeholder = "Ibuprofeno",
            esValido = { it.isNotBlank() },
            mensajeError = "El nombre del medicamento es obligatorio",
            mostrarErrores = intentado,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Next)
        )
        CampoTextoTempomedic(
            valor = dosis,
            onValorChange = { dosis = it },
            etiqueta = "Dosis *",
            placeholder = "400 mg",
            esValido = { it.isNotBlank() },
            mensajeError = "La dosis es obligatoria",
            mostrarErrores = intentado,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )
        CampoTextoTempomedic(
            valor = intervaloTexto,
            onValorChange = { intervaloTexto = it },
            etiqueta = "Intervalo horario (horas) *",
            placeholder = "Cada cuántas horas (ej. 8)",
            esValido = { Validadores.parsearIntervaloHorario(it) != null },
            mensajeError = "Introduce un intervalo mayor que 0 (de 1 a 24 horas)",
            validarAlEscribir = true,
            mostrarErrores = intentado,
            keyboardOptions = KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number,
                imeAction = ImeAction.Next
            )
        )
        CampoHora(hora, { hora = it }, etiqueta = "Primera toma *", mostrarErrores = intentado)
        TituloSeccion("Aviso")
        SelectorOpciones(TipoAviso.entries, aviso, { it.texto }, { aviso = it })
        BotonPrincipal("Guardar", { guardar() })
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Enlace("Cancelar", onVolver)
        }
    }
}

// ------------------------------------------------------ 09. Pedir / editar cita

@Composable
fun PantallaPedirCita(
    existente: Cita?,
    onConfirmar: (especialidad: String, centro: String, fecha: LocalDate, hora: LocalTime) -> Unit,
    onVolver: () -> Unit
) {
    var especialidad by rememberSaveable { mutableStateOf(existente?.especialidad ?: Catalogo.ESPECIALIDADES.first()) }
    var centro by rememberSaveable { mutableStateOf(existente?.centro ?: "") }
    var fecha by rememberSaveable { mutableStateOf(existente?.fecha?.let(Validadores::digitosDeFecha) ?: "") }
    var hora by rememberSaveable { mutableStateOf(existente?.hora?.let(Validadores::digitosDeHora) ?: "") }
    var intentado by rememberSaveable { mutableStateOf(false) }

    // Regla propia de esta pantalla (además de la validación del componente Fecha)
    val fechaElegida = Validadores.parsearFecha(fecha)
    val errorFecha = if (fechaElegida != null && fechaElegida.isBefore(LocalDate.now()))
        "La fecha no puede ser anterior a hoy" else null

    fun confirmar() {
        intentado = true
        val centroElegido = Validadores.centroSeleccionado(centro, Catalogo.CENTROS)
        val horaElegida = Validadores.parsearHora(hora)
        if (centroElegido != null && fechaElegida != null && errorFecha == null && horaElegida != null) {
            onConfirmar(especialidad, centroElegido, fechaElegida, horaElegida)
        }
    }

    PantallaDesplazable {
        CabeceraApp(if (existente == null) "Pedir cita" else "Editar cita", onVolver = onVolver)
        Desplegable("Especialidad", Catalogo.ESPECIALIDADES, especialidad, { it }, { especialidad = it })
        BuscadorCentro(
            texto = centro,
            onTextoChange = { centro = it },
            centros = Catalogo.CENTROS,
            mostrarErrores = intentado
        )
        CampoFecha(fecha, { fecha = it }, mostrarErrores = intentado, errorExterno = errorFecha)
        CampoHora(hora, { hora = it }, mostrarErrores = intentado)
        BotonPrincipal("Confirmar", { confirmar() })
    }
}
