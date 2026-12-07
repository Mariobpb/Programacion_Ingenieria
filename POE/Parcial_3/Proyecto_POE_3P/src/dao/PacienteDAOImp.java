package dao;

import modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAOImp implements PacienteDAO {
    private final String stInsertPaciente = "INSERT INTO pacientes " +
            "(nombre, edad, telefono, restricciones) VALUES (?, ?, ?, ?);";

    private final String stActualizarPaciente = "UPDATE pacientes SET " +
            "nombre = ?, edad = ?, telefono = ?, restricciones = ? " +
            "WHERE id_paciente = ?;";

    private final String stEliminarPaciente = "DELETE FROM pacientes WHERE id_paciente = ?;";

    private final String stConsultarPacientePorID = "SELECT id_paciente, nombre, edad, telefono, restricciones " +
            "FROM pacientes WHERE id_paciente = ?;";

    private final String stConsultarPacientes = "SELECT id_paciente, nombre, edad, telefono, restricciones " +
            "FROM pacientes ORDER BY nombre;";

    private final String stConsultarPacientesPorNombre = "SELECT id_paciente, nombre, edad, telefono, restricciones " +
            "FROM pacientes WHERE nombre LIKE ? ORDER BY nombre;";

    @Override
    public void insertar(Paciente paciente) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stInsertPaciente, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, paciente.getNombre());
            ps.setInt(2, paciente.getEdad());
            ps.setString(3, paciente.getTelefono() > 0 ? String.valueOf(paciente.getTelefono()) : null);
            ps.setString(4, paciente.getRestricciones());

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                try (ResultSet rsKeys = ps.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        paciente.setIdPaciente(rsKeys.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar el paciente: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Paciente paciente) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stActualizarPaciente)) {

            ps.setString(1, paciente.getNombre());
            ps.setInt(2, paciente.getEdad());
            ps.setString(3, paciente.getTelefono() > 0 ? String.valueOf(paciente.getTelefono()) : null);
            ps.setString(4, paciente.getRestricciones());
            ps.setInt(5, paciente.getIdPaciente());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar el paciente: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int idPaciente) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stEliminarPaciente)) {

            ps.setInt(1, idPaciente);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar el paciente: " + e.getMessage());
        }
    }

    @Override
    public Paciente consultarPorID(int idPaciente) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarPacientePorID)) {

            ps.setInt(1, idPaciente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirPaciente(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar el paciente por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Paciente> consultarPacientes() {
        List<Paciente> listaPacientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarPacientes);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaPacientes.add(construirPaciente(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los pacientes: " + e.getMessage());
        }
        return listaPacientes;
    }

    @Override
    public List<Paciente> consultarPacientes(String filtroNombre) {
        List<Paciente> listaPacientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarPacientesPorNombre)) {

            ps.setString(1, "%" + filtroNombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaPacientes.add(construirPaciente(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al filtrar pacientes por nombre: " + e.getMessage());
        }
        return listaPacientes;
    }

    private Paciente construirPaciente(ResultSet rs) throws SQLException {
        String telStr = rs.getString("telefono");
        long telefono = (telStr != null && !telStr.isEmpty()) ? Long.parseLong(telStr) : -1L;

        return new Paciente(
                rs.getInt("id_paciente"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                telefono,
                rs.getString("restricciones")
        );
    }
}