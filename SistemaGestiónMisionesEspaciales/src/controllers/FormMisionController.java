/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelos.Agencia;
import modelos.MisionEspacial;
import modelos.MisionExcepcion;
import modelos.MisionNoTripulada;
import modelos.MisionTripulada;
import modelos.Sistema;
import modelos.TipoDispositivo;

/**
 *
 * @author kraus
 */
public class FormMisionController implements Initializable {
    @FXML
    private TextField txtId;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtDestino;
    
    @FXML
    private TextField txtPresupuesto;
    
    @FXML
    private TextField txtDuracion;
    
    @FXML
    private ComboBox<Agencia> cmbAgencia;
    
    @FXML
    private ComboBox<String> cmbTipo;
    
    @FXML
    private TextField txtAstronautas;
    
    @FXML
    private ComboBox<TipoDispositivo> cmbDispositivo;
    
    @FXML
    private Button btnAceptar;
    
    private MisionEspacial mision;
    
    private boolean confirmado;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cmbAgencia.getItems().addAll(Sistema.agencias);
        this.cmbTipo.getItems().add("Tripulada");
        this.cmbTipo.getItems().add("No tripulada");
        this.cmbDispositivo.getItems().addAll(TipoDispositivo.values());
        this.cambiarTipo();
    }
    
    public void setMision(MisionEspacial mision) {
        this.mision = mision;
        if (mision != null) {
            this.txtId.setText(String.valueOf(mision.getIdMision()));
            this.txtNombre.setText(mision.getNombre());
            this.txtDestino.setText(mision.getDestino());
            this.txtPresupuesto.setText(String.valueOf(mision.getPresupuesto()));
            this.txtDuracion.setText(String.valueOf(mision.getDuracionDias()));
            this.cmbAgencia.setValue(mision.getAgencia());
            
            if (mision instanceof MisionTripulada) {
                MisionTripulada tripulada = (MisionTripulada) mision;
                this.cmbTipo.setValue("Tripulada");
                this.txtAstronautas.setText(String.valueOf(tripulada.getCantidadAstronautas()));
            } else {
                MisionNoTripulada noTripulada = (MisionNoTripulada) mision;
                this.cmbTipo.setValue("No tripulada");
                this.cmbDispositivo.setValue(noTripulada.getDispositivo());
            }
            this.cambiarTipo();
            
            this.txtId.setDisable(true);
            this.cmbTipo.setDisable(true);
        }    
    }
    
    public MisionEspacial getMision() {
        return this.mision;
    }
    
    public boolean esConfirmado() {
        return this.confirmado;
    }
    
    @FXML
    private void cambiarTipo() {
        String tipo = this.cmbTipo.getValue();
        this.txtAstronautas.setDisable(true);
        this.cmbDispositivo.setDisable(true);
        if (tipo != null) {
            if (tipo.equals("Tripulada")) {
                this.txtAstronautas.setDisable(false);
            } else {
                this.cmbDispositivo.setDisable(false);
            }
        }
    }
    
    @FXML
    private void aceptar() {
        try {
            int id = Integer.parseInt(this.txtId.getText());
            String nombre = this.txtNombre.getText();
            String destino = this.txtDestino.getText();
            double presupuesto = Integer.parseInt(this.txtPresupuesto.getText());
            int duracion = Integer.parseInt(this.txtDuracion.getText());
            Agencia agencia = this.cmbAgencia.getValue();
            String tipo = this.cmbTipo.getValue();
            
            if (tipo == null) {
                Mensajes.error("No se eligio el tipo de mision.");
            } else {
                if (tipo.equals("Tripulada")) {
                    int astronautas = Integer.parseInt(this.txtAstronautas.getText());
                    this.mision = new MisionTripulada(id, nombre, destino, presupuesto, duracion, agencia, astronautas);
                } else {
                    TipoDispositivo dispositivo = this.cmbDispositivo.getValue();
                    this.mision = new MisionNoTripulada(id, nombre, destino, presupuesto, duracion, agencia, dispositivo);
                }
                this.confirmado = true;
                this.cerrarVentana();
            }
        } catch (NumberFormatException e) {
            Mensajes.error("Error");
        } catch (MisionExcepcion e) {
            Mensajes.error(e.getMessage());
        }
    }
    
    @FXML
    private void cancelar() {
        this.confirmado = false;
        this.cerrarVentana();
    }
    
    @FXML 
    private void cerrarVentana() {
        Stage stage = (Stage) this.btnAceptar.getScene().getWindow();
    }
}
