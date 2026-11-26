/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public interface Guardable<T> {
    void guardar(ArrayList<T> lista) throws IOException;
}
