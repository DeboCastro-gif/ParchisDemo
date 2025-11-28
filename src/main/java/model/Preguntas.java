
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author Debo
 */
public class Preguntas {

    private Random random = new Random();
    //CAMBIAR LAS PREGUNTAS DE LOS ARREGLOS 
    private String[][] facil = {
        {"¿El Sol es una estrella?", "V"},
        {"¿El ajedrez moderno se originó en Japón?", "F"},
        {"¿El planeta más cercano al Sol es Venus?", "F"},
        {"¿La penicilina fue descubierta en el siglo XVIII?", "F"},
        {"¿El ser humano tiene cinco pulmones?", "F"},
        {"¿El agua hierve a 100 °C a nivel del mar?","V"},
        {"¿El océano Índico es el más pequeño de todos los océanos?","F"},
        {"¿La Gran Muralla China es visible desde la superficie terrestre?","V"},
        {"¿El idioma oficial de Egipto es el griego?","F"},
        {"¿Los delfines son mamíferos?","V"},
        {"¿Los rayos X fueron descubiertos por Marie Curie?","F"},
        {"¿El Everest se encuentra en la cordillera de los Andes?","F"},
        {"¿La fotosíntesis es el proceso por el cual las plantas producen su alimento?","V"},
        {"¿El Monte Everest es la montaña más alta del mundo sobre el nivel del mar?","V"},
        {"¿El sistema decimal fue inventado en Europa durante el Renacimiento?","F"},
        {"¿El corazón humano bombea sangre a todo el cuerpo?","V"},
        {"¿El cuerpo humano puede sobrevivir indefinidamente sin agua?","F"},
        {"¿El desierto de Atacama se encuentra en Argentina?","F"},
        {"¿La capital de Australia es Sídney?","F"},
        {"¿El río Nilo es el más largo del mundo y atraviesa únicamente un país?","F"},
        {"¿La Tierra gira alrededor del Sol.?","V"},
        {"¿La Gran Muralla China fue construida en el siglo XX?","F"},
        {"¿El idioma oficial de Canadá es solo el inglés","F"},
        {"¿El planeta Júpiter tiene un único satélite natural?","F"},
        {"¿El Coliseo romano fue construido en la Edad Media?","F"},
        {"¿El idioma oficial de Brasil es el portugués?","V"},
        {"¿El polo magnético de la Tierra coincide exactamente con el polo geográfico?","F"},
        {"¿El oxígeno es esencial para la respiración humana?","V"},
        {"",""},
        {"",""},
        {"",""},
        {"",""},
        {"",""},
        {"¿La capital de España es Barcelona?", "F"}// la ultima pregunta del arreglo
    };

    private String[][] medias = {
        {"System.out.println( ´´ Texto´´) imprime en pantalla?", "V"},
        {"System.out.println( ´´ Texto´´) imprime en pantalla?", "V"}// la ultima pregunta del arreglo
    };

    private String[][] dificiles = {
        {"System.out.println( ´´ Texto´´) imprime en pantalla?", "V"},//pregunta 1
        {"System.out.println( ´´ Texto´´) imprime en pantalla?", "V"},//pregunta 2
        {"System.out.println( ´´ Texto´´) imprime en pantalla?", "V"}// pregunta 3 la ultima pregunta del arreglo
    };

    public boolean preguntasVF(int dificultad) {
        String[][] banco;
        if (dificultad == 1) {
            banco = facil;
        } else if (dificultad == 2) {
            banco = medias;
        } else {
            banco = dificiles;
        }

        //
        int indice = random.nextInt(banco.length);
        String pregunta = banco[indice][0];
        String respuestas = banco[indice][1];

        String titulo = "Pregunta";

        int option = JOptionPane.showConfirmDialog(null, pregunta + "\n\n Seleccione: Si = Verdadero, No = Falso", titulo, JOptionPane.YES_NO_OPTION);
        String respuestaJugador;
        if (option == JOptionPane.YES_OPTION) {
            respuestaJugador = "V";
        } else {
            respuestaJugador = "F";
        }
        boolean correcta;
        if (respuestaJugador.equals(respuestas)) {
            correcta = true;
        } else {
            correcta = false;
        }

        String mensaje;
        if (correcta) {
            if (dificultad == 1) {
                mensaje = "Correcto ganaste 1 punto";
            } else if (dificultad == 2) {
                mensaje = "Correcto ganaste 2 punto";
            } else {
                mensaje = "Correcto ganaste 3 punto";
            }

        } else {
            if (dificultad == 1) {
                mensaje = "Incorrecto perdiste 1 punto";
            } else if (dificultad == 2) {
                mensaje = "Incorrecto perdiste 2 punto";
            } else {
                mensaje = "Incorrecto perdiste 3 punto";
            }
        }
        JOptionPane.showMessageDialog(null, mensaje);

        return correcta;
    }//fin metodo

}// fin de la clase
