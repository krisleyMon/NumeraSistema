/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;

/**
 *
 * @author Heyerick-PC
 */
public class GUI_Registro extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI_Registro.class.getName());

    public GUI_Registro() {
        initComponents();
        
    }

    public void addListenerRegistro(ActionListener listener){
        btnGuardar.setActionCommand("GUARDAR");
        btnVolver.setActionCommand("VOLVER");
        
        btnGuardar.addActionListener(listener);
        btnVolver.addActionListener(listener);
    }//Fin listener
    
    public String getNombre(){
        return txtNombre.getText().trim();
    }//Fin metodo
    
    public String getEdad(){
        return txtEdad.getText().trim();
    }//Fin metodo
    
    public void mostrarMensaje(String mensaje){
        txtFrase.setText(mensaje);
    }//Fin metodo
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBack = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtFrase = new javax.swing.JTextArea();
        txtEdad = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        lblEdad = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblRegistro = new javax.swing.JLabel();
        lblFondoInstruciones1 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnGuardar.setText("Guardar");
        pnlBack.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 200, -1, -1));

        txtFrase.setColumns(20);
        txtFrase.setRows(5);
        jScrollPane1.setViewportView(txtFrase);

        pnlBack.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 240, 310, 70));
        pnlBack.add(txtEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 170, 120, -1));
        pnlBack.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 110, 120, -1));

        lblEdad.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        lblEdad.setText("¿Cúal es tu edad?");
        pnlBack.add(lblEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 140, -1, -1));

        lblNombre.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        lblNombre.setText("¿Cómo te llamas?");
        pnlBack.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 80, -1, -1));

        lblRegistro.setFont(new java.awt.Font("Segoe UI Black", 3, 24)); // NOI18N
        lblRegistro.setForeground(new java.awt.Color(255, 255, 255));
        lblRegistro.setText("Registro");
        pnlBack.add(lblRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 10, 110, 40));

        lblFondoInstruciones1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Expli.png"))); // NOI18N
        pnlBack.add(lblFondoInstruciones1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 440, 330));

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackOn.png"))); // NOI18N
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackOff.png"))); // NOI18N
        pnlBack.add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, -1, 60));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo0.png"))); // NOI18N
        lblFondo.setAlignmentY(0.0F);
        pnlBack.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblFondoInstruciones1;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JPanel pnlBack;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextArea txtFrase;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
