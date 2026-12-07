package vista;

import modelo.Cita;
import modelo.Doctor;
import modelo.Paciente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class VistaModificarCita extends JFrame implements FormatoVista {
    private Cita citaActual;
    private List<Paciente> listaPacientes;
    private List<Doctor> listaDoctores;

    private JPanel panelPrincipal;
    private JPanel panelTarjeta;
    private JLabel lblTitulo;

    private DefaultListModel<String> modeloListaPacientes;
    private JList<String> lstPacientes;
    private JScrollPane scrollPacientes;

    private DefaultListModel<String> modeloListaDoctores;
    private JList<String> lstDoctores;
    private JScrollPane scrollDoctores;

    private JSpinner spnDia;
    private JSpinner spnMes;
    private JSpinner spnAno;
    private JSpinner spnHora;

    private JComboBox<String> cmbTipoCita;
    private JTextArea txtSintomas;
    private JScrollPane scrollSintomas;
    private JCheckBox chkFactura;
    private JSpinner spnCosto;

    private JButton btnGuardarCambios;
    private JButton btnCancelar;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TARJETA_DATOS = new Color(51, 65, 85);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public VistaModificarCita(Cita citaActual, List<Paciente> listaPacientes, List<Doctor> listaDoctores) {
        this.citaActual = citaActual;
        this.listaPacientes = listaPacientes;
        this.listaDoctores = listaDoctores;
    }

    @Override
    public void mostrarVentana() {
        instanciarComponentes();
        cargarImagenes();
        definirLayout();
        configurarComponenetes();
        configurarImagenes();
        agregarComponentes();
        cargarDatosCita();

        setTitle("Modificar Cita Médica");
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
        lblTitulo = new JLabel("MODIFICAR CITA MÉDICA", SwingConstants.CENTER);

        modeloListaPacientes = new DefaultListModel<>();
        lstPacientes = new JList<>(modeloListaPacientes);
        lstPacientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrollPacientes = new JScrollPane(lstPacientes);
        scrollPacientes.setPreferredSize(new Dimension(260, 72));

        modeloListaDoctores = new DefaultListModel<>();
        lstDoctores = new JList<>(modeloListaDoctores);
        lstDoctores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrollDoctores = new JScrollPane(lstDoctores);
        scrollDoctores.setPreferredSize(new Dimension(260, 72));

        spnDia = new JSpinner(new SpinnerNumberModel(1, 1, 31, 1));

        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        spnMes = new JSpinner(new SpinnerListModel(meses));

        spnAno = new JSpinner(new SpinnerNumberModel(2026, 2020, 2035, 1));

        String[] horasPermitidas = {
                "08:00 AM", "09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
                "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM",
                "06:00 PM", "07:00 PM"
        };
        spnHora = new JSpinner(new SpinnerListModel(horasPermitidas));

        String[] tiposCita = {"Consulta General", "Especialidad", "Urgencia", "Revisión / Rutina"};
        cmbTipoCita = new JComboBox<>(tiposCita);

        txtSintomas = new JTextArea(2, 22);
        txtSintomas.setLineWrap(true);
        txtSintomas.setWrapStyleWord(true);
        scrollSintomas = new JScrollPane(txtSintomas);

        chkFactura = new JCheckBox("¿El paciente requiere factura?");
        spnCosto = new JSpinner(new SpinnerNumberModel(500, 0, 20000, 50));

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
                new EmptyBorder(22, 32, 22, 32)
        ));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(COLOR_TEXTO_MAIN);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        estilizarLista(lstPacientes, scrollPacientes);
        estilizarLista(lstDoctores, scrollDoctores);

        estilizarSpinner(spnDia);
        estilizarSpinner(spnMes);
        estilizarSpinner(spnAno);
        estilizarSpinner(spnHora);
        estilizarSpinner(spnCosto);

        cmbTipoCita.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbTipoCita.setForeground(COLOR_TEXTO_MAIN);
        cmbTipoCita.setBackground(COLOR_FONDO_GENERAL);

        estilizarAreaTexto(txtSintomas, scrollSintomas);

        chkFactura.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chkFactura.setForeground(COLOR_TEXTO_MAIN);
        chkFactura.setOpaque(false);
        chkFactura.setFocusPainted(false);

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
        panelTarjeta.add(Box.createRigidArea(new Dimension(0, 14)));
        panelTarjeta.add(crearFila(crearEtiqueta("Paciente:"), scrollPacientes, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Doctor:"), scrollDoctores, dimEtiqueta));

        JPanel panelFechaHora = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        panelFechaHora.setOpaque(false);
        panelFechaHora.add(crearEtiquetaMini("Día:"));
        panelFechaHora.add(spnDia);
        panelFechaHora.add(crearEtiquetaMini("Mes:"));
        panelFechaHora.add(spnMes);
        panelFechaHora.add(crearEtiquetaMini("Año:"));
        panelFechaHora.add(spnAno);
        panelFechaHora.add(crearEtiquetaMini("Hora:"));
        panelFechaHora.add(spnHora);

        panelTarjeta.add(crearFila(crearEtiqueta("Fecha y Hora:"), panelFechaHora, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Tipo de Cita:"), cmbTipoCita, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Síntomas:"), scrollSintomas, dimEtiqueta));
        panelTarjeta.add(crearFila(crearEtiqueta("Costo ($):"), spnCosto, dimEtiqueta));

        JPanel panelFactura = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        panelFactura.setOpaque(false);
        panelFactura.add(chkFactura);
        panelTarjeta.add(panelFactura);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.setOpaque(false);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardarCambios);
        panelTarjeta.add(panelBotones);

        panelPrincipal.add(panelTarjeta);
        add(panelPrincipal, BorderLayout.CENTER);
    }

    private void cargarDatosCita() {
        modeloListaPacientes.clear();
        int idxPaciente = -1;
        if (listaPacientes != null) {
            for (int i = 0; i < listaPacientes.size(); i++) {
                Paciente p = listaPacientes.get(i);
                modeloListaPacientes.addElement(p.getNombre());
                if (citaActual.getPaciente() != null && p.getIdPaciente() == citaActual.getPaciente().getIdPaciente()) {
                    idxPaciente = i;
                }
            }
        }
        if (idxPaciente >= 0) {
            lstPacientes.setSelectedIndex(idxPaciente);
            lstPacientes.ensureIndexIsVisible(idxPaciente);
        }

        modeloListaDoctores.clear();
        int idxDoctor = -1;
        if (listaDoctores != null) {
            for (int i = 0; i < listaDoctores.size(); i++) {
                Doctor d = listaDoctores.get(i);
                modeloListaDoctores.addElement(d.getNombre() + " (" + d.getEspecialidad() + ")");
                if (citaActual.getDoctor() != null && d.getIdEmpleado() == citaActual.getDoctor().getIdEmpleado()) {
                    idxDoctor = i;
                }
            }
        }
        if (idxDoctor >= 0) {
            lstDoctores.setSelectedIndex(idxDoctor);
            lstDoctores.ensureIndexIsVisible(idxDoctor);
        }

        if (citaActual.getFecha() != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(citaActual.getFecha());

            spnDia.setValue(cal.get(Calendar.DAY_OF_MONTH));

            String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                    "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
            spnMes.setValue(meses[cal.get(Calendar.MONTH)]);

            int ano = cal.get(Calendar.YEAR);
            if (ano >= 2020 && ano <= 2035) {
                spnAno.setValue(ano);
            }

            SimpleDateFormat sdfHora = new SimpleDateFormat("hh:00 a", Locale.US);
            String horaFormateada = sdfHora.format(citaActual.getFecha());
            try {
                spnHora.setValue(horaFormateada);
            } catch (IllegalArgumentException e) {
                spnHora.setValue("08:00 AM");
            }
        }

        if (citaActual.getTipoCita() != null) {
            cmbTipoCita.setSelectedItem(citaActual.getTipoCita());
        }

        txtSintomas.setText(citaActual.getSintomas() != null ? citaActual.getSintomas() : "");
        spnCosto.setValue(citaActual.getCosto());
        chkFactura.setSelected(citaActual.isRequiereFactura());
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

    private void estilizarLista(JList<String> lista, JScrollPane scroll) {
        lista.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lista.setBackground(COLOR_FONDO_GENERAL);
        lista.setForeground(COLOR_TEXTO_MAIN);
        lista.setSelectionBackground(COLOR_AZUL_ACCENT);
        lista.setSelectionForeground(Color.WHITE);

        scroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));
        scroll.getViewport().setBackground(COLOR_FONDO_GENERAL);
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_TEXTO_MUTED);
        return lbl;
    }

    private JLabel crearEtiquetaMini(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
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

    public Cita getCitaActual() { return citaActual; }
    public JList<String> getLstPacientes() { return lstPacientes; }
    public JList<String> getLstDoctores() { return lstDoctores; }
    public JSpinner getSpnDia() { return spnDia; }
    public JSpinner getSpnMes() { return spnMes; }
    public JSpinner getSpnAno() { return spnAno; }
    public JSpinner getSpnHora() { return spnHora; }
    public JComboBox<String> getCmbTipoCita() { return cmbTipoCita; }
    public JTextArea getTxtSintomas() { return txtSintomas; }
    public JCheckBox getChkFactura() { return chkFactura; }
    public JSpinner getSpnCosto() { return spnCosto; }
    public JButton getBtnGuardarCambios() { return btnGuardarCambios; }
    public JButton getBtnCancelar() { return btnCancelar; }
}