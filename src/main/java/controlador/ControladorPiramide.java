/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Piramide;
import modelo.Registro;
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
    private Registro registro = new Registro();
    
    private int paginaActual = 0;

    public ControladorPiramide(GUI_Piramide vistaPiramide, GUI_Portada vista, Registro registro) {
        this.vistaPiramide = vistaPiramide;
        this.vista = vista;
        this.modeloPiramide = new Piramide(registro.getNombre(), registro.getEdad());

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
    
    public void abrirNivel1() {
        GUI_Explicacion vistaExpli = new GUI_Explicacion();
        ControladorExplicacion controladorExpli = new ControladorExplicacion(vistaExpli, vistaPiramide,modeloPiramide, 1);

        vistaPiramide.setVisible(false);
        vistaExpli.setLocationRelativeTo(null);
        vistaExpli.setVisible(true);
    }

    public void abrirNivel2() {
       if (!modeloPiramide.estaDesbloqueado(2)) {
            return;
        }
        GUI_Explicacion vistaExpli = new GUI_Explicacion();
        ControladorExplicacion controladorExpli = new ControladorExplicacion(vistaExpli, vistaPiramide, modeloPiramide, 2);

        vistaPiramide.setVisible(false);
        vistaExpli.setLocationRelativeTo(null);
        vistaExpli.setVisible(true);
    }

    public void abrirNivel3() {
         if (!modeloPiramide.estaDesbloqueado(3)) {
        return;
    }
    GUI_Explicacion vistaExpli = new GUI_Explicacion();
    ControladorExplicacion controladorExpli = new ControladorExplicacion(vistaExpli, vistaPiramide, modeloPiramide, 3);
    
    vistaPiramide.setVisible(false);
    vistaExpli.setLocationRelativeTo(null);
    vistaExpli.setVisible(true);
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