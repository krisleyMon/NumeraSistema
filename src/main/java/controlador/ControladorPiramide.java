/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Piramide;
import vista.GUI_Explicacion;
import vista.GUI_Piramide;
import vista.GUI_Portada;

/**
 *
 * @author cisaa
 */
public class ControladorPiramide implements ActionListener{
    
    private GUI_Piramide vistaPiramide;
    
    private Piramide modeloPiramide;

    private GUI_Portada vista;
    
    
    private int paginaActual = 0;

    public ControladorPiramide(GUI_Piramide vistaPiramide, GUI_Portada vista) {
        this.vistaPiramide = vistaPiramide;
        this.vista = vista;
        this.modeloPiramide = new Piramide();

        vistaPiramide.addButtonListener(this);
        refrescarNiveles();
    }


    @Override
    public void actionPerformed(ActionEvent e) {
       String op = e.getActionCommand();

        switch (op) {
            case "NIVEL1":
                abrirNivel1();
                break;
            case "NIVEL2":
                abrirNivel2();
                break;
            case "NIVEL3":
                abrirNivel3();
                break;
            case "VOLVER":
                volverMenu();
                break;
        }
    }
    
    private void abrirNivel1() {
        GUI_Explicacion vistaExpli = new GUI_Explicacion();
        ControladorExplicacion controladorExpli = new ControladorExplicacion(vistaExpli, vistaPiramide);

        vistaPiramide.setVisible(false);
        vistaExpli.setLocationRelativeTo(null);
        vistaExpli.setVisible(true);
    }

    private void abrirNivel2() {
        // Aquí abres el Nivel 2
    }

    private void abrirNivel3() {
        // Aquí abres el Nivel 3
    }

   public void volverMenu() {
        vistaPiramide.dispose();
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
   
    public void refrescarNiveles() {
    vistaPiramide.actualizarEstadoNiveles(
        modeloPiramide.estaDesbloqueado(1),
        modeloPiramide.estaDesbloqueado(2),
        modeloPiramide.estaDesbloqueado(3)
    );
}
}