/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author krisl
 */
public class Nivel3 extends Niveles {

 //Arreglos 
    private String[] opciones;
//Atributos
    private String respuestasCorrectas;

//Constructor con parametros
    public Nivel3(String[] opciones, String respuestasCorrectas, String pregunta) {
        super(3, 5, pregunta);
        this.opciones = opciones;
        this.respuestasCorrectas = respuestasCorrectas;
        setPregunta(pregunta);
        //Acá no va desbloquear
    }

    public Nivel3() {
        super(3, 5, "");
        
    }

    public String[] getOpciones(){
        return opciones;
    }
//Abstract
    @Override
    public String getDificultad() {
        return "DIFICIL";
    }

    @Override
    public String getOperaciones() {
        return "SUMAS, RESTAS, MULPLICACIÓn Y DIVISIONES";
    }

    @Override
    public boolean ValidarRespuesta(String respuesta) {
        return respuestasCorrectas.equals(respuesta);
    }

    @Override
    public String getConsejo() {
    return "Revisa bien el signo de cada operación antes de elegir.";    
    }
}