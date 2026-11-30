package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.BorderLayout
import java.awt.Color
import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JPanel

/**
 * Pruebas unitarias para el componente visual [Medicamento].
 *
 * Verifica la inicialización de la tarjeta de medicación, la actualización de textos
 * (`nombre`, `dosis`, `hora`), los cambios de color del indicador tipo semáforo,
 * las acciones de los botones internos y las notificaciones tanto por `PropertyChangeListener`
 * como mediante [Medicamento.onEstadoCambiadoListener].
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class MedicamentoTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var tarjetaMedicamento: Medicamento

    /** Colores esperados del indicador de estado (semáforo). */
    private val colorPendiente = Color(255, 193, 7)
    private val colorTomada = Color(76, 175, 80)
    private val colorPospuesta = Color(33, 150, 243)
    private val colorOmitida = Color(244, 67, 54)

    /**
     * Inicializa una instancia limpia de [Medicamento] antes de cada prueba.
     */
    @Before
    fun setUp() {
        tarjetaMedicamento = Medicamento()
    }

    /**
     * Obtiene el panel lateral izquierdo que actúa como indicador visual de estado.
     */
    private fun obtenerIndicadorEstado(): JPanel {
        val layout = tarjetaMedicamento.layout as BorderLayout
        return layout.getLayoutComponent(BorderLayout.WEST) as JPanel
    }

    /**
     * Obtiene las etiquetas de nombre y detalle ubicadas en el panel central.
     */
    private fun obtenerEtiquetas(): Pair<JLabel, JLabel> {
        val layout = tarjetaMedicamento.layout as BorderLayout
        val panelInfo = layout.getLayoutComponent(BorderLayout.CENTER) as JPanel
        val lblNombre = panelInfo.getComponent(0) as JLabel
        val lblDetalle = panelInfo.getComponent(1) as JLabel
        return lblNombre to lblDetalle
    }

    /**
     * Busca uno de los botones de acción por su texto visible.
     */
    private fun obtenerBoton(texto: String): JButton {
        val layout = tarjetaMedicamento.layout as BorderLayout
        val panelBotones = layout.getLayoutComponent(BorderLayout.EAST) as JPanel
        return panelBotones.components
            .filterIsInstance<JButton>()
            .first { it.text == texto }
    }

    /**
     * Comprueba que al instanciar el componente los valores por defecto, las etiquetas
     * y el color amarillo de estado pendiente están correctamente configurados.
     */
    @Test
    fun estadoInicial_configuraValoresPorDefectoYColorPendiente() {
        val (lblNombre, lblDetalle) = obtenerEtiquetas()
        val indicador = obtenerIndicadorEstado()

        assertEquals("", tarjetaMedicamento.idRegistroToma)
        assertEquals("Medicamento", tarjetaMedicamento.nombre)
        assertEquals("0 mg", tarjetaMedicamento.dosis)
        assertEquals("--:--", tarjetaMedicamento.hora)
        assertEquals(Medicamento.ESTADO_PENDIENTE, tarjetaMedicamento.estado)

        assertEquals("Medicamento", lblNombre.text)
        assertEquals("0 mg  •  --:--", lblDetalle.text)
        assertEquals(colorPendiente, indicador.background)
    }

    /**
     * Verifica que modificar `nombre`, `dosis` y `hora` actualiza las etiquetas visuales
     * de la tarjeta en tiempo real.
     */
    @Test
    fun propiedadesDatos_alModificarse_actualizanEtiquetasVisuales() {
        tarjetaMedicamento.nombre = "Ibuprofeno"
        tarjetaMedicamento.dosis = "600 mg"
        tarjetaMedicamento.hora = "08:30"

        val (lblNombre, lblDetalle) = obtenerEtiquetas()

        assertEquals("Ibuprofeno", lblNombre.text)
        assertEquals("600 mg  •  08:30", lblDetalle.text)
    }

    /**
     * Comprueba que pulsar cada uno de los botones de acción cambia [Medicamento.estado]
     * y actualiza el color del indicador semáforo correspondiente.
     */
    @Test
    fun botonesAccion_alPulsarse_cambianEstadoYColorSemaforo() {
        val indicador = obtenerIndicadorEstado()

        obtenerBoton("Tomada").doClick()
        assertEquals(Medicamento.ESTADO_TOMADA, tarjetaMedicamento.estado)
        assertEquals(colorTomada, indicador.background)

        obtenerBoton("Posponer").doClick()
        assertEquals(Medicamento.ESTADO_POSPUESTA, tarjetaMedicamento.estado)
        assertEquals(colorPospuesta, indicador.background)

        obtenerBoton("Omitir").doClick()
        assertEquals(Medicamento.ESTADO_OMITIDA, tarjetaMedicamento.estado)
        assertEquals(colorOmitida, indicador.background)
    }

    /**
     * Verifica que asignar un estado en minúsculas o desconocido se gestiona
     * correctamente (normalizando mayúsculas o volviendo al color pendiente).
     */
    @Test
    fun estado_enMinusculasODesconocido_actualizaColorCorrectamente() {
        val indicador = obtenerIndicadorEstado()

        tarjetaMedicamento.estado = "tomada"
        assertEquals(colorTomada, indicador.background)

        tarjetaMedicamento.estado = "DESCONOCIDO"
        assertEquals(colorPendiente, indicador.background)
    }

    /**
     * Comprueba que al cambiar el estado se invoca tanto [Medicamento.onEstadoCambiadoListener]
     * con el identificador de la toma como los `PropertyChangeListener` registrados.
     */
    @Test
    fun notificaciones_alCambiarEstado_disparaListenerExternoYPropertyChange() {
        var idRecibido = ""
        var estadoRecibidoListener = ""
        var propEstadoNotificada = false
        var propNombreNotificada = false

        tarjetaMedicamento.idRegistroToma = "uuid-toma-001"

        tarjetaMedicamento.onEstadoCambiadoListener = { id, nuevoEstado ->
            idRecibido = id
            estadoRecibidoListener = nuevoEstado
        }

        tarjetaMedicamento.addPropertyChangeListener(Medicamento.PROP_ESTADO) {
            propEstadoNotificada = true
        }
        tarjetaMedicamento.addPropertyChangeListener(Medicamento.PROP_NOMBRE) {
            propNombreNotificada = true
        }

        tarjetaMedicamento.nombre = "Paracetamol"
        obtenerBoton("Tomada").doClick()

        assertTrue(propNombreNotificada)
        assertTrue(propEstadoNotificada)
        assertEquals("uuid-toma-001", idRecibido)
        assertEquals(Medicamento.ESTADO_TOMADA, estadoRecibidoListener)
    }
}