/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import modelos.Sistema;

/**
 *
 * @author kraus
 */
public class Mensajes {
    private static Optional<ButtonType> mostrar(String titulo, String encabezado, String contenido) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(encabezado);
        alerta.setContentText(contenido);
        return alerta.showAndWait();
    }
    
    public static void error(String mensaje) {
        Mensajes.mostrar("Error", "Ocurrio un error", mensaje);
    }
    
    public static void informacion(String titulo, String mensaje) {
        Mensajes.mostrar(titulo, titulo, mensaje);
    }
    
    public static boolean confirmar(String pregunta, String detalle) {
        Optional<ButtonType> resultado = Mensajes.mostrar("Confirmar", pregunta, detalle);
        boolean aceptar = false;
        if (resultado.isPresent()) {
            if (resultado.get() == ButtonType.OK) {
                aceptar = true;
            }
        }
        return aceptar;
    }
    
    public static void guardar() {
        String errores = Sistema.guardar();
        if (errores.equals("") == false) {
            Mensajes.error(errores);
        }
    }
}
