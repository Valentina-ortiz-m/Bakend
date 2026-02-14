package org.valeneisa.common;

import java.io.Serializable;

/**
 * Representa la información de una muestra genética.
 * Implementa Serializable para permitir el envío de su CONTENIDO a través de Sockets.
 */
public class MuestraADN implements Serializable {

    // El ID del paciente al que pertenece la muestra
    private String documentoPaciente;
    // Fecha en formato String (ej: "2026-02-14")
    private String fecha;
    // Aquí guardamos el CONTENIDO del archivo FASTA (la secuencia ATCG)
    private String secuencia;

    // Constructor para inicializar todos los datos
    public MuestraADN(String documentoPaciente, String fecha, String secuencia) {
        this.documentoPaciente = documentoPaciente;
        this.fecha = fecha;
        this.secuencia = secuencia;
    }

    // --- MÉTODOS GETTER (Para leer los datos) ---

    public String getDocumentoPaciente() {
        return documentoPaciente;
    }

    public String getFecha() {
        return fecha;
    }

    public String getSecuencia() {
        return secuencia;
    }


    public void setDocumentoPaciente(String documentoPaciente) {
        this.documentoPaciente = documentoPaciente;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setSecuencia(String secuencia) {
        this.secuencia = secuencia;
    }
}