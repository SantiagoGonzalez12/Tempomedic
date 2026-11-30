package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent

/**
 * Pruebas unitarias para el componente visual [Hora].
 *
 * Verifica el placeholder inicial (`--:--`), el filtrado y autoformateo con dos puntos (`HH:mm`),
 * la validación de rangos horarios (00:00 a 23:59), el marcado visual de errores
 * y la notificación de cambios de propiedad.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class HoraTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoHora: Hora

    /** Color de fondo por defecto esperado. */
    private val colorFondo = Color(186, 209, 217)

    /** Color de fondo esperado cuando hay un error de formato u hora inválida. */
    private val colorError = Color(255, 204, 204)

    /**
     * Inicializa una instancia limpia de [Hora] antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoHora = Hora()
    }

    /**
     * Simula la ganancia de foco sobre el componente.
     */
    private fun simularGanarFoco() {
        val evento = FocusEvent(campoHora, FocusEvent.FOCUS_GAINED)
        campoHora.focusListeners.forEach { it.focusGained(evento) }
    }

    /**
     * Simula la pérdida de foco sobre el componente para disparar la validación.
     */
    private fun simularPerderFoco() {
        val evento = FocusEvent(campoHora, FocusEvent.FOCUS_LOST)
        campoHora.focusListeners.forEach { it.focusLost(evento) }
    }

    /**
     * Comprueba que al instanciar el componente muestra el texto por defecto,
     * el color azul claro y la propiedad [Hora.hora] vacía.
     */
    @Test
    fun estadoInicial_muestraTextoPorDefectoYColorFondo() {
        assertEquals("--:--", campoHora.text)
        assertEquals("", campoHora.hora)
        assertEquals(colorFondo, campoHora.background)
    }

    /**
     * Verifica que al ganar el foco por primera vez se limpia el placeholder
     * y el fondo cambia a blanco.
     */
    @Test
    fun focusGained_conTextoPorDefecto_limpiaCampoYCambiaFondoABlanco() {
        simularGanarFoco()

        assertEquals("", campoHora.text)
        assertEquals(Color.WHITE, campoHora.background)
    }

    /**
     * Comprueba que al escribir los dígitos consecutivos el filtro inserta
     * automáticamente los dos puntos tras las dos primeras cifras.
     */
    @Test
    fun documentFilter_alEscribirDigitos_autoformateaConDosPuntos() {
        simularGanarFoco()
        val doc = campoHora.document

        doc.insertString(0, "1", null)
        doc.insertString(doc.length, "4", null)
        assertEquals("14:", campoHora.text)

        doc.insertString(doc.length, "3", null)
        doc.insertString(doc.length, "5", null)
        assertEquals("14:35", campoHora.text)
    }

    /**
     * Verifica que el filtro rechaza letras u otros símbolos no permitidos y
     * no permite superar la longitud máxima de 5 caracteres.
     */
    @Test
    fun documentFilter_rechazaLetrasYLimitaA5Caracteres() {
        simularGanarFoco()
        val doc = campoHora.document

        doc.insertString(0, "ab", null)
        assertEquals("", campoHora.text)

        doc.insertString(0, "09:15", null)
        assertEquals("09:15", campoHora.text)

        // Intentar añadir más dígitos más allá de los 5 caracteres
        doc.insertString(doc.length, "9", null)
        assertEquals("09:15", campoHora.text)
    }

    /**
     * Comprueba que al perder el foco dejando el campo vacío o con `--:--`
     * se restaura el placeholder y el color de fondo normal.
     */
    @Test
    fun focusLost_campoVacioOPlaceholder_restauraTextoPorDefecto() {
        simularGanarFoco()
        simularPerderFoco()

        assertEquals("--:--", campoHora.text)
        assertEquals("", campoHora.hora)
        assertEquals(colorFondo, campoHora.background)
    }

    /**
     * Verifica que horas válidas (incluyendo límites `00:00`, `23:59` y horas de un dígito)
     * se almacenan correctamente y restauran el color de fondo normal.
     */
    @Test
    fun validarYFormatear_horasValidasYLimites_guardaHoraYRestauraColorFondo() {
        simularGanarFoco()
        campoHora.text = "00:00"
        simularPerderFoco()
        assertEquals("00:00", campoHora.hora)
        assertEquals(colorFondo, campoHora.background)

        simularGanarFoco()
        campoHora.text = "23:59"
        simularPerderFoco()
        assertEquals("23:59", campoHora.hora)
        assertEquals(colorFondo, campoHora.background)

        simularGanarFoco()
        campoHora.text = "8:05"
        simularPerderFoco()
        assertEquals("08:05", campoHora.hora)
        assertEquals("08:05", campoHora.text)
        assertEquals(colorFondo, campoHora.background)
    }

    /**
     * Comprueba que horas fuera de rango (24:00, 12:60) o con formato incompleto
     * marcan error visual y limpian la propiedad [Hora.hora].
     */
    @Test
    fun validarYFormatear_horasInvalidas_marcaErrorYLimpiaPropiedad() {
        val horasInvalidas = listOf("24:00", "12:60", "99:99", "12:")

        for (invalida in horasInvalidas) {
            simularGanarFoco()
            campoHora.text = invalida
            simularPerderFoco()

            assertEquals("", campoHora.hora)
            assertEquals(colorError, campoHora.background)
        }
    }

    /**
     * Verifica que asignar la hora mediante [Hora.hora] actualiza la vista
     * y dispara `PropertyChangeListener`.
     */
    @Test
    fun propiedadHora_alAsignarse_actualizaVistaYNotificaCambio() {
        var notificado = false

        campoHora.addPropertyChangeListener(Hora.PROP_HORA) {
            notificado = true
        }

        campoHora.hora = "18:30"

        assertTrue(notificado)
        assertEquals("18:30", campoHora.text)
        assertEquals(colorFondo, campoHora.background)
    }
}