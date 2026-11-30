/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Registro;
import vista.GUI_Instrucciones;
import vista.GUI_Piramide;
import vista.GUI_Portada;
import vista.GUI_Registro;

/**
 *
 * @author cisaa
 */
public class ControladorPortada implements ActionListener{
    
    private GUI_Portada vista= new GUI_Portada();
    private Registro registro = new Registro();
    
    public ControladorPortada(){
        
        vista.addPortadaListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op =e.getActionCommand();
        switch(op){
            case "JUGAR":
                abrirPiramide();
               break; 
               case "REGISTRAR":
                abrirRegistro();
               break; 
            case "SALIR":
                System.exit(0);
                break;
            case "COMO":
                abrirComo();
               break;     
                
        }
    }
    
   public void inicio(){
       vista.setLocationRelativeTo(null);
       vista.setVisible(true);    
   } 
    
 public void abrirComo(){
    GUI_Instrucciones vistaInstruc =new  GUI_Instrucciones(); 
    ControladorInstruc controlador = new ControladorInstruc(vistaInstruc, vista); 
     
   vista.setVisible(false);
   vistaInstruc.setLocationRelativeTo(null);
   vistaInstruc.setVisible(true);
 }   
 
 public void abrirPiramide(){
    GUI_Piramide vistaPiramide =new  GUI_Piramide(); 
    ControladorPiramide controlador = new ControladorPiramide(vistaPiramide, vista, registro); 
     
   vista.setVisible(false);
   vistaPiramide.setLocationRelativeTo(null);
   vistaPiramide.setVisible(true);
 }   

 //Abre la vista de registro
 public void abrirRegistro(){
     GUI_Registro vistaRegistro = new GUI_Registro();
     ControladorRegistro controladorRegistro = new ControladorRegistro(vistaRegistro, registro, vista);
     
     vista.setVisible(false);
     vistaRegistro.setLocationRelativeTo(null);
     vistaRegistro.setVisible(true);
 }//Fin metodo
 
}//Fin clase
