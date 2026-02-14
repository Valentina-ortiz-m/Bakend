package org.valeneisa.common;
import  java.io.Serializable; //desarme el objeto y lo mande por sockets

public class Virus implements Serializable {
    private String nombre;
    private String nivelInfecciosidad;
    private String secuencia;

    public Virus(String nombre,String nivelInfecciosidad, String secuencia){
        this.nombre = nombre;
        this.nivelInfecciosidad = nivelInfecciosidad;
        this.secuencia = secuencia;
    }

    public String getSecuencia() {

        return secuencia;
    }

    public void setSecuencia(String secuencia) {
        this.secuencia = secuencia;
    }

    public String getNivelInfecciosidad() {
        return nivelInfecciosidad;
    }

    public void setNivelInfecciosidad(String nivelInfecciosidad) {
        this.nivelInfecciosidad = nivelInfecciosidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
