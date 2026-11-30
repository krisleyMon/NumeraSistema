/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author krisl
 */
public class InfoPartida {

    private ArrayList<String> informacion = new ArrayList<>();
    private String titulo;
    private String retroalimentacion;

   public InfoPartida(Jugador jugador, String consejo) {
        cargarInformacion(jugador);
        cargarRetroalimentacion(jugador, consejo);
    }

    // Carga la información de los tres niveles
    private void cargarInformacion(Jugador jugador) {


        informacion.add(jugador.getNombre() + " ¡HAS TERMINADO EL \nNIVEL " +jugador.getNivelActual() + "!"

                + "\nRacha de respuestas correctas: " + jugador.getRacha()
                + "\nTotal Puntos: " + jugador.getPuntos()
                + "\n Total de vidas de partida: " + jugador.getVidas()
                + "\n Respuestas correctas: "+jugador.getRespuestasCorrectas()
                 + "\n Respuestas Incorrectas: "+jugador.getRespuestasIncorrectas()
        );

    }
    public void cargarRetroalimentacion(Jugador jugador, String consejo) {
        titulo = "¡Repasemos!";
        retroalimentacion = "Esto fue lo que fallaste:\n";
        for (String linea : jugador.getRetroalimentacion()) {
            retroalimentacion += "\n- " + linea;
        }
        retroalimentacion += "\n\n" + consejo;
    }
    // Devuelve la información según el nivel
    public String obtenerInformacion(int posicion) {

        return informacion.get(posicion);

    }
    
    public String obtenerTitulo() {
        return titulo;
    }
    
    public String obtenerRetroalimentacion() {
        return retroalimentacion;
    }

}
