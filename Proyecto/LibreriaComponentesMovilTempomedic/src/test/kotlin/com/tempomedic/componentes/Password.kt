package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent

/**
 * Pruebas unitarias para el componente visual [Password].
 *
 * Verifica el texto por defecto y la gestión del carácter de ocultación (`echoChar`),
 * los cambios de color según el estado del foco, la validación de longitud mínima
 * y ausencia de espacios, el marcado visual de errores y la notificación de cambios.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class PasswordTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoPassword: Password

    /** Color de fondo por defecto esperado. */
    private val colorFondo = Color(186, 209, 217)

    /** Color de fondo esperado cuando hay un error de validación. */
    private val colorError = Color(255, 204, 204)

    /**
     * Inicializa una instancia limpia de [Password] antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoPassword = Password()
    }

    /**
     * Simula la ganancia de foco sobre el componente.
     */
    private fun simularGanarFoco() {
        val evento = FocusEvent(campoPassword, FocusEvent.FOCUS_GAINED)
        campoPassword.focusListeners.forEach { it.focusGained(evento) }
    }

    /**
     * Simula la pérdida de foco sobre el componente para disparar la validación.
     */
    private fun simularPerderFoco() {
        val evento = FocusEvent(campoPassword, FocusEvent.FOCUS_LOST)
        campoPassword.focusListeners.forEach { it.focusLost(evento) }
    }

    /**
     * Comprueba que al instanciar el componente muestra el texto por defecto legible
     * (`echoChar == 0`), el color azul claro y [Password.passwordValidada] vacía.
     */
    @Test
    fun estadoInicial_muestraTextoPorDefectoSinOcultarYColorFondo() {
        assertEquals("Contraseña", String(campoPassword.password))
        assertEquals(0.toChar(), campoPassword.echoChar)
        assertEquals("", campoPassword.passwordValidada)
        assertEquals(colorFondo, campoPassword.background)
    }

    /**
     * Verifica que al ganar el foco por primera vez se limpia el placeholder,
     * se activa el carácter de ocultación `'•'` y el fondo cambia a blanco.
     */
    @Test
    fun focusGained_conTextoPorDefecto_limpiaCampoActivaEchoCharYCambiaFondoABlanco() {
        simularGanarFoco()

        assertEquals("", String(campoPassword.password))
        assertEquals('•', campoPassword.echoChar)
        assertEquals(Color.WHITE, campoPassword.background)
    }

    /**
     * Comprueba que al perder el foco dejando el campo vacío se restaura
     * el texto por defecto legible y el color de fondo normal.
     */
    @Test
    fun focusLost_campoVacio_restauraTextoPorDefecto() {
        simularGanarFoco()
        simularPerderFoco()

        assertEquals("Contraseña", String(campoPassword.password))
        assertEquals(0.toChar(), campoPassword.echoChar)
        assertEquals("", campoPassword.passwordValidada)
        assertEquals(colorFondo, campoPassword.background)
    }

    /**
     * Verifica que una contraseña con al menos 6 caracteres y sin espacios
     * se guarda en [Password.passwordValidada] y restaura el color de fondo normal.
     */
    @Test
    fun validarPassword_longitudMinimaSinEspacios_esValidaYGuardaValor() {
        simularGanarFoco()
        campoPassword.text = "Clave1" // Exactamente 6 caracteres
        simularPerderFoco()

        assertEquals("Clave1", campoPassword.passwordValidada)
        assertEquals(colorFondo, campoPassword.background)
        assertEquals('•', campoPassword.echoChar)
    }

    /**
     * Comprueba que una contraseña con menos de 6 caracteres marca el fondo en rojo
     * de error y conserva el texto escrito para que el usuario pueda corregirlo.
     */
    @Test
    fun validarPassword_menosDeSeisCaracteres_marcaErrorSinBorrarTexto() {
        simularGanarFoco()
        campoPassword.text = "12345"
        simularPerderFoco()

        assertEquals(colorError, campoPassword.background)
        assertEquals("12345", String(campoPassword.password))
    }

    /**
     * Verifica que una contraseña que contiene espacios en blanco (aunque tenga
     * 6 o más caracteres) es rechazada marcando el componente en rojo.
     */
    @Test
    fun validarPassword_conEspacios_marcaError() {
        simularGanarFoco()
        campoPassword.text = "clave segura"
        simularPerderFoco()

        assertEquals(colorError, campoPassword.background)
        assertEquals("clave segura", String(campoPassword.password))
    }

    /**
     * Comprueba que asignar directamente valores a [Password.passwordValidada]
     * actualiza el texto, el `echoChar` y dispara el evento de cambio de propiedad.
     */
    @Test
    fun propiedadPasswordValidada_asignacionDirecta_actualizaUIYNotificaPropertyChange() {
        var eventoRecibido = false
        var nuevoValor: Any? = null

        campoPassword.addPropertyChangeListener(Password.PROP_PASSWORD) { evt ->
            eventoRecibido = true
            nuevoValor = evt.newValue
        }

        campoPassword.passwordValidada = "Secreto2026"
        assertTrue(eventoRecibido)
        assertEquals("Secreto2026", nuevoValor)
        assertEquals("Secreto2026", String(campoPassword.password))
        assertEquals('•', campoPassword.echoChar)

        // Al asignar cadena vacía debe restaurar el placeholder legible
        campoPassword.passwordValidada = ""
        assertEquals("Contraseña", String(campoPassword.password))
        assertEquals(0.toChar(), campoPassword.echoChar)
    }
}