package dao;

import modelo.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAOImp implements DoctorDAO {
    private final String stInsertEmpleado = "INSERT INTO empleados " +
            "(nombre, edad, telefono, domicilio, salario_base, turno, url_foto) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?);";

    private final String stInsertDoctor = "INSERT INTO doctores " +
            "(id_doctor, especialidad, titulo) VALUES (?, ?, ?);";

    private final String stActualizarEmpleado = "UPDATE empleados SET " +
            "nombre = ?, edad = ?, telefono = ?, url_foto = ?, domicilio = ?, salario_base = ?, turno = ? " +
            "WHERE id_empleado = ?;";

    private final String stEliminarUsuario = "DELETE FROM usuarios WHERE id_usuario = ?;";

    private final String stActualizarDoctor = "INSERT INTO doctores (id_doctor, especialidad, titulo) " +
            "VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE " +
            "especialidad = VALUES(especialidad), titulo = VALUES(titulo);";

    private final String stConsultarEmpleadoPorID = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, d.especialidad, d.titulo " +
            "FROM empleados e " +
            "INNER JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "WHERE e.id_empleado = ?;";

    private final String stConsultarEmpleados = "SELECT e.id_empleado, e.nombre, e.edad, e.telefono, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, d.especialidad, d.titulo " +
            "FROM empleados e " +
            "INNER JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "ORDER BY e.nombre;";

    @Override
    public void insertar(Doctor doctor) {
        try {
            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psEmp = conexion.prepareStatement(stInsertEmpleado, Statement.RETURN_GENERATED_KEYS)) {
                psEmp.setString(1, doctor.getNombre());
                psEmp.setInt(2, doctor.getEdad());
                psEmp.setString(3, doctor.getTelefono() > 0 ? String.valueOf(doctor.getTelefono()) : null);
                psEmp.setString(4, doctor.getDomicilio());
                psEmp.setDouble(5, doctor.getSalarioBase());
                psEmp.setString(6, doctor.getTurno());
                psEmp.setString(7, doctor.getUrlFoto() != null ? doctor.getUrlFoto() : "/imagenes/default_foto.png");

                int resultado = psEmp.executeUpdate();

                if (resultado > 0) {
                    try (ResultSet rsKeys = psEmp.getGeneratedKeys()) {
                        if (rsKeys.next()) {
                            doctor.setIdEmpleado(rsKeys.getInt(1));
                        }
                    }
                }
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psDoc = conexion.prepareStatement(stInsertDoctor)) {
                psDoc.setInt(1, doctor.getIdEmpleado());
                psDoc.setString(2, doctor.getEspecialidad());
                psDoc.setBoolean(3, doctor.isTitulo());
                psDoc.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar el doctor: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Doctor doctor) {
        try {
            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psEmp = conexion.prepareStatement(stActualizarEmpleado)) {
                psEmp.setString(1, doctor.getNombre());
                psEmp.setInt(2, doctor.getEdad());
                psEmp.setString(3, doctor.getTelefono() > 0 ? String.valueOf(doctor.getTelefono()) : null);
                psEmp.setString(4, doctor.getUrlFoto());
                psEmp.setString(5, doctor.getDomicilio());
                psEmp.setDouble(6, doctor.getSalarioBase());
                psEmp.setString(7, doctor.getTurno());
                psEmp.setInt(8, doctor.getIdEmpleado());
                psEmp.executeUpdate();
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psDelUsr = conexion.prepareStatement(stEliminarUsuario)) {
                psDelUsr.setInt(1, doctor.getIdEmpleado());
                psDelUsr.executeUpdate();
            }

            try (Connection conexion = ConexionBD.obtenerConexion();
                 PreparedStatement psDoc = conexion.prepareStatement(stActualizarDoctor)) {
                psDoc.setInt(1, doctor.getIdEmpleado());
                psDoc.setString(2, doctor.getEspecialidad());
                psDoc.setBoolean(3, doctor.isTitulo());
                psDoc.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar el doctor: " + e.getMessage());
        }
    }

    @Override
    public Doctor consultarPorID(int idDoctor) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarEmpleadoPorID)) {

            ps.setInt(1, idDoctor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirDoctor(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar el doctor por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> consultarDoctores() {
        List<Doctor> listaDoctores = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarEmpleados);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaDoctores.add(construirDoctor(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los doctores: " + e.getMessage());
        }
        return listaDoctores;
    }

    private Doctor construirDoctor(ResultSet rs) throws SQLException {
        String telStr = rs.getString("telefono");
        long telefono = (telStr != null && !telStr.isEmpty()) ? Long.parseLong(telStr) : -1L;

        return new Doctor(
                rs.getInt("id_empleado"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                telefono,
                rs.getString("url_foto"),
                rs.getString("domicilio"),
                rs.getDouble("salario_base"),
                rs.getString("turno"),
                rs.getBoolean("titulo"),
                rs.getString("especialidad")
        );
    }
}