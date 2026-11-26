/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.io.Serializable;

/**
 *
 * @author kraus
 */
public class MisionEspacial implements Serializable {
    
    private int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionDias;
    private Agencia agencia;

    public MisionEspacial(int idMision, String nombre, String destino, double presupuesto, int duracionDias, Agencia agencia) throws MisionExcepcion {
        if (idMision <= 0) {
            throw new MisionExcepcion("El id no puede ser menor o igual a 0.");
        }
        if (nombre.equals("")) {
            throw new MisionExcepcion("El nombre no puede estar vacio.");
        }
        if (destino.equals("")) {
            throw new MisionExcepcion("El destino no puede estar vacio.");
        }
        if (presupuesto <= 0) {
            throw new MisionExcepcion("El presupuesto no puede ser menor o igual a 0.");
        }
        if (duracionDias <= 0) {
            throw new MisionExcepcion("La duracion en dias no puede ser menor o igual a 0.");
        }
        if (agencia == null) {
            throw new MisionExcepcion("La agencia no puede estar vacia.");
        }
        
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionDias = duracionDias;
        this.agencia = agencia;
    }

    public int getIdMision() {
        return idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDestino() {
        return destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public Agencia getAgencia() {
        return agencia;
    }
    
    public String getDetalle() {
        return "id: " + this.idMision + ". Nombre: " + this.nombre + ". Destino: " + this.destino + ". Presuspuesto: " + this.presupuesto + ". Duracion en dias: " + this.duracionDias + ". Agencia: " + this.agencia.getNombre();
    }

    @Override
    public boolean equals(Object obj) {
        boolean igualdad = false;
        if (obj instanceof MisionEspacial) {
            MisionEspacial otro = (MisionEspacial) obj;
            igualdad = this.idMision == otro.idMision;
        }
        return igualdad;
    }

    @Override
    public int hashCode() {
        return this.idMision;
    }

    @Override
    public String toString() {
        return this.idMision + " - " + this.nombre + " - " + this.destino;
    }
    
    
}
