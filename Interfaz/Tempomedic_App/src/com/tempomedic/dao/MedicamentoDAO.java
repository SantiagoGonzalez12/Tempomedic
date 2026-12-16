package com.tempomedic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Acceso a Datos (DAO) para la entidad Medicamento.
 * <p>
 * Proporciona métodos para obtener la medicación activa de un paciente.
 * 
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class MedicamentoDAO {

    /**
     * Obtiene lista de medicamentos activos asociados a un usuario.
     * 
     * @param idUsuario el UUID del usuario.
     * @return una lista de objetos {@code MedicamentoDTO}.
     */
    public List<MedicamentoDTO> obtenerMedicacionActiva(String idUsuario) {
        List<MedicamentoDTO> listaMedicamentos = new ArrayList<>();
        
        //Consulta SQL para obtener nombre, dosis y frecuencia
        String sql = "SELECT id, nombre, dosis_mg, frecuencia_horas " +
                     "FROM medicamento " +
                     "WHERE usuario_id = ?::uuid";

        try {
            Connection conn = ConexionBD.getConexion();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, idUsuario);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    MedicamentoDTO dto = new MedicamentoDTO();
                    dto.setId(rs.getString("id"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setDosis(rs.getString("dosis_mg") + " mg");
                    
                    //Formateo
                    int horas = rs.getInt("frecuencia_horas");
                    dto.setFrecuencia("Cada " + horas + " horas");
                    
                    listaMedicamentos.add(dto);
                }
                rs.close();
                ps.close();
            }
        } catch (SQLException sqle) {
            System.err.println("Error al obtener la medicación activa: " + sqle.getMessage());
        }

        return listaMedicamentos;
    }
}