package org.valeneisa.server;

import org.valeneisa.common.Paciente;
import org.valeneisa.common.Virus;
import org.valeneisa.common.MuestraADN;
import java.util.List;

public interface IPersistencia {
    // Gestión de Pacientes (Requerimiento A.1 y A.2)
    void guardarPaciente(Paciente paciente) throws Exception; //
    Paciente buscarPaciente(String documento) throws Exception; //

    // Catálogo Viral (Requerimiento A.3)
    void guardarVirus(Virus virus) throws Exception; //
    List<Virus> cargarCatalogoVirus() throws Exception; //

    // Diagnóstico y ADN (Requerimiento B.1)
    void guardarMuestra(MuestraADN muestra) throws Exception;

    // Requerimiento B.3: Obtener la última secuencia para detectar mutaciones
    String obtenerUltimaSecuencia(String documento) throws Exception;
}