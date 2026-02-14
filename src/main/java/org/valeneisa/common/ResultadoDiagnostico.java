package org.valeneisa.common;

import java.io.Serializable;

/**
 * Representa el resultado del análisis de una secuencia de ADN.
 * Indica qué virus se encontró y en qué coordenadas exactas.
 */
public class ResultadoDiagnostico implements Serializable {
    private String nombreVirus;
    private int posicionInicio;
    private int posicionFin;

    public ResultadoDiagnostico(String nombreVirus, int posicionInicio, int posicionFin) {
        this.nombreVirus = nombreVirus;
        this.posicionInicio = posicionInicio;
        this.posicionFin = posicionFin;
    }

    // --- GETTERS (Fundamentales para que el Servidor y el Cliente procesen los datos) ---

    public String getNombreVirus() {
        return nombreVirus;
    }

    public int getPosicionInicio() {
        return posicionInicio;
    }

    public int getPosicionFin() {
        return posicionFin;
    }

    // --- SETTERS ---

    public void setNombreVirus(String nombreVirus) {
        this.nombreVirus = nombreVirus;
    }

    public void setPosicionInicio(int posicionInicio) {
        this.posicionInicio = posicionInicio;
    }

    public void setPosicionFin(int posicionFin) {
        this.posicionFin = posicionFin;
    }

    /**
     * Formato de texto para mostrar en el reporte del cliente.
     */
    @Override
    public String toString() {
        return String.format("Virus: %-15s | Rango: [%d - %d]",
                nombreVirus, posicionInicio, posicionFin);
    }
}