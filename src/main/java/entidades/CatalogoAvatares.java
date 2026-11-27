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
public class CatalogoAvatares {
    private List<Avatar> avatares;

    public CatalogoAvatares(){
        Avatar basico = new Avatar(1, String.valueOf(getClass().getResource("/images/sinAvatar.png")), "Por defecto");
        Avatar gato = new Avatar(2, String.valueOf(getClass().getResource("/images/gato_burlon.png")), "Gato lengua");
        
        avatares.add(basico);
        avatares.add(gato);
        //agregar avatares
    }
    
    public Avatar obtenerAvatar(int idAvatar){
        return avatares.get(idAvatar-1);
    }
    
    public List<Avatar> obtenerAvatares(){
        return this.avatares;
    }
    
    
    
}
