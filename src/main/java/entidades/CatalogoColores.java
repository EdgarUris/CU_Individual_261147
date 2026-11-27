/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.List;

/**
 *
 * @author Edgar Urias
 */
public class CatalogoColores {
    private List<Color> colores;

    public CatalogoColores() {
        Color rojo = new Color(1, "E8202F");
        Color naranja = new Color(2, "FE6303");
        Color amarillo = new Color(3, "FEB403");
        Color negro = new Color(4, "020202");
        
        Color verdeOscuro = new Color(5, "006D25");
        Color verde = new Color(6, "1E9948");
        Color verdeLima = new Color(7, "21E114");
        Color grisOscuro = new Color(8, "444444");
                
        Color azulOscuro = new Color(9, "0E0EDD");
        Color azul = new Color(10, "0E74DD");
        Color azulCeleste = new Color(11, "20E8C0");
        Color grisClaro = new Color(12, "6E6E6E");
        
        Color morado = new Color(13, "551E99");
        Color magenta = new Color(14, "8D03FE");
        Color rosa = new Color(15, "E820AF");
        Color blanco = new Color(16, "B6B6B6");
        
        this.colores.add(rojo);
        this.colores.add(naranja);
        this.colores.add(amarillo);
        this.colores.add(negro);
        this.colores.add(verdeOscuro);
        this.colores.add(verde);
        this.colores.add(verdeLima);
        this.colores.add(grisOscuro);
        this.colores.add(azulOscuro);
        this.colores.add(azul);
        this.colores.add(azulCeleste);
        this.colores.add(grisClaro);
        this.colores.add(morado);
        this.colores.add(magenta);
        this.colores.add(rosa);
        this.colores.add(blanco);
    }

    public List<Color> getColores() {
        return colores;
    }

    public Color getColor(int idColor){
        return colores.get(idColor);
    }
    
    
    
    
    
}
