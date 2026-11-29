package com.tempomedic.movil.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

/**
 * Componente BuscadorCentro: campo de búsqueda + lista que se filtra mientras
 * se escribe (sin distinguir mayúsculas ni tildes).
 *
 * El centro elegido se deduce del texto con [Validadores.centroSeleccionado]:
 * coincide exactamente, o el filtro deja un único resultado. Al tocar un
 * centro de la lista se escribe su nombre completo. Así no puede quedar
 * "seleccionado" un centro que ya no corresponde a lo escrito.
 */
@Composable
fun BuscadorCentro(
    texto: String,
    onTextoChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    centros: List<String>,
    etiqueta: String = "Centro o dirección",
    mostrarErrores: Boolean = false
) {
    val filtrados = remember(texto, centros) { Validadores.filtrarCentros(texto, centros) }
    val seleccionado = remember(texto, centros) { Validadores.centroSeleccionado(texto, centros) }
    val colores = MaterialTheme.colorScheme
    val error = mostrarErrores && seleccionado == null

    Column(modifier) {
        EtiquetaCampo(etiqueta)
        OutlinedTextField(
            value = texto,
            onValueChange = onTextoChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Escribe para buscar un centro") },
            isError = error,
            supportingText = if (error) {
                { Text("Selecciona un centro de la lista") }
            } else null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            shape = FormaCampo,
            colors = coloresCampo(),
            textStyle = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(8.dp))
        Surface(
            shape = FormaCampo,
            color = colores.surfaceVariant,
            border = BorderStroke(2.dp, colores.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                Modifier
                    .heightIn(max = 150.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 6.dp)
            ) {
                if (filtrados.isEmpty()) {
                    Text(
                        "Sin resultados",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        color = colores.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                filtrados.forEach { centro ->
                    val elegido = centro == seleccionado
                    Text(
                        text = centro,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (elegido) colores.primary.copy(alpha = 0.22f) else Color.Transparent)
                            .semantics { selected = elegido }
                            .clickable(role = Role.Button) { onTextoChange(centro) }
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (elegido) FontWeight.Bold else FontWeight.Normal,
                        color = colores.onSurfaceVariant
                    )
                }
            }
        }
    }
}
