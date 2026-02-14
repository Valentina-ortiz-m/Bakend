package org.valeneisa.server;

import java.net.*;
import java.io.*;

/**
 * Clase principal que arranca el servidor.
 * Implementa un modelo Multi-hilos para atender varios laboratorios a la vez.
 */
public class ServidorBioGuard {
    // Puerto estándar para la comunicación
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        /* * NOTA PARA PRESENTACIÓN: Se usa ServerSocket nativo.
         * Próximamente se migrará a SSLServerSocket para cumplir con TLS/SSL.
         */
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("==========================================");
            System.out.println(">>> Servidor BioGuard | INICIADO <<<");
            System.out.println(">>> Puerto: " + PUERTO);
            System.out.println(">>> Estado: Esperando laboratorios...");
            System.out.println("==========================================");

            while (true) {
                // El servidor se bloquea aquí hasta que entra una conexión
                Socket clienteSocket = servidor.accept();

                // Registro en consola para auditoría
                System.out.println("[CONEXIÓN] Nuevo laboratorio desde: " + clienteSocket.getInetAddress());

                // Se lanza un hilo independiente para no bloquear a otros clientes
                // Esto cumple con el requisito de "Hilos sin librerías"
                GestionCliente hilo = new GestionCliente(clienteSocket);
                hilo.start();
            }
        } catch (IOException e) {
            System.err.println("CRITICAL ERROR: No se pudo iniciar el servidor en el puerto " + PUERTO);
            System.err.println("Detalle: " + e.getMessage());
        }
    }
}