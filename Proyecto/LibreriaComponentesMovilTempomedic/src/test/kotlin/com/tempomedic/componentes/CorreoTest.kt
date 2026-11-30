package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.awt.Color
import java.awt.event.FocusEvent

/**
 * Pruebas unitarias para el componente visual [Correo].
 *
 * Verifica el texto por defecto y los cambios de color según el foco,
 * la validación de formatos de correo electrónico mediante expresión regular,
 * el manejo de errores visuales y la notificación de cambios de propiedad.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class CorreoTest {

    /** Instancia del componente bajo prueba. */
    private lateinit var campoCorreo: Correo

    /** Color de fondo por defecto esperado. */
    private val colorFondo = Color(186, 209, 217)

    /** Color de fondo esperado cuando hay un error de formato. */
    private val colorError = Color(255, 204, 204)

    /**
     * Inicializa una instancia limpia de [Correo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        campoCorreo = Correo()
    }

    /**
     * Simula la ganancia de foco sobre el componente.
     */
    private fun simularGanarFoco() {
        val evento = FocusEvent(campoCorreo, FocusEvent.FOCUS_GAINED)
        campoCorreo.focusListeners.forEach { it.focusGained(evento) }
    }

    /**
     * Simula la pérdida de foco sobre el componente para disparar la validación.
     */
    private fun simularPerderFoco() {
        val evento = FocusEvent(campoCorreo, FocusEvent.FOCUS_LOST)
        campoCorreo.focusListeners.forEach { it.focusLost(evento) }
    }

    /**
     * Comprueba que al instanciar el componente muestra el texto por defecto,
     * el color azul claro y la propiedad [Correo.correo] vacía.
     */
    @Test
    fun estadoInicial_muestraTextoPorDefectoYColorFondo() {
        assertEquals("nombre@correo.com", campoCorreo.text)
        assertEquals("", campoCorreo.correo)
        assertEquals(colorFondo, campoCorreo.background)
    }

    /**
     * Verifica que al ganar el foco por primera vez se limpia el placeholder
     * y el fondo cambia a blanco.
     */
    @Test
    fun focusGained_conTextoPorDefecto_limpiaCampoYCambiaFondoABlanco() {
        simularGanarFoco()

        assertEquals("", campoCorreo.text)
        assertEquals(Color.WHITE, campoCorreo.background)
    }

    /**
     * Comprueba que si el usuario pierde el foco dejando el campo vacío o solo
     * con espacios, se restaura el texto por defecto y el color de fondo normal.
     */
    @Test
    fun focusLost_campoVacioOEspacios_restauraTextoPorDefecto() {
        simularGanarFoco()
        campoCorreo.text = "   "
        simularPerderFoco()

        assertEquals("nombre@correo.com", campoCorreo.text)
        assertEquals("", campoCorreo.correo)
        assertEquals(colorFondo, campoCorreo.background)
    }

    /**
     * Verifica que un correo con formato estándar válido se guarda en la propiedad,
     * elimina espacios sobrantes y restaura el color de fondo normal.
     */
    @Test
    fun validarCorreo_formatoValido_guardaCorreoYRestauraColorFondo() {
        simularGanarFoco()
        campoCorreo.text = "  doctora.barba@tempomedic.es  "
        simularPerderFoco()

        assertEquals("doctora.barba@tempomedic.es", campoCorreo.correo)
        assertEquals("doctora.barba@tempomedic.es", campoCorreo.text)
        assertEquals(colorFondo, campoCorreo.background)
    }

    /**
     * Comprueba que direcciones con subdominios, números y símbolos permitidos
     * (._%+-) son aceptadas como válidas.
     */
    @Test
    fun validarCorreo_conSubdominioYCaracteresEspecialesPermitidos_esValido() {
        simularGanarFoco()
        campoCorreo.text = "user.name+test_01@hospital.andalucia.gob.es"
        simularPerderFoco()

        assertEquals("user.name+test_01@hospital.andalucia.gob.es", campoCorreo.correo)
        assertEquals(colorFondo, campoCorreo.background)
    }

    /**
     * Verifica que formatos de correo inválidos (sin arroba, sin dominio o sin TLD)
     * marcan el campo en color rojo de error y limpian la propiedad [Correo.correo].
     */
    @Test
    fun validarCorreo_formatoInvalido_marcaColorErrorYLimpiaPropiedad() {
        val correosInvalidos = listOf("usuario.sin.arroba", "usuario@", "usuario@dominio", "@dominio.com")

        for (invalido in correosInvalidos) {
            simularGanarFoco()
            campoCorreo.text = invalido
            simularPerderFoco()

            assertEquals("", campoCorreo.correo)
            assertEquals(colorError, campoCorreo.background)
        }
    }

    /**
     * Comprueba que asignar el correo programáticamente mediante [Correo.correo]
     * actualiza el texto visual, restaura el fondo y dispara `PropertyChangeListener`.
     */
    @Test
    fun propiedadCorreo_alAsignarse_actualizaVistaYNotificaCambio() {
        var eventoDisparado = false
        var valorAnterior: Any? = null
        var valorNuevo: Any? = null

        campoCorreo.addPropertyChangeListener(Correo.PROP_CORREO) { evt ->
            eventoDisparado = true
            valorAnterior = evt.oldValue
            valorNuevo = evt.newValue
        }

        campoCorreo.correo = "admin@tempomedic.com"

        assertTrue(eventoDisparado)
        assertEquals("", valorAnterior)
        assertEquals("admin@tempomedic.com", valorNuevo)
        assertEquals("admin@tempomedic.com", campoCorreo.text)
        assertEquals(colorFondo, campoCorreo.background)
    }
}