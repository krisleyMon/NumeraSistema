/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.PaginasExplicativas;
import modelo.Piramide;
import vista.GUI_Explicacion;
import vista.GUI_Juego;
import vista.GUI_Piramide;


/**
 *
 * @author cisaa
 */
public class ControladorExplicacion implements ActionListener{
    
    private GUI_Explicacion vistaExpli;
    private Piramide modeloPiramide;
    private GUI_Piramide vistaPiramide;
    private PaginasExplicativas modelo;
    private int numeroNivel;

    private int paginaActual = 0;

    public ControladorExplicacion(GUI_Explicacion vistaExpli, GUI_Piramide vistaPiramide,Piramide modeloPiramide,int numeroNivel) {
        this.vistaExpli = vistaExpli;
        this.vistaPiramide = vistaPiramide;
        this.modeloPiramide = modeloPiramide;
        this.numeroNivel = numeroNivel;

        modelo = new PaginasExplicativas(numeroNivel);
        vistaExpli.addButtonListener(this);

        mostrarPagina();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         String op = e.getActionCommand();
        switch (op) {
            case "VOLVER":
                volverPiramide();
                break;
            case "JUGAR":
                abrirJuego();
               break; 
            case "ANTERIOR":
                anterior();
               break; 
            case "SIGUIENTE":
                siguiente();
               break;    
        }
    }
    
    private void mostrarPagina() {

        vistaExpli.setTitulo(
                modelo.obtenerTitulo(paginaActual)
        );

        vistaExpli.setContenido(
                modelo.obtenerContenido(paginaActual)
        );

        vistaExpli.habilitarBotones(
                paginaActual > 0,
                paginaActual < modelo.cantidadPaginas() - 1,
                paginaActual == modelo.cantidadPaginas() - 1
        );
    }

    public void anterior() {

        if (paginaActual > 0) {

            paginaActual--;

            mostrarPagina();
        }
    }
    
      public void siguiente() {

        if (paginaActual < modelo.cantidadPaginas() - 1) {

            paginaActual++;

            mostrarPagina();
        }
    }

      //Esto para volver a la piramide
    public void volverPiramide() {
        vistaExpli.dispose();
        vistaPiramide.setLocationRelativeTo(null);
        vistaPiramide.setVisible(true);
    }

    
   public void abrirJuego() {
    GUI_Juego vistaJuego = new GUI_Juego();
    ControladorJuego controlador = new ControladorJuego(vistaJuego, vistaPiramide, modeloPiramide, numeroNivel - 1);

    vistaExpli.setVisible(false);
    vistaJuego.setLocationRelativeTo(null);
    vistaJuego.setVisible(true);
}
}
