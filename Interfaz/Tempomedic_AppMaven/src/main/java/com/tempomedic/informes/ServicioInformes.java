package com.tempomedic.informes;

import java.io.InputStream;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperReport;

public class ServicioInformes {

    private static final String RUTA_BASE_PLANTILLAS = "/informes/";

    /**
     * Carga y compila una plantilla .jrxml ubicada en src/main/resources/informes/
     */
    public static JasperReport cargarPlantilla(String nombreArchivoJrxml) throws JRException {
        String rutaCompleta = RUTA_BASE_PLANTILLAS + nombreArchivoJrxml;
        InputStream flujoPlantilla = ServicioInformes.class.getResourceAsStream(rutaCompleta);

        if (flujoPlantilla == null) {
            throw new JRException("No se encontró la plantilla en el classpath: " + rutaCompleta);
        }

        return JasperCompileManager.compileReport(flujoPlantilla);
    }
}