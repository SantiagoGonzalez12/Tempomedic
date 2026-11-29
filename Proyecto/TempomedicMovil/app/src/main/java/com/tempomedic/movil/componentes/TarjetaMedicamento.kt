package com.tempomedic.movil.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tempomedic.movil.datos.EstadoToma
import com.tempomedic.movil.ui.tema.ColoresTempomedic

/** Color del semáforo para cada estado de la toma. */
fun EstadoToma.color(): Color = when (this) {
    EstadoToma.PENDIENTE -> ColoresTempomedic.Pendiente
    EstadoToma.TOMADA -> ColoresTempomedic.Tomada
    EstadoToma.POSPUESTA -> ColoresTempomedic.Pospuesta
    EstadoToma.OMITIDA -> ColoresTempomedic.Omitida
}

/**
 * Componente Medicamento (tarjeta de toma), como en el boceto "Hoy":
 * "Paracetamol 650 mg · 14:00", estado con su color y los botones
 * Tomada / Posponer / Omitida mientras la toma está pendiente o pospuesta.
 *
 * El cambio de estado se comunica a la vista con [onCambiarEstado]
 * (equivale a onEstadoCambiadoListener del componente de escritorio).
 */
@Composable
fun TarjetaMedicamento(
    nombre: String,
    dosis: String,
    hora: String,
    estado: EstadoToma,
    onCambiarEstado: (EstadoToma) -> Unit,
    modifier: Modifier = Modifier
) {
    TarjetaTempomedic(modifier) {
        Text(
            text = "$nombre $dosis · $hora",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (estado == EstadoToma.TOMADA) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = estado.color(), modifier = Modifier.size(20.dp))
            } else {
                Box(Modifier.size(14.dp).background(estado.color(), CircleShape))
            }
            Spacer(Modifier.width(8.dp))
            Text(
                estado.texto,
                color = estado.color(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            if (estado == EstadoToma.TOMADA || estado == EstadoToma.OMITIDA) {
                Spacer(Modifier.weight(1f))
                TextButton(onClick = { onCambiarEstado(EstadoToma.PENDIENTE) }) { Text("Deshacer") }
            }
        }
        if (estado == EstadoToma.PENDIENTE || estado == EstadoToma.POSPUESTA) {
            Spacer(Modifier.height(10.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BotonSecundario("Tomada", { onCambiarEstado(EstadoToma.TOMADA) }, Modifier.weight(1f))
                BotonSecundario("Posponer", { onCambiarEstado(EstadoToma.POSPUESTA) }, Modifier.weight(1f))
                BotonSecundario("Omitida", { onCambiarEstado(EstadoToma.OMITIDA) }, Modifier.weight(1f))
            }
        }
    }
}

/** Tarjeta azul claro de esquinas redondeadas usada en Hoy, Medicamentos y Citas. */
@Composable
fun TarjetaTempomedic(modifier: Modifier = Modifier, contenido: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(20.dp))
            .padding(horizontal = 18.dp, vertical = 16.dp)
    ) {
        contenido()
    }
}
