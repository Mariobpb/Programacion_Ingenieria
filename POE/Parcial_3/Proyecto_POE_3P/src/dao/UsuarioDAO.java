package dao;

import modelo.Usuario;

import java.util.List;

public interface UsuarioDAO {
    void insertar(Usuario usuario);
    void actualizar(Usuario usuario);
    void eliminar(Usuario usuario);
    Usuario consultarPorID(int idUsuario);
    Usuario consultarPorCuenta(String username, String password);
    List<Usuario> consultarUsuarios();

}
