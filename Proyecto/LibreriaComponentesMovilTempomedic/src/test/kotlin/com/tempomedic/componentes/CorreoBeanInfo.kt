package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [CorreoBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class CorreoBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: CorreoBeanInfo

    /**
     * Inicializa una instancia limpia de [CorreoBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = CorreoBeanInfo()
    }

    /**
     * Comprueba que [CorreoBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Correo::class.java, descriptor.beanClass)
        assertEquals("Correo", descriptor.displayName)
        assertEquals("Campo de texto con validación de formato de email.", descriptor.shortDescription)
    }

    /**
     * Verifica que [CorreoBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'correo' con sus métodos getter y setter válidos.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadCorreo() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propCorreo = propiedades[0]
        assertEquals("correo", propCorreo.name)
        assertEquals("Correo Electrónico", propCorreo.displayName)
        assertEquals("Dirección de correo validada.", propCorreo.shortDescription)
        assertTrue(propCorreo.isPreferred)
        assertNotNull(propCorreo.readMethod)
        assertNotNull(propCorreo.writeMethod)
    }
}