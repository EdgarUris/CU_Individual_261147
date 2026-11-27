/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import entidades.Color;
import interfaces.IModeloConfiguracion;
import interfaces.IObservador;
import java.util.List;

/**
 *
 * @author Edgar Urias
 */
public class ColoresJuego implements IModeloConfiguracion{
    
    private List<Color> coloresJuego;
    private List<IObservador> observadores;

    public ColoresJuego() {
        coloresJuego.add(new Color(1, "E8202F")); //rojo
        coloresJuego.add(new Color(3, "FEB403")); //amarillo
        coloresJuego.add(new Color(6, "1E9948")); //verde
        coloresJuego.add(new Color(10, "0E74DD")); //azul
    }
    
    public boolean cambiarColor(int pos, Color nuevo){
        //si ya está en los colores
        if(coloresJuego.contains(nuevo)){
            return false;
        }
        //si el indice no está en el rango de 0 a 3
        if(pos <= -1 || pos > 3){
            return false;
        }
        coloresJuego.remove(pos);
        coloresJuego.set(pos, nuevo);
        return true;
    }
    
    

    @Override
    public void notificarObservadores() {
        // TODO
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insertarObservador(IObservador observador) {
        // TODO
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminarObservador(IObservador observador) {
        // TODO
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
