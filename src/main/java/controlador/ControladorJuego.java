/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.BancoPreguntas;
import modelo.Jugador;
import modelo.Nivel1;
import modelo.Niveles;
import modelo.Piramide;
import vista.GUI_Juego;
import controlador.ReproductorDeSonidos;
import modelo.InfoPartida;
import vista.GUI_Piramide;
import vista.GUI_Resultados;
import vista.GUI_TiendaDeVidas;
import modelo.MensajesNivel;
import vista.PanelConsejo;

/**
 *
 * @author cisaa
 */
public class ControladorJuego implements ActionListener {

    private GUI_Juego vistaJuego;
    private GUI_Piramide vistaPiramide;
    private BancoPreguntas banco;
    private Niveles preguntaActual;
    private Piramide piramide;
    private Jugador jugador;
    private GUI_TiendaDeVidas tiendaVidas;
    private ControladorTiendaVidas controladorTienda;
    private int nivelActual = 0; //0 es igual al nivel1
    private int numeroPregunta = 0; //0 es igual al apregunta número 1
    private boolean preguntaRespondida = false; //Esto para que cada pregunta inicie en falsa
    private boolean[] respondidas;  //Esto guarda las preguntas que ya se respondieron, es para que no se respondan varias veces

    public ControladorJuego(GUI_Juego vistaJuego, GUI_Piramide vistaPiramide, Piramide piramide, int nivelActual) {
        this.vistaJuego = vistaJuego;
        this.vistaPiramide = vistaPiramide;
        this.piramide = piramide;
        this.nivelActual = nivelActual;
        ReproductorDeSonidos.reproductorMusica("Ambientacion.mp3.mpeg");
        //piramide
        banco = new BancoPreguntas();
        jugador = piramide.getJugador();
       respondidas = piramide.obtenerPreguntasRespondidas(nivelActual);
       numeroPregunta = piramide.getPreguntaActual(nivelActual);
       
       //comprobar si el nivel tiene pogreso
       if(!piramide.pogresoDelNivel(nivelActual)){
          jugador.ReiniciarContadorRespuestas(); 
       }
        jugador.cambiarNivelJugador(nivelActual +1);

        vistaJuego.addButtonListener(this);
        cargarPregunta();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        switch (op) {
            case "VOLVER": //piramide

                volverPiramide();
                break;
            case "SIGUIENTE":
                siguientePregunta();
                break;
            case "ANTERIOR":
                PreguntaAnterior();
                break;

            case "TIENDA":
                abrirTienda();
                break;

            case "OP1": //Opciones
                responder(vistaJuego.obtenerRespuestaMultiple(1));
                break;
            case "OP2":
                responder(vistaJuego.obtenerRespuestaMultiple(2));
                break;
            case "OP3":
                responder(vistaJuego.obtenerRespuestaMultiple(3));
                break;
            case "OP4":
                responder(vistaJuego.obtenerRespuestaMultiple(4));
                break;

        }//Fin switch
    }//Fin metodo

    public void volverPiramide() {

        ReproductorDeSonidos.detenerMusica();
        vistaJuego.dispose();
        vistaPiramide.setLocationRelativeTo(null);
        vistaPiramide.setVisible(true);
    }//Fin metodo

    private void responder(String respuesta) {

        if (preguntaRespondida || respuesta.isEmpty()) {
            return;
        }

        if (!jugador.tieneVidas()) {
            return;
        }

        preguntaRespondida = true;
        respondidas[numeroPregunta] = true;
        vistaJuego.habilitarRespuestas(false);

        if (preguntaActual.ValidarRespuesta(respuesta)) {
            ReproductorDeSonidos.reproducirSonidos("Correcto.mp3.mpeg");
            jugador.respuestaCorrecta();
            jugador.ContarRespuestaCorrecta();
       } else {
            ReproductorDeSonidos.reproducirSonidos("Perder.mp3.mpeg");
            jugador.respuestaIncorrecta();
            jugador.ContarRespuestaIncorrecta();
            jugador.agregarRetroalimentacion(
                    preguntaActual.getPregunta() + " -> Elegiste: " + respuesta
            );

            if (!jugador.tieneVidas()) {
                vistaJuego.habilitarRespuestas(false);
            }
        }

        actualizarInformacion();
        if (!jugador.tieneVidas()) {
            mostrarDerrota();
            reiniciarNivel();
        } else if (numeroPregunta == preguntaActual.getCantidadEjercicios() - 1) {
            // terminarNivel();
        }
    }

    //Esto carga las preguntas
    //Ya tiene las correcciones para que cada ejercicio solo pueda responrse una única vez
    public void cargarPregunta() {

        preguntaActual = banco.obtenerPreguntas(nivelActual, numeroPregunta);
        piramide.setPreguntaActual(nivelActual, numeroPregunta);
        if (respondidas == null) {
            respondidas = new boolean[preguntaActual.getCantidadEjercicios()];
        }//Fin if

        vistaJuego.mostrarPregunta(preguntaActual.getPregunta());
        vistaJuego.mostrarOpciones(preguntaActual.getOpciones());

        preguntaRespondida = respondidas[numeroPregunta];
        vistaJuego.habilitarRespuestas(!preguntaRespondida);

        actualizarInformacion();
    }//FIN cargarPregunta

    public void actualizarInformacion() {
        Niveles nivel = piramide.obtenerNivel(nivelActual + 1);
        vistaJuego.mostrarInformacion("NIVEL " + nivel.getNumeroNivel() + " - " + nivel.getDificultad(),
                jugador.getPuntos(), jugador.getVidas(), jugador.getRacha());
    }//Fin metodo

    public void mostrarResultados() {
    GUI_Resultados vistaResultados = new GUI_Resultados();
    String consejo = piramide.obtenerNivel(nivelActual + 1).getConsejo();
    InfoPartida info = new InfoPartida(jugador, consejo);

    mostrarMensajeFinal(info);

    ControladorInfoNivel controlador = new ControladorInfoNivel(vistaResultados, info, vistaPiramide);
    ReproductorDeSonidos.detenerMusica();
    vistaJuego.dispose();
    vistaResultados.setLocationRelativeTo(null);
    vistaResultados.setVisible(true);
}
    
   public void mostrarMensajeFinal(InfoPartida info) {
    MensajesNivel mensajes = new MensajesNivel(nivelActual + 1);

    if (jugador.getRespuestasIncorrectas() == 0) {
        mostrarMensajeNivel(
                mensajes.obtenerTituloPerfecto(),
                mensajes.obtenerContenidoPerfecto()
        );
    } else {
        mostrarMensajeNivel(
                info.obtenerTitulo(),
                info.obtenerRetroalimentacion()
        );
    }
}

public void mostrarDerrota() {
    MensajesNivel mensajes = new MensajesNivel(nivelActual + 1);
    mostrarMensajeNivel(
            mensajes.obtenerTituloDerrota(),
            mensajes.obtenerContenidoDerrota()
    );
}

    public void siguientePregunta() {
        if (!jugador.tieneVidas()) {
            return;
        }//Fin if

        if (!preguntaRespondida) {
            return;
        }//Fin if

        if (numeroPregunta < preguntaActual.getCantidadEjercicios() - 1) {
            numeroPregunta++;
            cargarPregunta();
        } else {
                terminarNivel();
                mostrarResultados();
            }//Fin if-else
        }//Fin metodo


    public void PreguntaAnterior() {
        if (numeroPregunta > 0) {
            numeroPregunta--;
            cargarPregunta();
        }
    }

//Esto para cuando el jugador se queda sin vidas, se debe de reiniciar el nivel actual
    public void reiniciarNivel() {
        jugador.reiniciarVidas();
        numeroPregunta = 0;
        respondidas = null;
        cargarPregunta();

    }//Fin metodo

    public void terminarNivel() {
        jugador.reiniciarVidas();
        piramide.completarNivel(nivelActual + 1); //Desbloquea el siguiente nivel 
        vistaPiramide.actualizarEstadoNiveles(
                piramide.estaDesbloqueado(1),
                piramide.estaDesbloqueado(2),
                piramide.estaDesbloqueado(3));
    }//Fin metodo

    //Esto es para que el controlador logre abrir la tienda de vidas
    public void abrirTienda() {
        GUI_TiendaDeVidas vistaTienda = new GUI_TiendaDeVidas();
        ControladorTiendaVidas controladorTienda = new ControladorTiendaVidas(vistaTienda, jugador, vistaJuego, this);

        vistaJuego.setVisible(false);
        vistaTienda.setLocationRelativeTo(null);
        vistaTienda.setVisible(true);
    }//Fin metodo
    
 public void mostrarMensajeNivel(String titulo, String mensaje) {
    PanelConsejo panel = new PanelConsejo();
    panel.mostrarMensaje(titulo, mensaje);

    javax.swing.JDialog dialogo = new javax.swing.JDialog(vistaJuego, titulo, true);
    dialogo.setContentPane(panel);
    dialogo.pack();
    dialogo.setLocationRelativeTo(vistaJuego);
    dialogo.setVisible(true);
}
}//Fin de la clase
