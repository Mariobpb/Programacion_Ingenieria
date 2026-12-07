package controlador;

import dao.DoctorDAO;
import dao.DoctorDAOImp;
import dao.EmpleadoDAO;
import dao.EmpleadoDAOImp;
import dao.UsuarioDAO;
import dao.UsuarioDAOImp;
import modelo.*;
import vista.PanelGestionEmpleados;
import vista.VistaAgregarEmpleado;
import vista.VistaBuscarId;
import vista.VistaConsultarEmpleado;
import vista.VistaPrincipal;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;

public class ControlAdmin implements ActionListener, ItemListener, ListSelectionListener {
    private EmpleadoDAO empleadoDAO;
    private DoctorDAO doctorDAO;
    private UsuarioDAO usuarioDAO;
    private VistaPrincipal vistaPrincipal;
    private VistaAgregarEmpleado ventanaAgregar;
    private VistaConsultarEmpleado ventanaConsultar;
    private VistaBuscarId ventanaBuscarId;
    private List<Empleado> empleadosMostrados;

    public ControlAdmin(VistaPrincipal vistaPrincipal) {
        this.vistaPrincipal = vistaPrincipal;
        this.empleadoDAO = new EmpleadoDAOImp();
        this.doctorDAO = new DoctorDAOImp();
        this.usuarioDAO = new UsuarioDAOImp();
        this.empleadosMostrados = new ArrayList<>();

        PanelGestionEmpleados panel = this.vistaPrincipal.getPanelEmpleados();
        panel.getBtnConsultar().addActionListener(this);
        panel.getBtnConsultar().setEnabled(false);
        panel.getBtnEliminar().addActionListener(this);
        panel.getBtnEliminar().setEnabled(false);
        panel.getCmbFiltroTipo().addActionListener(this);
        panel.getTxtBuscarNombre().addActionListener(this);
        panel.getItemActualizar().addActionListener(this);
        panel.getItemAgregar().addActionListener(this);
        panel.getItemConsultar().addActionListener(this);
        panel.getItemCerrarSesion().addActionListener(this);
        panel.getTablaEmpleados().getSelectionModel().addListSelectionListener(this);

        cargarTablaEmpleados();
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            PanelGestionEmpleados panel = vistaPrincipal.getPanelEmpleados();
            boolean haySeleccion = panel.getTablaEmpleados().getSelectedRow() >= 0;
            panel.getBtnEliminar().setEnabled(haySeleccion);
            panel.getBtnConsultar().setEnabled(haySeleccion);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PanelGestionEmpleados panel = vistaPrincipal.getPanelEmpleados();

        if (e.getSource() == panel.getItemActualizar()) {
            refrescarTablaActual();
            return;
        }

        if (e.getSource() == panel.getItemAgregar()) {
            abrirFormularioAgregar();
            return;
        }

        if (e.getSource() == panel.getItemConsultar()) {
            abrirVentanaConsulta(null);
            return;
        }

        if (e.getSource() == panel.getItemCerrarSesion()) {
            cerrarSesion();
            return;
        }

        if (e.getSource() == panel.getBtnConsultar()) {
            int filaSeleccionada = panel.getTablaEmpleados().getSelectedRow();
            if (filaSeleccionada >= 0 && filaSeleccionada < empleadosMostrados.size()) {
                Empleado seleccionado = empleadosMostrados.get(filaSeleccionada);
                abrirVentanaConsulta(seleccionado);
                panel.getTablaEmpleados().clearSelection();
            } else {
                refrescarTablaActual();
            }
            return;
        }

        if (e.getSource() == panel.getCmbFiltroTipo() || e.getSource() == panel.getTxtBuscarNombre()) {
            refrescarTablaActual();
            return;
        }

        if (e.getSource() == panel.getBtnEliminar()) {
            eliminarEmpleadoSeleccionado();
            refrescarTablaActual();
            return;
        }

        if (ventanaAgregar != null && e.getSource() == ventanaAgregar.getBtnGuardar()) {
            guardarNuevoEmpleado();
            return;
        } else if (ventanaAgregar != null && e.getSource() == ventanaAgregar.getBtnCancelar()) {
            ventanaAgregar.dispose();
            return;
        }

        if (ventanaConsultar != null && e.getSource() == ventanaConsultar.getBtnBuscarId()) {
            abrirDialogoBuscarId();
            return;
        } else if (ventanaConsultar != null && e.getSource() == ventanaConsultar.getBtnActualizar()) {
            actualizarEmpleado();
            return;
        } else if (ventanaConsultar != null && e.getSource() == ventanaConsultar.getBtnCerrar()) {
            ventanaConsultar.dispose();
            return;
        }

        if (ventanaBuscarId != null && (e.getSource() == ventanaBuscarId.getBtnBuscar() || e.getSource() == ventanaBuscarId.getTxtId())) {
            buscarEmpleadoPorId();
        } else if (ventanaBuscarId != null && e.getSource() == ventanaBuscarId.getBtnCancelar()) {
            ventanaBuscarId.dispose();
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (ventanaAgregar != null && e.getSource() == ventanaAgregar.getCmbRol()) {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                ventanaAgregar.actualizarEstadoCampos();
            }
        } else if (ventanaConsultar != null && e.getSource() == ventanaConsultar.getCmbRol()) {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                ventanaConsultar.actualizarEstadoCampos();
            }
        }
    }

    private void abrirFormularioAgregar() {
        ventanaAgregar = new VistaAgregarEmpleado(vistaPrincipal);
        ventanaAgregar.getBtnGuardar().addActionListener(this);
        ventanaAgregar.getBtnCancelar().addActionListener(this);
        ventanaAgregar.getCmbRol().addItemListener(this);
        ventanaAgregar.mostrarVentana();
    }

    private void abrirVentanaConsulta(Empleado empleado) {
        ventanaConsultar = new VistaConsultarEmpleado(vistaPrincipal, empleado);
        ventanaConsultar.getBtnBuscarId().addActionListener(this);
        ventanaConsultar.getBtnActualizar().addActionListener(this);
        ventanaConsultar.getBtnCerrar().addActionListener(this);
        ventanaConsultar.getCmbRol().addItemListener(this);
        ventanaConsultar.mostrarVentana();
    }

    private void abrirDialogoBuscarId() {
        ventanaBuscarId = new VistaBuscarId(ventanaConsultar);
        ventanaBuscarId.getBtnBuscar().addActionListener(this);
        ventanaBuscarId.getTxtId().addActionListener(this);
        ventanaBuscarId.getBtnCancelar().addActionListener(this);
        ventanaBuscarId.mostrarVentana();
    }

    private void buscarEmpleadoPorId() {
        String idTexto = ventanaBuscarId.getTxtId().getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(ventanaBuscarId, "Ingresa un ID numérico.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int idBuscado = Integer.parseInt(idTexto);
            Empleado encontrado = empleadoDAO.consultarPorID(idBuscado);

            if (encontrado != null) {
                ventanaConsultar.cargarEmpleado(encontrado);
                ventanaBuscarId.dispose();
            } else {
                JOptionPane.showMessageDialog(ventanaBuscarId, "No se ha encontrado ningún empleado con el ID " + idBuscado + ".", "ID no encontrado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ventanaBuscarId, "El ID debe ser un número entero válido.", "Formato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarEmpleado() {
        Empleado actual = ventanaConsultar.getEmpleadoActual();
        if (actual == null) {
            JOptionPane.showMessageDialog(ventanaConsultar, "Primero busca un empleado válido por ID.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int idEmpleado = actual.getIdEmpleado();
            String urlFoto = actual.getUrlFoto() != null ? actual.getUrlFoto() : "/imagenes/default_foto.png";
            String rol = (String) ventanaConsultar.getCmbRol().getSelectedItem();
            String nombre = ventanaConsultar.getTxtNombre().getText().trim();
            int edad = (int) ventanaConsultar.getSpnEdad().getValue();
            String telTexto = ventanaConsultar.getTxtTelefono().getText().trim();
            long telefono = telTexto.isEmpty() ? -1L : Long.parseLong(telTexto);
            String domicilio = ventanaConsultar.getTxtDomicilio().getText().trim();
            double salario = Double.parseDouble(ventanaConsultar.getTxtSalario().getText().trim());
            String turno = ventanaConsultar.getRbtMatutino().isSelected() ? "Matutino" : "Vespertino";

            if (nombre.isEmpty() || domicilio.isEmpty()) {
                JOptionPane.showMessageDialog(ventanaConsultar, "El nombre y el domicilio son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if ("DOCTOR".equalsIgnoreCase(rol)) {
                boolean tieneTitulo = ventanaConsultar.getChkCedula().isSelected();
                String especialidad = ventanaConsultar.getTxtEspecialidad().getText().trim();

                if (especialidad.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaConsultar, "La especialidad es requerida para el Doctor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Doctor docActualizado = new Doctor(idEmpleado, nombre, edad, telefono, urlFoto, domicilio, salario, turno, tieneTitulo, especialidad);
                doctorDAO.actualizar(docActualizado);
            } else {
                String user = ventanaConsultar.getTxtUsuario().getText().trim();
                String pass = new String(ventanaConsultar.getTxtPassword().getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaConsultar, "El usuario y la contraseña son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario usrActualizado = new Usuario(idEmpleado, nombre, edad, telefono, urlFoto, domicilio, salario, turno, user, pass, rol.toUpperCase());
                usuarioDAO.actualizar(usrActualizado);
            }

            JOptionPane.showMessageDialog(ventanaConsultar, "Empleado actualizado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            ventanaConsultar.dispose();
            refrescarTablaActual();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ventanaConsultar, "Verifica que teléfono y salario contengan valores numéricos válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEmpleadoSeleccionado() {
        PanelGestionEmpleados panel = vistaPrincipal.getPanelEmpleados();
        int filaSeleccionada = panel.getTablaEmpleados().getSelectedRow();

        if (filaSeleccionada < 0 || filaSeleccionada >= empleadosMostrados.size()) {
            JOptionPane.showMessageDialog(vistaPrincipal, "Selecciona un empleado de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Empleado seleccionado = empleadosMostrados.get(filaSeleccionada);
        int confirmacion = JOptionPane.showConfirmDialog(
                vistaPrincipal,
                "¿Seguro que deseas eliminar a " + seleccionado.getNombre() + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            empleadoDAO.eliminar(seleccionado.getIdEmpleado());
        }
    }

    private void guardarNuevoEmpleado() {
        try {
            String rol = (String) ventanaAgregar.getCmbRol().getSelectedItem();
            String nombre = ventanaAgregar.getTxtNombre().getText().trim();
            int edad = (int) ventanaAgregar.getSpnEdad().getValue();
            String telTexto = ventanaAgregar.getTxtTelefono().getText().trim();
            long telefono = telTexto.isEmpty() ? -1L : Long.parseLong(telTexto);
            String domicilio = ventanaAgregar.getTxtDomicilio().getText().trim();
            double salario = Double.parseDouble(ventanaAgregar.getTxtSalario().getText().trim());
            String fotoDefault = "/imagenes/default_foto.png";
            String turno = ventanaAgregar.getRbtMatutino().isSelected() ? "Matutino" : "Vespertino";

            if (nombre.isEmpty() || domicilio.isEmpty()) {
                JOptionPane.showMessageDialog(ventanaAgregar, "El nombre y el domicilio son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if ("DOCTOR".equalsIgnoreCase(rol)) {
                boolean tieneTitulo = ventanaAgregar.getChkCedula().isSelected();
                String especialidad = ventanaAgregar.getTxtEspecialidad().getText().trim();

                if (especialidad.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaAgregar, "La especialidad es requerida para el Doctor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Doctor nuevoDoc = new Doctor(nombre, edad, telefono, fotoDefault, domicilio, salario, turno, tieneTitulo, especialidad);
                doctorDAO.insertar(nuevoDoc);
            } else {
                String user = ventanaAgregar.getTxtUsuario().getText().trim();
                String pass = new String(ventanaAgregar.getTxtPassword().getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaAgregar, "El usuario y la contraseña son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario nuevoUsuario = new Usuario(nombre, edad, telefono, fotoDefault, domicilio, salario, turno, user, pass, rol.toUpperCase());
                usuarioDAO.insertar(nuevoUsuario);
            }

            JOptionPane.showMessageDialog(ventanaAgregar, "Empleado agregado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            ventanaAgregar.dispose();
            refrescarTablaActual();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ventanaAgregar, "Por favor verifica que teléfono y salario contengan valores numéricos válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refrescarTablaActual() {
        PanelGestionEmpleados panel = vistaPrincipal.getPanelEmpleados();
        String textoNombre = panel.getTxtBuscarNombre().getText().trim().toLowerCase();
        String filtroTipo = (String) panel.getCmbFiltroTipo().getSelectedItem();
        cargarTablaEmpleados(textoNombre, filtroTipo);
    }

    private void cargarTablaEmpleados() {
        cargarTablaEmpleados("", "Todos");
    }

    private void cargarTablaEmpleados(String filtroNombre, String filtroTipo) {
        PanelGestionEmpleados panel = vistaPrincipal.getPanelEmpleados();
        DefaultTableModel modeloTabla = panel.getModeloTabla();
        panel.getTablaEmpleados().clearSelection();
        modeloTabla.setRowCount(0);
        empleadosMostrados.clear();

        List<Empleado> listaGeneral = empleadoDAO.consultarTodos();

        for (Empleado emp : listaGeneral) {
            String rolOEmpleado = obtenerRolEmpleado(emp);

            boolean coincideTipo = filtroTipo.equalsIgnoreCase("Todos") || rolOEmpleado.equalsIgnoreCase(filtroTipo);
            boolean coincideNombre = filtroNombre.isEmpty() || emp.getNombre().toLowerCase().contains(filtroNombre);

            if (coincideTipo && coincideNombre) {
                empleadosMostrados.add(emp);
                String tieneTitulo = "N/A";
                String especialidad = "N/A";

                if (emp instanceof Doctor) {
                    Doctor doc = (Doctor) emp;
                    tieneTitulo = doc.isTitulo() ? "Sí" : "No";
                    especialidad = doc.getEspecialidad();
                }

                Object[] fila = new Object[]{
                        emp.getIdEmpleado(),
                        emp.getNombre(),
                        emp.getEdad(),
                        emp.getTelefono(),
                        rolOEmpleado,
                        emp.getTurno() != null ? emp.getTurno() : "N/A",
                        "$" + emp.getSalarioBase(),
                        tieneTitulo,
                        especialidad
                };
                modeloTabla.addRow(fila);
            }
        }
    }

    private String obtenerRolEmpleado(Empleado emp) {
        if (emp instanceof Usuario) {
            return ((Usuario) emp).getRol();
        } else if (emp instanceof Doctor) {
            return "DOCTOR";
        }
        return "Empleado";
    }

    private void cerrarSesion() {
        if (vistaPrincipal.getPanelEmpleados() != null) {
            vistaPrincipal.getVtnLogin().getTxtUsuario().setText("");
            vistaPrincipal.getVtnLogin().getTxtContrasena().setText("");
            vistaPrincipal.getVtnLogin().getLblMensaje().setText("");
            vistaPrincipal.getVtnLogin().setVisible(true);
        }
        vistaPrincipal.dispose();
    }
}