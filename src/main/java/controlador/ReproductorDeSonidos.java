/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;



import java.io.InputStream;
import javazoom.jl.player.Player;

/**
 *
 * @author krisl
 */
public class ReproductorDeSonidos {

    private static Thread hiloMusicaFondo;
    private static Player reproductorActualFondo;

    public static void reproducirSonidos(String sonidos) {

        Runnable sonido = new Runnable() {
            @Override
            public void run() {
                try (InputStream audio = ReproductorDeSonidos.class.getResourceAsStream("/Sonidos/" + sonidos)) {

                    if (audio == null) {
                        System.out.println("sonidos no encontrados" + sonidos);
                        return;
                    }
                    //Reproducir el audio Archivo mp3   
                    Player reproductor = new Player(audio);
                    reproductor.play();
                    reproductor.close();
                } catch (Exception e) {

                    System.out.println("error de sonido" + e.getMessage());
                }
            }

        };
        Thread hilo = new Thread(sonido);
        hilo.start();
    }

    public static void reproductorMusica(String sonidos) {
        detenerMusica();

        Runnable musica = new Runnable() {
            @Override
            public void run() {
             
             Thread hiloActual = Thread.currentThread();
             //Reproduce la musica mientras este activa
                while (hiloMusicaFondo == hiloActual) {
                    try (InputStream audio = ReproductorDeSonidos.class.getResourceAsStream("/Sonidos/" + sonidos)) {
                        if (audio == null) {
                            System.out.println("sonidos no encontrados" + sonidos);
                            return;
                        }
                        //Se crea otra vez el reproductor de audio
                        Player reproductor = new Player(audio);

                        reproductorActualFondo = reproductor;

                        if(hiloMusicaFondo !=hiloActual){
                            reproductor.close();
                            return;
                        }


                       //Reproducimos la musica ambiente
                        reproductor.play();

                        reproductor.close();
                        reproductorActualFondo = null;

                    } catch (Exception e) {
                        if (hiloMusicaFondo == hiloActual) {
                            System.out.println("error de sonido" + e.getMessage());
                        }
                        break;
                }
 
                }

            }
        };
//Creamos el hilo
        hiloMusicaFondo = new Thread(musica);
        hiloMusicaFondo.setDaemon(true);
        hiloMusicaFondo.start();

    }

//Detener la musica prueba 
    public static void detenerMusica() {
    //Nueva prueba para resolver eror de detener musica
    //null para que el ciclo sepa que debe termianr
        hiloMusicaFondo = null;
        
        
        //Cerra el reproductor
        Player reproductor = reproductorActualFondo;
        if(reproductor !=null){
            reproductor.close();
            reproductorActualFondo =null;
        }
        
    }
}
