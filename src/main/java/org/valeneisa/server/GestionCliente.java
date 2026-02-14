package org.valeneisa.server;

import java.io.*;
import java.net.*;
import java.util.List;
import org.valeneisa.common.*;

public class GestionCliente extends Thread {
    private Socket socket;
    private ObjectInputStream entrada;
    private ObjectOutputStream salida;
    private ManejadorArchivos manejador;
    private AnalizadorGenetico analizador;

    public GestionCliente(Socket socket) {
        this.socket = socket;
        this.manejador = new ManejadorArchivos();
        this.analizador = new AnalizadorGenetico();
    }

    @Override
    public void run() {
        try {
            // El orden de creación es clave para evitar bloqueos en el Socket
            salida = new ObjectOutputStream(socket.getOutputStream());
            entrada = new ObjectInputStream(socket.getInputStream());

            // Leemos la petición del cliente
            Object peticion = entrada.readObject();

            // CASO 1: Registro de Paciente
            if (peticion instanceof Paciente) {
                Paciente p = (Paciente) peticion;
                manejador.guardarPaciente(p);
                salida.writeObject("SERVIDOR: Paciente " + p.getNombre() + " registrado exitosamente.");
            }

            // CASO 2: Registro de Virus (Catalogo)
            else if (peticion instanceof Virus) {
                Virus v = (Virus) peticion;
                manejador.guardarVirus(v);
                salida.writeObject("SERVIDOR: Virus " + v.getNombre() + " añadido al catálogo.");
            }

            // CASO 3: Análisis de ADN (Muestra)
            else if (peticion instanceof MuestraADN) {
                MuestraADN muestra = (MuestraADN) peticion;

                // 1. Buscamos si hay una muestra anterior para detectar mutaciones (Req B.3)
                String adnAnterior = manejador.obtenerUltimaSecuencia(muestra.getDocumentoPaciente());
                String reporteMutacion = analizador.detectarMutaciones(muestra.getSecuencia(), adnAnterior);

                // 2. Guardamos la nueva muestra (Req B.1)
                manejador.guardarMuestra(muestra);

                // 3. Realizamos el diagnóstico contra todos los virus (Req B.1)
                List<Virus> catalogo = manejador.cargarCatalogoVirus();
                List<ResultadoDiagnostico> resultados = analizador.realizarDiagnostico(muestra.getSecuencia(), catalogo);

                // 4. Verificamos riesgo (Req B.2)
                boolean riesgo = analizador.esPacienteRiesgo(resultados, catalogo);

                // 5. Enviamos la respuesta combinada (usamos un String o un objeto de respuesta)
                String respuestaFinal = "--- INFORME MÉDICO ---\n" +
                        reporteMutacion + "\n" +
                        "Virus encontrados: " + resultados.size() + "\n" +
                        "Estado de Riesgo: " + (riesgo ? "ALTO RIESGO" : "Normal") + "\n" +
                        "Detalles: " + resultados.toString();

                salida.writeObject(respuestaFinal);
            }

        } catch (PacienteDuplicadoException e) {
            try { salida.writeObject("ERROR: " + e.getMessage()); } catch (IOException ex) {}
        } catch (Exception e) {
            System.out.println("Error atendiendo al cliente: " + e.getMessage());
            try { salida.writeObject("ERROR INTERNO: " + e.getMessage()); } catch (IOException ex) {}
        } finally {
            try {
                if (socket != null) socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}