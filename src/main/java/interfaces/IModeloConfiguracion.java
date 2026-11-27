/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

/**
 *
 * @author Edgar Urias
 */
public interface IModeloConfiguracion {
    void notificarObservadores();
    void insertarObservador(IObservador observador);
    void eliminarObservador(IObservador observador);
}
