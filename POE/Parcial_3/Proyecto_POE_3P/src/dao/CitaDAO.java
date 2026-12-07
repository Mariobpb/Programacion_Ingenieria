package dao;

import modelo.Cita;
import java.util.List;

public interface CitaDAO {
    void insertar(Cita cita);
    void actualizar(Cita cita);
    void eliminar(int idCita);
    Cita consultarPorID(int idCita);
    List<Cita> consultarCitas();
    List<Cita> consultarCitas(String filtroPaciente);
}