package com.tempomedic.componentes

import java.awt.BorderLayout
import java.awt.Color
import java.awt.Cursor
import java.awt.Dimension
import java.awt.FlowLayout
import java.awt.Font
import java.awt.GridLayout
import java.io.Serializable
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.SwingConstants

/**
 * Componente visual reutilizable que representa una tarjeta de medicación
 * con indicador de estado tipo semáforo y controles de acción desacoplados.
 *
 * @author Alba Durán Bernal
 * @version 1.1
 */
class Medicamento : JPanel(), Serializable {

    companion object {
        /** Constante para notificar cambios en el identificador de la toma. */
        const val PROP_ID_TOMA = "idRegistroToma"

        /** Constante para notificar cambios en el nombre del medicamento. */
        const val PROP_NOMBRE = "nombre"

        /** Constante para notificar cambios en la dosis. */
        const val PROP_DOSIS = "dosis"

        /** Constante para notificar cambios en la hora programada. */
        const val PROP_HORA = "hora"

        /** Constante para notificar cambios en el estado de la toma. */
        const val PROP_ESTADO = "estado"

        /** Estados posibles de la toma. */
        const val ESTADO_PENDIENTE = "PENDIENTE"
        const val ESTADO_TOMADA = "TOMADA"
        const val ESTADO_POSPUESTA = "POSPUESTA"
        const val ESTADO_OMITIDA = "OMITIDA"

        private val COLOR_FONDO = Color(235, 243, 246)
        private val COLOR_PENDIENTE = Color(255, 193, 7)
        private val COLOR_TOMADA = Color(76, 175, 80)
        private val COLOR_POSPUESTA = Color(33, 150, 243)
        private val COLOR_OMITIDA = Color(244, 67, 54)
    }

    private lateinit var indicadorEstado: JPanel
    private lateinit var lblNombre: JLabel
    private lateinit var lblDetalle: JLabel
    private lateinit var btnTomada: JButton
    private lateinit var btnPosponer: JButton
    private lateinit var btnOmitir: JButton

    /**
     * Listener desacoplado para notificar cambios de estado de la toma a capas externas.
     */
    var onEstadoCambiadoListener: ((idRegistroToma: String, nuevoEstado: String) -> Unit)? = null

    /**
     * Identificador único de la toma (normalmente cargado desde la BD)
     * que relaciona este componente con la fila correspondiente.
     *
     * @return el UUID de la toma o cadena vacía si no está asignado.
     */
    var idRegistroToma: String = ""
        set(value) {
            val anterior = field
            field = value
            firePropertyChange(PROP_ID_TOMA, anterior, field)
        }

    /** Nombre del medicamento mostrado en la tarjeta. */
    var nombre: String = "Medicamento"
        set(value) {
            val anterior = field
            field = value
            lblNombre.text = value
            firePropertyChange(PROP_NOMBRE, anterior, field)
        }

    /** Dosis del medicamento (ej. "600 mg"). */
    var dosis: String = "0 mg"
        set(value) {
            val anterior = field
            field = value
            actualizarDetalle()
            firePropertyChange(PROP_DOSIS, anterior, field)
        }

    /** Hora programada de la toma (ej. "08:00"). */
    var hora: String = "--:--"
        set(value) {
            val anterior = field
            field = value
            actualizarDetalle()
            firePropertyChange(PROP_HORA, anterior, field)
        }

    /** Estado actual de la toma (PENDIENTE, TOMADA, POSPUESTA, OMITIDA). */
    var estado: String = ESTADO_PENDIENTE
        set(value) {
            val anterior = field
            field = value
            actualizarColorEstado()
            firePropertyChange(PROP_ESTADO, anterior, field)
            onEstadoCambiadoListener?.invoke(idRegistroToma, field)
        }

    init {
        inicializarComponente()
        inicializarEventos()
    }

    /**
     * Configura la estructura gráfica y apariencia visual de la tarjeta.
     */
    private fun inicializarComponente() {
        layout = BorderLayout(12, 8)
        background = COLOR_FONDO
        border = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color(186, 209, 217), 2, true),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        )
        preferredSize = Dimension(420, 82)

        // Barra lateral indicadora de estado (semáforo)
        indicadorEstado = JPanel().apply {
            preferredSize = Dimension(10, 60)
            background = COLOR_PENDIENTE
        }
        add(indicadorEstado, BorderLayout.WEST)

        // Panel central con nombre, dosis y hora
        val panelInfo = JPanel(GridLayout(2, 1, 0, 2)).apply {
            isOpaque = false
        }

        lblNombre = JLabel(nombre).apply {
            font = Font("SansSerif", Font.BOLD, 16)
            foreground = Color.BLACK
            horizontalAlignment = SwingConstants.LEFT
        }

        lblDetalle = JLabel("$dosis  •  $hora").apply {
            font = Font("SansSerif", Font.PLAIN, 13)
            foreground = Color.DARK_GRAY
            horizontalAlignment = SwingConstants.LEFT
        }

        panelInfo.add(lblNombre)
        panelInfo.add(lblDetalle)
        add(panelInfo, BorderLayout.CENTER)

        // Panel derecho con botones de acción
        val panelBotones = JPanel(FlowLayout(FlowLayout.RIGHT, 6, 12)).apply {
            isOpaque = false
        }

        btnTomada = crearBotonAccion("Tomada", COLOR_TOMADA)
        btnPosponer = crearBotonAccion("Posponer", COLOR_POSPUESTA)
        btnOmitir = crearBotonAccion("Omitir", COLOR_OMITIDA)

        panelBotones.add(btnTomada)
        panelBotones.add(btnPosponer)
        panelBotones.add(btnOmitir)
        add(panelBotones, BorderLayout.EAST)
    }

    /**
     * Registra los eventos internos de los botones delegando la lógica al exterior.
     */
    private fun inicializarEventos() {
        btnTomada.addActionListener {
            estado = ESTADO_TOMADA
        }

        btnPosponer.addActionListener {
            estado = ESTADO_POSPUESTA
        }

        btnOmitir.addActionListener {
            estado = ESTADO_OMITIDA
        }
    }

    private fun crearBotonAccion(texto: String, colorFondo: Color): JButton {
        return JButton(texto).apply {
            font = Font("SansSerif", Font.BOLD, 11)
            background = colorFondo
            foreground = Color.WHITE
            isFocusPainted = false
            cursor = Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        }
    }

    private fun actualizarDetalle() {
        lblDetalle.text = "$dosis  •  $hora"
    }

    private fun actualizarColorEstado() {
        indicadorEstado.background = when (estado.uppercase()) {
            ESTADO_TOMADA -> COLOR_TOMADA
            ESTADO_POSPUESTA -> COLOR_POSPUESTA
            ESTADO_OMITIDA -> COLOR_OMITIDA
            else -> COLOR_PENDIENTE
        }
    }
}
