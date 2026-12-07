package dao;

import modelo.Cita;
import modelo.Doctor;
import modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CitaDAOImp implements CitaDAO {
    private final String stInsertCita = "INSERT INTO citas " +
            "(id_doctor, id_paciente, fecha, tipo_cita, sintomas, costo, requiere_factura) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?);";

    private final String stActualizarCita = "UPDATE citas SET " +
            "id_doctor = ?, id_paciente = ?, fecha = ?, tipo_cita = ?, " +
            "sintomas = ?, costo = ?, requiere_factura = ? " +
            "WHERE id_cita = ?;";

    private final String stEliminarCita = "DELETE FROM citas WHERE id_cita = ?;";

    private final String stConsultarCitaPorID = "SELECT c.id_cita, c.fecha, c.tipo_cita, c.sintomas, c.costo, c.requiere_factura, " +
            "p.id_paciente, p.nombre AS nombre_paciente, p.edad AS edad_paciente, p.telefono AS telefono_paciente, p.restricciones, " +
            "e.id_empleado, e.nombre AS nombre_doctor, e.edad AS edad_doctor, e.telefono AS telefono_doctor, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, d.especialidad, d.titulo " +
            "FROM citas c " +
            "INNER JOIN pacientes p ON c.id_paciente = p.id_paciente " +
            "INNER JOIN empleados e ON c.id_doctor = e.id_empleado " +
            "INNER JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "WHERE c.id_cita = ?;";

    private final String stConsultarCitas = "SELECT c.id_cita, c.fecha, c.tipo_cita, c.sintomas, c.costo, c.requiere_factura, " +
            "p.id_paciente, p.nombre AS nombre_paciente, p.edad AS edad_paciente, p.telefono AS telefono_paciente, p.restricciones, " +
            "e.id_empleado, e.nombre AS nombre_doctor, e.edad AS edad_doctor, e.telefono AS telefono_doctor, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, d.especialidad, d.titulo " +
            "FROM citas c " +
            "INNER JOIN pacientes p ON c.id_paciente = p.id_paciente " +
            "INNER JOIN empleados e ON c.id_doctor = e.id_empleado " +
            "INNER JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "ORDER BY c.fecha DESC;";

    private final String stConsultarCitasPorPaciente = "SELECT c.id_cita, c.fecha, c.tipo_cita, c.sintomas, c.costo, c.requiere_factura, " +
            "p.id_paciente, p.nombre AS nombre_paciente, p.edad AS edad_paciente, p.telefono AS telefono_paciente, p.restricciones, " +
            "e.id_empleado, e.nombre AS nombre_doctor, e.edad AS edad_doctor, e.telefono AS telefono_doctor, " +
            "e.url_foto, e.domicilio, e.salario_base, e.turno, d.especialidad, d.titulo " +
            "FROM citas c " +
            "INNER JOIN pacientes p ON c.id_paciente = p.id_paciente " +
            "INNER JOIN empleados e ON c.id_doctor = e.id_empleado " +
            "INNER JOIN doctores d ON e.id_empleado = d.id_doctor " +
            "WHERE p.nombre LIKE ? " +
            "ORDER BY c.fecha DESC;";

    @Override
    public void insertar(Cita cita) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stInsertCita, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, cita.getDoctor().getIdEmpleado());
            ps.setInt(2, cita.getPaciente().getIdPaciente());
            ps.setTimestamp(3, new Timestamp(cita.getFecha().getTime()));
            ps.setString(4, cita.getTipoCita());
            ps.setString(5, cita.getSintomas());
            ps.setDouble(6, cita.getCosto());
            ps.setBoolean(7, cita.isRequiereFactura());

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                try (ResultSet rsKeys = ps.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        cita.setIdCita(rsKeys.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar la cita: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Cita cita) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stActualizarCita)) {

            ps.setInt(1, cita.getDoctor().getIdEmpleado());
            ps.setInt(2, cita.getPaciente().getIdPaciente());
            ps.setTimestamp(3, new Timestamp(cita.getFecha().getTime()));
            ps.setString(4, cita.getTipoCita());
            ps.setString(5, cita.getSintomas());
            ps.setDouble(6, cita.getCosto());
            ps.setBoolean(7, cita.isRequiereFactura());
            ps.setInt(8, cita.getIdCita());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar la cita: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int idCita) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stEliminarCita)) {

            ps.setInt(1, idCita);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar la cita: " + e.getMessage());
        }
    }

    @Override
    public Cita consultarPorID(int idCita) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarCitaPorID)) {

            ps.setInt(1, idCita);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construirCita(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar la cita por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Cita> consultarCitas() {
        List<Cita> listaCitas = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarCitas);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaCitas.add(construirCita(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar las citas: " + e.getMessage());
        }
        return listaCitas;
    }

    @Override
    public List<Cita> consultarCitas(String filtroPaciente) {
        List<Cita> listaCitas = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(stConsultarCitasPorPaciente)) {

            ps.setString(1, "%" + filtroPaciente + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaCitas.add(construirCita(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al filtrar las citas por paciente: " + e.getMessage());
        }
        return listaCitas;
    }

    private Cita construirCita(ResultSet rs) throws SQLException {
        String telPacStr = rs.getString("telefono_paciente");
        long telPaciente = (telPacStr != null && !telPacStr.isEmpty()) ? Long.parseLong(telPacStr) : -1L;

        Paciente paciente = new Paciente(
                rs.getInt("id_paciente"),
                rs.getString("nombre_paciente"),
                rs.getInt("edad_paciente"),
                telPaciente,
                rs.getString("restricciones")
        );

        String telDocStr = rs.getString("telefono_doctor");
        long telDoctor = (telDocStr != null && !telDocStr.isEmpty()) ? Long.parseLong(telDocStr) : -1L;

        Doctor doctor = new Doctor(
                rs.getInt("id_empleado"),
                rs.getString("nombre_doctor"),
                rs.getInt("edad_doctor"),
                telDoctor,
                rs.getString("url_foto"),
                rs.getString("domicilio"),
                rs.getDouble("salario_base"),
                rs.getString("turno"),
                rs.getBoolean("titulo"),
                rs.getString("especialidad")
        );

        Timestamp ts = rs.getTimestamp("fecha");
        Date fecha = ts != null ? new Date(ts.getTime()) : null;

        Cita cita = new Cita(doctor, paciente, fecha, rs.getString("tipo_cita"));
        cita.setIdCita(rs.getInt("id_cita"));
        cita.setSintomas(rs.getString("sintomas"));
        cita.setCosto(rs.getDouble("costo"));
        cita.setRequiereFactura(rs.getBoolean("requiere_factura"));

        return cita;
    }
}