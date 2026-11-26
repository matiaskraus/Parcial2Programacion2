/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;

/**
 *
 * @author kraus
 */
public class ControlMisiones {
    public static double altoPresupuesto = 100000000;
    
    private ArrayList<MisionEspacial> misiones;
    
    public ControlMisiones() {
        this.misiones = new ArrayList<MisionEspacial>();
    }

    public ArrayList<MisionEspacial> getMisiones() {
        return misiones;
    }

    public void setMisiones(ArrayList<MisionEspacial> misiones) {
        this.misiones = misiones;
    }
    
    public void agregar(MisionEspacial mision) throws MisionExcepcion {
        if(this.misiones.contains(mision)) {
            throw new MisionExcepcion("Ya existe la misma mision.");
        }
        this.misiones.add(mision);
    }
    
    public void modificar(MisionEspacial original, MisionEspacial nueva) throws MisionExcepcion {
        if (original.getIdMision() != nueva.getIdMision()) {
            throw new MisionExcepcion("No se puede modificar el id de la mision.");
        }
        int indice = this.misiones.indexOf(original);
        this.misiones.set(indice, nueva);
    }
    
    public void eliminar(MisionEspacial mision) {
        this.misiones.remove(mision);
    }
    
    public double getPresupuestoTotal() {
        double total = 0;
        for (int i = 0; i < this.misiones.size(); i++) {
            total= total + this.misiones.get(i).getPresupuesto();
        }
        return total;
    }
    
    public ArrayList<MisionEspacial> getMisionAltoPresupuesto() {
        ArrayList<MisionEspacial> resultado = new ArrayList<MisionEspacial>();
        for (int i = 0; i < this.misiones.size(); i++) {
            if (this.misiones.get(i).getPresupuesto() > ControlMisiones.altoPresupuesto) {
                resultado.add(this.misiones.get(i));
            }
        }
        return resultado;
    }
}
