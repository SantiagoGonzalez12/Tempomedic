package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [PasswordBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * expuestos para el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class PasswordBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: PasswordBeanInfo

    /**
     * Inicializa una instancia limpia de [PasswordBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = PasswordBeanInfo()
    }

    /**
     * Comprueba que [PasswordBeanInfo.getBeanDescriptor] devuelve la clase asociada,
     * el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(Password::class.java, descriptor.beanClass)
        assertEquals("Contraseña", descriptor.displayName)
        assertEquals("Campo para introducir contraseñas con validación básica.", descriptor.shortDescription)
    }

    /**
     * Verifica que [PasswordBeanInfo.getPropertyDescriptors] expone únicamente
     * la propiedad preferida 'password' mapeada a los métodos de `passwordValidada`.
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadPassword() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(1, propiedades.size)

        val propPassword = propiedades[0]
        assertEquals("password", propPassword.name)
        assertEquals("Contraseña", propPassword.displayName)
        assertEquals("Contraseña introducida por el usuario.", propPassword.shortDescription)
        assertTrue(propPassword.isPreferred)
        assertEquals("getPasswordValidada", propPassword.readMethod.name)
        assertEquals("setPasswordValidada", propPassword.writeMethod.name)
    }
}