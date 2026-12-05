package dao;

import modelo.Docente;

import java.util.List;

public class DocenteDAOImp implements DocenteDAO {
    private String stInsertar;
    private String stConsultar;
    private String stActualizar;
    private String stEliminar;

    @Override
    public void insertar(Docente docente) {

    }

    @Override
    public void actualizar(Docente docente) {

    }

    @Override
    public void eliminar(Docente docente) {

    }

    @Override
    public Docente buscarPorCodigo(String codigo) {
        return null;
    }

    @Override
    public List<Docente> listarTodos() {
        return List.of();
    }
}
