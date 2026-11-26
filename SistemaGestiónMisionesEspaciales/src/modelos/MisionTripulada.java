/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author kraus
 */
public class MisionTripulada extends MisionEspacial {
    private int cantidadAstronautas;
    
    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionDias, Agencia agencia, int cantidadAstronautas) throws MisionExcepcion {
        super(idMision, nombre, destino, presupuesto, duracionDias, agencia);
        if (cantidadAstronautas <= 0) {
            throw new MisionExcepcion("Tiene que haber astronautas.");
        }
        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }
    
    @Override
    public String getDetalle() {
        return super.getDetalle() + ". Tipo de mision: Tripulada. Astronautas: " + this.cantidadAstronautas;
    }

    @Override
    public String toString() {
        return "Mision tripulada - " + super.toString();
    }
    
    
}