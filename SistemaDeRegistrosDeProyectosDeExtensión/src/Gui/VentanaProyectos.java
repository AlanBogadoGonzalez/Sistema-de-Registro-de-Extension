
package Gui;

import Excepciones.DuracionInvalidaException;
import Modelo.Proyecto;
import Modelo.ProyectoSocial;
import Modelo.ProyectoInvestigacion;
import Persistencia.GestorGenerico;
import Persistencia.ArchivoGestor;
import javax.swing.JOptionPane;

public class VentanaProyectos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaProyectos.class.getName());

    // Instanciamos el gestor genérico especificando que usará la clase Proyecto
    private GestorGenerico<Proyecto> gestorProyectos;

    public VentanaProyectos() {
        initComponents();
        gestorProyectos = new GestorGenerico<>();   // Surge a partir de la prohíbición de instanciar el ArrayList directamente en el JFrame
        cargarDatosPrevios();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        chkFinanciacion = new javax.swing.JCheckBox();
        btnExportar = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        comboTipo = new javax.swing.JComboBox<>();
        txtTitulo = new javax.swing.JTextField();
        txtResponsable = new javax.swing.JTextField();
        txtEspecifico = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtDuracion = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        comboFuente = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaProyectos = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        Especificaciones = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setBackground(new java.awt.Color(72, 118, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(72, 118, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Registro de Proyecto de Extensión");

        chkFinanciacion.setText("Financiación");
        chkFinanciacion.addActionListener(this::chkFinanciacionActionPerformed);

        btnExportar.setText("Exportar TXT");
        btnExportar.addActionListener(this::btnExportarActionPerformed);

        btnRegistrar.setText("REGISTRAR PROYECTO");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        comboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Investigacion", "Social" }));
        comboTipo.addActionListener(this::comboTipoActionPerformed);

        txtTitulo.addActionListener(this::txtTituloActionPerformed);

        txtEspecifico.addActionListener(this::txtEspecificoActionPerformed);

        jLabel2.setText("Titulo");

        jLabel3.setText("Responsable");

        txtDuracion.addActionListener(this::txtDuracionActionPerformed);

        jLabel4.setText("Duracion");

        txtMonto.setEnabled(false);
        txtMonto.addActionListener(this::txtMontoActionPerformed);

        comboFuente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Itaipú", "CONACYT", "Rectorado" }));
        comboFuente.setEnabled(false);
        comboFuente.addActionListener(this::comboFuenteActionPerformed);

        jLabel5.setText("Fuente");

        jLabel6.setText("Monto");
        jLabel6.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentHidden(java.awt.event.ComponentEvent evt) {
                jLabel6ComponentHidden(evt);
            }
        });

        txtAreaProyectos.setColumns(20);
        txtAreaProyectos.setRows(5);
        jScrollPane1.setViewportView(txtAreaProyectos);

        jLabel7.setText("Tipo de Extensión");

        Especificaciones.setText("Línea de Investigación:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnRegistrar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnExportar))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3)
                                .addComponent(jLabel4)
                                .addComponent(jLabel7)
                                .addComponent(Especificaciones)
                                .addComponent(chkFinanciacion)
                                .addComponent(jLabel6)
                                .addComponent(jLabel5))
                            .addGap(104, 104, 104)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(comboFuente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(comboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtResponsable, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(txtTitulo, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(txtDuracion, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(txtMonto)
                                .addComponent(txtEspecifico))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(56, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEspecifico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Especificaciones))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkFinanciacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(comboFuente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExportar)
                    .addComponent(btnRegistrar))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkFinanciacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkFinanciacionActionPerformed
        if (chkFinanciacion.isSelected()) {
                txtMonto.setEnabled(true);
                comboFuente.setEnabled(true);
            } else {
                txtMonto.setEnabled(false);
                txtMonto.setText("");
                comboFuente.setEnabled(false);
            }
    }//GEN-LAST:event_chkFinanciacionActionPerformed

    private void txtMontoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMontoActionPerformed
        
    }//GEN-LAST:event_txtMontoActionPerformed

    private void txtTituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTituloActionPerformed
        
    }//GEN-LAST:event_txtTituloActionPerformed

    private void txtDuracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDuracionActionPerformed
        
    }//GEN-LAST:event_txtDuracionActionPerformed

    private void comboFuenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboFuenteActionPerformed
        
    }//GEN-LAST:event_comboFuenteActionPerformed

    private void comboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboTipoActionPerformed
        String seleccion = comboTipo.getSelectedItem().toString();
        if (seleccion.equals("Social")) {
            Especificaciones.setText("Comunidad Beneficiada:");
        } else {
            Especificaciones.setText("Línea de Investigación:");
        }
    }//GEN-LAST:event_comboTipoActionPerformed

    private void txtEspecificoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEspecificoActionPerformed

    }//GEN-LAST:event_txtEspecificoActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            ArchivoGestor.exportarTXT(gestorProyectos.obtenerLista());
            JOptionPane.showMessageDialog(this, "Reporte reporte.txt generado exitosamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al crear archivo de texto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            // Obtener atributos
            String titulo = txtTitulo.getText().trim();
            String resp = txtResponsable.getText().trim();
            String tipo = comboTipo.getSelectedItem().toString();
            String especifico = txtEspecifico.getText().trim(); // Comunidad o Línea
            
            if (titulo.isEmpty() || resp.isEmpty() || especifico.isEmpty()) {
                throw new Exception("Complete todos los campos obligatorios.");
            }

            int duracion;
            try {
                duracion = Integer.parseInt(txtDuracion.getText().trim());
            } catch (NumberFormatException ex) {
                throw new Exception("La duración debe ser un número entero.");
            }

            if (duracion < 1 || duracion > 24) { throw new DuracionInvalidaException("La duración debe estar entre 1 y 24 hs."); }

            // Capturar datos de financiación en caso de chequear
            boolean Fin = chkFinanciacion.isSelected();
            String monto = Fin ? txtMonto.getText().trim() : "0";
            String fuente = Fin ? comboFuente.getSelectedItem().toString() : "";

            if (Fin && monto.isEmpty()) throw new Exception("Debe ingresar un monto si solicita financiación.");

            Proyecto nuevoProyecto;
            if (tipo.equals("Social")) {
                nuevoProyecto = new ProyectoSocial(titulo, resp, duracion, Fin, monto, fuente, especifico);
            } else {
                nuevoProyecto = new ProyectoInvestigacion(titulo, resp, duracion, Fin, monto, fuente, especifico);
            }

            // Agregar, Guardar y Refrescar
            gestorProyectos.agregar(nuevoProyecto);
            ArchivoGestor.guardarBinario(gestorProyectos.obtenerLista());
            actualizarPantalla();
            
            JOptionPane.showMessageDialog(this, "Proyecto Registrado.");

        } catch (DuracionInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en Reglas", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void jLabel6ComponentHidden(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jLabel6ComponentHidden
        
    }//GEN-LAST:event_jLabel6ComponentHidden

    private void actualizarPantalla() {
        txtAreaProyectos.setText("");                                           // Limpiar el área de texto
        java.util.List<Proyecto> listaActual = gestorProyectos.obtenerLista();  // Obtener la lista actualizada

        if (listaActual.isEmpty()) {
            txtAreaProyectos.setText("No hay proyectos registrados actualmente en el sistema.");
            return;
        }

        for (Proyecto p : listaActual) txtAreaProyectos.append(p.generarResumen() + "\n");
    }
    
    private void cargarDatosPrevios() {
        try {
            gestorProyectos.reemplazarLista(ArchivoGestor.leerBinario());
            actualizarPantalla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando .dat", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new VentanaProyectos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Especificaciones;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JCheckBox chkFinanciacion;
    private javax.swing.JComboBox<String> comboFuente;
    private javax.swing.JComboBox<String> comboTipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtAreaProyectos;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtEspecifico;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtResponsable;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
