package org.valeneisa.client;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import org.valeneisa.common.*;

public class ClienteBioGuard {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEMA BIOGUARD - LABORATORIO ===");

        while (true) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar Nuevo Paciente");
            System.out.println("2. Registrar Nuevo Virus al Catálogo");
            System.out.println("3. Analizar Muestra de ADN (Diagnóstico)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            if (opcion == 4) break;

            procesarOpcion(opcion);
        }
    }

    private static void procesarOpcion(int opcion) {
        try (Socket socket = new Socket(HOST, PUERTO);
             ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream())) {

            switch (opcion) {
                case 1: // Registrar Paciente
                    System.out.print("Documento: "); String doc = sc.nextLine();
                    System.out.print("Nombre: "); String nom = sc.nextLine();
                    System.out.print("Apellido: "); String ape = sc.nextLine();
                    System.out.print("Edad: "); int edad = sc.nextInt(); sc.nextLine();
                    System.out.print("Correo: "); String mail = sc.nextLine();
                    System.out.print("Género: "); String gen = sc.nextLine();
                    System.out.print("Ciudad: "); String ciu = sc.nextLine();
                    System.out.print("País: "); String pais = sc.nextLine();

                    Paciente p = new Paciente(doc, nom, ape, edad, mail, gen, ciu, pais);
                    salida.writeObject(p);
                    break;

                case 2: // Registrar Virus
                    System.out.print("Nombre del Virus: "); String nV = sc.nextLine();
                    System.out.print("Nivel (Normal/Altamente Infeccioso): "); String niv = sc.nextLine();
                    System.out.print("Ruta del archivo FASTA del virus: "); String rutaV = sc.nextLine();

                    String secuenciaV = LectorFasta.leerContenido(rutaV);
                    Virus v = new Virus(nV, niv, secuenciaV);
                    salida.writeObject(v);
                    break;

                case 3: // Analizar ADN
                    System.out.print("Documento del Paciente: "); String idPac = sc.nextLine();
                    System.out.print("Fecha (AAAA-MM-DD): "); String fecha = sc.nextLine();
                    System.out.print("Ruta del archivo FASTA de la muestra: "); String rutaA = sc.nextLine();

                    String secuenciaA = LectorFasta.leerContenido(rutaA);
                    MuestraADN muestra = new MuestraADN(idPac, fecha, secuenciaA);
                    salida.writeObject(muestra);
                    break;

                default:
                    System.out.println("Opción no válida.");
                    return;
            }

            // Leer respuesta del servidor
            Object respuesta = entrada.readObject();
            System.out.println("\n[SERVIDOR]: " + respuesta);

        } catch (Exception e) {
            System.out.println("Error de comunicación: " + e.getMessage());
        }
    }
}