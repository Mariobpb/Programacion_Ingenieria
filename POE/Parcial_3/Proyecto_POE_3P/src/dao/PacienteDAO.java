package dao;

import modelo.Paciente;
import java.util.List;

public interface PacienteDAO {
    void insertar(Paciente paciente);
    void actualizar(Paciente paciente);
    void eliminar(int idPaciente);
    Paciente consultarPorID(int idPaciente);
    List<Paciente> consultarPacientes();
    List<Paciente> consultarPacientes(String filtroNombre);
}