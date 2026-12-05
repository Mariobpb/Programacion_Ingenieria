package dao;

import modelo.Alumno;
import modelo.Docente;

import java.util.List;

public interface DocenteDAO {
    void insertar(Docente docente);
    void actualizar(Docente docente);
    void eliminar(Docente docente);
    Docente buscarPorCodigo(String codigo);
    List<Docente> listarTodos();
}
