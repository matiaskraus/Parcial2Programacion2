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
public class Agencia implements Serializable {
    private int id;
    private String nombre;
    private String pais;
    private int anioFundacion;
    private String email;

    public Agencia() {
    }

    public Agencia(int id, String nombre, String pais, int anioFundacion, String email) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.anioFundacion = anioFundacion;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public String getEmail() {
        return email;
    }
    
    @Override
    public boolean equals(Object obj) {
        boolean igualdad = false;
        if (obj instanceof Agencia) {
            Agencia otro = (Agencia) obj;
            igualdad = this.id == otro.id;
        }
        return igualdad;
    }

    @Override
    public int hashCode() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.nombre + " - " + this.pais;
    }
}
