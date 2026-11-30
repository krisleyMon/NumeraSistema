/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cisaa
 */
public class MensajesNivel {
    
    private String tituloPerfecto;
    private String contenidoPerfecto;
    private String tituloDerrota;
    private String contenidoDerrota;

    public MensajesNivel(int nivel) {
        cargarMensajes(nivel);
    }

    public void cargarMensajes(int nivel) {
        tituloPerfecto = "¡Felicidades!";
        contenidoPerfecto = "Has acertado todas las\n"
                + "preguntas de este nivel.\n"
                + "Eres un campeón de los números.\n"
                + "¡Sigue así!";

        switch (nivel) {
            case 2:
                tituloDerrota = "¡Sigue practicando!";
                contenidoDerrota = "Perdiste todas tus vidas,\n"
                        + "pero puedes intentarlo otra vez.\n\n"
                        + "Recuerda: multiplicar es sumar varias veces\n"
                        + "el mismo número y dividir es repartir\n"
                        + "en partes iguales.\n\n"
                        + "¡Tú puedes!";
                break;

            case 3:
                tituloDerrota = "¡No te rindas!";
                contenidoDerrota = "Perdiste todas tus vidas.\n"
                        + "Este es el nivel más difícil,\n"
                        + "pero puedes lograrlo.\n\n"
                        + "Mira bien el signo (+, -, x, /)\n"
                        + "antes de responder y decide\n"
                        + "qué operación te piden.\n\n"
                        + "¡Inténtalo otra vez!";
                break;

            default:
                tituloDerrota = "¡Casi lo logras!";
                contenidoDerrota = "Perdiste todas tus vidas,\n"
                        + "pero no pasa nada.\n\n"
                        + "Recuerda: sumar es juntar\n"
                        + "y restar es quitar.\n"
                        + "Puedes contar con tus dedos.\n\n"
                        + "¡Inténtalo otra vez!";
                break;
        }
    }
    
    public String obtenerTituloPerfecto() {
        return tituloPerfecto;
    }

    public String obtenerContenidoPerfecto() {
        return contenidoPerfecto;
    }

    public String obtenerTituloDerrota() {
        return tituloDerrota;
    }

    public String obtenerContenidoDerrota() {
        return contenidoDerrota;
    }
}
