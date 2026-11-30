package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.beans.Introspector
import java.beans.PropertyDescriptor

/**
 * Pruebas unitarias para la clase descriptora [MedicamentoBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class MedicamentoBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: MedicamentoBeanInfo

    /**
     * Inicializa una instancia limpia de [MedicamentoBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = MedicamentoBeanInfo()
    }

    /**
     * Comprueba que [MedicamentoBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Medicamento::class.java, descriptor.beanClass)
        assertEquals("Tarjeta Medicamento", descriptor.displayName)
        assertEquals(
            "Componente visual para mostrar un fármaco con semáforo de estado.",
            descriptor.shortDescription
        )
    }

    /**
     * Verifica el comportamiento de [MedicamentoBeanInfo.getPropertyDescriptors]
     * y la introspección estándar a través de [Introspector].
     */
    @Test
    fun getPropertyDescriptors_gestionaIntrospeccionDePropiedades() {
        val propiedades: Array<PropertyDescriptor>? = beanInfo.propertyDescriptors

        if (propiedades != null) {
            assertTrue(propiedades.any { it.name == "dosis" })
        } else {
            val infoIntrospector = Introspector.getBeanInfo(Medicamento::class.java)
            assertNotNull(infoIntrospector.propertyDescriptors)
            assertTrue(infoIntrospector.propertyDescriptors.any { it.name == "dosis" })
        }
    }
}