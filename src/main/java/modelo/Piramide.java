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
    private boolean [][] respondidas;
    private int [] preguntaActual;

    
    
    public Piramide(String nombre, int edad) {
        jugador = new Jugador(nombre, edad,3,0,1);
        cargarNiveles();
        inciairPogreso();
        if (!niveles.isEmpty()) {
            niveles.get(0).desbloquear();
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

    public int getPreguntaActual(int nivel) {
        return preguntaActual[nivel];
    }

    public void setPreguntaActual(int nivel, int pregunta) {
        preguntaActual[nivel] = pregunta;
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

//Metodos´para resolver error de puntos infinitos por piramide
    public void inciairPogreso(){
     //guarda las preguntas respondidas de cada nivel
        respondidas = new boolean[niveles.size()][];
    // guarda la pregunata actual de cada nivel
        preguntaActual = new int [niveles.size()];
        
       for(int i =0; i<niveles.size();i++){
        // cantidas de ejercisios del nivel   
           respondidas[i] = new boolean[niveles.get(i).getCantidadEjercicios()];
      //Todas las posiciones comienzan en falso
       
       }    
        
    }

    public boolean[] obtenerPreguntasRespondidas(int nivel){ 
        return respondidas[nivel]; 
    }

  public boolean pogresoDelNivel (int nivel){
      
     for(int i =0; i<niveles.size();i++){
        //Comprueba que las preguntas esten respondidas
         if(respondidas[nivel][i] ==true){
             return true;
         }
     }  
    //Si  ninguna fue respondida retorna false
    return false;
      
  }  

  public void reiniciarPogreso(int nivel){
      
    //se crea un nuevo arreglo con todas las preguntas sin responder
    respondidas[nivel] = new boolean[niveles.get(nivel).getCantidadEjercicios()];
    
    //regresar a la primera pregunta 
    preguntaActual[nivel] =0;
      
  }



}//Fin de la clase
