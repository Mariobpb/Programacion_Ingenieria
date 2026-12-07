package controlador;

import dao.CitaDAO;
import dao.CitaDAOImp;
import dao.DoctorDAO;
import dao.DoctorDAOImp;
import dao.PacienteDAO;
import dao.PacienteDAOImp;
import modelo.Cita;
import modelo.Doctor;
import modelo.Paciente;
import vista.PanelGestionCitas;
import vista.VistaModificarCita;
import vista.VistaPrincipal;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ControlRecepcion implements ActionListener, ListSelectionListener {
    private VistaPrincipal vistaPrincipal;
    private PanelGestionCitas vistaCitas;
    private VistaModificarCita ventanaModificar;
    private PacienteDAO pacienteDAO;
    private DoctorDAO doctorDAO;
    private CitaDAO citaDAO;
    private List<Paciente> listaPacientes;
    private List<Doctor> listaDoctores;
    private List<Cita> citasMostradas;

    public ControlRecepcion(VistaPrincipal vistaPrincipal) {
        this.vistaPrincipal = vistaPrincipal;
        this.vistaCitas = vistaPrincipal.getPanelCitas();
        this.pacienteDAO = new PacienteDAOImp();
        this.doctorDAO = new DoctorDAOImp();
        this.citaDAO = new CitaDAOImp();
        this.listaPacientes = new ArrayList<>();
        this.listaDoctores = new ArrayList<>();
        this.citasMostradas = new ArrayList<>();

        this.vistaCitas.getItemActualizar().addActionListener(this);
        this.vistaCitas.getItemCerrarSesion().addActionListener(this);
        this.vistaCitas.getBtnGuardarPaciente().addActionListener(this);
        this.vistaCitas.getBtnLimpiarPaciente().addActionListener(this);
        this.vistaCitas.getBtnAgendar().addActionListener(this);
        this.vistaCitas.getBtnLimpiarFormulario().addActionListener(this);
        this.vistaCitas.getBtnBuscarCitas().addActionListener(this);
        this.vistaCitas.getTxtBuscarPaciente().addActionListener(this);
        this.vistaCitas.getBtnModificarCita().addActionListener(this);
        this.vistaCitas.getBtnEliminarCita().addActionListener(this);
        this.vistaCitas.getBtnModificarCita().setEnabled(false);
        this.vistaCitas.getBtnEliminarCita().setEnabled(false);
        this.vistaCitas.getTablaCitas().getSelectionModel().addListSelectionListener(this);

        inicializarDatos();
    }

    private void inicializarDatos() {
        actualizarCombosYListas();
        cargarTablaCitas();
    }

    private void actualizarCombosYListas() {
        listaPacientes = pacienteDAO.consultarPacientes();
        DefaultListModel<String> modelPacientes = vistaCitas.getModeloListaPacientes();
        modelPacientes.clear();
        for (Paciente p : listaPacientes) {
            modelPacientes.addElement(p.getNombre());
        }

        listaDoctores = doctorDAO.consultarDoctores();
        DefaultListModel<String> modelDoctores = vistaCitas.getModeloListaDoctores();
        modelDoctores.clear();
        for (Doctor d : listaDoctores) {
            modelDoctores.addElement(d.getNombre() + " (" + d.getEspecialidad() + ")");
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            boolean haySeleccion = vistaCitas.getTablaCitas().getSelectedRow() >= 0;
            vistaCitas.getBtnModificarCita().setEnabled(haySeleccion);
            vistaCitas.getBtnEliminarCita().setEnabled(haySeleccion);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistaCitas.getItemActualizar()) {
            actualizarCombosYListas();
            String filtro = vistaCitas.getTxtBuscarPaciente().getText().trim().toLowerCase();
            cargarTablaCitas(filtro);
            return;
        }

        if (e.getSource() == vistaCitas.getItemCerrarSesion()) {
            cerrarSesion();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnGuardarPaciente()) {
            guardarPaciente();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnLimpiarPaciente()) {
            limpiarCamposPaciente();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnAgendar()) {
            agendarCita();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnLimpiarFormulario()) {
            limpiarCamposCita();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnBuscarCitas() || e.getSource() == vistaCitas.getTxtBuscarPaciente()) {
            String filtro = vistaCitas.getTxtBuscarPaciente().getText().trim().toLowerCase();
            cargarTablaCitas(filtro);
            return;
        }

        if (e.getSource() == vistaCitas.getBtnModificarCita()) {
            abrirVentanaModificarCita();
            return;
        }

        if (e.getSource() == vistaCitas.getBtnEliminarCita()) {
            eliminarCita();
            return;
        }

        if (ventanaModificar != null) {
            if (e.getSource() == ventanaModificar.getBtnGuardarCambios()) {
                guardarCambiosCita();
                return;
            }
            if (e.getSource() == ventanaModificar.getBtnCancelar()) {
                ventanaModificar.dispose();
                ventanaModificar = null;
            }
        }
    }

    private void abrirVentanaModificarCita() {
        int filaSeleccionada = vistaCitas.getTablaCitas().getSelectedRow();
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(vistaCitas, "Por favor, selecciona una cita de la tabla para modificar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (ventanaModificar != null) {
            ventanaModificar.dispose();
        }

        actualizarCombosYListas();
        Cita citaSeleccionada = citasMostradas.get(filaSeleccionada);

        ventanaModificar = new VistaModificarCita(citaSeleccionada, listaPacientes, listaDoctores);
        ventanaModificar.mostrarVentana();
        ventanaModificar.getBtnGuardarCambios().addActionListener(this);
        ventanaModificar.getBtnCancelar().addActionListener(this);
    }

    private void guardarCambiosCita() {
        int idxPaciente = ventanaModificar.getLstPacientes().getSelectedIndex();
        int idxDoctor = ventanaModificar.getLstDoctores().getSelectedIndex();

        if (idxPaciente < 0) {
            JOptionPane.showMessageDialog(ventanaModificar, "Debes seleccionar un paciente de la lista.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (idxDoctor < 0) {
            JOptionPane.showMessageDialog(ventanaModificar, "Debes seleccionar un doctor de la lista.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Paciente paciente = listaPacientes.get(idxPaciente);
        Doctor doctor = listaDoctores.get(idxDoctor);

        int dia = (int) ventanaModificar.getSpnDia().getValue();
        String mesNombre = (String) ventanaModificar.getSpnMes().getValue();
        int ano = (int) ventanaModificar.getSpnAno().getValue();
        String horaStr = (String) ventanaModificar.getSpnHora().getValue();

        Date fechaCalculada = construirFecha(dia, mesNombre, ano, horaStr);
        String tipoCita = (String) ventanaModificar.getCmbTipoCita().getSelectedItem();
        String sintomas = ventanaModificar.getTxtSintomas().getText().trim();
        boolean requiereFactura = ventanaModificar.getChkFactura().isSelected();
        double costo = ((Number) ventanaModificar.getSpnCosto().getValue()).doubleValue();

        Cita citaOriginal = ventanaModificar.getCitaActual();
        Cita citaActualizada = new Cita(doctor, paciente, fechaCalculada, tipoCita);
        citaActualizada.setIdCita(citaOriginal.getIdCita());
        citaActualizada.setSintomas(sintomas);
        citaActualizada.setRequiereFactura(requiereFactura);
        citaActualizada.setCosto(costo);

        citaDAO.actualizar(citaActualizada);

        JOptionPane.showMessageDialog(ventanaModificar, "Cita actualizada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        ventanaModificar.dispose();
        ventanaModificar = null;

        String filtro = vistaCitas.getTxtBuscarPaciente().getText().trim().toLowerCase();
        cargarTablaCitas(filtro);
    }

    private void eliminarCita() {
        int filaSeleccionada = vistaCitas.getTablaCitas().getSelectedRow();
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(vistaCitas, "Por favor, selecciona una cita de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cita citaSeleccionada = citasMostradas.get(filaSeleccionada);
        int confirmacion = JOptionPane.showConfirmDialog(
                vistaCitas,
                "¿Estás seguro de que deseas eliminar la cita del paciente \"" + citaSeleccionada.getPaciente().getNombre() + "\"?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            citaDAO.eliminar(citaSeleccionada.getIdCita());
            JOptionPane.showMessageDialog(vistaCitas, "Cita eliminada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            String filtro = vistaCitas.getTxtBuscarPaciente().getText().trim().toLowerCase();
            cargarTablaCitas(filtro);
        }
    }

    private void guardarPaciente() {
        String nombre = vistaCitas.getTxtNombrePaciente().getText().trim();
        int edad = (int) vistaCitas.getSpnEdadPaciente().getValue();
        String telText = vistaCitas.getTxtTelefonoPaciente().getText().trim();
        String restricciones = vistaCitas.getTxtRestriccionesPaciente().getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vistaCitas, "El nombre del paciente es obligatorio.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        long telefono = -1;
        if (!telText.isEmpty()) {
            try {
                telefono = Long.parseLong(telText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaCitas, "Formato de teléfono no válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Paciente nuevoPaciente = new Paciente(nombre, edad, telefono, restricciones);
        pacienteDAO.insertar(nuevoPaciente);

        JOptionPane.showMessageDialog(vistaCitas, "Paciente registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposPaciente();
        actualizarCombosYListas();
    }

    private void agendarCita() {
        if (listaPacientes == null || listaPacientes.isEmpty()) {
            JOptionPane.showMessageDialog(vistaCitas, "No hay pacientes registrados. Registre uno primero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idxPaciente = vistaCitas.getLstPacientes().getSelectedIndex();
        int idxDoctor = vistaCitas.getLstDoctores().getSelectedIndex();

        if (idxPaciente < 0) {
            JOptionPane.showMessageDialog(vistaCitas, "Debes seleccionar un paciente de la lista.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (idxDoctor < 0) {
            JOptionPane.showMessageDialog(vistaCitas, "Debes seleccionar un doctor de la lista.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Paciente paciente = listaPacientes.get(idxPaciente);
        Doctor doctor = listaDoctores.get(idxDoctor);

        int dia = (int) vistaCitas.getSpnDia().getValue();
        String mesNombre = (String) vistaCitas.getSpnMes().getValue();
        int ano = (int) vistaCitas.getSpnAno().getValue();
        String horaStr = (String) vistaCitas.getSpnHora().getValue();

        Date fechaCalculada = construirFecha(dia, mesNombre, ano, horaStr);

        String tipoCita = (String) vistaCitas.getCmbTipoCita().getSelectedItem();
        String sintomas = vistaCitas.getTxtSintomas().getText().trim();
        boolean requiereFactura = vistaCitas.getChkFactura().isSelected();
        double costo = ((Number) vistaCitas.getSpnCosto().getValue()).doubleValue();

        Cita nuevaCita = new Cita(doctor, paciente, fechaCalculada, tipoCita);
        if (!sintomas.isEmpty()) {
            nuevaCita.setSintomas(sintomas);
        }
        nuevaCita.setRequiereFactura(requiereFactura);
        nuevaCita.setCosto(costo);

        citaDAO.insertar(nuevaCita);

        JOptionPane.showMessageDialog(vistaCitas, "Cita agendada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposCita();
        cargarTablaCitas();

        vistaCitas.getTabbedPane().setSelectedIndex(0);
    }

    private Date construirFecha(int dia, String mesNombre, int ano, String horaStr) {
        int mesNum = 0;
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        for (int i = 0; i < meses.length; i++) {
            if (meses[i].equalsIgnoreCase(mesNombre)) {
                mesNum = i;
                break;
            }
        }

        int horaNum = 8;
        if (horaStr.contains("08:00 AM")) horaNum = 8;
        else if (horaStr.contains("09:00 AM")) horaNum = 9;
        else if (horaStr.contains("10:00 AM")) horaNum = 10;
        else if (horaStr.contains("11:00 AM")) horaNum = 11;
        else if (horaStr.contains("12:00 PM")) horaNum = 12;
        else if (horaStr.contains("01:00 PM")) horaNum = 13;
        else if (horaStr.contains("02:00 PM")) horaNum = 14;
        else if (horaStr.contains("03:00 PM")) horaNum = 15;
        else if (horaStr.contains("04:00 PM")) horaNum = 16;
        else if (horaStr.contains("05:00 PM")) horaNum = 17;
        else if (horaStr.contains("06:00 PM")) horaNum = 18;
        else if (horaStr.contains("07:00 PM")) horaNum = 19;

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, ano);
        cal.set(Calendar.MONTH, mesNum);
        cal.set(Calendar.DAY_OF_MONTH, dia);
        cal.set(Calendar.HOUR_OF_DAY, horaNum);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);

        return cal.getTime();
    }

    private void cargarTablaCitas() {
        cargarTablaCitas("");
    }

    private void cargarTablaCitas(String filtroPaciente) {
        DefaultTableModel modelo = vistaCitas.getModeloTablaCitas();
        vistaCitas.getTablaCitas().clearSelection();
        modelo.setRowCount(0);
        citasMostradas.clear();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm a");
        List<Cita> listaCitas = citaDAO.consultarCitas();

        for (Cita c : listaCitas) {
            boolean coincide = filtroPaciente.isEmpty() || c.getPaciente().getNombre().toLowerCase().contains(filtroPaciente);
            if (coincide) {
                citasMostradas.add(c);
                Object[] fila = new Object[]{
                        c.getPaciente().getNombre(),
                        c.getDoctor().getNombre(),
                        c.getFecha() != null ? sdf.format(c.getFecha()) : "N/A",
                        c.getTipoCita(),
                        c.getSintomas(),
                        "$" + c.getCosto(),
                        c.isRequiereFactura() ? "Sí" : "No"
                };
                modelo.addRow(fila);
            }
        }
    }

    private void limpiarCamposPaciente() {
        vistaCitas.getTxtNombrePaciente().setText("");
        vistaCitas.getSpnEdadPaciente().setValue(18);
        vistaCitas.getTxtTelefonoPaciente().setText("");
        vistaCitas.getTxtRestriccionesPaciente().setText("");
    }

    private void limpiarCamposCita() {
        vistaCitas.getSpnDia().setValue(20);
        vistaCitas.getSpnMes().setValue("Octubre");
        vistaCitas.getSpnAno().setValue(2026);
        vistaCitas.getSpnHora().setValue("08:00 AM");
        vistaCitas.getTxtSintomas().setText("");
        vistaCitas.getChkFactura().setSelected(false);
        vistaCitas.getSpnCosto().setValue(500);
        vistaCitas.getLstPacientes().clearSelection();
        vistaCitas.getLstDoctores().clearSelection();
    }

    private void cerrarSesion() {
        if (ventanaModificar != null) {
            ventanaModificar.dispose();
            ventanaModificar = null;
        }
        vistaPrincipal.getVtnLogin().getTxtUsuario().setText("");
        vistaPrincipal.getVtnLogin().getTxtContrasena().setText("");
        vistaPrincipal.getVtnLogin().getLblMensaje().setText("");
        vistaPrincipal.getVtnLogin().setVisible(true);
        vistaPrincipal.dispose();
    }
}