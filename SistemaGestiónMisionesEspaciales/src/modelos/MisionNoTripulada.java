/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author kraus
 */
public class MisionNoTripulada extends MisionEspacial {
    private TipoDispositivo dispositivo;
    
    public MisionNoTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionDias, Agencia agencia, TipoDispositivo dispositivo) throws MisionExcepcion {
        super(idMision, nombre, destino, presupuesto, duracionDias, agencia);
        if (dispositivo == null) {
            throw new MisionExcepcion("No hay dispositivo elegido.");
        }
        this.dispositivo = dispositivo;
    }

    public TipoDispositivo getDispositivo() {
        return dispositivo;
    }
    
    @Override
    public String getDetalle() {
        return super.getDetalle() + ". Tipo de mision: No tripulada. Dispositivo: " + this.dispositivo;
    }

    @Override
    public String toString() {
        return "Mision no tripulada - " + super.toString();
    }
    
}