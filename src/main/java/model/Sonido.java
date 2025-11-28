/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

/**
 *
 * @author Debo
 */

import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sonido {
    private Clip musica;

    private Clip cargar(String ruta) {
        try {
            URL u = getClass().getResource(ruta);
            AudioInputStream ais = AudioSystem.getAudioInputStream(u);
            Clip c = AudioSystem.getClip();
            c.open(ais);
            return c;
        } catch (Exception e) {
            e.printStackTrace(); // útil para depurar si el sonido no se carga
            return null;
        }
    }

    public void musicaFondo(){
        musica = cargar("/sounds/instrumentalmusic.wav");
        if (musica != null) musica.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void musicaFondoPrincipal() {
        musica = cargar("/sounds/instrumentalmusic.wav");
        if (musica != null) musica.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void detenerFondo() {
        if (musica != null) musica.stop();
    }

    public void click(){
        Clip c = cargar("/sounds/click.wav");
        if (c != null) c.start();
    }

    public void gana(){
        Clip c = cargar("/sounds/ganador.wav");
        if (c != null) c.start();
    }

    public void pierde(){
        Clip c = cargar("/sounds/perdedor.wav");
        if (c != null) c.start();
    }
}
