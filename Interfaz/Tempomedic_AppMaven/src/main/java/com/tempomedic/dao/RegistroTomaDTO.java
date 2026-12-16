package com.tempomedic.dao;

/**
 * Objeto de Transferencia de Datos (DTO) que representa una toma de
 * medicamento.
 * <p>
 * Se utiliza para transportar los datos desde la capa de persistencia (DAO)
 * hacia la capa de presentación (Interfaz gráfica) sin acoplar las clases.
 *
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class RegistroTomaDTO {

    /**
     * Identificador único del registro de toma.
     */
    private String idRegistroToma;
    /**
     * Nombre del medicamento.
     */
    private String nombreMedicamento;
    /**
     * Dosis en miligramos.
     */
    private String dosis;
    /**
     * Hora programada para la toma.
     */
    private String horaProgramada;
    /**
     * Estado actual de la toma (pendiente, tomada, etc.).
     */
    private String estado;

    /**
     * Constructor vacío.
     */
    public RegistroTomaDTO() {
    }

    public String getIdRegistroToma() {
        return idRegistroToma;
    }

    public void setIdRegistroToma(String idRegistroToma) {
        this.idRegistroToma = idRegistroToma;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public void setNombreMedicamento(String nombreMedicamento) {
        this.nombreMedicamento = nombreMedicamento;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getHoraProgramada() {
        return horaProgramada;
    }

    public void setHoraProgramada(String horaProgramada) {
        this.horaProgramada = horaProgramada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
