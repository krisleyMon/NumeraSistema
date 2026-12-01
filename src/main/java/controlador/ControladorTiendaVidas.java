/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Jugador;
import modelo.TiendaDeVidas;
import vista.GUI_Juego;
import vista.GUI_TiendaDeVidas;

/**
 *
 * @author Heyerick-PC
 */
public class ControladorTiendaVidas implements ActionListener {

    //Llamados
    private GUI_TiendaDeVidas vistaTienda;
    private Jugador jugador;
    private TiendaDeVidas tienda = new TiendaDeVidas();
    private GUI_Juego vistaJuego;
    private ControladorJuego controladorJuego;

    //Constructor
    public ControladorTiendaVidas(GUI_TiendaDeVidas vistaTienda, Jugador jugador,
            GUI_Juego vistaJuego, ControladorJuego controladorJuego) {
        this.vistaTienda = vistaTienda;
        this.jugador = jugador;
        this.vistaJuego = vistaJuego;
        this.controladorJuego = controladorJuego;

        vistaTienda.addListener((ActionListener) this);
        vistaTienda.mostrarInf(jugador.getPuntos(), jugador.getNivelActual());
    }//Fin constructor

    @Override
    public void actionPerformed(ActionEvent e) {
        String opciones = e.getActionCommand();

        switch (opciones) {
            case "COMPRAR":
                comprarVida();
                break;
            case "REGRESAR":
                regresarNivelActual();
                break;
        }//Fin switch
    }//Fin @Override

    //Comprar
    private void comprarVida() {
        if (tienda.comprarVida(jugador)) {
            vistaTienda.mostrarMensaje("¡Has comprado una vida! Ahora tienes " + jugador.getVidas() + " vidas");

        } else if (jugador.getVidas() >= 3) {
            vistaTienda.mostrarMensaje("No has podido comprar una vida, el límite de vidas es 3");

        } else {
            vistaTienda.mostrarMensaje("No puedes comprar vidas, no tienes puntos suficientes, una vida cuesta 20 puntos");

        }//Fin if-else

        vistaTienda.mostrarInf(jugador.getPuntos(), jugador.getNivelActual());
    }//Fin metodo

    //Regresa al nivel actual, tratando de no eliminar el progreso
    private void regresarNivelActual() {
        vistaTienda.dispose();
        controladorJuego.actualizarInformacion();
        vistaJuego.setVisible(true);
    }//Fin metodo

}//Fin clase
