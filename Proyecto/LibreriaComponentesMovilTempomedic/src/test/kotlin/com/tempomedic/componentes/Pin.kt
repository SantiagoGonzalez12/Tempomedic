package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent
import java.awt.event.KeyEvent
import javax.swing.JTextField

/**
 * Pruebas unitarias para el componente visual [Pin].
 *
 * Verifica la inicialización de las 4 cajas de entrada numérica, el filtrado
 * de caracteres no numéricos, el reemplazo de dígitos existentes, la reconstrucción
 * automática del código PIN, los cambios visuales de foco y la notificación de cambios.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class PinTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoPin: Pin

    /** Lista auxiliar con las 4 cajas de texto internas del panel. */
    private lateinit var cajas: List<JTextField>

    /** Color de fondo por defecto esperado en cada caja. */
    private val colorFondo = Color(186, 209, 217)

    /**
     * Inicializa una instancia limpia de [Pin] y obtiene sus 4 cajas hijas
     * antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoPin = Pin()
        cajas = campoPin.components.filterIsInstance<JTextField>()
    }

    /**
     * Simula el evento `keyTyped` en una de las cajas y devuelve el evento
     * para comprobar si fue consumido.
     */
    private fun simularKeyTyped(caja: JTextField, caracter: Char): KeyEvent {
        val evento = KeyEvent(
            caja,
            KeyEvent.KEY_TYPED,
            System.currentTimeMillis(),
            0,
            KeyEvent.VK_UNDEFINED,
            caracter
        )
        caja.keyListeners.forEach { it.keyTyped(evento) }
        return evento
    }

    /**
     * Simula el evento `keyReleased` en una de las cajas para disparar
     * la reconstrucción del PIN y el salto de foco.
     */
    private fun simularKeyReleased(caja: JTextField, keyCode: Int, caracter: Char) {
        val evento = KeyEvent(
            caja,
            KeyEvent.KEY_RELEASED,
            System.currentTimeMillis(),
            0,
            keyCode,
            caracter
        )
        caja.keyListeners.forEach { it.keyReleased(evento) }
    }

    /**
     * Comprueba que al instanciar el componente se crean 4 cajas vacías,
     * con el color de fondo por defecto y la propiedad [Pin.pin] vacía.
     */
    @Test
    fun estadoInicial_creaCuatroCajasVaciasYPinVacio() {
        assertEquals(4, cajas.size)
        assertEquals("", campoPin.pin)
        assertFalse(campoPin.isOpaque)

        cajas.forEach { caja ->
            assertEquals("", caja.text)
            assertEquals(colorFondo, caja.background)
        }