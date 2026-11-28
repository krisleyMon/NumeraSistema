/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ReproductorDeSonidos;
import java.awt.event.ActionListener;

/**
 *
 * @author cisaa
 */
public class GUI_Juego extends javax.swing.JFrame {
 
    private PanelMulti panelMulti;
    private java.awt.CardLayout tarjetas;
    /**
     * Creates new form GUI_Juego
     */
    public GUI_Juego() { 
        initComponents();
        configurarPaneles();
    ReproductorDeSonidos.reproductorMusica("Ambientacion.mp3.mpeg");
    }
    
    public void addButtonListener(ActionListener listener){ 
        btnVolverMenu.setActionCommand("VOLVER");
        btnAnterior.setActionCommand("ANTERIOR");
        btnSiguiente.setActionCommand("SIGUIENTE");
        btnTiendaDeVidas.setActionCommand("TIENDA");
        
        btnVolverMenu.addActionListener(listener);
        btnAnterior.addActionListener(listener);
        btnSiguiente.addActionListener(listener);
        panelMulti.addButtonListener(listener);
        btnTiendaDeVidas.addActionListener(listener);
    }

    private void configurarPaneles() {
        tarjetas = new java.awt.CardLayout();
        pnlContenidoPregunta.setLayout(tarjetas);
        panelMulti = new PanelMulti();
        pnlContenidoPregunta.add(panelMulti, "MULTIPLE");
    }

    // Configura las opciones de respuesta múltiple.
    public void mostrarOpciones(String[] opciones) {
        panelMulti.mostrarOpciones(opciones);
    }

    // Obtiene la respuesta de opción múltiple.
    public String obtenerRespuestaMultiple(int opcion) {
        return panelMulti.obtenerRespuesta(opcion);
    }

    public void habilitarRespuestas(boolean habilitar) {
        panelMulti.habilitarOpciones(habilitar);
    }
  //Cambia el color de la opcion selecionada 
    public void cambioColor(int opcion,boolean correcta){
      //Envia la informacion al panel  
       panelMulti.CambiarColor(opcion, correcta);  
    }
    
    //Restaurar los colores 
    public void restaurarColores(){
        panelMulti.restaurarColor();
    }
     
    public void mostrarPregunta(String pregunta){
        lblOperacion.setText(pregunta);
    }
    
    public void mostrarInformacion(String nivel, int puntos, int vidas, int racha){
        lblNivel.setText(nivel); 
        lblPuntos.setText("Puntos: " + puntos);
        lblVidas.setText("Vidas: "+ vidas);
        lblRacha.setText("Racha: "+ racha);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBack = new javax.swing.JPanel();
        btnSiguiente = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        pnlContenidoPregunta = new javax.swing.JPanel();
        lblVidas = new javax.swing.JLabel();
        lblRacha = new javax.swing.JLabel();
        lblPuntos = new javax.swing.JLabel();
        lblNivel = new javax.swing.JLabel();
        btnTiendaDeVidas = new javax.swing.JButton();
        lblFondoPuntos = new javax.swing.JLabel();
        lblFondoNivel1 = new javax.swing.JLabel();
        lblFondoNivel = new javax.swing.JLabel();
        lblFondoRacha = new javax.swing.JLabel();
        lblFondoVidas = new javax.swing.JLabel();
        lblOperacion = new javax.swing.JLabel();
        lblPregunta = new javax.swing.JLabel();
        btnVolverMenu = new javax.swing.JButton();
        lblPanel = new javax.swing.JLabel();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SiguienteOff.png"))); // NOI18N
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setContentAreaFilled(false);
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/images/siguienteOn.png"))); // NOI18N
        pnlBack.add(btnSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 150, 90, 80));

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AnteriorOff (2).png"))); // NOI18N
        btnAnterior.setBorderPainted(false);
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.setFocusPainted(false);
        btnAnterior.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/images/anteriorOn (2).png"))); // NOI18N
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });
        pnlBack.add(btnAnterior, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 90, 80));

        pnlContenidoPregunta.setOpaque(false);
        pnlContenidoPregunta.setPreferredSize(new java.awt.Dimension(269, 98));

        javax.swing.GroupLayout pnlContenidoPreguntaLayout = new javax.swing.GroupLayout(pnlContenidoPregunta);
        pnlContenidoPregunta.setLayout(pnlContenidoPreguntaLayout);
        pnlContenidoPreguntaLayout.setHorizontalGroup(
            pnlContenidoPreguntaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 269, Short.MAX_VALUE)
        );
        pnlContenidoPreguntaLayout.setVerticalGroup(
            pnlContenidoPreguntaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 98, Short.MAX_VALUE)
        );

        pnlBack.add(pnlContenidoPregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, -1, -1));

        lblVidas.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 10)); // NOI18N
        lblVidas.setText("Vida");
        pnlBack.add(lblVidas, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 50, 10));

        lblRacha.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 10)); // NOI18N
        lblRacha.setText(" Racha");
        pnlBack.add(lblRacha, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 50, 30));

        lblPuntos.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 10)); // NOI18N
        lblPuntos.setText(" Puntos");
        pnlBack.add(lblPuntos, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, 30));

        lblNivel.setBackground(new java.awt.Color(204, 0, 255));
        lblNivel.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 10)); // NOI18N
        lblNivel.setText("Nivel");
        pnlBack.add(lblNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, -1, -1));

        btnTiendaDeVidas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/botonTiendaVidas.png"))); // NOI18N
        btnTiendaDeVidas.setBorderPainted(false);
        btnTiendaDeVidas.setContentAreaFilled(false);
        btnTiendaDeVidas.setFocusPainted(false);
        btnTiendaDeVidas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTiendaDeVidasActionPerformed(evt);
            }
        });
        pnlBack.add(btnTiendaDeVidas, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 330, -1, -1));

        lblFondoPuntos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Amarrillo.png"))); // NOI18N
        pnlBack.add(lblFondoPuntos, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, 30));

        lblFondoNivel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Morado.png"))); // NOI18N
        pnlBack.add(lblFondoNivel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, -1, -1));

        lblFondoNivel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Morado.png"))); // NOI18N
        pnlBack.add(lblFondoNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 10, -1, -1));

        lblFondoRacha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Naranja.png"))); // NOI18N
        pnlBack.add(lblFondoRacha, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, -1, 30));

        lblFondoVidas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Rojo.png"))); // NOI18N
        pnlBack.add(lblFondoVidas, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 50, 30));

        lblOperacion.setFont(new java.awt.Font("Showcard Gothic", 1, 18)); // NOI18N
        pnlBack.add(lblOperacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 130, 240, 30));

        lblPregunta.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblPregunta.setText("Selecciona la respuesta correcta:");
        pnlBack.add(lblPregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 270, 30));

        btnVolverMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/PiraOff.png"))); // NOI18N
        btnVolverMenu.setBorderPainted(false);
        btnVolverMenu.setContentAreaFilled(false);
        btnVolverMenu.setFocusPainted(false);
        btnVolverMenu.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/images/MenuOff.png"))); // NOI18N
        btnVolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverMenuActionPerformed(evt);
            }
        });
        pnlBack.add(btnVolverMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, -1, 60));

        lblPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Panelito.png"))); // NOI18N
        pnlBack.add(lblPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 40, -1, -1));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo0.png"))); // NOI18N
        pnlBack.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVolverMenuActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnTiendaDeVidasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTiendaDeVidasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTiendaDeVidasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton btnTiendaDeVidas;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblFondoNivel;
    private javax.swing.JLabel lblFondoNivel1;
    private javax.swing.JLabel lblFondoPuntos;
    private javax.swing.JLabel lblFondoRacha;
    private javax.swing.JLabel lblFondoVidas;
    private javax.swing.JLabel lblNivel;
    private javax.swing.JLabel lblOperacion;
    private javax.swing.JLabel lblPanel;
    private javax.swing.JLabel lblPregunta;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblRacha;
    private javax.swing.JLabel lblVidas;
    private javax.swing.JPanel pnlBack;
    private javax.swing.JPanel pnlContenidoPregunta;
    // End of variables declaration//GEN-END:variables
}
