package org.valeneisa.client;

import java.io.*;
import org.valeneisa.common.FormatoInvalidoException;

public class LectorFasta {
    public static String leerContenido(String ruta) throws Exception {
        File archivo = new File(ruta);
        if (!archivo.exists()) throw new FileNotFoundException("El archivo no existe.");

        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea = br.readLine();
            if (linea == null || !linea.startsWith(">")) {
                throw new FormatoInvalidoException("El archivo no tiene formato FASTA válido.");
            }
            while ((linea = br.readLine()) != null) {
                contenido.append(linea.trim());
            }
        }
        return contenido.toString();
    }
}