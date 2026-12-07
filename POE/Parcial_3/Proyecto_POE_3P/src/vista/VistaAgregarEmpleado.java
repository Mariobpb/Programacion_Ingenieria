package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VistaAgregarEmpleado extends JDialog implements FormatoVista {
    private JPanel panelPrincipal;
    private JPanel panelFormulario;

    private JLabel lblTituloModal;

    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JTextField txtTelefono;
    private JTextArea txtDomicilio;
    private JScrollPane scrollDomicilio;
    private JTextField txtSalario;
    private JLabel lblEspecialidad;
    private JTextField txtEspecialidad;

    private JComboBox<String> cmbRol;

    private JRadioButton rbtMatutino;
    private JRadioButton rbtVespertino;
    private ButtonGroup grupoTurno;
    private JPanel panelTurno;

    private JCheckBox chkCedula;

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TARJETA_DATOS = new Color(51, 65, 85);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_ROJO_DANGER = new Color(225, 29, 72);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public VistaAgregarEmpleado(Frame padre) {
        super(padre, "Agregar Nuevo Empleado", true);
        setSize(540, 740);
        setLocationRelativeTo(padre);
        setResizable(false);

        prepararVista();
    }

    public void prepararVista() {
        instanciarComponentes();
        definirLayout();
        configurarComponenetes();
        agregarComponentes();
        actualizarEstadoCampos();
    }

    @Override
    public void mostrarVentana() {
        setVisible(true);
    }

    @Override
    public void instanciarComponentes() {
        panelPrincipal = new JPanel();
        panelFormulario = new JPanel();

        lblTituloModal = new JLabel("REGISTRO DE NUEVO EMPLEADO", SwingConstants.CENTER);

        txtNombre = new JTextField(22);
        spnEdad = new JSpinner(new SpinnerNumberModel(25, 18, 80, 1));
        txtTelefono = new JTextField(22);

        txtDomicilio = new JTextArea(3, 22);
        txtDomicilio.setLineWrap(true);
        txtDomicilio.setWrapStyleWord(true);
        scrollDomicilio = new JScrollPane(txtDomicilio);

        txtSalario = new JTextField(22);
        lblEspecialidad = new JLabel("Especialidad:");
        txtEspecialidad = new JTextField(22);

        String[] roles = {"DOCTOR", "RECEPCIONISTA", "ADMINISTRADOR"};
        cmbRol = new JComboBox<>(roles);

        rbtMatutino = new JRadioButton("Matutino", true);
        rbtVespertino = new JRadioButton("Vespertino");
        grupoTurno = new ButtonGroup();
        grupoTurno.add(rbtMatutino);
        grupoTurno.add(rbtVespertino);
        panelTurno = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        chkCedula = new JCheckBox("¿Cuenta con título/cédula profesional activa?");

        lblUsuario = new JLabel("Nombre de Usuario:");
        txtUsuario = new JTextField(22);
        lblPassword = new JLabel("Contraseña:");
        txtPassword = new JPasswordField(22);

        btnGuardar = new JButton("Guardar Empleado");
        btnCancelar = new JButton("Cancelar");
    }

    public void actualizarEstadoCampos() {
        String rolSeleccionado = (String) cmbRol.getSelectedItem();
        boolean esDoctor = "DOCTOR".equalsIgnoreCase(rolSeleccionado);

        txtUsuario.setEnabled(!esDoctor);
        txtPassword.setEnabled(!esDoctor);
        lblUsuario.setEnabled(!esDoctor);
        lblPassword.setEnabled(!esDoctor);
        txtUsuario.setBackground(!esDoctor ? COLOR_FONDO_GENERAL : COLOR_TARJETA_DATOS);
        txtPassword.setBackground(!esDoctor ? COLOR_FONDO_GENERAL : COLOR_TARJETA_DATOS);

        if (esDoctor) {
            txtUsuario.setText("");
            txtPassword.setText("");
        }

        txtEspecialidad.setEnabled(esDoctor);
        lblEspecialidad.setEnabled(esDoctor);
        chkCedula.setEnabled(esDoctor);
        txtEspecialidad.setBackground(esDoctor ? COLOR_FONDO_GENERAL : COLOR_TARJETA_DATOS);

        if (!esDoctor) {
            txtEspecialidad.setText("");
            chkCedula.setSelected(false);
        }
    }

    @Override
    public void definirLayout() {
        panelPrincipal.setLayout(new BorderLayout(10, 15));
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
    }

    @Override
    public void cargarImagenes() { }

    @Override
    public void configurarComponenetes() {
        panelPrincipal.setBackground(COLOR_PANEL_SECUNDARIO);
        panelPrincipal.setBorder(new EmptyBorder(22, 26, 22, 26));

        panelFormulario.setOpaque(false);
        panelTurno.setOpaque(false);

        lblTituloModal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloModal.setForeground(COLOR_TEXTO_MAIN);
        lblTituloModal.setBorder(new EmptyBorder(0, 0, 8, 0));

        estilizarCampoTexto(txtNombre);
        estilizarCampoTexto(txtTelefono);
        estilizarCampoTexto(txtSalario);
        estilizarCampoTexto(txtEspecialidad);
        estilizarCampoTexto(txtUsuario);
        estilizarCampoTexto(txtPassword);

        txtDomicilio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDomicilio.setForeground(COLOR_TEXTO_MAIN);
        txtDomicilio.setBackground(COLOR_FONDO_GENERAL);
        txtDomicilio.setCaretColor(COLOR_TEXTO_MAIN);
        txtDomicilio.setBorder(new EmptyBorder(6, 8, 6, 8));

        scrollDomicilio.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));
        scrollDomicilio.getViewport().setBackground(COLOR_FONDO_GENERAL);

        cmbRol.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbRol.setForeground(COLOR_TEXTO_MAIN);
        cmbRol.setBackground(COLOR_FONDO_GENERAL);

        spnEdad.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JSpinner.DefaultEditor editorEdad = (JSpinner.DefaultEditor) spnEdad.getEditor();
        editorEdad.getTextField().setBackground(COLOR_FONDO_GENERAL);
        editorEdad.getTextField().setForeground(COLOR_TEXTO_MAIN);
        editorEdad.getTextField().setCaretColor(COLOR_TEXTO_MAIN);
        spnEdad.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));

        rbtMatutino.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        rbtMatutino.setForeground(COLOR_TEXTO_MAIN);
        rbtMatutino.setOpaque(false);
        rbtMatutino.setFocusPainted(false);

        rbtVespertino.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        rbtVespertino.setForeground(COLOR_TEXTO_MAIN);
        rbtVespertino.setOpaque(false);
        rbtVespertino.setFocusPainted(false);

        chkCedula.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chkCedula.setForeground(COLOR_TEXTO_MAIN);
        chkCedula.setOpaque(false);
        chkCedula.setFocusPainted(false);

        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setBackground(COLOR_AZUL_ACCENT);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(new EmptyBorder(9, 18, 9, 18));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancelar.setBackground(COLOR_ROJO_DANGER);
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(new EmptyBorder(9, 18, 9, 18));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarCampoTexto(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setForeground(COLOR_TEXTO_MAIN);
        campo.setBackground(COLOR_FONDO_GENERAL);
        campo.setCaretColor(COLOR_TEXTO_MAIN);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_TEXTO_MUTED);
        return lbl;
    }

    private void estilizarEtiquetaExistente(JLabel lbl) {
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_TEXTO_MUTED);
    }

    @Override
    public void configurarImagenes() { }

    @Override
    public void agregarComponentes() {
        Dimension dimEtiqueta = new Dimension(150, 26);

        estilizarEtiquetaExistente(lblEspecialidad);
        estilizarEtiquetaExistente(lblUsuario);
        estilizarEtiquetaExistente(lblPassword);

        panelTurno.add(rbtMatutino);
        panelTurno.add(rbtVespertino);

        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Tipo de Empleado:"), cmbRol, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Nombre Completo:"), txtNombre, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Edad:"), spnEdad, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Teléfono:"), txtTelefono, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Domicilio:"), scrollDomicilio, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Salario Base:"), txtSalario, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(crearEtiqueta("Turno Asignado:"), panelTurno, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(lblEspecialidad, txtEspecialidad, dimEtiqueta));

        JPanel panelChk = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        panelChk.setOpaque(false);
        panelChk.add(chkCedula);
        panelFormulario.add(panelChk);

        panelFormulario.add(crearFilaFormulario(lblUsuario, txtUsuario, dimEtiqueta));
        panelFormulario.add(crearFilaFormulario(lblPassword, txtPassword, dimEtiqueta));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panelBotones.setOpaque(false);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);

        panelPrincipal.add(lblTituloModal, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private JPanel crearFilaFormulario(JLabel etiqueta, JComponent campo, Dimension dimEtiqueta) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        fila.setOpaque(false);

        if (etiqueta != null) {
            etiqueta.setPreferredSize(dimEtiqueta);
            fila.add(etiqueta);
        }
        if (campo != null) {
            fila.add(campo);
        }
        return fila;
    }

    public JLabel getLblTituloModal() { return lblTituloModal; }
    public JTextField getTxtNombre() { return txtNombre; }
    public JSpinner getSpnEdad() { return spnEdad; }
    public JTextField getTxtTelefono() { return txtTelefono; }
    public JTextArea getTxtDomicilio() { return txtDomicilio; }
    public JTextField getTxtSalario() { return txtSalario; }
    public JComboBox<String> getCmbRol() { return cmbRol; }
    public JRadioButton getRbtMatutino() { return rbtMatutino; }
    public JCheckBox getChkCedula() { return chkCedula; }
    public JTextField getTxtUsuario() { return txtUsuario; }
    public JPasswordField getTxtPassword() { return txtPassword; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnCancelar() { return btnCancelar; }
    public JTextField getTxtEspecialidad() { return txtEspecialidad; }
}