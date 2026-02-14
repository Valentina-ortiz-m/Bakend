package org.valeneisa.common;

import java.io.Serializable;

/**
 * Representa la información básica de un paciente.
 * Implementa Serializable para ser enviado entre Cliente y Servidor.
 */
public class Paciente implements Serializable {
    private String documento;
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;
    private String genero;
    private String ciudad;
    private String pais;

    // Constructor completo
    public Paciente(String documento, String nombre, String apellido, int edad,
                    String correo, String genero, String ciudad, String pais) {
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
        this.genero = genero;
        this.ciudad = ciudad;
        this.pais = pais; // <-- ¡Faltaba esta línea en tu código!
    }

    // --- GETTERS (Necesarios para leer los datos antes de guardarlos en el CSV) ---

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getEdad() { return edad; }
    public String getCorreo() { return correo; }
    public String getGenero() { return genero; }
    public String getCiudad() { return ciudad; }
    public String getPais() { return pais; }

    // --- SETTERS (Importantes por si se necesita editar algún dato del paciente) ---

    public void setDocumento(String documento) { this.documento = documento; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setPais(String pais) { this.pais = pais; }
}