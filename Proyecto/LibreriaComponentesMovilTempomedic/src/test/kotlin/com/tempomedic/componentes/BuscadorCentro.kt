package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import javax.swing.JList
import javax.swing.JScrollPane
import javax.swing.JTextField

/**
 * Pruebas unitarias para el componente visual [BuscadorCentro].
 *
 * Verifica la carga inicial de centros médicos, el filtrado en tiempo real,
 * la selección desde la lista o mediante propiedad, la notificación de eventos
 * y la incorporación dinámica de nuevos centros.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class BuscadorCentroTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var buscador: BuscadorCentro

    /** Referencia al campo de texto interno para simular la escritura. */
    private lateinit var txtBusqueda: JTextField

    /** Referencia a la lista visual interna para comprobar los resultados. */
    private lateinit var listaCentros: JList<String>

    /**
     * Inicializa una instancia limpia de [BuscadorCentro] y obtiene sus
     * subcomponentes internos antes de ejecutar cada prueba.
     */
    @Before
    fun setUp() {
        buscador = BuscadorCentro()
        txtBusqueda = buscador.components.filterIsInstance<JTextField>().first()
        val scrollPane = buscador.components.filterIsInstance<JScrollPane>().first()
        @Suppress("UNCHECKED_CAST")
        listaCentros = scrollPane.viewport.view as JList<String>
    }

    /**
     * Comprueba que al instanciar el componente se cargan los 8 centros por defecto
     * y la selección inicial está vacía.
     */
    @Test
    fun estadoInicial_cargaOchoCentrosPorDefectoYSeleccionVacia() {
        assertEquals("", buscador.centroSeleccionado)
        assertEquals(8, listaCentros.model.size)
        assertEquals("Hospital Virgen del Rocío", listaCentros.model.getElementAt(0))
    }

    /**
     * Verifica que el filtrado en tiempo real distingue coincidencias parciales
     * sin importar mayúsculas o minúsculas.
     */
    @Test
    fun filtrarLista_porNombreParcial_ignoraMayusculasYReduceResultados() {
        txtBusqueda.text = "quirónsalud"

        assertEquals(2, listaCentros.model.size)
        assertEquals("Hospital Quirónsalud Sagrado Cora", listaCentros.model.getElementAt(0))
        assertEquals("Hospital Quirónsalud Infanta Luisa", listaCentros.model.getElementAt(1))
    }

    /**
     * Comprueba que cuando el filtrado deja un único resultado en la lista,
     * este queda seleccionado automáticamente.
     */
    @Test
    fun filtrarLista_coincidenciaUnica_autoseleccionaElElemento() {
        txtBusqueda.text = "Macarena"

        assertEquals(1, listaCentros.model.size)
        assertEquals("Hospital Virgen Macarena", listaCentros.model.getElementAt(0))
        assertEquals(0, listaCentros.selectedIndex)
    }

    /**
     * Verifica que al introducir un texto sin coincidencias la lista queda vacía.
     */
    @Test
    fun filtrarLista_sinCoincidencias_dejaLaListaVacia() {
        txtBusqueda.text = "Centro Inexistente XYZ"

        assertEquals(0, listaCentros.model.size)
    }

    /**
     * Comprueba que al borrar el texto del buscador se restauran todos los
     * centros disponibles por defecto.
     */
    @Test
    fun filtrarLista_alBorrarTexto_restauraTodosLosCentrosPorDefecto() {
        txtBusqueda.text = "Macarena"
        assertEquals(1, listaCentros.model.size)

        txtBusqueda.text = ""
        assertEquals(8, listaCentros.model.size)
    }

    /**
     * Verifica que al seleccionar un centro en la lista visual se actualizan
     * tanto la propiedad [BuscadorCentro.centroSeleccionado] como el campo de texto.
     */
    @Test
    fun seleccionarElementoEnLista_actualizaPropiedadYCampoTexto() {
        listaCentros.selectedIndex = 3 // "Hospital San Juan de Dios"

        assertEquals("Hospital San Juan de Dios", buscador.centroSeleccionado)
        assertEquals("Hospital San Juan de Dios", txtBusqueda.text)
    }

    /**
     * Comprueba que modificar [BuscadorCentro.centroSeleccionado] actualiza la interfaz
     * (incluyendo el borrado al asignar null) y dispara el evento de cambio de propiedad.
     */
    @Test
    fun centroSeleccionado_asignarValorYNull_actualizaUIYNotificaPropertyChange() {
        var eventoRecibido = false
        var nuevoValorEvento: Any? = "SIN_CAMBIOS"

        buscador.addPropertyChangeListener(BuscadorCentro.PROP_CENTRO_SELECCIONADO) { evt ->
            eventoRecibido = true
            nuevoValorEvento = evt.newValue
        }

        // Asignación de un centro válido
        buscador.centroSeleccionado = "Hospital San Lázaro"
        assertTrue(eventoRecibido)
        assertEquals("Hospital San Lázaro", nuevoValorEvento)
        assertEquals("Hospital San Lázaro", txtBusqueda.text)
        assertEquals("Hospital San Lázaro", listaCentros.selectedValue)

        // Asignación de null para limpiar la selección
        buscador.centroSeleccionado = null
        assertNull(buscador.centroSeleccionado)
        assertNull(nuevoValorEvento)
        assertEquals("", txtBusqueda.text)
        assertTrue(listaCentros.isSelectionEmpty)
    }

    /**
     * Verifica que [BuscadorCentro.agregarCentro] añade correctamente un centro
     * con nombre no vacío al final de la lista.
     */
    @Test
    fun agregarCentro_valido_loAnadeAlFinalDeLaLista() {
        val totalInicial = listaCentros.model.size

        buscador.agregarCentro("Hospital Universitario Virgen de Valme")

        assertEquals(totalInicial + 1, listaCentros.model.size)
        assertEquals(
            "Hospital Universitario Virgen de Valme",
            listaCentros.model.getElementAt(totalInicial)
        )
    }

    /**
     * Comprueba que [BuscadorCentro.agregarCentro] ignora cadenas vacías sin
     * alterar los elementos de la lista.
     */
    @Test
    fun agregarCentro_cadenaVacia_noAnadeNadaALaLista() {
        val totalInicial = listaCentros.model.size

        buscador.agregarCentro("")

        assertFalse(listaCentros.model.size > totalInicial)
        assertEquals(totalInicial, listaCentros.model.size)
    }
}