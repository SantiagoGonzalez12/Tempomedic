package com.tempomedic.movil.ui.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tempomedic.movil.componentes.BotonPrincipal
import com.tempomedic.movil.componentes.CabeceraAcceso
import com.tempomedic.movil.componentes.CampoCorreo
import com.tempomedic.movil.componentes.CampoPassword
import com.tempomedic.movil.componentes.CampoPin
import com.tempomedic.movil.componentes.CampoVerificarPassword
import com.tempomedic.movil.componentes.Enlace
import com.tempomedic.movil.componentes.Validadores
import com.tempomedic.movil.ui.tema.ColoresTempomedic

/** Columna con scroll, márgenes de los bocetos y hueco para el teclado. */
@Composable
fun PantallaDesplazable(
    centrada: Boolean = false,
    contenido: @Composable ColumnScope.() -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = if (centrada) Alignment.CenterHorizontally else Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(14.dp),
        content = contenido
    )
}

@Composable
private fun Descripcion(texto: String) {
    Text(texto, style = MaterialTheme.typography.bodyLarge, fontSize = 18.sp, modifier = Modifier.fillMaxWidth())
}

/** Recuadro de mensaje (rojo para errores, verde para confirmaciones). */
@Composable
fun Mensaje(texto: String, exito: Boolean) {
    val color = if (exito) ColoresTempomedic.Tomada else MaterialTheme.colorScheme.error
    Surface(
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, color),
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(16.dp)) {
            if (exito) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = color)
                Spacer(Modifier.width(8.dp))
            }
            Text(texto, color = color, fontWeight = FontWeight.Bold)
        }
    }
}

// ------------------------------------------------------- 01. Crear cuenta

@Composable
fun PantallaCrearCuenta(
    onCrear: (correo: String, password: String) -> Unit,
    onIrAIniciarSesion: () -> Unit
) {
    var correo by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var repetir by rememberSaveable { mutableStateOf("") }
    var intentado by rememberSaveable { mutableStateOf(false) }

    // Los tres componentes se combinan: la contraseña alimenta la verificación
    fun enviar() {
        intentado = true
        val valido = Validadores.esCorreoValido(correo) &&
            Validadores.esPasswordValida(password) &&
            Validadores.coincidenPasswords(password, repetir)
        if (valido) onCrear(correo.trim(), password)
    }

    PantallaDesplazable(centrada = true) {
        CabeceraAcceso("Tempomedic")
        Descripcion("Crea tu cuenta para guardar tu medicación y tus citas.")
        CampoCorreo(correo, { correo = it }, mostrarErrores = intentado)
        CampoPassword(password, { password = it }, mostrarErrores = intentado)
        CampoVerificarPassword(
            valor = repetir,
            onValorChange = { repetir = it },
            passwordOriginal = password,
            mostrarErrores = intentado,
            onIme = { enviar() }
        )
        BotonPrincipal("Crear cuenta", { enviar() })
        Enlace("¿Ya tienes cuenta? Inicia sesión", onIrAIniciarSesion)
        Text(
            "Tus datos de salud son privados. Después podrás activar un PIN en Ajustes.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}

// ----------------------------------------------------- 02. Iniciar sesión

@Composable
fun PantallaIniciarSesion(
    onIniciar: (correo: String, password: String) -> String?,
    onOlvidada: () -> Unit,
    onCrearCuenta: () -> Unit
) {
    var correo by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var intentado by rememberSaveable { mutableStateOf(false) }
    var error by rememberSaveable { mutableStateOf<String?>(null) }

    fun enviar() {
        intentado = true
        error = null
        if (Validadores.esCorreoValido(correo) && Validadores.esPasswordValida(password)) {
            error = onIniciar(correo.trim(), password)
        }
    }

    PantallaDesplazable(centrada = true) {
        CabeceraAcceso("Tempomedic")
        Descripcion("Entra con tu correo y tu contraseña.")
        CampoCorreo(correo, { correo = it; error = null }, mostrarErrores = intentado)
        CampoPassword(
            password, { password = it; error = null },
            mostrarErrores = intentado,
            imeAction = ImeAction.Done,
            onIme = { enviar() }
        )
        error?.let { Mensaje(it, exito = false) }
        BotonPrincipal("Iniciar sesión", { enviar() })
        Enlace("¿Olvidaste tu contraseña?", onOlvidada)
        Enlace("Crear cuenta", onCrearCuenta)
    }
}

// ----------------------------------------------- 03. Recuperar contraseña

@Composable
fun PantallaRecuperarContrasena(onVolver: () -> Unit) {
    var correo by rememberSaveable { mutableStateOf("") }
    var intentado by rememberSaveable { mutableStateOf(false) }
    var enviado by rememberSaveable { mutableStateOf(false) }

    fun enviar() {
        intentado = true
        enviado = Validadores.esCorreoValido(correo)
    }

    PantallaDesplazable(centrada = true) {
        CabeceraAcceso("Recuperar acceso")
        Descripcion("Escribe tu correo y te enviaremos instrucciones.")
        CampoCorreo(
            correo, { correo = it; enviado = false },
            mostrarErrores = intentado,
            imeAction = ImeAction.Done,
            onIme = { enviar() }
        )
        BotonPrincipal("Enviar instrucciones", { enviar() })
        if (enviado) {
            Mensaje("Te hemos enviado un correo con las instrucciones para restablecer tu contraseña.", exito = true)
        }
        Enlace("Volver a iniciar sesión", onVolver)
    }
}

// ----------------------------------------------------- 04. Bloqueo por PIN

@Composable
fun PantallaBloqueoPin(
    onComprobar: (String) -> Boolean,
    onOlvidado: () -> Unit,
    biometriaDisponible: Boolean,
    onUsarBiometria: () -> Unit
) {
    var pin by rememberSaveable { mutableStateOf("") }
    var incorrecto by rememberSaveable { mutableStateOf(false) }

    fun comprobar(valor: String) {
        if (!Validadores.esPinCompleto(valor)) return
        if (!onComprobar(valor)) {
            incorrecto = true
            pin = ""
        }
    }

    PantallaDesplazable(centrada = true) {
        CabeceraAcceso("Introduce tu PIN")
        Text("PIN de 4 dígitos", style = MaterialTheme.typography.bodyLarge, fontSize = 18.sp)
        CampoPin(
            valor = pin,
            onValorChange = { pin = it; if (it.isNotEmpty()) incorrecto = false },
            error = incorrecto,
            autoFoco = true,
            onCompleto = { comprobar(it) } // al escribir el 4.º dígito se comprueba solo
        )
        if (incorrecto) Mensaje("PIN incorrecto. Inténtalo de nuevo.", exito = false)
        BotonPrincipal("Desbloquear", { comprobar(pin) }, habilitado = Validadores.esPinCompleto(pin))
        Enlace("¿Olvidaste el PIN? Inicia sesión con tu contraseña", onOlvidado)
        if (biometriaDisponible) Enlace("Usar Biometría", onUsarBiometria)
    }
}

// ----------------------------------------------- 04.5. Bloqueo biométrico

@Composable
fun PantallaBloqueoBiometria(onDesbloquear: () -> Unit, onUsarPin: () -> Unit) {
    PantallaDesplazable(centrada = true) {
        CabeceraAcceso("Desbloquear por Biometría")
        Spacer(Modifier.height(8.dp))
        Box(
            Modifier
                .size(150.dp)
                .shadow(16.dp, RoundedCornerShape(40.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(40.dp))
                .border(0.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(40.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Filled.Face,
                contentDescription = "Reconocimiento biométrico",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(80.dp)
            )
        }
        Spacer(Modifier.height(8.dp))
        BotonPrincipal("Desbloquear", onDesbloquear)
        Enlace("Usar PIN", onUsarPin)
    }
}
