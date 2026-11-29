package com.tempomedic.movil.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Componente Pin: 4 casillas para un PIN numérico.
 *
 * Por dentro es un único campo de texto (así el teclado numérico, borrar y
 * pegar funcionan solos) que se dibuja como 4 cajas. La casilla que toca
 * rellenar se resalta. Cuando se completan los 4 dígitos llama a [onCompleto],
 * igual que el componente de escritorio notificaba la propiedad "pin".
 */
@Composable
fun CampoPin(
    valor: String,
    onValorChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: Boolean = false,
    autoFoco: Boolean = false,
    onCompleto: (String) -> Unit = {}
) {
    val pedirFoco = remember { FocusRequester() }
    var enfocado by remember { mutableStateOf(false) }
    val colores = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(12.dp)

    if (autoFoco) {
        // runCatching: si el campo aún no está colocado (p. ej. en un diálogo
        // que se está abriendo) no se rompe la app; solo no se pone el foco.
        LaunchedEffect(Unit) { runCatching { pedirFoco.requestFocus() } }
    }

    BasicTextField(
        value = valor,
        onValueChange = { nuevo ->
            val digitos = nuevo.filter { it.isDigit() }.take(Validadores.LONGITUD_PIN)
            onValorChange(digitos)
            if (digitos.length == Validadores.LONGITUD_PIN && valor.length < Validadores.LONGITUD_PIN) {
                onCompleto(digitos)
            }
        },
        modifier = modifier
            .focusRequester(pedirFoco)
            .onFocusChanged { enfocado = it.isFocused }
            .semantics { contentDescription = "PIN de 4 dígitos" },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = {
            if (Validadores.esPinCompleto(valor)) onCompleto(valor)
        }),
        singleLine = true,
        decorationBox = { _ ->
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                repeat(Validadores.LONGITUD_PIN) { i ->
                    val actual = enfocado && i == valor.length
                    val fondo = when {
                        error -> colores.errorContainer
                        actual -> colores.surface
                        else -> colores.surfaceVariant
                    }
                    val borde = when {
                        error -> colores.error
                        actual -> colores.primary
                        else -> colores.outline
                    }
                    Box(
                        modifier = Modifier
                            .size(width = 64.dp, height = 72.dp)
                            .background(fondo, forma)
                            .border(if (actual) 3.dp else 2.dp, borde, forma),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (i < valor.length) "•" else "",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = colores.onSurfaceVariant
                        )
                    }
                }
            }
        }
    )
}
