/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Debo
 */
public class CoordenadasHome {

    private Coordenadas[] home = new Coordenadas[]{
        //Arreglar 
        new Coordenadas(88, 90),//Roojo
        new Coordenadas(305, 381),//Amarillo
        new Coordenadas(388, 188),//Azul
        new Coordenadas(88, 410)//Verde
    };

    //Metodo paea deternimanr la ubicacion de las fichas
    public Coordenadas getHome(int colorId) {
        if (colorId < 0) {
            colorId = 0;

        }
        if (colorId > 3) {
            colorId = 3;
        }
        return home[colorId];
    }

}//fin del metodo
//que cuando una ficha llegue a la meta pare el juego, puede ser una ventanita de meta en el controler
//clase GUIHistoria, GUIInstrucciones,GUICreditos (terminar estas ventanas y agregar boton que retorne
// a la ventana incio) estas ventanas pueden ser una imagen de contenido o lbl, modiicar los diseños
//cambiar el diseño del menú de inicio, modificar todas las imágenes 