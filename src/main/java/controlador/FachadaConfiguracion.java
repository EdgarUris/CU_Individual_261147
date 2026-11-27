/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package controlador;

import entidades.Avatar;
import entidades.CatalogoAvatares;
import entidades.CatalogoColores;
import entidades.Color;
import java.util.List;
import modelos.ColoresJuego;
import modelos.PerfilJugador;

/**
 *
 * @author Edgar Urias
 */
public class FachadaConfiguracion {

    private final CatalogoAvatares catalogoAv;
    private final PerfilJugador perfil;
    private final ColoresJuego coloresJuego;
    private final CatalogoColores catalogoCo;

    public FachadaConfiguracion() {
        this(new CatalogoAvatares(), new CatalogoColores(), new ColoresJuego());
    }

    //inyección de dependencias solo para pruebas, quizás cambie luego
    public FachadaConfiguracion(CatalogoAvatares catalogoAv, CatalogoColores catalogoCo, ColoresJuego coloresJuego) {
        this.catalogoAv = catalogoAv;
        this.catalogoCo = catalogoCo;
        this.coloresJuego = coloresJuego;
        this.perfil = new PerfilJugador(catalogoAv);
    }

    public PerfilJugador obtenerPerfilJugador() {
        return perfil;
    }

    public ColoresJuego obtenerColoresJuego() {
        return coloresJuego;
    }

    //guarda el perfil con el usuario y el avatar
    public void guardarPerfil(String usuario, int idAvatar) {
        if (setUsername(usuario)) {
            setAvatar(idAvatar);
        }
    }

    //aplicar el avatar
    public Avatar obtenerPerfil(String usuario, int idAvatar) {
        guardarPerfil(usuario, idAvatar);
        if (usuario == null || !usuario.equals(perfil.getUsername())) {
            return null;
        }
        return perfil.getAvatar();
    }

    public List<Avatar> obtenerAvatares() {
        return catalogoAv.obtenerAvatares();
    }

    public List<Color> obtenerPaletaColores() {
        return catalogoCo.obtenerPaletaColores();
    }

    public Avatar obtenerAvatarPerfil() {
        return perfil.getAvatar();
    }

    public Avatar obtenerAvatarPorId(int idAvatar) {
        return catalogoAv.obtenerAvatarPorId(idAvatar);
    }

    public Color obtenerColorPorId(int idColor) {
        return catalogoCo.obtenerColorPorId(idColor);
    }

    //cambio de color de la paleta en posición con el nuevo
    public boolean cambiarColor(int pos, int idColor) {
        Color color = catalogoCo.obtenerColorPorId(idColor);
        return color != null && coloresJuego.cambiarColor(pos, color);
    }

    public boolean setAvatar(int id) {
        return perfil.setAvatar(id);
    }

    public boolean setAvatar(Avatar avatar) {
        return perfil.setAvatar(avatar);
    }

    public boolean setUsername(String username) {
        return perfil.setUsername(username);
    }
}
