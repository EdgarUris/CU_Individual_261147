/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import entidades.Avatar;
import entidades.CatalogoAvatares;
import interfaces.IModeloConfiguracion;
import interfaces.IObservador;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Edgar Urias
 */
public class PerfilJugador implements IModeloConfiguracion {
    
    private CatalogoAvatares avatares;
    private Avatar avatar;
    private String username;

    public PerfilJugador() {
        this.avatar = avatares.obtenerAvatar(1);
        this.username = "";
    }
    
    public boolean setNombre(String nombre){
        //nombre de usuario con max 16 caracteres, letras, numeros y _ 
        Pattern patNombre = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]{2,15}$");
        Matcher m = patNombre.matcher(nombre);
        if(m.matches()){
            this.username = nombre;
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean setAvatar(Avatar nuevo){
        if(this.avatar.getIdAvatar() == nuevo.getIdAvatar()){
            return false;
        }
        this.avatar = nuevo;
        return true;
    }
    
    public boolean setAvatar(int idAvatar){
        try{
            Avatar nuevo = avatares.obtenerAvatar(idAvatar);
            this.avatar = nuevo;
        }catch(IndexOutOfBoundsException e){
            return false;
        }
        return true;
    }
    

    @Override
    public void notificarObservadores() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insertarObservador(IObservador observador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminarObservador(IObservador observador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
