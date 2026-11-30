/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Registro;
import vista.GUI_Portada;
import vista.GUI_Registro;

/**
 *
 * @author Heyerick-PC
 */
public class ControladorRegistro implements ActionListener {

    //Llamados
    private GUI_Registro vistaRegistro;
    private Registro registro;
    private GUI_Portada vistaPortada;

    public ControladorRegistro(GUI_Registro vistaRegistro, Registro registro, GUI_Portada vistaPortada) {
        this.vistaRegistro = vistaRegistro;
        this.registro = registro;
        this.vistaPortada = vistaPortada;

        vistaRegistro.addListenerRegistro((ActionListener) this);
    }//Fin controlador

    @Override
    public void actionPerformed(ActionEvent e) {
        String opciones = e.getActionCommand();
        switch (opciones) {
            case "GUARDAR":
                guardar();
                break;
            case "VOLVER":
                volverPortada();
                break;

        }//Fin switch

    }//Fin @Override

    //Valida el nombre y edad, los guarda y muestra el resultado en el área de texto
    private void guardar() {
        String nombre = vistaRegistro.getNombre();
        int edad = leerEdad();
        
        if (nombre.isEmpty()){
            vistaRegistro.mostrarMensaje("Escribe tu nombre");
            
        }else if (edad == -1){
            vistaRegistro.mostrarMensaje("Escribe tu edad en números");
            
        }else if (!registro.edadValida(edad)){
            
            vistaRegistro.mostrarMensaje(registro.mensajeEdadNoValida(edad));
        } else {
            registro.registrar(nombre, edad);
            vistaRegistro.mostrarMensaje(registro.mensajeMotivacional());
        }//Fin if-else
    }//Fin metodo

    private int leerEdad() {
        try {
            return Integer.parseInt(vistaRegistro.getEdad());
        } catch (NumberFormatException e) {
            return -1;
        }//Fin try-catch
    }//Fin metodo

    //Cierra registro y vuelve a la portada
    private void volverPortada() {
        vistaRegistro.dispose();
        vistaPortada.setLocationRelativeTo(null);
        vistaPortada.setVisible(true);
    }//Fin metodo

}//Fin clase ControladorRegistro
