package dao;

import modelo.Doctor;
import modelo.Empleado;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAOImp implements EmpleadoDAO {
    private final String stEliminar = "DELETE FROM empleados WHERE id_empleado = ?;";
    private final String stConsultarEmpleadoPorID = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, " +
            "u.username, u.contrasena, u.rol, d.especialidad, d.titulo " +
            "FROM empleados e " +
            "LEFT JOIN usuarios u ON e.id_empleado = u.id_usuario " +
            "LEFT JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "WHERE e.id_empleado = ?";
    private final String stConsultarEmpleados = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, " +
            "u.username, u.contrasena, u.rol, d.especialidad, d.titulo " +
            "FROM empleados e " +
            "LEFT JOIN usuarios u ON e.id_empleado = u.id_usuario " +
            "LEFT JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "ORDER BY e.id_empleado";

    @Override
    public void eliminar(int idEmpleado) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stEliminar)) {

            ps.setInt(1, idEmpleado);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar el empleado: " + e.getMessage());
        }
    }

    @Override
    public Empleado consultarPorID(int idEmpleado) {

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarEmpleadoPorID)) {

            ps.setInt(1, idEmpleado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirEmpleado(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar empleado por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Empleado> consultarTodos() {
        List<Empleado> listaEmpleados = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarEmpleados);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaEmpleados.add(construirEmpleado(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los empleados: " + e.getMessage());
        }

        return listaEmpleados;
    }

    private Empleado construirEmpleado(ResultSet rs) throws SQLException {
        int idEmpleado = rs.getInt("id_empleado");
        String nombre = rs.getString("nombre");
        int edad = rs.getInt("edad");
        String telStr = rs.getString("telefono");
        long telefono = (telStr != null && !telStr.isEmpty()) ? Long.parseLong(telStr) : -1L;
        String urlFoto = rs.getString("url_foto");
        String domicilio = rs.getString("domicilio");
        double salarioBase = rs.getDouble("salario_base");
        String turno = rs.getString("turno");

        String rol = rs.getString("rol");
        if (rol != null) {
            return new Usuario(
                    idEmpleado,
                    nombre,
                    edad,
                    telefono,
                    urlFoto,
                    domicilio,
                    salarioBase,
                    turno,
                    rs.getString("username"),
                    rs.getString("contrasena"),
                    rol
            );
        }

        return new Doctor(
                idEmpleado,
                nombre,
                edad,
                telefono,
                urlFoto,
                domicilio,
                salarioBase,
                turno,
                rs.getBoolean("titulo"),
                rs.getString("especialidad")
        );
    }
}