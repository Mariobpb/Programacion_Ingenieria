package dao;

import modelo.Doctor;
import java.util.List;

public interface DoctorDAO {
    void insertar(Doctor doctor);
    void actualizar(Doctor doctor);
    Doctor consultarPorID(int idDoctor);
    List<Doctor> consultarDoctores();
}