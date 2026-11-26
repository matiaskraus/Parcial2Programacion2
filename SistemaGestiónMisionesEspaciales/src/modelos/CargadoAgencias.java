/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public class CargadoAgencias implements Cargable<Agencia>{
    private String path;
    
    public CargadoAgencias(String path) {
        this.path = path;
    }

    @Override
    public ArrayList<Agencia> cargar() throws IOException {
        ArrayList<Agencia> lista = new ArrayList<Agencia>();
        try (Reader reader = new FileReader(this.path)) {
            Gson gson = new Gson();
            Agencia[] arreglo = gson.fromJson(reader, Agencia[].class);
            if (arreglo != null) {
                for (int i = 0; i < arreglo.length; i++) {
                    lista.add(arreglo[i]);
                }
            }
        }
        return lista;
    }
}
