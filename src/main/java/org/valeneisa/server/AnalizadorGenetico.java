package org.valeneisa.server;

import org.valeneisa.common.Virus;
import org.valeneisa.common.ResultadoDiagnostico;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de la lógica de comparación de secuencias de ADN.
 * No utiliza librerías externas, cumple con el requerimiento de análisis de contenido.
 */
public class AnalizadorGenetico implements IAnalizador {

    @Override
    public List<ResultadoDiagnostico> realizarDiagnostico(String adnPaciente, List<Virus> catalogoVirus) {
        List<ResultadoDiagnostico> encontrados = new ArrayList<>();

        for (Virus v : catalogoVirus) {
            String secuenciaVirus = v.getSecuencia();
            // Buscamos todas las ocurrencias del virus en el ADN
            int index = adnPaciente.indexOf(secuenciaVirus);

            while (index >= 0) {
                int fin = index + secuenciaVirus.length();
                encontrados.add(new ResultadoDiagnostico(v.getNombre(), index, fin));

                // Buscamos si el mismo virus aparece más adelante en la cadena
                index = adnPaciente.indexOf(secuenciaVirus, index + 1);
            }
        }
        // Retornamos la lista en el orden en que fueron encontrados
        return encontrados;
    }

    @Override
    public boolean esPacienteRiesgo(List<ResultadoDiagnostico> resultados, List<Virus> catalogo) {
        int contadorAltamenteInfecciosos = 0;

        for (ResultadoDiagnostico res : resultados) {
            for (Virus v : catalogo) {
                if (v.getNombre().equals(res.getNombreVirus()) &&
                        v.getNivelInfecciosidad().equalsIgnoreCase("Altamente Infeccioso")) {
                    contadorAltamenteInfecciosos++;
                    break; // Ya encontramos el nivel, pasamos al siguiente resultado
                }
            }
        }
        // El PDF pide reportar si hay más de 3
        return contadorAltamenteInfecciosos > 3;
    }

    @Override
    public String detectarMutaciones(String adnActual, String adnAnterior) {
        if (adnAnterior == null || adnAnterior.isEmpty()) {
            return "No hay muestras anteriores para comparar.";
        }

        if (adnActual.equals(adnAnterior)) {
            return "No se detectaron mutaciones.";
        }

        return "ALERTA: Se detectaron cambios en la secuencia respecto a la muestra anterior.";
    }
}