package com.tempomedic.vista.informes;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Proporciona el identificador de usuario con el que se generan los informes.
 * Mientras no exista una sesión conectada, el identificador se lee de la propiedad de la JVM {@link #PROP_ID_USUARIO}. Si no está definida, se usa
 * {@link #ID_SIN_DATOS}, que no corresponde a ningún usuario y hace que el informe salga sin datos.
 *
 * @author Santiago González
 * @version 1.0
 */
public final class UsuarioInforme {

    // Nombre de la propiedad de la JVM que fija el identificador de pruebas
    public static final String PROP_ID_USUARIO = "tempomedic.idUsuarioInforme";

    // UUID nulo: no pertenece a ningún usuario, por lo que el informe sale sin datos
    public static final String ID_SIN_DATOS = "00000000-0000-0000-0000-000000000000";

    private static final Logger logger = Logger.getLogger(UsuarioInforme.class.getName());

    private static Supplier<String> proveedor =
            () -> System.getProperty(PROP_ID_USUARIO, ID_SIN_DATOS);

    private UsuarioInforme() {
    }

    /**
     * Sustituye el origen del identificador, por ejemplo por el de la sesión iniciada.
     *
     * @param nuevoProveedor origen que devuelve el UUID del usuario en forma de texto
     * @throws NullPointerException si {@code nuevoProveedor} es nulo
     */
    public static void fijarProveedor(Supplier<String> nuevoProveedor) {
        proveedor = Objects.requireNonNull(nuevoProveedor, "El proveedor no puede ser nulo");
    }

    /**
     * Devuelve el identificador de usuario válido para generar un informe.
     *
     * @return el UUID del usuario; si el valor configurado no es un UUID válido, devuelve {@link #ID_SIN_DATOS}
     */
    public static String obtenerId() {
        String id = proveedor.get();
        try {
            return UUID.fromString(id).toString();
        } catch (IllegalArgumentException | NullPointerException ex) {
            logger.log(Level.WARNING,
                    "Identificador de usuario no válido para informes; se usa el UUID sin datos.");
            return ID_SIN_DATOS;
        }
    }
}