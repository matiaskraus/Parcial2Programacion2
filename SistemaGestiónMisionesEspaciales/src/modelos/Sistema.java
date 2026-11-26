/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public class Sistema {
    public static String PathAgencia = "agencias.json";
    public static String PathMisiones = "misiones.bin";
    public static String PathAltoPresupuesto = "altoPresupuesto.txt";
    
    public static ControlMisiones control = new ControlMisiones();
    public static ArrayList<Agencia> agencias = new ArrayList<Agencia>();
    
    private static Cargable<Agencia> cargadoAgencias = new CargadoAgencias(PathAgencia);
    private static GuardadoMisiones guardadoMisiones = new GuardadoMisiones(PathMisiones);
    
    public static String cargar() {
        String errores = "";
        if (new File(PathAgencia).exists()) {
            try {
                Sistema.agencias = Sistema.cargadoAgencias.cargar();
            } catch (IOException e) {
                errores = errores + "No se pudo leer el archivo " + PathAgencia + ": " + e.getMessage() + ". ";
            } catch (JsonSyntaxException e) {
                errores = errores + "no se pudo leer el archivo " + PathAgencia + ". ";
            }
        } else {
            errores = errores + "No se encontro el archivo " + PathAgencia + ". ";
        }
        if (new File(PathMisiones).exists()) {
            try {
                Sistema.control.setMisiones(Sistema.guardadoMisiones.cargar());
            } catch (IOException e) {
                errores = errores + "No se pudo leer el archivo " + PathMisiones + ": " + e.getMessage() + ". ";
            }
        }
        return errores;
    }
    
    public static String guardar() {
        String errores = "";
        try {
            Sistema.guardadoMisiones.guardar(Sistema.control.getMisiones());
    } catch (IOException e) {
        errores = errores + "No se pudo guardar " + PathMisiones + ": " + e.getMessage() + ". ";
    }
    return errores;
    }
    
    public static String exportarAltoPresupuesto() {
        String errores = "";
        try {
            ArchivoTexto.exportar(Sistema.control.getMisionAltoPresupuesto(), PathAltoPresupuesto);
        } catch (IOException e) {
            errores = "No se pudo exportar: " + e.getMessage();
        }
        return errores;
    }
}
