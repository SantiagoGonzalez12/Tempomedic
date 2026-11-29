package com.tempomedic.componentes

import java.beans.BeanDescriptor
import java.beans.IntrospectionException
import java.beans.PropertyDescriptor
import java.beans.SimpleBeanInfo

/**
 * Clase descriptora (BeanInfo) para el componente Medicamento.
 *
 * Permite definir explícitamente qué propiedades se mostrarán en la
 * ventana de Propiedades de NetBeans Matisse.
 *
 * @author Alba Durán Bernal
 * @version 1.0
 */
class MedicamentoBeanInfo : SimpleBeanInfo() {

    /**
     * Define los metadatos generales del Bean.
     *
     * @return el descriptor del Bean.
     */
    override fun getBeanDescriptor(): BeanDescriptor {
        return BeanDescriptor(Medicamento::class.java).apply {
            displayName = "Tarjeta Medicamento"
            shortDescription = "Componente visual para mostrar un fármaco con semáforo de estado."
        }
    }

    /**
     * Define y expone las propiedades personalizadas del componente.
     *
     * @return un array con los descriptores de las propiedades expuestas.
     */
    override fun getPropertyDescriptors(): Array<PropertyDescriptor> {
        return try {
            val propNombre = PropertyDescriptor(
                "nombreMedicamento",
                Medicamento::class.java,
                "getNombreMedicamento",
                "setNombreMedicamento"
            ).apply {
                displayName = "Nombre del Fármaco"
                isPreferred = true
            }

            val propDosis = PropertyDescriptor(
                "dosis",
                Medicamento::class.java,
                "getDosis",
                "setDosis"
            ).apply {
                displayName = "Dosis"
                isPreferred = true
            }

            val propHora = PropertyDescriptor(
                "hora",
                Medicamento::class.java,
                "getHora",
                "setHora"
            ).apply {
                displayName = "Hora de la toma"
                isPreferred = true
            }

            val propFrecuencia = PropertyDescriptor(
                "frecuencia",
                Medicamento::class.java,
                "getFrecuencia",
                "setFrecuencia"
            ).apply {
                displayName = "Frecuencia"
                isPreferred = true
            }

            val propEstado = PropertyDescriptor(
                "estado",
                Medicamento::class.java,
                "getEstado",
                "setEstado"
            ).apply {
                displayName = "Estado (Pendiente, Tomada, etc.)"
                isPreferred = true
            }

            arrayOf(propNombre, propDosis, propHora, propFrecuencia, propEstado)
        } catch (ie: IntrospectionException) {
            super.getPropertyDescriptors()
        }
    }
}
