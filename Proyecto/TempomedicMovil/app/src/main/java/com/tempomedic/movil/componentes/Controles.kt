package com.tempomedic.movil.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tempomedic.movil.R
import com.tempomedic.movil.ui.tema.ColoresTempomedic
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow

/* Controles comunes de las pantallas (botones, selectores, cabeceras). */

/** Botón grande azul ("Crear cuenta", "Guardar", "Confirmar"...). */
@Composable
fun BotonPrincipal(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier, habilitado: Boolean = true) {
    Button(
        onClick = onClick,
        enabled = habilitado,
        modifier = modifier.fillMaxWidth().heightIn(min = 56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Text(texto, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

/** Botón con borde ("Tomada", "Editar", "Eliminar"...). */
@Composable
fun BotonSecundario(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        contentPadding = ButtonDefaults.TextButtonContentPadding
    ) {
        Text(
            texto,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

/** Botón rojo con borde para acciones destructivas ("Eliminar cuenta"). */
@Composable
fun BotonPeligro(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = 56.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, ColoresTempomedic.Peligro)
    ) {
        Text(texto, color = ColoresTempomedic.Peligro, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

/** Texto azul pulsable ("¿Olvidaste tu contraseña?", "Crear cuenta"...). */
@Composable
fun Enlace(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(onClick = onClick, modifier = modifier) {
        Text(texto, color = ColoresTempomedic.Enlace, fontSize = 17.sp, textAlign = TextAlign.Center)
    }
}

/**
 * Grupo de opciones excluyentes con el aspecto de los bocetos
 * ("● Notificación  ○ Alarma  ○ Ambos").
 * Se adapta en columna cuando la escala de fuente es alta (>= 1.25x) para evitar cortes de texto en pantallas estrechas.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> SelectorOpciones(
    opciones: List<T>,
    seleccion: T,
    texto: (T) -> String,
    onSeleccion: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    val c = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(14.dp)
    val apilarVertical = LocalDensity.current.fontScale >= 1.25f

    if (apilarVertical) {
        Column(
            modifier = modifier.fillMaxWidth().selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            opciones.forEach { opcion ->
                val elegida = opcion == seleccion
                Box(
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .background(if (elegida) c.primary else c.surfaceVariant, forma)
                        .border(if (elegida) 3.dp else 2.dp, c.outline, forma)
                        .selectable(selected = elegida, role = Role.RadioButton) { onSeleccion(opcion) }
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = (if (elegida) "● " else "○ ") + texto(opcion),
                        color = if (elegida) c.onPrimary else c.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    } else {
        Row(
            modifier.fillMaxWidth().selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            opciones.forEach { opcion ->
                val elegida = opcion == seleccion
                Box(
                    Modifier
                        .weight(1f)
                        .heightIn(min = 52.dp)
                        .background(if (elegida) c.primary else c.surfaceVariant, forma)
                        .border(if (elegida) 3.dp else 2.dp, c.outline, forma)
                        .selectable(selected = elegida, role = Role.RadioButton) { onSeleccion(opcion) }
                        .padding(horizontal = 6.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = (if (elegida) "● " else "○ ") + texto(opcion),
                        color = if (elegida) c.onPrimary else c.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

/** Lista desplegable con el estilo de los campos ("Cada X horas ▾", "Cardiología ▾"). */
@Composable
fun <T> Desplegable(
    etiqueta: String,
    opciones: List<T>,
    seleccion: T,
    texto: (T) -> String,
    onSeleccion: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    var abierto by remember { mutableStateOf(false) }
    Column(modifier) {
        EtiquetaCampo(etiqueta)
        Box {
            OutlinedTextField(
                value = texto(seleccion),
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                trailingIcon = { Icon(Icons.Filled.ArrowDropDown, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = FormaCampo,
                colors = coloresCampo(),
                textStyle = MaterialTheme.typography.bodyLarge
            )
            // Capa transparente: el campo es de solo lectura y toda su
            // superficie abre la lista
            Box(
                Modifier
                    .matchParentSize()
                    .clickable(role = Role.Button) { abierto = true }
            )
            DropdownMenu(expanded = abierto, onDismissRequest = { abierto = false }) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(texto(opcion)) },
                        onClick = {
                            onSeleccion(opcion)
                            abierto = false
                        }
                    )
                }
            }
        }
    }
}

/** Casilla con texto pulsable en toda la fila ("Pedir PIN al abrir la aplicación"). */
@Composable
fun CasillaVerificacion(texto: String, marcada: Boolean, onCambio: (Boolean) -> Unit, habilitada: Boolean = true) {
    Row(
        Modifier
            .fillMaxWidth()
            .toggleable(value = marcada, enabled = habilitada, role = Role.Checkbox, onValueChange = onCambio)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = marcada, onCheckedChange = null, enabled = habilitada)
        Spacer(Modifier.width(8.dp))
        Text(
            texto,
            style = MaterialTheme.typography.bodyLarge,
            color = if (habilitada) Color.Unspecified else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
        )
    }
}

/** Título de sección en mayúsculas ("MEDICACIÓN DE HOY", "TEMA"...). */
@Composable
fun TituloSeccion(texto: String, modifier: Modifier = Modifier) {
    Text(
        texto.uppercase(),
        modifier = modifier
            .padding(top = 8.dp, bottom = 8.dp)
            .semantics { heading() },
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold
    )
}

/** Logo + "Tempomedic" en grande, centrados (pantallas de acceso). */
@Composable
fun CabeceraAcceso(titulo: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(R.drawable.logo_tempomedic),
            contentDescription = "Logo de Tempomedic",
            modifier = Modifier.size(110.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            titulo,
            fontSize = 38.sp,
            lineHeight = 44.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Cabecera de las pantallas interiores: logo pequeño + "Tempomedic" y debajo
 * el título de la pantalla, con flecha de volver si [onVolver] no es null.
 */
@Composable
fun CabeceraApp(titulo: String, onVolver: (() -> Unit)? = null) {
    Column(Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.logo_tempomedic),
                contentDescription = null,
                modifier = Modifier.size(52.dp)
            )
            Spacer(Modifier.width(16.dp))
            Text(
                "Tempomedic",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (onVolver != null) {
                IconButton(onClick = onVolver) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(Modifier.width(8.dp))
            }
            Text(
                titulo,
                fontSize = 34.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(Modifier.height(12.dp))
    }
}
