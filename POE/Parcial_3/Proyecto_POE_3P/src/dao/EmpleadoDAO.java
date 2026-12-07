package dao;

import modelo.Empleado;
import java.util.List;

public interface EmpleadoDAO {
    void eliminar(int idEmpleado);
    Empleado consultarPorID(int idEmpleado);
    List<Empleado> consultarTodos();
}