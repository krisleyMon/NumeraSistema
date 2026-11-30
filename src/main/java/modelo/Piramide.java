/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author Heyerick-PC
 */
public class Piramide {

    //Quise trabajar con ArrayList, por si más adelante le queremos meter más de 3 niveles
    private ArrayList<Niveles> niveles = new ArrayList<>();
    private Jugador jugador;
    

    
    
    public Piramide(String nombre, int edad) {
        jugador = new Jugador(nombre, edad,3,0,1);
        cargarNiveles();
        
        if (!niveles.isEmpty()) {
            niveles.get(0).desbloquear();
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

//Esto ya carga los niveles, es mejor hacerlo en piramide
    public void cargarNiveles() {
        niveles.add(new Nivel1());
        niveles.add(new Nivel2());
        niveles.add(new Nivel3());
    }//Fin metodo

    //No entendí muy biene sto espero haberlo echo bien, me guíe con manglar
    public Niveles obtenerNivel(int numero) {
        return niveles.get(numero - 1);
    }//Fin metodo

    //Esto devuelve la cantidad de niveles de momento tenemos 3
    public int cantidadNiveles() {
        return niveles.size();
    }//Fin metodo

    // Nuevo: consulta si el nivel (1, 2 o 3) está desbloqueado
   public boolean estaDesbloqueado(int numero) {
        if (numero < 1 || numero > niveles.size()) {
            return false;
        }
        return niveles.get(numero - 1).isDesbloqueado();
    }

    //Esto llama al completado(), cuando el jugador termina un nivel
    public void completarNivel(int numero) {
        niveles.get(numero - 1).completado();
        /*Creo este if para que desbloee los niveles proximos, 
        es decir desbloquee el nivel 2, si se completo el 1, y el nivel 3 si se completo el 2*/
        if (numero < niveles.size()) {
            niveles.get(numero).desbloquear();
        }//Fin if
    }//Fin metodo
}//Fin de la clase
