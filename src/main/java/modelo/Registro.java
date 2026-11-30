/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Heyerick-PC
 */
public class Registro {

    private String nombre = "JUGADOR"; //Si el usuario no se registra, se usara esté nombre
    private int edad = 0;

    public String getNombre() {
        return nombre;
    }//Fin metodo

    public int getEdad() {
        return edad;
    }//Fin metodo

    //Guardar datos del usuario
    public void registrar(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    //Acepta edades de 5 a 70, es un juego para niños, pero puede ser usado por padres
    public boolean edadValida(int edad){
        return edad >= 5 && edad <=70;
    }//Fin del metodo

    //Devuelve un mensaje según la edad que se registra
    public String mensajeMotivacional(){
        if ( edad <=12){
            return "¡Bienvenido, repasemos y aprendamos juntos, " + nombre + "¡ Cada reto te hará más fuerte.";
        }else if (edad <= 18){
            return "¡Bienvenido, " + nombre + "! Repasar es una gran forma de aprender.";
        }else {
            return "¡Bienvenido, " + nombre + "! Nunca es tarde para aprender.";
        }//Fin else-if
    }//Fin metodo
    
    //Explica el porque una edad es no valida
    public String mensajeEdadNoValida(){
        
        if(edad < 5){
            return "No puedes jugar si eres menor a 5 años, esta es una aplicación para practicar.";
            
        } else if (edad > 70){
            return "Debes colocar tu edad, sino la sabes puedes preguntarle a tus padres";
        }//Fin else-if
        return "";
    }//Fin metodo
    
}//Fin de la clase
