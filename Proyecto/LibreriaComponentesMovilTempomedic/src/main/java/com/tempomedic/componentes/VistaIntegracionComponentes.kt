package com.tempomedic.componentes

import java.awt.BorderLayout
import java.awt.Color
import java.awt.Dimension
import java.awt.GridLayout
import javax.swing.BorderFactory
import javax.swing.Box
import javax.swing.BoxLayout
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JScrollPane
import javax.swing.SwingUtilities

/**
 * Vista de integración que instancia y verifica todos los componentes gráficos
 * desarrollados en la librería de Tempomedic dentro de un contenedor anfitrión.
 *
 * @author Alba Durán Bernal
 * @version 1.0
 */
fun main() {
    SwingUtilities.invokeLater {
        val ventana = JFrame("Tempomedic - Integración de Componentes").apply {
            defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            size = Dimension(520, 560)
            setLocationRelativeTo(null)
        }

        val contenedor = JPanel().apply {
            layout = BoxLayout(this, BoxLayout.Y_AXIS)
            background = Color.WHITE
            border = BorderFactory.createEmptyBorder(15, 15, 15, 15)
        }

        // 1. Campos de acceso y programación
        val panelFormulario = JPanel(GridLayout(0, 2, 10, 10)).apply {
            isOpaque = false
            maximumSize = Dimension(Int.MAX_VALUE, 230)

            add(JLabel("Correo:"))
            add(Correo())

            add(JLabel("Contraseña:"))
            add(Password())

            add(JLabel("PIN:"))
            add(Pin())

            add(JLabel("Fecha toma:"))
            add(Fecha())

            add(JLabel("Hora toma:"))
            add(Hora())

            add(JLabel("Centro de salud:"))
            add(BuscadorCentro())
        }

        contenedor.add(panelFormulario)
        contenedor.add(Box.createVerticalStrut(20))

        // 2. Tarjeta de Medicamento conectada
        val tarjetaMedicamento = Medicamento().apply {
            idRegistroToma = "uuid-toma-001"
            nombre = "Ibuprofeno"
            dosis = "600 mg"
            hora = "08:00"
            estado = Medicamento.ESTADO_PENDIENTE
            maximumSize = Dimension(Int.MAX_VALUE, 82)

            onEstadoCambiadoListener = { idToma, nuevoEstado ->
                println("Cambio detectado -> ID: $idToma | Estado: $nuevoEstado")
            }
        }

        contenedor.add(tarjetaMedicamento)

        ventana.add(JScrollPane(contenedor), BorderLayout.CENTER)
        ventana.isVisible = true
    }
}
