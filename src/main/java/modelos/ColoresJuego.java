/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package modelos;

import entidades.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * modelo con la paleta de 4 colores del juego, al
 * cambiar un color notifica a las vistas suscritas
 *
 * @author Edgar Urias
 */
public class ColoresJuego extends SujetoObservado {

    private final List<Color> colores;

    public ColoresJuego() {
        this.colores = new ArrayList<>();
        this.colores.add(new Color(1, "E8202F"));  // rojo
        this.colores.add(new Color(3, "FEB403"));  // amarillo
        this.colores.add(new Color(6, "1E9948"));  // verde
        this.colores.add(new Color(10, "0E74DD")); // azul
    }

    public List<Color> getColores() {
        return colores;
    }

    public Color getColor(int pos) {
        if (pos < 0 || pos >= colores.size()) {
            return null;
        }
        return colores.get(pos);
    }

    /**
     * reeemplaza el color de la posicion indicadam no permite repetir un color
     * que ya este en la paleta y avisa a los observadores si hay cambio
     */
    public boolean cambiarColor(int pos, Color nuevo) {
        if (nuevo == null || pos < 0 || pos >= colores.size()) {
            return false;
        }
        for (Color actual : colores) {
            if (actual.getIdColor() == nuevo.getIdColor()) {
                return false;
            }
        }
        colores.set(pos, nuevo);
        //notificacion de observadores
        notificarObservadores();
        return true;
    }
}
