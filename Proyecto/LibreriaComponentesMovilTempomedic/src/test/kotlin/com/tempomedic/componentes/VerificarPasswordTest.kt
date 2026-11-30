package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent

/**
 * Pruebas unitarias para el componente visual [VerificarPassword].
 *
 * Verifica el texto por defecto y el carácter de ocultación (`echoChar`),
 * los cambios de color según el foco, la comparación en tiempo real mediante
 * `DocumentListener`, la re-verificación al modificar [VerificarPassword.passwordOriginal]
 * y la notificación de eventos de cambio de propiedad.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class VerificarPasswordTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoVerificar: VerificarPassword

    /** Color de fondo por defecto esperado. */
    private val colorFondo = Color(186, 209, 217)

    /** Color de fondo esperado cuando las contraseñas no coinciden. */
    private val colorError = Color(255, 204, 204)

    /**
     * Inicializa una instancia limpia de [VerificarPassword] antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoVerificar = VerificarPassword()
    }

    /**
     * Simula la ganancia de foco sobre el componente.
     */
    private fun simularGanarFoco() {
        val evento = FocusEvent(campoVerificar, FocusEvent.FOCUS_GAINED)
        campoVerificar.focusListeners.forEach { it.focusGained(evento) }
    }

    /**
     * Simula la pérdida de foco sobre el componente.
     */
    private fun simularPerderFoco() {
        val evento = FocusEvent(campoVerificar, FocusEvent.FOCUS_LOST)
        campoVerificar.focusListeners.forEach { it.focusLost(evento) }
    }

    /**
     * Comprueba que al instanciar el componente muestra el texto por defecto legible,
     * el color azul claro, `passwordOriginal` vacía y `verificacionCorrecta` en `false`.
     */
    @Test
    fun estadoInicial_muestraTextoPorDefectoYVerificacionFalsa() {
        assertEquals("Repetir contraseña", String(campoVerificar.password))
        assertEquals(0.toChar(), campoVerificar.echoChar)
        assertEquals("", campoVerificar.passwordOriginal)
        assertFalse(campoVerificar.verificacionCorrecta)
        assertEquals(colorFondo, campoVerificar.background)
    }

    /**
     * Verifica que al ganar el foco por primera vez se limpia el placeholder,
     * se activa el carácter de ocultación `'•'` y el fondo cambia a blanco.
     */
    @Test
    fun focusGained_conTextoPorDefecto_limpiaCampoActivaEchoCharYCambiaFondoABlanco() {
        simularGanarFoco()

        assertEquals("", String(campoVerificar.password))
        assertEquals('•', campoVerificar.echoChar)
        assertEquals(Color.WHITE, campoVerificar.background)
    }

    /**
     * Comprueba que al escribir en tiempo real un texto que coincide con
     * [VerificarPassword.passwordOriginal], `verificacionCorrecta` pasa a `true`
     * y el fondo se mantiene en el color normal.
     */
    @Test
    fun documentListener_contrasenasCoinciden_activaVerificacionYColorFondo() {
        campoVerificar.passwordOriginal = "ClaveSegura2026"
        simularGanarFoco()

        campoVerificar.text = "ClaveSegura2026"

        assertTrue(campoVerificar.verificacionCorrecta)
        assertEquals(colorFondo, campoVerificar.background)
    }

    /**
     * Verifica que mientras el texto introducido no coincida con la contraseña original,
     * `verificacionCorrecta` es `false` y el campo se marca en rojo de error.
     */
    @Test
    fun documentListener_contrasenasNoCoinciden_marcaErrorYVerificacionFalsa() {
        campoVerificar.passwordOriginal = "ClaveSegura2026"
        simularGanarFoco()

        campoVerificar.text = "ClaveIncorrecta"

        assertFalse(campoVerificar.verificacionCorrecta)
        assertEquals(colorError, campoVerificar.background)
    }

    /**
     * Comprueba que si ambas cadenas están vacías no se considera una verificación válida.
     */
    @Test
    fun checkMatch_conPasswordOriginalVacia_noValidaComoCorrecta() {
        campoVerificar.passwordOriginal = ""
        simularGanarFoco()
        campoVerificar.text = "algo"

        assertFalse(campoVerificar.verificacionCorrecta)
        assertEquals(colorError, campoVerificar.background)
    }

    /**
     * Verifica que si el usuario ya escribió una contraseña y posteriormente cambia
     * [VerificarPassword.passwordOriginal], el componente re-evalúa la coincidencia
     * automáticamente.
     */
    @Test
    fun passwordOriginal_alCambiarValor_reverificaCoincidenciaEnTiempoReal() {
        campoVerificar.passwordOriginal = "Inicial123"
        simularGanarFoco()
        campoVerificar.text = "Nueva456"

        assertFalse(campoVerificar.verificacionCorrecta)
        assertEquals(colorError, campoVerificar.background)

        // Al actualizar la original para que coincida, debe pasar a válida al instante
        campoVerificar.passwordOriginal = "Nueva456"

        assertTrue(campoVerificar.verificacionCorrecta)
        assertEquals(colorFondo, campoVerificar.background)
    }

    /**
     * Comprueba que al perder el foco dejando el campo vacío se restaura el placeholder
     * legible, se reinicia la verificación a `false` y vuelve el color de fondo normal.
     */
    @Test
    fun focusLost_campoVacio_restauraTextoPorDefectoYVerificacionFalsa() {
        campoVerificar.passwordOriginal = "Clave123"
        simularGanarFoco()
        campoVerificar.text = "Clave123"
        assertTrue(campoVerificar.verificacionCorrecta)

        campoVerificar.text = ""
        simularPerderFoco()

        assertEquals("Repetir contraseña", String(campoVerificar.password))
        assertEquals(0.toChar(), campoVerificar.echoChar)
        assertFalse(campoVerificar.verificacionCorrecta)
        assertEquals(colorFondo, campoVerificar.background)
    }

    /**
     * Verifica que se disparan los eventos `PropertyChange` tanto para
     * [VerificarPassword.PROP_PASSWORD_ORIGINAL] como para [VerificarPassword.PROP_VERIFICACION].
     */
    @Test
    fun propertyChangeListeners_notificanCambiosDePropiedades() {
        var notificadoOriginal = false
        var notificadoVerificacion = false

        campoVerificar.addPropertyChangeListener(VerificarPassword.PROP_PASSWORD_ORIGINAL) {
            notificadoOriginal = true
        }
        campoVerificar.addPropertyChangeListener(VerificarPassword.PROP_VERIFICACION) {
            notificadoVerificacion = true
        }

        campoVerificar.passwordOriginal = "Secreta99"
        simularGanarFoco()
        campoVerificar.text = "Secreta99"

        assertTrue(notificadoOriginal)
        assertTrue(notificadoVerificacion)
    }
}