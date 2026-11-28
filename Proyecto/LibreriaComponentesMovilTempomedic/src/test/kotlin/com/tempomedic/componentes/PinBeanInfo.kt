package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [PinBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class PinBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: PinBeanInfo

    /**
     * Inicializa una instancia limpia de [PinBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = PinBeanInfo()
    }

    /**
     * Comprueba que [PinBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Pin::class.java, descriptor.beanClass)
        assertEquals("PIN (4 dígitos)", descriptor.displayName)
        assertEquals(
            "Componente visual para introducir un código PIN de 4 números.",
            descriptor.shortDescription
        )
    }

    /**
     * Verifica que [PinBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'pin' con sus métodos getter y setter válidos.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadPin() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propPin = propiedades[0]
        assertEquals("pin", propPin.name)
        assertEquals("PIN", propPin.displayName)
        assertEquals("Código PIN de 4 dígitos validado.", propPin.shortDescription)
        assertTrue(propPin.isPreferred)
        assertEquals("getPin", propPin.readMethod.name)
        assertEquals("setPin", propPin.writeMethod.name)
    }
}