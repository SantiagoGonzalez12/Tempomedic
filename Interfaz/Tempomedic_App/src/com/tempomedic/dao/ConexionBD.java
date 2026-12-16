package com.tempomedic.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Gestiona la conexión con la base de datos PostgreSQL alojada en Neon.
 * <p>
 * Implementa un enfoque híbrido de configuración: primero intenta leer las
 * credenciales desde variables de entorno (ideal para producción) y, si no
 * existen, las busca en un archivo {@code bd.properties} local (ideal para desarrollo).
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
                String url = System.getenv("BD_URL");
                String bd = System.getenv("BD_DB");
                String usuario = System.getenv("BD_USER");
                String pass = System.getenv("BD_PASSWORD");
                
                //Si no hay variables de entorno, carga archivo local
                if (url == null || usuario == null || pass == null) {
                    Properties props = new Properties();
                    FileInputStream fis = null;
                    try {
                        fis = new FileInputStream("bd.properties.txt");
                        props.load(fis);
                        
                        url = props.getProperty("bd.url");
                        bd = props.getProperty("bd.bbdd");
                        usuario = props.getProperty("bd.usuario");
                        pass = props.getProperty("bd.password");
                    } catch (IOException ioe) {
                        System.err.println("Error al leer el archivo bd.properties: " + ioe.getMessage());
                    } finally {
                        //Cierre del archivo manualmente
                        if (fis != null) {
                            try {
                                fis.close();
                            } catch (IOException e) {
                                System.err.println("Error al cerrar el archivo: " + e.getMessage());
                            }
                        }
                    }
                }
                
                //Unir a la URL el nombre de la BD y el parámetro SSL
                if (url != null && bd != null) {
                    url = url.trim() + bd.trim() + "?sslmode=require";
                }
                
                //Cargar el driver de PostgreSQL
                Class.forName("org.postgresql.Driver");
                //Establecer la conexión
                conexion = DriverManager.getConnection(url, usuario, pass);
                System.out.println("Conexión establecida con Neon.");
            } catch (ClassNotFoundException cnfe) {
                System.err.println("Error: no se encontró el driver de PostgreSQL.");
            } catch (SQLException sqle) {
                System.err.println("Error al conectar con la base de datos: " + sqle.getMessage());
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
            } catch (SQLException sqle) {
                System.err.println("Error al cerrar la conexión: " + sqle.getMessage());
            }
        }
    }
}
