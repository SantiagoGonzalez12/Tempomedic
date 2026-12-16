package com.tempomedic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Acceso a Datos (DAO) para la entidad RegistroToma.
 * <p>
 * Se encarga de ejecutar las consultas SQL contra la base de datos PostgreSQL (Neon)
 * para obtener las tomas pendientes y actualizar el estado de las mismas.
 * 
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class RegistroTomaDAO {
    /**
     * Obtiene una lista de todas las tomas registradas en la base de datos.
     * <p>
     * Utiliza un JOIN para combinar los datos del medicamento y el registro de la toma.
     * 
     * @return una lista de objetos {@code RegistroTomaDTO}, o una lista vacía si falla.
     */
    public List<RegistroTomaDTO> obtenerTodasLasTomas() {
        List<RegistroTomaDTO> listaTomas = new ArrayList<>();
        String sql = "SELECT r.id AS id_registro, m.nombre, m.dosis_mg, r.fecha_hora_programada, r.estado " +
                     "FROM registro_toma r " +
                     "INNER JOIN medicamento m ON r.medicamento_id = m.id " +
                     "ORDER BY r.fecha_hora_programada ASC";

        try {
            Connection conn = ConexionBD.getConexion();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    RegistroTomaDTO dto = new RegistroTomaDTO();
                    dto.setIdRegistroToma(rs.getString("id_registro"));
                    dto.setNombreMedicamento(rs.getString("nombre"));
                    dto.setDosis(rs.getString("dosis_mg") + " mg");
                    
                    //Extraccion de la hora del timestamp (HH:mm)
                    java.sql.Timestamp ts = rs.getTimestamp("fecha_hora_programada");
                    if (ts != null) {
                        String hora = new java.text.SimpleDateFormat("HH:mm").format(ts);
                        dto.setHoraProgramada(hora);
                    } else {
                        dto.setHoraProgramada("--:--");
                    }
                    
                    dto.setEstado(rs.getString("estado"));
                    listaTomas.add(dto);
                }
                rs.close();
                ps.close();
            }
        } catch (SQLException sqle) {
            System.err.println("Error al obtener las tomas: " + sqle.getMessage());
        }
        return listaTomas;
    }

    /**
     * Actualiza el estado de una toma específica en la base de datos.
     * 
     * @param idRegistroToma el UUID único de la toma a actualizar.
     * @param nuevoEstado el nuevo estado (tomada, pospuesta, omitida).
     * @return {@code true} si la actualización fue exitosa, {@code false} en caso contrario.
     */
    public boolean actualizarEstadoToma(String idRegistroToma, String nuevoEstado) {
        String sql = "UPDATE registro_toma SET estado = ? WHERE id = ?::uuid";
        boolean actualizado = false;

        try {
            Connection conn = ConexionBD.getConexion();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nuevoEstado);
                ps.setString(2, idRegistroToma);

                int filasAfectadas = ps.executeUpdate();
                if (filasAfectadas > 0) {
                    actualizado = true;
                    System.out.println("Estado actualizado a '" + nuevoEstado + "' para la toma " + idRegistroToma);
                } else {
                    System.err.println("No se encontró la toma con ID: " + idRegistroToma);
                }
                ps.close();
            }
        } catch (SQLException sqle) {
            System.err.println("Error al actualizar el estado: " + sqle.getMessage());
        }
        return actualizado;
    }
}
