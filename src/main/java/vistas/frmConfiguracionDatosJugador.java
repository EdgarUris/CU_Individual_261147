/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistas;

import controlador.ControladorConfiguracion;
import entidades.Avatar;
import entidades.Color;
import interfaces.IObservador;
import modelos.ColoresJuego;
import modelos.PerfilJugador;

/**
 * Vista de datos del jugador. Implementa IObservador: se actualiza cuando el
 * perfil o la paleta de colores cambian.
 *
 * @author Edgar Urias
 */
public class frmConfiguracionDatosJugador extends javax.swing.JFrame implements IObservador {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmConfiguracionDatosJugador.class.getName());

    public Avatar AvatarElegido;
    private ControladorConfiguracion controlador;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JPanel pnlVistaPreviaColores;
    private javax.swing.JLabel lblMensaje;

    /**
     * Creates new form frmConfiguracionDatosJugador
     */
    public frmConfiguracionDatosJugador() {
        this(null);
    }

    public frmConfiguracionDatosJugador(ControladorConfiguracion controlador) {
        this.controlador = controlador;
        initComponents();
        construirInterfaz();

        if (controlador != null) {
            controlador.agregarObservador(this);
            actualizarPerfil(controlador.getPerfil());
            cargarColores(controlador.getColoresJuego());
        }
    }

    /** Controles agregados por codigo; se pueden trasladar al editor de forms. */
    private void construirInterfaz() {
        getContentPane().setLayout(new java.awt.BorderLayout());
        javax.swing.JPanel principal = new javax.swing.JPanel(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(8, 8, 8, 8);
        gbc.anchor = java.awt.GridBagConstraints.WEST;

        txtUsername = new javax.swing.JTextField(16);
        javax.swing.JButton btnGuardar = new javax.swing.JButton("Guardar perfil");
        javax.swing.JButton btnElegir = new javax.swing.JButton("Elegir avatar");
        lblAvatar = new javax.swing.JLabel("Avatar: -");
        pnlVistaPreviaColores = new javax.swing.JPanel(new java.awt.GridLayout(1, 4, 4, 4));
        lblMensaje = new javax.swing.JLabel(" ");

        gbc.gridx = 0;
        gbc.gridy = 0;
        principal.add(new javax.swing.JLabel("Nombre de usuario:"), gbc);
        gbc.gridx = 1;
        principal.add(txtUsername, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        principal.add(btnGuardar, gbc);
        gbc.gridx = 1;
        principal.add(btnElegir, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        principal.add(lblAvatar, gbc);
        gbc.gridy = 3;
        principal.add(pnlVistaPreviaColores, gbc);
        gbc.gridy = 4;
        principal.add(lblMensaje, gbc);

        getContentPane().add(principal, java.awt.BorderLayout.CENTER);
        btnGuardar.addActionListener(evt -> guardarPerfil());
        btnElegir.addActionListener(evt -> elegirAvatar());
    }

    public void guardarPerfil() {
        if (controlador == null) {
            return;
        }
        if (controlador.guardarPerfil(txtUsername.getText(), controlador.getIdAvataSeleccionado())) {
            mostrarMensaje("Perfil guardado correctamente.");
        } else {
            mostrarMensaje("Datos invalidos: de 3 a 16 caracteres, empieza con letra y solo letras, numeros o _.");
        }
    }

    public void elegirAvatar() {
        if (controlador != null) {
            controlador.verCatalogoAvatares();
        }
    }

    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    public void actualizarPerfil(PerfilJugador perfil) {
        if (perfil == null) {
            return;
        }
        txtUsername.setText(perfil.getUsername());
        AvatarElegido = perfil.getAvatar();
        lblAvatar.setText("Avatar: " + (AvatarElegido == null ? "-" : AvatarElegido.getNombreAvatar()));
    }

    public void cargarColores(ColoresJuego coloresJuego) {
        pnlVistaPreviaColores.removeAll();
        if (coloresJuego != null) {
            for (Color color : coloresJuego.getColores()) {
                javax.swing.JPanel celda = new javax.swing.JPanel();
                celda.setBackground(new java.awt.Color(Integer.parseInt(color.getCodHex(), 16)));
                pnlVistaPreviaColores.add(celda);
            }
        }
        pnlVistaPreviaColores.revalidate();
        pnlVistaPreviaColores.repaint();
    }

    @Override
    public void actualizar() {
        if (controlador != null) {
            actualizarPerfil(controlador.getPerfil());
            cargarColores(controlador.getColoresJuego());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 775, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 512, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ControladorConfiguracion().abrirConfigJugador());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
