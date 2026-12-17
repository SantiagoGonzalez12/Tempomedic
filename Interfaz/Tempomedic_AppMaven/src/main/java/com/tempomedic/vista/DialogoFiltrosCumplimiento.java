/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.tempomedic.vista;

import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComponent;
import javax.swing.JSpinner;
import javax.swing.KeyStroke;

/**
 * Diálogo modal para elegir los filtros del informe de cumplimiento: rango de fechas (inicio y fin), medicamento concreto o todos, y la opción de
 * incluir todo el histórico.
 *
 * El diálogo no genera el informe: solo recoge los filtros. Quien lo abre debe consultar {@link #isAceptado()} al cerrarse y leer después los valores
 * con los getters.
 *
 * @author Santiago González
 * @version 1.0
 */
public class DialogoFiltrosCumplimiento extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoFiltrosCumplimiento.class.getName());

    /**
     * Creates new form DialogoFiltrosCumplimiento
     */
    public DialogoFiltrosCumplimiento(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        configurarDialogo();
        pack();
        setLocationRelativeTo(parent);
    }
    
    /**
    * Configura formato de fechas, valores por defecto y atajos de teclado.
    */
    private void configurarDialogo() {
       spnFechaInicio.setEditor(new JSpinner.DateEditor(spnFechaInicio, "dd/MM/yyyy"));
       spnFechaFin.setEditor(new JSpinner.DateEditor(spnFechaFin, "dd/MM/yyyy"));

       LocalDate hoy = LocalDate.now();
       spnFechaFin.setValue(aDate(hoy));
       spnFechaInicio.setValue(aDate(hoy.minusMonths(1)));

       lblMensaje.setText(" ");
       getRootPane().setDefaultButton(btnGenerarInforme);
       getRootPane().registerKeyboardAction(
           e -> dispose(),
           KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
           JComponent.WHEN_IN_FOCUSED_WINDOW);
    }
    
    /** Texto de la opción por defecto del desplegable de medicamentos. */
    public static final String OPCION_TODOS = "Todos los medicamentos";

    /** Indica si el usuario cerró el diálogo pulsando "Generar informe". */
    private boolean aceptado;
    
    /**
    * Convierte una fecha local en el tipo que usa el modelo del JSpinner.
    *
    * @param fecha fecha a convertir.
    * @return la misma fecha a las 00:00 de la zona horaria del sistema.
    */
    private static Date aDate(LocalDate fecha) {
        return Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Lee el valor de un selector de fecha como fecha local.
     *
     * @param selector spinner con modelo de fecha.
     * @return la fecha seleccionada, sin hora.
     */
    private static LocalDate leerFecha(JSpinner selector) {
        return ((Date) selector.getValue()).toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Activa o desactiva los selectores de fecha según el checkbox
     * "Todo el histórico" y limpia el mensaje anterior.
     */
    private void actualizarEstadoFechas() {
        boolean usarRango = !chkTodoHistorico.isSelected();
        spnFechaInicio.setEnabled(usarRango);
        spnFechaFin.setEnabled(usarRango);
        lblMensaje.setText(" ");
    }

    /**
     * Comprueba que el rango de fechas sea coherente. Si no lo es, muestra un
     * mensaje de texto y devuelve el foco al selector de fecha fin.
     *
     * @return {@code true} si los filtros son válidos.
     */
    private boolean validarFiltros() {
        if (chkTodoHistorico.isSelected()) {
            return true;
        }
        if (leerFecha(spnFechaFin).isBefore(leerFecha(spnFechaInicio))) {
            lblMensaje.setText("Error: la fecha de fin no puede ser anterior a la fecha de inicio.");
            spnFechaFin.requestFocusInWindow();
            return false;
        }
        lblMensaje.setText(" ");
        return true;
    }
    
    /**
    * Indica si el usuario confirmó los filtros con "Generar informe".
    *
    * @return {@code false} si cerró con Cancelar, Esc o la X de la ventana.
    */
    public boolean isAceptado() {
        return aceptado;
    }

    /**
     * Devuelve la fecha de inicio del filtro.
     *
     * @return la fecha de inicio, o {@code null} si se eligió "Todo el histórico".
     */
    public LocalDate getFechaInicio() {
        return chkTodoHistorico.isSelected() ? null : leerFecha(spnFechaInicio);
    }

    /**
     * Devuelve la fecha de fin del filtro.
     *
     * @return la fecha de fin, o {@code null} si se eligió "Todo el histórico".
     */
    public LocalDate getFechaFin() {
        return chkTodoHistorico.isSelected() ? null : leerFecha(spnFechaFin);
    }

    /**
     * Devuelve el medicamento elegido en el desplegable.
     *
     * @return el nombre del medicamento, o {@code null} si se eligió
     *         "Todos los medicamentos".
     */
    public String getMedicamentoSeleccionado() {
        String elegido = (String) cmbMedicamento.getSelectedItem();
        return OPCION_TODOS.equals(elegido) ? null : elegido;
    }

    /**
     * Rellena el desplegable con los medicamentos del usuario, manteniendo
     * la opción "Todos los medicamentos" como primera.
     *
     * @param nombres nombres de los medicamentos a mostrar.
     */
    public void cargarMedicamentos(List<String> nombres) {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        modelo.addElement(OPCION_TODOS);
        for (String nombre : nombres) {
            modelo.addElement(nombre);
        }
        cmbMedicamento.setModel(modelo);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlContenido = new javax.swing.JPanel();
        lblFechaInicio = new javax.swing.JLabel();
        spnFechaInicio = new javax.swing.JSpinner();
        lblFechaFin = new javax.swing.JLabel();
        spnFechaFin = new javax.swing.JSpinner();
        lblMedicamento = new javax.swing.JLabel();
        cmbMedicamento = new javax.swing.JComboBox<>();
        chkTodoHistorico = new javax.swing.JCheckBox();
        lblMensaje = new javax.swing.JLabel();
        pnlBotones = new javax.swing.JPanel();
        btnCancelar = new javax.swing.JButton();
        btnGenerarInforme = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Filtros de cumplimiento");
        setBackground(new java.awt.Color(186, 209, 217));
        setMinimumSize(new java.awt.Dimension(480, 300));
        setModal(true);

        pnlContenido.setBackground(new java.awt.Color(186, 209, 217));
        pnlContenido.setPreferredSize(new java.awt.Dimension(400, 306));
        pnlContenido.setLayout(new java.awt.GridBagLayout());

        lblFechaInicio.setDisplayedMnemonic('I');
        lblFechaInicio.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lblFechaInicio.setForeground(new java.awt.Color(59, 106, 118));
        lblFechaInicio.setLabelFor(spnFechaInicio);
        lblFechaInicio.setText("Fecha inicio");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(16, 16, 8, 8);
        pnlContenido.add(lblFechaInicio, gridBagConstraints);

        spnFechaInicio.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        spnFechaInicio.setModel(new javax.swing.SpinnerDateModel());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(16, 0, 8, 16);
        pnlContenido.add(spnFechaInicio, gridBagConstraints);

        lblFechaFin.setDisplayedMnemonic('F');
        lblFechaFin.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lblFechaFin.setForeground(new java.awt.Color(59, 106, 118));
        lblFechaFin.setLabelFor(spnFechaFin);
        lblFechaFin.setText("Fecha fin");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 16, 8, 8);
        pnlContenido.add(lblFechaFin, gridBagConstraints);

        spnFechaFin.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        spnFechaFin.setModel(new javax.swing.SpinnerDateModel());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 8, 16);
        pnlContenido.add(spnFechaFin, gridBagConstraints);

        lblMedicamento.setDisplayedMnemonic('M');
        lblMedicamento.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lblMedicamento.setForeground(new java.awt.Color(59, 106, 118));
        lblMedicamento.setLabelFor(cmbMedicamento);
        lblMedicamento.setText("Medicamento");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 16, 8, 8);
        pnlContenido.add(lblMedicamento, gridBagConstraints);

        cmbMedicamento.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cmbMedicamento.setForeground(new java.awt.Color(59, 106, 118));
        cmbMedicamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos los medicamentos" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 8, 16);
        pnlContenido.add(cmbMedicamento, gridBagConstraints);

        chkTodoHistorico.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        chkTodoHistorico.setForeground(new java.awt.Color(59, 106, 118));
        chkTodoHistorico.setMnemonic('T');
        chkTodoHistorico.setText("Todo el histórico");
        chkTodoHistorico.addActionListener(this::chkTodoHistoricoActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 16, 8, 16);
        pnlContenido.add(chkTodoHistorico, gridBagConstraints);

        lblMensaje.setText(" ");
        lblMensaje.setMinimumSize(new java.awt.Dimension(10, 24));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 16, 8, 16);
        pnlContenido.add(lblMensaje, gridBagConstraints);

        pnlBotones.setBackground(new java.awt.Color(186, 209, 217));
        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));

        btnCancelar.setBackground(new java.awt.Color(59, 106, 118));
        btnCancelar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelar.setMnemonic('C');
        btnCancelar.setText("Cancelar");
        btnCancelar.setMargin(new java.awt.Insets(10, 20, 10, 20));
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);
        pnlBotones.add(btnCancelar);

        btnGenerarInforme.setBackground(new java.awt.Color(59, 106, 118));
        btnGenerarInforme.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnGenerarInforme.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerarInforme.setMnemonic('G');
        btnGenerarInforme.setText("Generar informe");
        btnGenerarInforme.setMargin(new java.awt.Insets(10, 20, 10, 20));
        btnGenerarInforme.addActionListener(this::btnGenerarInformeActionPerformed);
        pnlBotones.add(btnGenerarInforme);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.PAGE_END;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 16, 16, 16);
        pnlContenido.add(pnlBotones, gridBagConstraints);

        getContentPane().add(pnlContenido, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void btnGenerarInformeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarInformeActionPerformed
        if (!validarFiltros()) {
            return;
        }
        aceptado = true;
        dispose();
    }//GEN-LAST:event_btnGenerarInformeActionPerformed

    private void chkTodoHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkTodoHistoricoActionPerformed
        actualizarEstadoFechas();
    }//GEN-LAST:event_chkTodoHistoricoActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogoFiltrosCumplimiento dialog = new DialogoFiltrosCumplimiento(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosed(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGenerarInforme;
    private javax.swing.JCheckBox chkTodoHistorico;
    private javax.swing.JComboBox<String> cmbMedicamento;
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblMedicamento;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JSpinner spnFechaFin;
    private javax.swing.JSpinner spnFechaInicio;
    // End of variables declaration//GEN-END:variables
}
