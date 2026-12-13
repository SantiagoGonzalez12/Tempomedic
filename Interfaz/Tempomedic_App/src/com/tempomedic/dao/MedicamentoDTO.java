package com.tempomedic.dao;

/**
 * Objeto de Transferencia de Datos (DTO) que representa un medicamento activo.
 * <p>
 * Se utiliza para transportar la información del fármaco desde la base de datos
 * hacia la interfaz o el generador de informes.
 * 
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class MedicamentoDTO {
    
    /** Identificador único del medicamento. */
    private String id;
    /** Nombre del medicamento. */
    private String nombre;
    /** Dosis en miligramos. */
    private String dosis;
    /** Frecuencia de la toma. */
    private String frecuencia;

    
    public MedicamentoDTO() {
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getFrecuencia() { return frecuencia; }
    public void setFrecuencia(String frecuencia) { this.frecuencia = frecuencia; }
}