package com.tempomedic.informes;

import com.tempomedic.dao.ConexionBD;
import com.tempomedic.vista.informes.UsuarioInforme;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Window;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JDialog;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.swing.JRViewer;

/**
 * Servicio encargado de cargar, rellenar y mostrar los informes JasperReports
 * de la aplicación Tempomedic.
 *
 * @author Santiago González
 * @version 1.1
 */
public class ServicioInformes {

    private static final String RUTA_BASE_PLANTILLAS = "/informes/";

    private ServicioInformes() {
    }

    /**
     * Carga y compila una plantilla .jrxml ubicada en src/main/resources/informes/
     *
     * @param nombreArchivoJrxml nombre del archivo .jrxml (ej. "agenda_citas.jrxml")
     * @return informe compilado listo para rellenar
     * @throws JRException si no se encuentra la plantilla o falla la compilación
     */
    public static JasperReport cargarPlantilla(String nombreArchivoJrxml) throws JRException {
        String rutaCompleta = RUTA_BASE_PLANTILLAS + nombreArchivoJrxml;
        InputStream flujoPlantilla = ServicioInformes.class.getResourceAsStream(rutaCompleta);

        if (flujoPlantilla == null) {
            throw new JRException("No se encontró la plantilla en el classpath: " + rutaCompleta);
        }

        return JasperCompileManager.compileReport(flujoPlantilla);
    }

    /**
     * Carga un informe ya compilado (.jasper) o, si no existe, compila su .jrxml.
     *
     * @param nombreBase nombre sin extensión (ej. "agenda_citas")
     * @return informe compilado
     * @throws JRException si no se encuentra ninguno de los dos archivos
     */
    public static JasperReport obtenerInformeCompilado(String nombreBase) throws JRException {
        String rutaJasper = RUTA_BASE_PLANTILLAS + nombreBase + ".jasper";
        InputStream flujoJasper = ServicioInformes.class.getResourceAsStream(rutaJasper);
        if (flujoJasper != null) {
            return (JasperReport) JRLoader.loadObject(flujoJasper);
        }
        return cargarPlantilla(nombreBase + ".jrxml");
    }

    /**
     * Rellena el informe indicado con la conexión activa a Neon y el usuario actual.
     *
     * @param nombreBase nombre sin extensión (ej. "agenda_citas")
     * @param parametrosExtra parámetros adicionales opcionales (como fechas de filtro)
     * @return documento JasperPrint listo para visualizar o exportar
     * @throws JRException si no hay conexión o falla el relleno del informe
     */
    public static JasperPrint generarInformeUsuario(String nombreBase, Map<String, Object> parametrosExtra)
            throws JRException {
        Connection conexion = ConexionBD.getConexion();
        if (conexion == null) {
            throw new JRException("No se pudo establecer conexión con la base de datos.");
        }

        JasperReport reporte = obtenerInformeCompilado(nombreBase);
        Map<String, Object> parametros = new HashMap<>();
        if (parametrosExtra != null) {
            parametros.putAll(parametrosExtra);
        }
        parametros.put("ID_USUARIO", UsuarioInforme.obtenerId());

        return JasperFillManager.fillReport(reporte, parametros, conexion);
    }

    /**
     * Abre una ventana modal con el visor de JasperReports para mostrar el informe.
     * Debe invocarse desde el Event Dispatch Thread (EDT).
     *
     * @param padre ventana propietaria del diálogo
     * @param titulo título de la ventana del visor
     * @param jasperPrint informe ya rellenado
     */
    public static void mostrarVisor(Window padre, String titulo, JasperPrint jasperPrint) {
        JDialog dialogo = new JDialog(padre, titulo, JDialog.ModalityType.APPLICATION_MODAL);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(new JRViewer(jasperPrint), BorderLayout.CENTER);
        dialogo.setPreferredSize(new Dimension(920, 680));
        dialogo.pack();
        dialogo.setLocationRelativeTo(padre);
        dialogo.setVisible(true);
    }
}