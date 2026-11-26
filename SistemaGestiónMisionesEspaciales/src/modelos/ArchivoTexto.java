/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public class ArchivoTexto {
    public static void exportar(ArrayList<MisionEspacial> misiones, String path) throws IOException {
        try (Writer writer = new FileWriter(path)) {
            writer.write("Misiones con presupuesto mayor a cien millones.");
            for (int i = 0; i < misiones.size(); i++) {
                writer.write(misiones.get(i).getDetalle() + ". ");
            }
        }
    }
    
    public static String leer(String path) throws IOException {
        String texto = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String linea = reader.readLine();
            while (linea != null) {
                texto = texto + linea + ". ";
                linea = reader.readLine();
            }
        }
        return texto;
    }
}
