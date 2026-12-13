package com.tempomedic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Acceso a Datos (DAO) para la generación de informes de cumplimiento.
 * <p>
 * Implementa consultas con SQL dinámico para soportar filtros opcionales (fechas y medicamentos)
 * sin romper la consulta si el usuario deja los campos vacíos.
 * 
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class InformeCumplimientoDAO {

    /**
     * Obtiene el historial de tomas filtrado por usuario, rango de fechas y medicamento.
     * <p>
     * Si un filtro llega como {@code null} o vacío, se ignora en la consulta SQL,
     * devolviendo todos los resultados para ese criterio.
     * 
     * @param idUsuario el UUID del usuario del que se extrae el informe.
     * @param fechaInicio fecha de inicio en formato "yyyy-MM-dd" (puede ser null o vacío).
     * @param fechaFin fecha de fin en formato "yyyy-MM-dd" (puede ser null o vacío).
     * @param idMedicamento el UUID del medicamento a filtrar (puede ser null o vacío).
     * @return una lista de {@code RegistroTomaDTO} con los datos listos para JasperReports.
     */
    public List<RegistroTomaDTO> obtenerHistorialFiltrado(String idUsuario, String fechaInicio, String fechaFin, String idMedicamento) {
        List<RegistroTomaDTO> listaTomas = new ArrayList<>();
        
        //Base de la consulta
        StringBuilder sql = new StringBuilder(
            "SELECT r.id AS id_registro, m.nombre, m.dosis_mg, r.fecha_hora_programada, r.estado " +
            "FROM registro_toma r " +
            "INNER JOIN medicamento m ON r.medicamento_id = m.id " +
            "WHERE r.usuario_id = ?::uuid "
        );

        //Lista ordenada y asigna al PreparedStatement
        List<Object> parametros = new ArrayList<>();
        parametros.add(idUsuario);
        //Fintros opcionales
        //Fecha Inicio
        if (fechaInicio != null && !fechaInicio.trim().isEmpty()) {
            sql.append("AND r.fecha_hora_programada >= ? ");
            // Añadimos la hora 00:00:00 para que empiece desde el principio del día
            parametros.add(fechaInicio + " 00:00:00");
        }
        //Fecha Fin
        if (fechaFin != null && !fechaFin.trim().isEmpty()) {
            sql.append("AND r.fecha_hora_programada <= ? ");
            // Añadimos la hora 23:59:59 para que incluya todas las tomas de ese último día
            parametros.add(fechaFin + " 23:59:59");
        }
        //Medicamento
        if (idMedicamento != null && !idMedicamento.trim().isEmpty()) {
            sql.append("AND m.id = ?::uuid ");
            parametros.add(idMedicamento);
        }

        // Se ordena cronológicamente
        sql.append("ORDER BY r.fecha_hora_programada ASC");

        try {
            Connection conn = ConexionBD.getConexion();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement(sql.toString());
                
                //Asignacion de parámetros a la consulta
                for (int i = 0; i < parametros.size(); i++) {
                    ps.setObject(i + 1, parametros.get(i));
                }

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    RegistroTomaDTO dto = new RegistroTomaDTO();
                    dto.setIdRegistroToma(rs.getString("id_registro"));
                    dto.setNombreMedicamento(rs.getString("nombre"));
                    dto.setDosis(rs.getString("dosis_mg") + " mg");
                    
                    //Extraccion de fecha y hora completa
                    java.sql.Timestamp ts = rs.getTimestamp("fecha_hora_programada");
                    if (ts != null) {
                        //Formato para JasperReports: "dd/MM/yyyy HH:mm"
                        String fechaHora = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(ts);
                        dto.setHoraProgramada(fechaHora);
                    } else {
                        dto.setHoraProgramada("");
                    }
                    
                    dto.setEstado(rs.getString("estado"));
                    listaTomas.add(dto);
                }
                rs.close();
                ps.close();
            }
        } catch (SQLException sqle) {
            System.err.println("Error al generar el informe: " + sqle.getMessage());
        }

        return listaTomas;
    }
}