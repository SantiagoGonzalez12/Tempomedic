package com.tempomedic.movil.ui.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tempomedic.movil.componentes.BotonPeligro
import com.tempomedic.movil.componentes.BotonPrincipal
import com.tempomedic.movil.componentes.BotonSecundario
import com.tempomedic.movil.componentes.CabeceraApp
import com.tempomedic.movil.componentes.CampoPin
import com.tempomedic.movil.componentes.CasillaVerificacion
import com.tempomedic.movil.componentes.SelectorOpciones
import com.tempomedic.movil.componentes.TarjetaMedicamento
import com.tempomedic.movil.componentes.TarjetaTempomedic
import com.tempomedic.movil.componentes.TituloSeccion
import com.tempomedic.movil.datos.Cita
import com.tempomedic.movil.datos.EstadoToma
import com.tempomedic.movil.datos.Medicamento
import com.tempomedic.movil.datos.TamanoTexto
import com.tempomedic.movil.datos.TemaApp
import com.tempomedic.movil.datos.TempomedicViewModel
import com.tempomedic.movil.datos.TipoAviso
import com.tempomedic.movil.datos.Toma
import com.tempomedic.movil.datos.texto
import com.tempomedic.movil.datos.textoCorto
import com.tempomedic.movil.ui.Biometria
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val ES: Locale = Locale.forLanguageTag("es-ES")

@Composable
private fun TituloTarjeta(texto: String) {
    Text(
        texto,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun TextoVacio(texto: String) {
    Text(texto, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
}

/** Diálogo de confirmación para acciones que borran datos. */
@Composable
fun DialogoConfirmar(titulo: String, texto: String, accion: String, onConfirmar: () -> Unit, onCancelar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(titulo) },
        text = { Text(texto) },
        confirmButton = { TextButton(onClick = onConfirmar) { Text(accion, color = MaterialTheme.colorScheme.error) } },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Volver") } }
    )
}

// --------------------------------------------------------------- 05. Hoy

@Composable
fun PantallaHoy(
    tomas: List<Toma>,
    citas: List<Cita>,
    onCambiarEstado: (Toma, EstadoToma) -> Unit
) {
    val fecha = remember {
        LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE d 'de' MMMM", ES))
            .replaceFirstChar { it.titlecase(ES) }
    }
    PantallaDesplazable {
        CabeceraApp("Hoy")
        Text(fecha, style = MaterialTheme.typography.bodyLarge, fontSize = 18.sp)
        TituloSeccion("Medicación de hoy")
        if (tomas.isEmpty()) TextoVacio("No tienes tomas programadas para hoy.")
        tomas.forEach { toma ->
            TarjetaMedicamento(
                nombre = toma.medicamento.nombre,
                dosis = toma.medicamento.dosis,
                hora = toma.hora.texto(),
                estado = toma.estado,
                onCambiarEstado = { onCambiarEstado(toma, it) }
            )
        }
        TituloSeccion("Próximas citas")
        if (citas.isEmpty()) TextoVacio("No tienes citas pendientes.")
        citas.take(3).forEach { cita ->
            TarjetaTempomedic {
                TituloTarjeta("${cita.especialidad} · ${cita.fecha.textoCorto()} · ${cita.hora.texto()}")
                Spacer(Modifier.height(4.dp))
                Text(cita.centro, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

// ------------------------------------------------------- 06. Medicamentos

@Composable
fun PantallaMedicamentos(
    medicamentos: List<Medicamento>,
    onAnadir: () -> Unit,
    onEditar: (Long) -> Unit,
    onEliminar: (Medicamento) -> Unit
) {
    var aEliminar by remember { mutableStateOf<Medicamento?>(null) }
    val ahora = LocalDateTime.now()

    PantallaDesplazable {
        CabeceraApp("Medicamentos")
        if (medicamentos.isEmpty()) TextoVacio("Todavía no has añadido ningún medicamento.")
        medicamentos.forEach { m ->
            TarjetaTempomedic {
                TituloTarjeta("${m.nombre} ${m.dosis}")
                Spacer(Modifier.height(4.dp))
                Text(m.textoPauta(), style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Próxima toma: ${m.textoProximaToma(ahora)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotonSecundario("Editar", { onEditar(m.id) }, Modifier.weight(1f))
                    BotonSecundario("Eliminar", { aEliminar = m }, Modifier.weight(1f))
                }
            }
        }
        BotonPrincipal("Añadir medicamento", onAnadir)
    }

    aEliminar?.let { m ->
        DialogoConfirmar(
            titulo = "Eliminar medicamento",
            texto = "¿Eliminar ${m.nombre} ${m.dosis} y sus tomas de hoy?",
            accion = "Eliminar",
            onConfirmar = { onEliminar(m); aEliminar = null },
            onCancelar = { aEliminar = null }
        )
    }
}

// --------------------------------------------------------------- 08. Citas

@Composable
fun PantallaCitas(
    citas: List<Cita>,
    onPedir: () -> Unit,
    onEditar: (Long) -> Unit,
    onCancelar: (Cita) -> Unit
) {
    var aCancelar by remember { mutableStateOf<Cita?>(null) }

    PantallaDesplazable {
        CabeceraApp("Citas")
        if (citas.isEmpty()) TextoVacio("No tienes citas pendientes.")
        citas.forEach { c ->
            TarjetaTempomedic {
                TituloTarjeta(c.especialidad)
                Spacer(Modifier.height(4.dp))
                Text(
                    "${c.fecha.textoCorto()} · ${c.hora.texto()}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(4.dp))
                Text(c.centro, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotonSecundario("Editar", { onEditar(c.id) }, Modifier.weight(1f))
                    BotonSecundario("Cancelar cita", { aCancelar = c }, Modifier.weight(1f))
                }
            }
        }
        BotonPrincipal("Pedir cita", onPedir)
    }

    aCancelar?.let { c ->
        DialogoConfirmar(
            titulo = "Cancelar cita",
            texto = "¿Cancelar la cita de ${c.especialidad} del ${c.fecha.textoCorto()} a las ${c.hora.texto()}?",
            accion = "Cancelar cita",
            onConfirmar = { onCancelar(c); aCancelar = null },
            onCancelar = { aCancelar = null }
        )
    }
}

// ------------------------------------------------------------- 10. Ajustes

@Composable
fun PantallaAjustes(
    vm: TempomedicViewModel,
    onCerrarSesion: () -> Unit,
    onEliminarCuenta: () -> Unit,
    avisar: (String) -> Unit
) {
    val contexto = LocalContext.current
    val biometriaDisponible = remember { Biometria.disponible(contexto) }
    var creandoPin by rememberSaveable { mutableStateOf(false) }
    var confirmarEliminar by rememberSaveable { mutableStateOf(false) }

    PantallaDesplazable {
        CabeceraApp("Ajustes")

        TituloSeccion("Aviso por defecto")
        SelectorOpciones(TipoAviso.entries, vm.avisoPorDefecto, { it.texto }, vm::cambiarAviso)

        TituloSeccion("Tamaño de texto")
        SelectorOpciones(
            opciones = TamanoTexto.entries,
            seleccion = vm.tamanoTexto,
            texto = { it.texto },
            onSeleccion = { nuevoTamano ->
                vm.cambiarTamano(nuevoTamano)
                avisar("Tamaño de texto: ${nuevoTamano.texto} (${(nuevoTamano.escala * 100).toInt()} %)")
            }
        )
        TarjetaTempomedic {
            val porcentaje = (vm.tamanoTexto.escala * 100).toInt()
            Text(
                text = "Vista previa ($porcentaje %): Paracetamol 650 mg · Próxima toma a las 14:00.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        TituloSeccion("Tema")
        SelectorOpciones(TemaApp.entries, vm.tema, { it.texto }, vm::cambiarTema)

        TituloSeccion("Privacidad y seguridad")
        Column {
            CasillaVerificacion("Pedir PIN al abrir la aplicación", vm.pedirPin, onCambio = { activar ->
                if (activar) creandoPin = true
                else {
                    vm.desactivarPin()
                    avisar("PIN desactivado")
                }
            })
            CasillaVerificacion(
                "Activar biometría al abrir la aplicación",
                vm.biometria,
                onCambio = { vm.cambiarBiometria(it) },
                habilitada = vm.pedirPin && biometriaDisponible
            )
            if (!biometriaDisponible) {
                Text(
                    "Este móvil no tiene huella o cara configurada.",
                    style = MaterialTheme.typography.bodySmall
                )
            } else if (!vm.pedirPin) {
                Text(
                    "Activa primero el PIN: se usa si la biometría falla.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        TituloSeccion("Cuenta")
        vm.correo?.let { Text(it, style = MaterialTheme.typography.bodyLarge) }
        Button(
            onClick = onCerrarSesion,
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        ) {
            Text("Cerrar sesión", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        BotonPeligro("Eliminar cuenta", { confirmarEliminar = true })
        Text(
            "Elimina tu cuenta y todos tus datos: medicación, citas e historial. Pediremos confirmación.",
            style = MaterialTheme.typography.bodyMedium
        )
    }

    if (creandoPin) {
        DialogoNuevoPin(
            onListo = { pin ->
                vm.activarPin(pin)
                creandoPin = false
                avisar("PIN activado. Se pedirá al abrir la aplicación.")
            },
            onCancelar = { creandoPin = false }
        )
    }
    if (confirmarEliminar) {
        DialogoConfirmar(
            titulo = "Eliminar cuenta",
            texto = "Se borrarán tu cuenta, tu medicación, tus citas y tu historial de este móvil. No se puede deshacer.",
            accion = "Eliminar",
            onConfirmar = {
                confirmarEliminar = false
                onEliminarCuenta()
            },
            onCancelar = { confirmarEliminar = false }
        )
    }
}

/** Pide el PIN nuevo dos veces con el componente CampoPin. */
@Composable
private fun DialogoNuevoPin(onListo: (String) -> Unit, onCancelar: () -> Unit) {
    var primero by rememberSaveable { mutableStateOf<String?>(null) }
    var pin by rememberSaveable { mutableStateOf("") }
    var noCoinciden by rememberSaveable { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(if (primero == null) "Elige un PIN de 4 dígitos" else "Repite el PIN") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // key: se crea un campo nuevo (vacío y con foco) en cada paso
                key(primero) {
                    CampoPin(
                        valor = pin,
                        onValorChange = { pin = it; if (it.isNotEmpty()) noCoinciden = false },
                        error = noCoinciden,
                        autoFoco = true,
                        onCompleto = { completo ->
                            val anterior = primero
                            when {
                                anterior == null -> { primero = completo; pin = "" }
                                anterior == completo -> onListo(completo)
                                else -> { noCoinciden = true; primero = null; pin = "" }
                            }
                        }
                    )
                }
                if (noCoinciden) {
                    Text("Los PIN no coinciden. Vuelve a empezar.", color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {},
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}
