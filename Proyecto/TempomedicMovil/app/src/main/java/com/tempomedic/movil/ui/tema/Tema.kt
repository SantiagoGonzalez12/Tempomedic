package com.tempomedic.movil.ui.tema

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

/** Paleta de los bocetos (la misma que usan los componentes de escritorio). */
object ColoresTempomedic {
    val Azul = Color(0xFF3B6A76)
    val AzulClaro = Color(0xFFBAD1D9)
    val FondoError = Color(0xFFFFCCCC)
    val Enlace = Color(0xFF0088FF)
    val Pendiente = Color(0xFFF5821F)
    val Tomada = Color(0xFF2EAD4B)
    val Pospuesta = Color(0xFF2196F3)
    val Omitida = Color(0xFFF44336)
    val Peligro = Color(0xFFF03A3A)
}

private val EsquemaClaro = lightColorScheme(
    primary = ColoresTempomedic.Azul,
    onPrimary = Color.White,
    secondary = ColoresTempomedic.Azul,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    // Fondo de campos y tarjetas (azul claro de los bocetos)
    surfaceVariant = ColoresTempomedic.AzulClaro,
    onSurfaceVariant = Color.Black,
    error = Color(0xFFC62828),
    errorContainer = ColoresTempomedic.FondoError,
    onErrorContainer = Color.Black,
    outline = Color.Black
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFF8CC3D1),
    onPrimary = Color(0xFF0E2A31),
    secondary = Color(0xFF8CC3D1),
    background = Color(0xFF111A1D),
    onBackground = Color(0xFFE6EEF0),
    surface = Color(0xFF111A1D),
    onSurface = Color(0xFFE6EEF0),
    surfaceVariant = Color(0xFF2A4047),
    onSurfaceVariant = Color(0xFFE6EEF0),
    error = Color(0xFFFF8A80),
    errorContainer = Color(0xFF5C2B2B),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFFB8C9CE)
)

/**
 * Tema de la app. Aplica el tema claro/oscuro y el tamaño de texto elegidos
 * en Ajustes (la escala se suma a la que tenga configurada el sistema).
 */
@Composable
fun TempomedicTema(
    oscuro: Boolean,
    escalaTexto: Float,
    content: @Composable () -> Unit
) {
    val densidad = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(densidad.density, densidad.fontScale * escalaTexto)
    ) {
        MaterialTheme(
            colorScheme = if (oscuro) EsquemaOscuro else EsquemaClaro,
            typography = Typography(),
            content = content
        )
    }
}
