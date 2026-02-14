package org.valeneisa.server;
import org.valeneisa.common.Virus;
import org.valeneisa.common.ResultadoDiagnostico;
import java.util.List;

public interface IAnalizador {
    List<ResultadoDiagnostico> realizarDiagnostico(String adnPaciente, List<Virus> catalogoVirus);
    boolean esPacienteRiesgo(List<ResultadoDiagnostico> resultados, List<Virus> catalogo);
    String detectarMutaciones(String adnActual, String adnAnterior);
}

