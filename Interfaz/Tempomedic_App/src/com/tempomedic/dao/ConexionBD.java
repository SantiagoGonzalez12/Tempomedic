package com.tempomedic.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión con la base de datos PostgreSQL alojada en Neon.
 * <p>
 * Implementa el patrón Singleton para reutilizar una única conexión y evitar
 * la sobrecarga de abrir y cerrar conexiones constantemente. La clase
 * proporciona métodos para obtener y cerrar la conexión de forma controlada.
 * 
 * @author Jorge Espejo Martínez
 * @version 1.0
 */
public class ConexionBD {


    /** Instancia única de la conexión (patrón Singleton). */
    private static Connection conexion = null;

    /**
     * Constructor privado para evitar la instanciación externa.
     * <p>
     * La clase está diseñada para ser usada a través de sus métodos estáticos,
     * por lo que no se permite crear objetos {@code ConexionBD}.
     */
    private ConexionBD() {
    }

    /**
     * Obtiene la conexión activa a la base de datos.
     * <p>
     * Si la conexión no existe o está cerrada, la crea. Si ya existe una
     * conexión abierta, la reutiliza. En caso de error, captura las excepciones
     * internamente y devuelve {@code null}.
     *
     * @return la conexión a la base de datos, o {@code null} si ocurre un error.
     */
    public static Connection getConexion() {
        if (conexion == null) {
            try {
                //Cargar el driver de PostgreSQL
                Class.forName("org.postgresql.Driver");
                //Establecer la conexión
                conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENIA);
                System.out.println("Conexión establecida con Neon.");
            } catch (ClassNotFoundException cnfe) {
                System.err.println("Error: no se encontró el driver de PostgreSQL.");
            } catch (SQLException sqle) {
                System.err.println("Error al conectar con la base de datos: " + sqle.getMessage());
            }
        } else {
            try {
                if (conexion.isClosed()) {
                    conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENIA);
                    System.out.println("Conexión reabierta con Neon.");
                }
            } catch (SQLException sqle) {
                System.err.println("Error al reabrir la conexión: " + sqle.getMessage());
            }
        }
        return conexion;
    }

    /**
     * Cierra la conexión con la base de datos si está abierta.
     * <p>
     * Este método debe llamarse cuando la aplicación se cierre o cuando se
     * quiera liberar el recurso de conexión. Captura cualquier {@code SQLException}
     * que pueda ocurrir durante el cierre.
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
