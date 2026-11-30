package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent

/**
 * Pruebas unitarias para el componente visual [Fecha].
 *
 * Verifica el placeholder inicial, el filtrado y autoformateo con barras (`dd/mm/aaaa`),
 * la validación estricta de fechas de calendario y rango de años (1900-2100),
 * el marcado visual de errores y la notificación de cambios de propiedad.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class FechaTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoFecha: Fecha

    /** Color de fondo por defecto esperado. */
    private val colorFondo = Color(186, 209, 217)

    /** Color de fondo esperado cuando hay un error de formato o fecha inválida. */
    private val colorError = Color(255, 204, 204)

    /**
     * Inicializa una instancia limpia de [Fecha] antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoFecha = Fecha()
    }

    /**
     * Simula la ganancia de foco sobre el componente.
     */
    private fun simularGanarFoco() {
        val evento = FocusEvent(campoFecha, FocusEvent.FOCUS_GAINED)
        campoFecha.focusListeners.forEach { it.focusGained(evento) }
    }

    /**
     * Simula la pérdida de foco sobre el componente para disparar la validación.
     */
    private fun simularPerderFoco() {
        val evento = FocusEvent(campoFecha, FocusEvent.FOCUS_LOST)
        campoFecha.focusListeners.forEach { it.focusLost(evento) }
    }

    /**
     * Comprueba que al instanciar el componente muestra el texto por defecto,
     * el color azul claro y la propiedad [Fecha.fecha] vacía.
     */
    @Test
    fun estadoInicial_muestraTextoPorDefectoYColorFondo() {
        assertEquals("dd/mm/aaaa", campoFecha.text)
        assertEquals("", campoFecha.fecha)
        assertEquals(colorFondo, campoFecha.background)
    }

    /**
     * Verifica que al ganar el foco por primera vez se limpia el placeholder
     * y el fondo cambia a blanco.
     */
    @Test
    fun focusGained_conTextoPorDefecto_limpiaCampoYCambiaFondoABlanco() {
        simularGanarFoco()

        assertEquals("", campoFecha.text)
        assertEquals(Color.WHITE, campoFecha.background)
    }

    /**
     * Comprueba que al escribir los dígitos consecutivos el filtro inserta
     * automáticamente las barras separadoras tras el día y el mes.
     */
    @Test
    fun documentFilter_alEscribirDigitos_autoformateaConBarras() {
        simularGanarFoco()
        val doc = campoFecha.document

        doc.insertString(0, "2", null)
        doc.insertString(doc.length, "8", null)
        assertEquals("28/", campoFecha.text)

        doc.insertString(doc.length, "1", null)
        doc.insertString(doc.length, "1", null)
        assertEquals("28/11/", campoFecha.text)

        doc.insertString(doc.length, "2026", null)
        assertEquals("28/11/2026", campoFecha.text)
    }

    /**
     * Verifica que el filtro rechaza letras u otros símbolos no permitidos y
     * no permite superar la longitud máxima de 10 caracteres.
     */
    @Test
    fun documentFilter_rechazaLetrasYLimitaA10Caracteres() {
        simularGanarFoco()
        val doc = campoFecha.document

        doc.insertString(0, "abc", null)
        assertEquals("", campoFecha.text)

        doc.insertString(0, "15/08/2026", null)
        assertEquals("15/08/2026", campoFecha.text)

        // Intentar añadir más dígitos más allá de los 10 caracteres
        doc.insertString(doc.length, "99", null)
        assertEquals("15/08/2026", campoFecha.text)
    }

    /**
     * Comprueba que una fecha válida y dentro del rango permitido (1900-2100)
     * se guarda en la propiedad y restaura el color de fondo normal.
     */
    @Test
    fun validarFecha_fechaValida_guardaPropiedadYRestauraFondo() {
        simularGanarFoco()
        campoFecha.text = "29/02/2024" // Año bisiesto válido
        simularPerderFoco()

        assertEquals("29/02/2024", campoFecha.fecha)
        assertEquals(colorFondo, campoFecha.background)
    }

    /**
     * Verifica que fechas inexistentes en el calendario (31 de febrero, 29 de febrero
     * en año no bisiesto) o fuera del rango de años marcan error visual y limpian la propiedad.
     */
    @Test
    fun validarFecha_fechasInvalidasOFueraDeRango_marcaErrorYLimpiaPropiedad() {
        val fechasInvalidas = listOf("31/02/2026", "29/02/2026", "32/01/2026", "10/13/2026", "10/05/1899", "10/05/2101")

        for (invalida in fechasInvalidas) {
            simularGanarFoco()
            campoFecha.text = invalida
            simularPerderFoco()

            assertEquals("", campoFecha.fecha)
            assertEquals(colorError, campoFecha.background)
        }
    }

    /**
     * Comprueba que asignar la fecha mediante [Fecha.fecha] actualiza la vista
     * y dispara el evento `PropertyChangeListener`.
     */
    @Test
    fun propiedadFecha_alAsignarse_actualizaVistaYNotificaCambio() {
        var notificado = false

        campoFecha.addPropertyChangeListener(Fecha.PROP_FECHA) {
            notificado = true
        }

        campoFecha.fecha = "01/01/2026"

        assertTrue(notificado)
        assertEquals("01/01/2026", campoFecha.text)
        assertEquals(colorFondo, campoFecha.background)
    }
}