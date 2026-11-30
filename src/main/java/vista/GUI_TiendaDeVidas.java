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
public class GUI_TiendaDeVidas extends javax.swing.JFrame {

    public GUI_TiendaDeVidas() {
        initComponents();
    }
    
    public void addListener(ActionListener listener){
        
        btnComprar.setActionCommand("COMPRAR");
        btnVolver.setActionCommand("REGRESAR");
        
        btnComprar.addActionListener(listener);
        btnVolver.addActionListener(listener);
        
    }//Fin listener

    //Muestra los puntos y el nivel actual
    public void mostrarInf(int puntos, int nivel){
        
        lblPuntos.setText(" Puntos: " + puntos + " "); 
        lblNivel.setText(" Nivel: " + nivel + " ");
        
    }//Fin metodo
    
    //Muestra información luego de darle al bóton comprar
    /*El <html>, es algo que no se vio en clases, pero es muy útil ya que no lanza todo en el mismo lugar,
    es decir no se desborda sino que pasa a la sieguiente línea*/
    public void mostrarMensaje(String mensaje){
        lblInformacion.setText("<html>" + mensaje + ".<html>");
    }//Fin metodo
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFondoInstruciones = new javax.swing.JLabel();
        pnlBack = new javax.swing.JPanel();
        btnComprar = new javax.swing.JButton();
        lblInformacion = new javax.swing.JLabel();
        lblTiendaDeVidas = new javax.swing.JLabel();
        lblPuntos = new javax.swing.JLabel();
        lblNivel = new javax.swing.JLabel();
        lblCadaVidaCuesta = new javax.swing.JLabel();
        lblDeseasComprar = new javax.swing.JLabel();
        lblFondoInstruciones1 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();

        lblFondoInstruciones.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Expli.png"))); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnlBack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnComprar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Botón rosa brillante “Comprar”.png"))); // NOI18N
        btnComprar.setBorderPainted(false);
        btnComprar.setContentAreaFilled(false);
        btnComprar.setFocusPainted(false);
        btnComprar.addActionListener(this::btnComprarActionPerformed);
        pnlBack.add(btnComprar, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 110, -1, -1));

        lblInformacion.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        pnlBack.add(lblInformacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 190, 310, 100));

        lblTiendaDeVidas.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        lblTiendaDeVidas.setForeground(new java.awt.Color(255, 255, 255));
        lblTiendaDeVidas.setText("Tienda de vidas");
        pnlBack.add(lblTiendaDeVidas, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 2, -1, 40));

        lblPuntos.setBackground(new java.awt.Color(255, 255, 51));
        lblPuntos.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        lblPuntos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPuntos.setText(" Puntos ");
        lblPuntos.setOpaque(true);
        pnlBack.add(lblPuntos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 90, -1));

        lblNivel.setBackground(new java.awt.Color(204, 102, 255));
        lblNivel.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        lblNivel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNivel.setText("Nivel");
        lblNivel.setOpaque(true);
        pnlBack.add(lblNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 80, -1));

        lblCadaVidaCuesta.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        lblCadaVidaCuesta.setText("Cada vida cuesta 20 puntos");
        pnlBack.add(lblCadaVidaCuesta, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, -1, -1));

        lblDeseasComprar.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        lblDeseasComprar.setText("¿Deseas comprar una vida?");
        pnlBack.add(lblDeseasComprar, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, -1, -1));

        lblFondoInstruciones1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Expli.png"))); // NOI18N
        pnlBack.add(lblFondoInstruciones1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 440, 330));

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackOn.png"))); // NOI18N
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setMaximumSize(new java.awt.Dimension(29, 29));
        btnVolver.setMinimumSize(new java.awt.Dimension(29, 29));
        btnVolver.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackOff.png"))); // NOI18N
        btnVolver.addActionListener(this::btnVolverActionPerformed);
        pnlBack.add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 320, 170, 80));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo0.png"))); // NOI18N
        lblFondo.setText("jLabel1");
        lblFondo.setPreferredSize(new java.awt.Dimension(640, 400));
        pnlBack.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 590, 450));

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

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnComprarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnComprarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnComprar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblCadaVidaCuesta;
    private javax.swing.JLabel lblDeseasComprar;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblFondoInstruciones;
    private javax.swing.JLabel lblFondoInstruciones1;
    private javax.swing.JLabel lblInformacion;
    private javax.swing.JLabel lblNivel;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblTiendaDeVidas;
    private javax.swing.JPanel pnlBack;
    // End of variables declaration//GEN-END:variables
}
