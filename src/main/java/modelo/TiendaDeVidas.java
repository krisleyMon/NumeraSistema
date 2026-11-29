/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Heyerick-PC
 */
public class TiendaDeVidas {
    
    public boolean comprarVida(Jugador jugador){
        
        if(jugador.getPuntos() >= 20 && jugador.getVidas() < 3){
            jugador.quitarPuntos(20);
            jugador.agregarvida();
            return true;
        }//Fin if
        return false;
    }//Fin metodo
    
}//Fin clase
