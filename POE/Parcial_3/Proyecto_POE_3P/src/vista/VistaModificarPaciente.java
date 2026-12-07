package vista;

import modelo.Paciente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VistaModificarPaciente extends JFrame implements FormatoVista {
    private Paciente pacienteActual;

    private JPanel panelPrincipal;
    private JPanel panelTarjeta;
    private JLabel lblTitulo;

    private JTextField txtNombre;
    private JSpinner spnEdad;
    private JTextField txtTelefono;
    private JTextArea txtRestricciones;
    private JScrollPane scrollRestricciones;

    private JButton btnGuardarCambios;
    private JButton btnCancelar;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TARJETA_DATOS = new Color(51, 65, 85);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public VistaModificarPaciente(Paciente pacienteActual) {
        this.pacienteActual = pacienteActual;
    }

    @Override
    public void mostrarVentana() {
        instanciarComponentes();
        cargarImagenes();
        definirLayout();
        configurarComponenetes();
        configurarImagenes();
        agregarComponentes();
        cargarDatosPaciente();

        setTitle("Modificar Paciente");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void instanciarComponentes() {
        panelPrincipal = new JPanel(new GridBagLayout());
        panelTarjeta = new JPanel();
        lblTitulo = new JLabel("MODIFICAR DATOS DEL PACIENTE", SwingConstants.CENTER);

        txtNombre = new JTextField(22);
        spnEdad = new JSpinner(new SpinnerNumberModel(18, 0, 120, 1));
        txtTelefono = new JTextField(22);

        txtRestricciones = new JTextArea(3, 22);
        txtRestricciones.setLineWrap(true);
        txtRestricciones.setWrapStyleWord(true);
        scrollRestricciones = new JScrollPane(txtRestricciones);

        btnGuardarCambios = new JButton("Guardar Cambios");
        btnCancelar = new JButton("Cancelar");
    }

    @Override
    public void cargarImagenes() {
    }

    @Override
    public void definirLayout() {
        setLayout(new BorderLayout());
        panelTarjeta.setLayout(new BoxLayout(panelTarjeta, BoxLayout.Y_AXIS));
    }

    @Override
    public void configurarComponenetes() {
        panelPrincipal.setBackground(COLOR_FONDO_GENERAL);
        panelPrincipal.setBorder(new EmptyBorder(20, 24, 20, 24));

        panelTarjeta.setBackground(COLOR_PANEL_SECUNDARIO);
        panelTarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(24, 32, 24, 32)
        ));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(COLOR_TEXTO_MAIN);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        estilizarCampoTexto(txtNombre);
        estilizarSpinner(spnEdad);
        estilizarCampoTexto(txtTelefono);
        estilizarAreaTexto(txtRestricciones, scrollRestricciones);

        btnGuardarCambios.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardarCambios.setBackground(COLOR_AZUL_ACCENT);
        btnGuardarCambios.setForeground(Color.WHITE);
        btnGuardarCambios.setFocusPainted(false);
        btnGuardarCambios.setBorder(new EmptyBorder(9, 18, 9, 18));
        btnGuardarCambios.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancelar.setBackground(COLOR_TARJETA_DATOS);
        btnCancelar.setForeground(COLOR_TEXTO_MAIN);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(8, 17, 8, 17)
        ));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void configurarImagenes() {
    }

    @Override
    public void agregarComponentes() {
        Dimension dimEtiqueta = new Dimension(170, 26);

        panelTarjeta.add(lblTitulo);
        panelTarjeta.add(Box.createRigidArea(new Dimension(0, 18)));
        panelTarjeta.add(crearFila(crearEtiqueta("Nombre Completo (*):"), txtNombre, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Edad (*):"), spnEdad, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Teléfono (Opcional):"), txtTelefono, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Restricciones / Notas:"), scrollRestricciones, dimEtiqueta));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        panelBotones.setOpaque(false);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardarCambios);
        panelTarjeta.add(panelBotones);

        panelPrincipal.add(panelTarjeta);
        add(panelPrincipal, BorderLayout.CENTER);
    }

    private void cargarDatosPaciente() {
        if (pacienteActual == null) {
            return;
        }
        txtNombre.setText(pacienteActual.getNombre() != null ? pacienteActual.getNombre() : "");
        spnEdad.setValue(pacienteActual.getEdad() >= 0 ? pacienteActual.getEdad() : 18);
        txtTelefono.setText(pacienteActual.getTelefono() > 0 ? String.valueOf(pacienteActual.getTelefono()) : "");
        txtRestricciones.setText(pacienteActual.getRestricciones() != null ? pacienteActual.getRestricciones() : "");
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

    private void estilizarAreaTexto(JTextArea area, JScrollPane scroll) {
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setForeground(COLOR_TEXTO_MAIN);
        area.setBackground(COLOR_FONDO_GENERAL);
        area.setCaretColor(COLOR_TEXTO_MAIN);
        area.setBorder(new EmptyBorder(6, 8, 6, 8));

        scroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));
        scroll.getViewport().setBackground(COLOR_FONDO_GENERAL);
    }

    private void estilizarSpinner(JSpinner spinner) {
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinner.getEditor();
        editor.getTextField().setBackground(COLOR_FONDO_GENERAL);
        editor.getTextField().setForeground(COLOR_TEXTO_MAIN);
        editor.getTextField().setCaretColor(COLOR_TEXTO_MAIN);
        spinner.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_TEXTO_MUTED);
        return lbl;
    }

    private JPanel crearFila(JLabel etiqueta, JComponent campo, Dimension dimEtiqueta) {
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

    public Paciente getPacienteActual() { return pacienteActual; }
    public JTextField getTxtNombre() { return txtNombre; }
    public JSpinner getSpnEdad() { return spnEdad; }
    public JTextField getTxtTelefono() { return txtTelefono; }
    public JTextArea getTxtRestricciones() { return txtRestricciones; }
    public JButton getBtnGuardarCambios() { return btnGuardarCambios; }
    public JButton getBtnCancelar() { return btnCancelar; }
}