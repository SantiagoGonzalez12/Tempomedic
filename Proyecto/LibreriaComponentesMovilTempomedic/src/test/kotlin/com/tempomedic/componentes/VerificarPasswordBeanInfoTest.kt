package com.tempomedic.componentes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Pruebas unitarias para la clase descriptora [VerificarPasswordBeanInfo].
 *
 * Verifica que los metadatos del Bean y los descriptores de propiedades
 * (`passwordOriginal` y `verificacionCorrecta` de solo lectura) expuestos para
 * el editor visual de NetBeans Matisse estén correctamente configurados.
 *
 * @author María Dolores Barba López
 * @version 1.0
 */
class VerificarPasswordBeanInfoTest {

    /** Instancia de la clase descriptora bajo prueba. */
    private lateinit var beanInfo: VerificarPasswordBeanInfo

    /**
     * Inicializa una instancia limpia de [VerificarPasswordBeanInfo] antes de cada prueba.
     */
    @Before
    fun setUp() {
        beanInfo = VerificarPasswordBeanInfo()
    }

    /**
     * Comprueba que [VerificarPasswordBeanInfo.getBeanDescriptor] devuelve la clase
     * asociada, el nombre visible y la descripción corta esperados.
     */
    @Test
    fun getBeanDescriptor_devuelveMetadatosCorrectos() {
        val descriptor = beanInfo.beanDescriptor

        assertNotNull(descriptor)
        assertEquals(VerificarPassword::class.java, descriptor.beanClass)
        assertEquals("Verificar Contraseña", descriptor.displayName)
        assertEquals(
            "Campo para confirmar que la contraseña coincide.",
            descriptor.shortDescription
        )
    }

    /**
     * Verifica que [VerificarPasswordBeanInfo.getPropertyDescriptors] expone las dos
     * propiedades preferidas: `passwordOriginal` (lectura/escritura) y
     * `verificacionCorrecta` (solo lectura).
     */
    @Test
    fun getPropertyDescriptors_exponePropiedadesOriginalYVerificacion() {
        val propiedades = beanInfo.propertyDescriptors

        assertEquals(2, propiedades.size)

        // Primera propiedad: passwordOriginal (lectura y escritura)
        val propOriginal = propiedades[0]
        assertEquals("passwordOriginal", propOriginal.name)
        assertEquals("Contraseña Original", propOriginal.displayName)
        assertEquals("Contraseña con la que se compara este campo.", propOriginal.shortDescription)
        assertTrue(propOriginal.isPreferred)
        assertEquals("getPasswordOriginal", propOriginal.readMethod.name)
        assertEquals("setPasswordOriginal", propOriginal.writeMethod.name)

        // Segunda propiedad: verificacionCorrecta (solo lectura)
        val propVerificacion = propiedades[1]
        assertEquals("verificacionCorrecta", propVerificacion.name)
        assertEquals("¿Coinciden?", propVerificacion.displayName)
        assertEquals("Indica si las contraseñas coinciden (solo lectura).", propVerificacion.shortDescription)
        assertTrue(propVerificacion.isPreferred)
        assertEquals("isVerificacionCorrecta", propVerificacion.readMethod.name)
        assertNull(propVerificacion.writeMethod)
    }
}