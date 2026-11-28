package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [HoraBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class HoraBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: HoraBeanInfo

    /**
     * Inicializa una instancia limpia de [HoraBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = HoraBeanInfo()
    }

    /**
     * Comprueba que [HoraBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Hora::class.java, descriptor.beanClass)
        assertEquals("Hora", descriptor.displayName)
        assertEquals("Campo de texto para introducir una hora con formato HH:mm.", descriptor.shortDescription)
    }

    /**
     * Verifica que [HoraBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'hora' con sus métodos getter y setter válidos.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadHora() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propHora = propiedades[0]
        assertEquals("hora", propHora.name)
        assertEquals("Hora (HH:mm)", propHora.displayName)
        assertEquals("Hora introducida por el usuario.", propHora.shortDescription)
        assertTrue(propHora.isPreferred)
        assertNotNull(propHora.readMethod)
        assertNotNull(propHora.writeMethod)
    }
}