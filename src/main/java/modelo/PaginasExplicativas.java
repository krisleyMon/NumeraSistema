/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cisaa
 */
public class PaginasExplicativas {

    private String[] titulos;
    private String[] contenidos;

    public PaginasExplicativas() {
        this(1);
    }

    public PaginasExplicativas(int nivel) {
        cargarNivel(nivel);
    }

    public void cargarNivel(int nivel) {
        switch (nivel) {
            case 2:
                titulos = new String[]{
                    "¡Aprendamos a multiplicar!",
                    "¡Aprendamos a dividir!"
                };
                contenidos = new String[]{
                    //Multi
                    "<html><div align='center'>"
                    + "<b>¡Bienvenido al Nivel 2!</b><br>"
                    + "Aquí aprenderemos a multiplicar.<br>"
                    + "Multiplicar es sumar un mismo número varias veces.<br>"
                    + "Por ejemplo, 3 grupos de 2 manzanas:<br>"
                    + "<b>3 x 2 = 6</b><br>"
                    + "El signo (x) representa la multiplicación.<br>"
                    + "<b>¡Ahora estás listo para jugar!</b>"
                    + "</div></html>",
                    //Dividir
                    "<html><div align='center'>"
                    + "<b>¡Bienvenido al Nivel 3!</b><br>"
                    + "Aquí practicaremos operaciones combinadas y división.<br>"
                    + "Dividir es repartir una cantidad en partes iguales.<br>"
                    + "Por ejemplo, 6 manzanas entre 2 amigos:<br>"
                    + "<b>6 / 2 = 3</b><br>"
                    + "<b>¡Demuestra todo lo que sabes!</b>"
                    + "</div></html>"

                };
                break;

            case 3:
                titulos = new String[]{
                    "¡Retos de las 4 operaciones!"
                };
                contenidos = new String[]{
                    "<html><div align='center'>"
                    + "<b>¡Bienvenido al Nivel 3!</b><br>"
                    + "Aquí usaremos las cuatro operaciones juntas.<br>"
                    + "Sumar junta, restar quita,<br>"
                    + "multiplicar repite y dividir reparte.<br>"
                    + "<b>4 + 2 = 6 &nbsp;&nbsp;&nbsp; 7 - 3 = 4</b><br>"
                    + "<b>3 x 2 = 6 &nbsp;&nbsp;&nbsp; 6 / 2 = 3</b><br>"
                    + "Mira bien el signo antes de responder.<br>"
                    + "<b>¡Demuestra todo lo que sabes!</b>"
                    + "</div></html>"
                };
                break;

            default:
                titulos = new String[]{
                    "¡Aprendamos a sumar!",
                    "¡Aprendamos a restar!"
                };

                contenidos = new String[]{
                    // PÁGINA 1: SUMA
                    "<html><div align='center'>"
                    + "<b>¡Bienvenido a NUMERA!</b><br>"
                    + "Aquí aprenderás matemáticas de forma fácil y divertida.<br>"
                    + "¡Comencemos con nuestra primera operación!<br>"
                    + "Sumar significa juntar o agregar cantidades para obtener un resultado.<br>"
                    + "Por ejemplo, si tienes 2 manzanas y recibes 3 más,<br>"
                    + "tendrás 5 manzanas en total.<br>"
                    + "<b>2 + 3 = 5</b><br>"
                    + "El signo (+) representa la suma.<br>"
                    + "<b>¡Al sumar, juntamos cantidades!</b>"
                    + "</div></html>",
                    // PÁGINA 2: RESTA
                    "<html><div align='center'>"
                    + "<b>¡Muy bien! Ya aprendimos a sumar.</b><br>"
                    + "Ahora conoceremos otra operación: ¡LA RESTA!<br>"
                    + "Restar significa quitar una cantidad de otra<br>"
                    + "para saber cuánto queda.<br>"
                    + "Si tienes 5 manzanas y regalas 2,<br>"
                    + "te quedarán solamente 3.<br>"
                    + "<b>5 - 2 = 3</b><br>"
                    + "El signo (-) representa la resta.<br>"
                    + "<b>¡Al restar, quitamos cantidades!</b><br>"
                    + "¡Ahora estás listo para jugar!"
                    + "</div></html>"
                };
                break;
        }
    }

    public String obtenerTitulo(int numeroPagina) {
        return titulos[numeroPagina];
    }

    public String obtenerContenido(int numeroPagina) {
        return contenidos[numeroPagina];
    }

    public int cantidadPaginas() {
        return titulos.length;
    }

}
