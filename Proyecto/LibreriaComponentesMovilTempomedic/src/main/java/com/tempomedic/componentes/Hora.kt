package com.tempomedic.componentes

import java.awt.Color
import java.awt.event.FocusEvent
import java.awt.event.FocusListener
import java.io.Serializable
import javax.swing.JTextField
import javax.swing.text.AbstractDocument
import javax.swing.text.AttributeSet
import javax.swing.text.BadLocationException
import javax.swing.text.DocumentFilter
import javax.swing.text.SimpleAttributeSet

/**
 * Componente visual reutilizable para introducir una hora.
 *
 * Valida el formato HH:mm, autoformatea la entrada añadiendo los dos puntos y
 * restringe la escritura únicamente a caracteres numéricos.
 *
 * @author Alba Durán Bernal
 * @version 1.0
 */
class Hora : JTextField(), Serializable {

    companion object {
        /** Constante para notificar cambios en la hora. */
        const val PROP_HORA = "hora"

        /** Texto por defecto del campo. */
        private const val TEXTO_POR_DEFECTO = "--:--"

        /** Expresión regular para validar el formato HH:mm (00:00 a 23:59). */
        private val REGEX_HORA = Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")

        /** Regex auxiliar para permitir solo dígitos y dos puntos en el filtro. */
        private val REGEX_SOLO_NUMEROS_Y_PUNTOS = Regex("[0-9:]*")
    }

    /** Color de fondo por defecto. */
    private val COLOR_FONDO = Color(186, 209, 217)

    /** Color de fondo cuando el campo tiene el foco. */
    private val COLOR_FOCO: Color = Color.WHITE

    /** Color de fondo cuando hay un error. */
    private val COLOR_ERROR = Color(255, 204, 204)

    /** Indica si el campo está mostrando el texto por defecto. */
    private var textoPorDefecto: Boolean = true

    /** Bandera para evitar que la validación borre el texto erróneo al limpiar la propiedad. */
    private var actualizandoDesdeValidacion: Boolean = false

    /** Almacena la hora validada en formato HH:mm. */
    var hora: String? = ""
        set(value) {
            val horaAnterior = field
            field = value
            if (!actualizandoDesdeValidacion) {
                val esVacio = value.isNullOrEmpty()
                text = if (esVacio) TEXTO_POR_DEFECTO else value
                textoPorDefecto = esVacio
                background = COLOR_FONDO
            }
            firePropertyChange(PROP_HORA, horaAnterior, field)
        }

    init {
        inicializarComponente()
    }

    /**
     * Configura los estilos, el texto por defecto y los eventos.
     */
    private fun inicializarComponente() {
        text = TEXTO_POR_DEFECTO
        background = COLOR_FONDO
        foreground = Color.BLACK

        // DocumentFilter controla la entrada de texto (en vez de KeyListener)
        (document as AbstractDocument).documentFilter = object : DocumentFilter() {

            override fun insertString(
                fb: FilterBypass,
                offset: Int,
                string: String?,
                attr: AttributeSet?
            ) {
                replace(fb, offset, 0, string, attr)
            }

            override fun replace(
                fb: FilterBypass,
                offset: Int,
                length: Int,
                text: String?,
                attrs: AttributeSet?
            ) {
                try {
                    if (text == null) return

                    var currentText = fb.document.getText(0, fb.document.length)
                    val newText = currentText.substring(0, offset) + text +
                            currentText.substring(offset + length)

                    // Permitir explícitamente restaurar el texto por defecto "--:--"
                    if (newText == TEXTO_POR_DEFECTO) {
                        super.replace(fb, offset, length, text, attrs)
                        return
                    }

                    // Permite números, ':' y un máximo de 5 caracteres
                    if (!REGEX_SOLO_NUMEROS_Y_PUNTOS.matches(newText) || newText.length > 5) {
                        return
                    }

                    super.replace(fb, offset, length, text, attrs)

                    // Autoformateo: si hay 2 números, se añaden los ':'
                    currentText = fb.document.getText(0, fb.document.length)
                    if (currentText.length == 2 && !currentText.contains(":")) {
                        super.insertString(fb, 2, ":", SimpleAttributeSet())
                    }
                } catch (ex: BadLocationException) {
                    System.getLogger(Hora::class.java.name).log(
                        System.Logger.Level.ERROR,
                        null as String?,
                        ex
                    )
                }
            }
        }

        addFocusListener(object : FocusListener {
            override fun focusGained(e: FocusEvent) {
                if (textoPorDefecto) {
                    text = ""
                    textoPorDefecto = false
                }
                background = COLOR_FOCO
            }

            override fun focusLost(e: FocusEvent) {
                if (text.isEmpty() || text == TEXTO_POR_DEFECTO) {
                    hora = ""
                } else {
                    validarYFormatear()
                }
            }
        })
    }

    /**
     * Valida si la hora cumple el formato, normaliza a HH:mm y notifica los cambios.
     */
    private fun validarYFormatear() {
        val textoActual = text.trim()

        if (REGEX_HORA.matches(textoActual)) {
            val horaFormateada = textoActual.padStart(5, '0')
            this.hora = horaFormateada
            background = COLOR_FONDO
        } else {
            background = COLOR_ERROR
            actualizandoDesdeValidacion = true
            try {
                this.hora = ""
            } finally {
                actualizandoDesdeValidacion = false
            }
        }

        revalidate()
        repaint()
    }
}