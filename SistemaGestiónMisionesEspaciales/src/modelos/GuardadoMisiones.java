/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public class GuardadoMisiones implements Guardable<MisionEspacial>, Cargable<MisionEspacial> {
    private String path;
    
    public GuardadoMisiones(String path) {
        this.path = path;
    }

    @Override
    public void guardar(ArrayList<MisionEspacial> lista) throws IOException {
    try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(this.path))) {
        salida.writeInt(lista.size());
        for (int i = 0; i < lista.size(); i++) {
            salida.writeObject(lista.get(i));
        }
    }
    }

    @Override
    public ArrayList<MisionEspacial> cargar() throws IOException {
        ArrayList<MisionEspacial> lista = new ArrayList<MisionEspacial>();
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(this.path))) {
            int cantidad = entrada.readInt();
            for (int i = 0; i < cantidad; i++) {
                lista.add((MisionEspacial) entrada.readObject());
            }
        } catch (ClassNotFoundException e) {
            throw new IOException("El archivo no es del formato correcto.");
        }
        return lista;
    }
    
    
}
