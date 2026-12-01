/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author krisl
 */
public class Nivel2 extends Niveles {

    //Arreglos 
    private String[] opciones;
//Atributos
    private String respuestasCorrectas;

//Constructor con parametros
    public Nivel2(String[] opciones, String respuestasCorrectas, String pregunta) {
        super(2, 5, pregunta);
        this.opciones = opciones;
        this.respuestasCorrectas = respuestasCorrectas;
        setPregunta(pregunta);
        //Acá no va desbloquear
    }

    public Nivel2() {
        super(2, 5, "");
      
    }

    public String[] getOpciones(){
        return opciones;
    }
//Abstract
    @Override
    public String getDificultad() {
        return "MEDIO";
    }

    @Override
    public String getOperaciones() {
        return "MULTIPLICACIONES Y DIVICIONES";
    }

    @Override
    public boolean ValidarRespuesta(String respuesta) {
        return respuestasCorrectas.equals(respuesta);
    }

    @Override
    public String getConsejo() {
       return "Recuerda: multiplicar es sumar un "
               + "mismo número varias veces.";
    }
}       
