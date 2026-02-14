package org.valeneisa.server;

import org.valeneisa.common.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ManejadorArchivos implements IPersistencia {

    private final String ARCHIVO_PACIENTES = "pacientes.csv";

    @Override
    public void guardarPaciente(Paciente paciente) throws Exception {
        if (buscarPaciente(paciente.getDocumento()) != null) {
            throw new PacienteDuplicadoException("El paciente con ID " + paciente.getDocumento() + " ya existe.");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_PACIENTES, true))) {
            writer.println(paciente.getDocumento() + "," + paciente.getNombre() + "," +
                    paciente.getApellido() + "," + paciente.getEdad() + "," +
                    paciente.getCorreo() + "," + paciente.getGenero() + "," +
                    paciente.getCiudad() + "," + paciente.getPais());
        }
    }

    @Override
    public Paciente buscarPaciente(String documento) throws Exception {
        File file = new File(ARCHIVO_PACIENTES);
        if (!file.exists()) return null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos[0].equals(documento)) {
                    return new Paciente(datos[0], datos[1], datos[2],
                            Integer.parseInt(datos[3]), datos[4],
                            datos[5], datos[6], datos[7]);
                }
            }
        }
        return null;
    }

    @Override
    public void guardarVirus(Virus virus) throws Exception {
        String nombreArchivo = "virus_" + virus.getNombre() + ".fasta";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println(">" + virus.getNombre() + "|" + virus.getNivelInfecciosidad());
            writer.println(virus.getSecuencia());
        }
    }

    @Override
    public List<Virus> cargarCatalogoVirus() throws Exception {
        List<Virus> catalogo = new ArrayList<>();
        File directorioActual = new File(".");
        // Buscamos todos los archivos que empiecen por "virus_" y terminen en ".fasta"
        File[] archivos = directorioActual.listFiles((dir, name) -> name.startsWith("virus_") && name.endsWith(".fasta"));

        if (archivos != null) {
            for (File f : archivos) {
                try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                    String cabecera = br.readLine(); // Ej: >Nombre|Nivel
                    String secuencia = br.readLine(); // ATCG...

                    if (cabecera != null && cabecera.startsWith(">")) {
                        String contenidoCabecera = cabecera.substring(1); // Quitamos el '>'
                        String[] partes = contenidoCabecera.split("\\|");
                        if (partes.length >= 2) {
                            catalogo.add(new Virus(partes[0], partes[1], secuencia));
                        }
                    }
                }
            }
        }
        return catalogo;
    }

    @Override
    public void guardarMuestra(MuestraADN muestra) throws Exception {
        File carpeta = new File(muestra.getDocumentoPaciente());
        if (!carpeta.exists()) {
            carpeta.mkdir();
        }

        File archivoMuestra = new File(carpeta, "muestra_" + muestra.getFecha() + ".fasta");
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivoMuestra))) {
            writer.println(">" + muestra.getDocumentoPaciente() + "|" + muestra.getFecha());
            writer.println(muestra.getSecuencia());
        }
    }

    @Override
    public String obtenerUltimaSecuencia(String documento) throws Exception {
        File carpeta = new File(documento);
        if (!carpeta.exists() || !carpeta.isDirectory()) return null;

        File[] archivos = carpeta.listFiles((dir, name) -> name.endsWith(".fasta"));
        if (archivos == null || archivos.length == 0) return null;

        // Ordenamos por nombre (fecha) para obtener el último
        File ultimoArchivo = archivos[archivos.length - 1];

        try (BufferedReader br = new BufferedReader(new FileReader(ultimoArchivo))) {
            br.readLine(); // Saltamos la cabecera
            return br.readLine(); // Devolvemos la secuencia de ADN
        }
    }
}