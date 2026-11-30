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
    }

    /**
     * Verifica que el filtro `keyTyped` consume (rechaza) cualquier carácter
     * que no sea un dígito numérico y permite los dígitos del 0 al 9.
     */
    @Test
    fun keyTyped_rechazaCaracteresNoNumericosYPermiteDigitos() {
        val eventoLetra = simularKeyTyped(cajas[0], 'a')
        val eventoSimbolo = simularKeyTyped(cajas[0], '@')
        val eventoDigito = simularKeyTyped(cajas[0], '7')

        assertTrue(eventoLetra.isConsumed)
        assertTrue(eventoSimbolo.isConsumed)
        assertFalse(eventoDigito.isConsumed)
    }

    /**
     * Comprueba que al pulsar un nuevo dígito sobre una caja que ya contiene
     * una cifra, la caja la reemplaza limpiamente sin concatenar dos dígitos.
     */
    @Test
    fun keyTyped_conDigitoExistente_reemplazaElValorAnterior() {
        cajas[0].text = "3"
        simularKeyTyped(cajas[0], '9')

        assertEquals("", cajas[0].text)
    }

    /**
     * Verifica que al rellenar las 4 cajas con dígitos y disparar `keyReleased`,
     * la propiedad [Pin.pin] reconstruye el código completo de 4 cifras.
     */
    @Test
    fun keyReleased_alCompletarLasCuatroCajas_actualizaPropiedadPin() {
        val digitos = listOf('4', '8', '1', '5')

        digitos.forEachIndexed { indice, digito ->
            cajas[indice].text = digito.toString()
            simularKeyReleased(cajas[indice], KeyEvent.VK_0 + digito.digitToInt(), digito)
        }

        assertEquals("4815", campoPin.pin)
    }

    /**
     * Comprueba los cambios visuales de foco en las cajas: blanco al ganar el foco
     * y retorno al color azul claro al perderlo.
     */
    @Test
    fun focusListeners_cambiaColorAlGanarYPerderFoco() {
        val caja = cajas[1]

        val eventoGained = FocusEvent(caja, FocusEvent.FOCUS_GAINED)
        caja.focusListeners.forEach { it.focusGained(eventoGained) }
        assertEquals(Color.WHITE, caja.background)

        val eventoLost = FocusEvent(caja, FocusEvent.FOCUS_LOST)
        caja.focusListeners.forEach { it.focusLost(eventoLost) }
        assertEquals(colorFondo, caja.background)
    }

    /**
     * Verifica que asignar el código mediante [Pin.pin] distribuye los dígitos
     * en las 4 cajas (o las vacía si la cadena es vacía) y notifica el cambio.
     */
    @Test
    fun propiedadPin_alAsignarse_distribuyeDigitosYNotificaCambio() {
        var notificado = false

        campoPin.addPropertyChangeListener(Pin.PROP_PIN) {
            notificado = true
        }

        campoPin.pin = "9021"

        assertTrue(notificado)
        assertEquals("9", cajas[0].text)
        assertEquals("0", cajas[1].text)
        assertEquals("2", cajas[2].text)
        assertEquals("1", cajas[3].text)

        campoPin.pin = ""
        cajas.forEach { assertEquals("", it.text) }
    }
}