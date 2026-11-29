package com.tempomedic.componentes

import java.awt.BorderLayout
import java.awt.Color
import java.awt.Font
import java.awt.GridLayout
import java.io.Serializable
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JPanel

/**
 * Componente visual reutilizable que representa una tarjeta de medicamento interactiva.
 *
 * Muestra el nombre, la dosis, la hora y la frecuencia. Incluye un sistema
 * de "semáforo" con botones para marcar la toma como Tomada, Pospuesta u Omitida.
 *
 * @author Alba Durán Bernal
 * @version 1.0
 */
class Medicamento : JPanel(), Serializable {

    companion object {
        /** Constante para notificar cambios en el estado del medicamento. */
        const val PROP_ESTADO = "estado"

        /** Constante para notificar cambios en los datos del medicamento. */
        const val PROP_DATOS = "datos"

        /** Estado: La toma está pendiente. */
        const val ESTADO_PENDIENTE = "Pendiente"

        /** Estado: La toma se ha tomado. */
        const val ESTADO_TOMADA = "Tomada"

        /** Estado: La toma se ha pospuesto. */
        const val ESTADO_POSPUESTA = "Pospuesta"

        /** Estado: La toma se ha omitido. */
        const val ESTADO_OMITIDA = "Omitida"

        /** Color de fondo de la tarjeta. */
        private val COLOR_FONDO = Color(186, 209, 217)

        /** Color del texto principal. */
        private val COLOR_TEXTO = Color(59, 106, 118)

        /** Color verde para el estado "Tomada". */
        private val COLOR_VERDE = Color(37, 133, 61)

        /** Color naranja/amarillo para "Pendiente" o "Pospuesta". */
        private val COLOR_NARANJA = Color(255, 140, 26)

        /** Color rojo para "Omitida". */
        private val COLOR_ROJO = Color(234, 0, 4)
    }

    /** Etiqueta para el título del medicamento. */
    private lateinit var lblTitulo: JLabel

    /** Etiqueta para mostrar el estado actual (semáforo). */
    private lateinit var lblEstado: JLabel

    /** Panel que contiene los botones de acción. */
    private lateinit var pnlBotones: JPanel

    /** Botón para marcar como Tomada. */
    private lateinit var btnTomada: JButton

    /** Botón para posponer la toma. */
    private lateinit var btnPosponer: JButton

    /** Botón para marcar como Omitida. */
    private lateinit var btnOmitida: JButton

    /** Nombre del medicamento. */
    var nombreMedicamento: String? = "Nombre"
        set(value) {
            val anterior = field
            field = value
            if (::lblTitulo.isInitialized) actualizarVista()
            firePropertyChange(PROP_DATOS, anterior, value)
        }

    /** Dosis del medicamento. */
    var dosis: String? = "0 mg"
        set(value) {
            val anterior = field
            field = value
            if (::lblTitulo.isInitialized) actualizarVista()
            firePropertyChange(PROP_DATOS, anterior, value)
        }

    /** Hora de la toma. */
    var hora: String? = "00:00"
        set(value) {
            val anterior = field
            field = value
            if (::lblTitulo.isInitialized) actualizarVista()
            firePropertyChange(PROP_DATOS, anterior, value)
        }

    /** Frecuencia de la toma. */
    var frecuencia: String? = ""
        set(value) {
            val anterior = field
            field = value
            if (::lblTitulo.isInitialized) actualizarVista()
            firePropertyChange(PROP_DATOS, anterior, value)
        }

    /** Estado actual del medicamento. */
    var estado: String? = ESTADO_PENDIENTE
        set(value) {
            val anterior = field
            field = value
            if (::lblEstado.isInitialized) actualizarVista()
            firePropertyChange(PROP_ESTADO, anterior, value)
        }

    init {
        inicializarComponente()
    }

    /**
     * Configura la interfaz gráfica y los eventos del componente.
     */
    private fun inicializarComponente() {
        layout = BorderLayout(5, 5)
        background = COLOR_FONDO
        border = BorderFactory.createEmptyBorder(10, 12, 10, 12)

        // Panel superior para los textos
        val pnlTextos = JPanel(GridLayout(2, 1, 0, 2)).apply {
            isOpaque = false
        }

        lblTitulo = JLabel().apply {
            font = Font("SansSerif", Font.BOLD, 18)
            foreground = COLOR_TEXTO
        }

        lblEstado = JLabel().apply {
            font = Font("SansSerif", Font.BOLD, 14)
        }

        pnlTextos.add(lblTitulo)
        pnlTextos.add(lblEstado)

        // Panel inferior para los botones
        pnlBotones = JPanel(GridLayout(1, 3, 10, 0)).apply {
            isOpaque = false
        }

        btnTomada = crearBoton("Tomada")
        btnPosponer = crearBoton("Posponer")
        btnOmitida = crearBoton("Omitida")

        pnlBotones.add(btnTomada)
        pnlBotones.add(btnPosponer)
        pnlBotones.add(btnOmitida)

        // Añadir al panel principal
        add(pnlTextos, BorderLayout.NORTH)
        add(pnlBotones, BorderLayout.SOUTH)

        // Eventos de botones
        btnTomada.addActionListener { estado = ESTADO_TOMADA }
        btnPosponer.addActionListener { estado = ESTADO_POSPUESTA }
        btnOmitida.addActionListener { estado = ESTADO_OMITIDA }

        // Actualizar vista inicial
        actualizarVista()
    }

    /**
     * Método auxiliar para crear los botones con el mismo estilo.
     *
     * @param texto el texto del botón.
     * @return el botón configurado.
     */
    private fun crearBoton(texto: String): JButton {
        return JButton(texto).apply {
            font = Font("SansSerif", Font.BOLD, 14)
            foreground = COLOR_TEXTO
            isContentAreaFilled = false
            border = BorderFactory.createLineBorder(COLOR_TEXTO, 2, true)
            isFocusPainted = false
        }
    }

    /**
     * Actualiza el título y el estado visual (color y visibilidad de botones)
     * basándose en las propiedades actuales.
     */
    private fun actualizarVista() {
        // Actualizar título
        lblTitulo.text = "$nombreMedicamento $dosis - $hora"

        // Actualizar semáforo
        when (estado) {
            ESTADO_TOMADA -> {
                lblEstado.text = ESTADO_TOMADA
                lblEstado.foreground = COLOR_VERDE
                pnlBotones.isVisible = false // Se ocultan los botones
            }
            ESTADO_POSPUESTA -> {
                lblEstado.text = "- $ESTADO_POSPUESTA"
                lblEstado.foreground = COLOR_NARANJA
                pnlBotones.isVisible = true // Se muestran los botones
            }
            ESTADO_OMITIDA -> {
                lblEstado.text = "- $ESTADO_OMITIDA"
                lblEstado.foreground = COLOR_ROJO
                pnlBotones.isVisible = true // Se muestran los botones
            }
            else -> {
                // Estado por defecto (Pendiente)
                lblEstado.text = "- $ESTADO_PENDIENTE"
                lblEstado.foreground = COLOR_NARANJA
                pnlBotones.isVisible = true
            }
        }

        revalidate()
        repaint()
    }
}
