package com.tempomedic.movil.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

/*
 * Campos de texto de Tempomedic para Jetpack Compose.
 *
 * Equivalen a los componentes Correo, Password, VerificarPassword, Fecha y
 * Hora de la librería de escritorio:
 *  - fondo azul claro, blanco cuando tienen el foco y rosa cuando hay error;
 *  - validan al perder el foco (VerificarPassword, mientras se escribe);
 *  - Fecha y Hora solo admiten dígitos y colocan "/" y ":" solos.
 * La vista anfitriona guarda el valor (state hoisting) y usa Validadores
 * para saber si es correcto, igual que en Swing se leía getCorreo(), etc.
 */

/** Etiqueta en negrita que va encima de cada campo (como en los bocetos). */
@Composable
fun EtiquetaCampo(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(bottom = 4.dp)
    )
}

@Composable
internal fun coloresCampo(): TextFieldColors {
    val c = MaterialTheme.colorScheme
    return OutlinedTextFieldDefaults.colors(
        focusedContainerColor = c.surface,
        unfocusedContainerColor = c.surfaceVariant,
        disabledContainerColor = c.surfaceVariant,
        errorContainerColor = c.errorContainer,
        focusedBorderColor = c.primary,
        unfocusedBorderColor = c.outline,
        errorBorderColor = c.error,
        focusedTextColor = c.onSurface,
        unfocusedTextColor = c.onSurfaceVariant,
        errorTextColor = c.onErrorContainer
    )
}

internal val FormaCampo = RoundedCornerShape(12.dp)

/**
 * Campo base con validación. Muestra el error cuando:
 *  - el usuario sale del campo con un valor no vacío e incorrecto, o
 *  - [validarAlEscribir] es true y el valor no vacío es incorrecto, o
 *  - [mostrarErrores] es true (la vista lo activa al pulsar el botón de enviar), o
 *  - la vista pasa un [errorExterno] (reglas propias de la pantalla).
 */
@Composable
fun CampoTextoTempomedic(
    valor: String,
    onValorChange: (String) -> Unit,
    etiqueta: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    esValido: (String) -> Boolean = { true },
    mensajeError: String? = null,
    validarAlEscribir: Boolean = false,
    mostrarErrores: Boolean = false,
    errorExterno: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    var salioDelCampo by rememberSaveable { mutableStateOf(false) }
    var teniaFoco by remember { mutableStateOf(false) }

    val incorrecto = !esValido(valor)
    val errorValidacion = incorrecto &&
        ((valor.isNotEmpty() && (salioDelCampo || validarAlEscribir)) || mostrarErrores)
    val textoError = errorExterno ?: if (errorValidacion) mensajeError else null
    val hayError = errorExterno != null || errorValidacion

    Column(modifier) {
        EtiquetaCampo(etiqueta)
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { foco ->
                    if (teniaFoco && !foco.isFocused) salioDelCampo = true
                    teniaFoco = foco.isFocused
                },
            placeholder = { Text(placeholder) },
            isError = hayError,
            supportingText = if (textoError != null) {
                { Text(textoError) }
            } else null,
            singleLine = true,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            trailingIcon = trailingIcon,
            shape = FormaCampo,
            colors = coloresCampo(),
            textStyle = MaterialTheme.typography.bodyLarge
        )
    }
}

/** Componente Correo: valida el formato nombre@dominio.ext. */
@Composable
fun CampoCorreo(
    valor: String,
    onValorChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    etiqueta: String = "Correo",
    mostrarErrores: Boolean = false,
    imeAction: ImeAction = ImeAction.Next,
    onIme: () -> Unit = {}
) {
    CampoTextoTempomedic(
        valor = valor,
        onValorChange = { onValorChange(it.trim()) },
        etiqueta = etiqueta,
        modifier = modifier,
        placeholder = "nombre@correo.com",
        esValido = Validadores::esCorreoValido,
        mensajeError = "Introduce un correo válido (nombre@correo.com)",
        mostrarErrores = mostrarErrores,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = imeAction),
        keyboardActions = accionAlTerminar(onIme)
    )
}

/** Componente Password: oculta el texto y exige 6 caracteres sin espacios. */
@Composable
fun CampoPassword(
    valor: String,
    onValorChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    etiqueta: String = "Contraseña",
    mostrarErrores: Boolean = false,
    imeAction: ImeAction = ImeAction.Next,
    onIme: () -> Unit = {}
) {
    var visible by rememberSaveable { mutableStateOf(false) }
    CampoTextoTempomedic(
        valor = valor,
        onValorChange = onValorChange,
        etiqueta = etiqueta,
        modifier = modifier,
        placeholder = "Contraseña",
        esValido = Validadores::esPasswordValida,
        mensajeError = "Mínimo ${Validadores.LONGITUD_MINIMA_PASSWORD} caracteres y sin espacios",
        mostrarErrores = mostrarErrores,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = imeAction),
        keyboardActions = accionAlTerminar(onIme),
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation('•'),
        trailingIcon = { BotonVerOcultar(visible) { visible = !visible } }
    )
}

/**
 * Componente VerificarPassword: comprueba en tiempo real que coincide con
 * [passwordOriginal] (equivale a la propiedad passwordOriginal de Swing).
 */
@Composable
fun CampoVerificarPassword(
    valor: String,
    onValorChange: (String) -> Unit,
    passwordOriginal: String,
    modifier: Modifier = Modifier,
    etiqueta: String = "Repetir contraseña",
    mostrarErrores: Boolean = false,
    imeAction: ImeAction = ImeAction.Done,
    onIme: () -> Unit = {}
) {
    var visible by rememberSaveable { mutableStateOf(false) }
    CampoTextoTempomedic(
        valor = valor,
        onValorChange = onValorChange,
        etiqueta = etiqueta,
        modifier = modifier,
        placeholder = "Repetir contraseña",
        esValido = { Validadores.coincidenPasswords(passwordOriginal, it) },
        mensajeError = "Las contraseñas no coinciden",
        validarAlEscribir = true,
        mostrarErrores = mostrarErrores,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = imeAction),
        keyboardActions = accionAlTerminar(onIme),
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation('•'),
        trailingIcon = { BotonVerOcultar(visible) { visible = !visible } }
    )
}

/**
 * "Siguiente" mantiene el comportamiento por defecto (pasa al siguiente
 * campo). "Hecho" quita el foco (lo que valida el campo) y avisa a la vista.
 */
@Composable
private fun accionAlTerminar(onIme: () -> Unit): KeyboardActions {
    val foco = LocalFocusManager.current
    return KeyboardActions(onDone = {
        foco.clearFocus()
        onIme()
    })
}

@Composable
private fun BotonVerOcultar(visible: Boolean, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text(if (visible) "Ocultar" else "Ver")
    }
}

/**
 * Componente Fecha (dd/mm/aaaa). [digitos] guarda solo los números
 * (ddMMaaaa); las barras se pintan con una transformación visual.
 */
@Composable
fun CampoFecha(
    digitos: String,
    onDigitosChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    etiqueta: String = "Fecha",
    mostrarErrores: Boolean = false,
    errorExterno: String? = null,
    imeAction: ImeAction = ImeAction.Next
) {
    CampoTextoTempomedic(
        valor = digitos,
        onValorChange = { nuevo -> onDigitosChange(nuevo.filter { it.isDigit() }.take(8)) },
        etiqueta = etiqueta,
        modifier = modifier,
        placeholder = "dd/mm/aaaa",
        esValido = Validadores::esFechaValida,
        mensajeError = "Fecha no válida",
        mostrarErrores = mostrarErrores,
        errorExterno = errorExterno,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
        visualTransformation = TransformacionFecha
    )
}

/** Componente Hora (HH:mm). [digitos] guarda solo los números (HHmm). */
@Composable
fun CampoHora(
    digitos: String,
    onDigitosChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    etiqueta: String = "Hora",
    mostrarErrores: Boolean = false,
    imeAction: ImeAction = ImeAction.Done
) {
    CampoTextoTempomedic(
        valor = digitos,
        onValorChange = { nuevo -> onDigitosChange(nuevo.filter { it.isDigit() }.take(4)) },
        etiqueta = etiqueta,
        modifier = modifier,
        placeholder = "--:--",
        esValido = Validadores::esHoraValida,
        mensajeError = "Hora no válida (00:00 a 23:59)",
        mostrarErrores = mostrarErrores,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
        visualTransformation = TransformacionHora
    )
}

/** Pinta "ddMMaaaa" como "dd/MM/aaaa" y mueve el cursor en consecuencia. */
private object TransformacionFecha : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digitos = text.text
        val formateado = Validadores.formatearFecha(digitos)
        val mapeo = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                (offset + (if (offset > 2) 1 else 0) + (if (offset > 4) 1 else 0))
                    .coerceIn(0, formateado.length)

            override fun transformedToOriginal(offset: Int): Int =
                (offset - (if (offset > 2) 1 else 0) - (if (offset > 5) 1 else 0))
                    .coerceIn(0, digitos.length)
        }
        return TransformedText(AnnotatedString(formateado), mapeo)
    }
}

/** Pinta "HHmm" como "HH:mm". */
private object TransformacionHora : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digitos = text.text
        val formateado = Validadores.formatearHora(digitos)
        val mapeo = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                (offset + (if (offset > 2) 1 else 0)).coerceIn(0, formateado.length)

            override fun transformedToOriginal(offset: Int): Int =
                (offset - (if (offset > 2) 1 else 0)).coerceIn(0, digitos.length)
        }
        return TransformedText(AnnotatedString(formateado), mapeo)
    }
}
