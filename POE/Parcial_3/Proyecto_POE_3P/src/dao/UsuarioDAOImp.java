package dao;

import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImp implements UsuarioDAO {
    private final String stInsertEmpleado = "INSERT INTO empleados " +
            "(nombre, edad, telefono, domicilio, salario_base, turno, url_foto) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?);";

    private final String stInsertUsuario = "INSERT INTO usuarios " +
            "(id_usuario, username, contrasena, rol) VALUES (?, ?, ?, ?);";

    private final String stActualizarEmpleado = "UPDATE empleados SET " +
            "nombre = ?, edad = ?, telefono = ?, url_foto = ?, domicilio = ?, salario_base = ?, turno = ? " +
            "WHERE id_empleado = ?;";

    private final String stEliminarDoctor = "DELETE FROM doctores WHERE id_doctor = ?;";

    private final String stActualizarUsuario = "INSERT INTO usuarios (id_usuario, username, contrasena, rol) " +
            "VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE " +
            "username = VALUES(username), contrasena = VALUES(contrasena), rol = VALUES(rol);";

    private final String stConsultarUsuarioPorID = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, " +
            "u.username, u.contrasena, u.rol " +
            "FROM empleados e " +
            "INNER JOIN usuarios u ON e.id_empleado = u.id_usuario " +
            "WHERE e.id_empleado = ?;";

    private final String stLogin = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, " +
            "u.username, u.contrasena, u.rol " +
            "FROM empleados e " +
            "INNER JOIN usuarios u ON e.id_empleado = u.id_usuario " +
            "WHERE u.username = ? AND u.contrasena = ?;";

    private final String stConsultarUsuarios = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, " +
            "u.username, u.contrasena, u.rol " +
            "FROM empleados e " +
            "INNER JOIN usuarios u ON e.id_empleado = u.id_usuario " +
            "ORDER BY e.nombre;";

    @Override
    public void insertar(Usuario usuario) {
        try {
            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psEmp = conexion.prepareStatement(stInsertEmpleado, Statement.RETURN_GENERATED_KEYS)) {
                psEmp.setString(1, usuario.getNombre());
                psEmp.setInt(2, usuario.getEdad());
                psEmp.setString(3, usuario.getTelefono() > 0 ? String.valueOf(usuario.getTelefono()) : null);
                psEmp.setString(4, usuario.getDomicilio());
                psEmp.setDouble(5, usuario.getSalarioBase());
                psEmp.setString(6, usuario.getTurno());
                psEmp.setString(7, usuario.getUrlFoto() != null ? usuario.getUrlFoto() : "/imagenes/default_foto.png");

                int resultado = psEmp.executeUpdate();

                if (resultado > 0) {
                    try (ResultSet rsKeys = psEmp.getGeneratedKeys()) {
                        if (rsKeys.next()) {
                            usuario.setIdEmpleado(rsKeys.getInt(1));
                        }
                    }
                }
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psUsr = conexion.prepareStatement(stInsertUsuario)) {
                psUsr.setInt(1, usuario.getIdEmpleado());
                psUsr.setString(2, usuario.getUsuario());
                psUsr.setString(3, usuario.getContrasena());
                psUsr.setString(4, usuario.getRol());
                psUsr.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar el usuario: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Usuario usuario) {
        try {
            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psEmp = conexion.prepareStatement(stActualizarEmpleado)) {
                psEmp.setString(1, usuario.getNombre());
                psEmp.setInt(2, usuario.getEdad());
                psEmp.setString(3, usuario.getTelefono() > 0 ? String.valueOf(usuario.getTelefono()) : null);
                psEmp.setString(4, usuario.getUrlFoto());
                psEmp.setString(5, usuario.getDomicilio());
                psEmp.setDouble(6, usuario.getSalarioBase());
                psEmp.setString(7, usuario.getTurno());
                psEmp.setInt(8, usuario.getIdEmpleado());
                psEmp.executeUpdate();
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psDelDoc = conexion.prepareStatement(stEliminarDoctor)) {
                psDelDoc.setInt(1, usuario.getIdEmpleado());
                psDelDoc.executeUpdate();
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psUsr = conexion.prepareStatement(stActualizarUsuario)) {
                psUsr.setInt(1, usuario.getIdEmpleado());
                psUsr.setString(2, usuario.getUsuario());
                psUsr.setString(3, usuario.getContrasena());
                psUsr.setString(4, usuario.getRol());
                psUsr.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar el usuario: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(Usuario usuario) {

    }

    @Override
    public Usuario consultarPorID(int idUsuario) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarUsuarioPorID)) {

            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirUsuario(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar el usuario por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Usuario consultarPorCuenta(String username, String password) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stLogin)) {

            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirUsuario(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar el usuario: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Usuario> consultarUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarUsuarios);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaUsuarios.add(construirUsuario(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los usuarios: " + e.getMessage());
        }
        return listaUsuarios;
    }

    private Usuario construirUsuario(ResultSet rs) throws SQLException {
        String telStr = rs.getString("telefono");
        long telefono = (telStr != null && !telStr.isEmpty()) ? Long.parseLong(telStr) : -1L;

        return new Usuario(
                rs.getInt("id_empleado"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                telefono,
                rs.getString("url_foto"),
                rs.getString("domicilio"),
                rs.getDouble("salario_base"),
                rs.getString("turno"),
                rs.getString("username"),
                rs.getString("contrasena"),
                rs.getString("rol")
        );
    }
}