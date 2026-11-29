/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author krisl
 */
public class BancoPreguntas {
  

  private Niveles[][] nivel = new Niveles[3][5];

    public BancoPreguntas() {
    cargarPreguntas();
    }
  
  //se encarga de cargar las preguntas de los diferentes niveles 
  public void cargarPreguntas(){
  //Nivel 1 
   String[] opciones1 ={"1","9","10","8"};
   String[] opciones2 ={"7","4","9","2"};
   String[] opciones3 ={"8","7","9","12"};
   String[] opciones4 ={"8","7","9","4"};
   String[] opciones5 ={"11","12","5","2"};
  
   nivel[0][0] = new Nivel1(opciones1,"9","Cuanto es 5+4 ?");
   nivel[0][1] = new Nivel1(opciones2,"4","Cuanto es 10-6?");
   nivel[0][2] = new Nivel1(opciones3,"12","Cuanto es 10+2?");
   nivel[0][3] = new Nivel1(opciones4,"4","Cuanto es 7-3?");
   nivel[0][4] = new Nivel1(opciones5,"11","Cuanto es 5+6?");
 //Fin del nivel 1
 
//Nivel 2 
   String[] opciones21 ={"5","6","8","4"};
   String[] opciones22 ={"2","4","5","3"};
   String[] opciones23 ={"6","9","12","5"};
   String[] opciones24 ={"2","9","10","3"};
   String[] opciones25 ={"8","6","10","4"};
  
   nivel[1][0] = new Nivel2(opciones21,"6","Cuanto es 2x3 ?");
   nivel[1][1] = new Nivel2(opciones22,"3","Cuanto es 6/2?");
   nivel[1][2] = new Nivel2(opciones23,"9","Cuanto es 3x3?");
   nivel[1][3] = new Nivel2(opciones24,"2","Cuanto es 10/5?");
   nivel[1][4] = new Nivel2(opciones25,"8","Cuanto es 4x2?");
 //Fin del nivel 2

 //Nivel 2 
   String[] opciones31 ={"27","9","25","15"};
   String[] opciones32 ={"5","6","9","3"};
   String[] opciones33 ={"9","25","24","16"};
   String[] opciones34 ={"7","5","10","4"};
   String[] opciones35 ={"15","14","13","9"};
  
   nivel[2][0] = new Nivel3(opciones21,"27","Cuanto es 15+12 ?");
   nivel[2][1] = new Nivel3(opciones22,"3","Cuanto es 20-14?");
   nivel[2][2] = new Nivel3(opciones23,"24","Cuanto es 6x4?");
   nivel[2][3] = new Nivel3(opciones24,"2","Cuanto es 12/3?");
   nivel[2][4] = new Nivel3(opciones25,"14","Cuanto es 8+6?");
 //Fin del nivel 2

 
 
 
 
 
 
  
  }//Fin del metodo
    
public  Niveles obtenerPreguntas(int nivelActual,int numero){

 return  nivel[nivelActual][numero];
 
}//Fin del metodo   
       
}//Fin de la clase 
