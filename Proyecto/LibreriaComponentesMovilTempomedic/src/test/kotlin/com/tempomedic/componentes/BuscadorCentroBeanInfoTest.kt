package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [BuscadorCentroBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class BuscadorCentroBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: BuscadorCentroBeanInfo

    /**
     * Inicializa una instancia limpia de [BuscadorCentroBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = BuscadorCentroBeanInfo()
    }

    /**
     * Comprueba que [BuscadorCentroBeanInfo.getBeanDescriptor] devuelve la clase
     * asociada, el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(BuscadorCentro::class.java, descriptor.beanClass)
        assertEquals("Buscador de Centro", descriptor.displayName)
        assertEquals("Componente de búsqueda y selección de hospitales.", descriptor.shortDescription)
    }

    /**
     * Verifica que [BuscadorCentroBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'centroSeleccionado' con sus métodos getter y setter válidos.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadCentroSeleccionado() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propCentro = propiedades[0]
        assertEquals("centroSeleccionado", propCentro.name)
        assertEquals("Centro Seleccionado", propCentro.displayName)
        assertEquals("Nombre del centro médico actualmente seleccionado.", propCentro.shortDescription)
        assertTrue(propCentro.isPreferred)
        assertNotNull(propCentro.readMethod)
        assertNotNull(propCentro.writeMethod)
    }
}