package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [FechaBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class FechaBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: FechaBeanInfo

    /**
     * Inicializa una instancia limpia de [FechaBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = FechaBeanInfo()
    }

    /**
     * Comprueba que [FechaBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Fecha::class.java, descriptor.beanClass)
        assertEquals("Fecha", descriptor.displayName)
        assertEquals("Campo de texto para introducir una fecha (dd/mm/aaaa).", descriptor.shortDescription)
    }

    /**
     * Verifica que [FechaBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'fecha' con sus métodos getter y setter válidos.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadFecha() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propFecha = propiedades[0]
        assertEquals("fecha", propFecha.name)
        assertEquals("Fecha (dd/mm/aaaa)", propFecha.displayName)
        assertEquals("Fecha introducida por el usuario.", propFecha.shortDescription)
        assertTrue(propFecha.isPreferred)
        assertNotNull(propFecha.readMethod)
        assertNotNull(propFecha.writeMethod)
    }
}