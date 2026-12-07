package vista;

import modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.Objects;

public class PanelGestionCitas extends JPanel implements FormatoVista {
    private Usuario usuarioActual;

    private JMenuBar menuBarra;
    private JMenu menuOpciones;
    private JMenuItem itemActualizar;
    private JMenuItem itemCerrarSesion;
    private ImageIcon imgRecargar;
    private ImageIcon imgCerrarSesion;

    private JTabbedPane tabbedPane;

    private JPanel panelCitasProgramadas;
    private JPanel panelFiltrosCitas;
    private JLabel lblBuscarPaciente;
    private JTextField txtBuscarPaciente;
    private JButton btnBuscarCitas;
    private JButton btnModificarCita;
    private JButton btnEliminarCita;
    private JTable tablaCitas;
    private DefaultTableModel modeloTablaCitas;
    private JScrollPane scrollTablaCitas;

    private JPanel panelPacientesRegistrados;
    private JPanel panelFiltrosPacientes;
    private JLabel lblBuscarListaPaciente;
    private JTextField txtBuscarListaPaciente;
    private JButton btnBuscarPacientes;
    private JButton btnModificarPaciente;
    private JButton btnEliminarPaciente;
    private JTable tablaPacientes;
    private DefaultTableModel modeloTablaPacientes;
    private JScrollPane scrollTablaPacientes;

    private JPanel panelContenedorPaciente;
    private JPanel panelAgregarPaciente;
    private JLabel lblTituloAgregarPaciente;
    private JTextField txtNombrePaciente;
    private JSpinner spnEdadPaciente;
    private JTextField txtTelefonoPaciente;
    private JTextArea txtRestriccionesPaciente;
    private JScrollPane scrollRestriccionesPaciente;
    private JButton btnGuardarPaciente;
    private JButton btnLimpiarPaciente;

    private JPanel panelContenedorCita;
    private JPanel panelAgendarCita;
    private JLabel lblTituloAgendar;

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

    private JButton btnAgendar;
    private JButton btnLimpiarFormulario;

    private JPanel panelHeader;
    private ImageIcon imgFotoPerfil;
    private JLabel lblFotoPerfil;
    private JLabel lblNombreUsuario;
    private JLabel lblRolUsuario;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TARJETA_DATOS = new Color(51, 65, 85);
    private final Color COLOR_MENU_CLARO = new Color(100, 116, 139);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_AMBAR_WARNING = new Color(217, 119, 6);
    private final Color COLOR_ROJO_DANGER = new Color(225, 29, 72);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public PanelGestionCitas(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
    }

    @Override
    public void mostrarVentana() {
        instanciarComponentes();
        cargarImagenes();
        definirLayout();
        configurarComponenetes();
        configurarImagenes();
        agregarComponentes();
    }

    @Override
    public void instanciarComponentes() {
        menuBarra = new JMenuBar();
        menuOpciones = new JMenu("Opciones");
        itemActualizar = new JMenuItem("Actualizar");
        itemCerrarSesion = new JMenuItem("Cerrar Sesión");

        menuOpciones.add(itemActualizar);
        menuOpciones.addSeparator();
        menuOpciones.add(itemCerrarSesion);
        menuBarra.add(menuOpciones);

        tabbedPane = new JTabbedPane();

        panelHeader = new JPanel();
        lblFotoPerfil = new JLabel();
        lblNombreUsuario = new JLabel(usuarioActual.getNombre());
        lblRolUsuario = new JLabel(usuarioActual.getRol());

        panelCitasProgramadas = new JPanel(new BorderLayout(10, 12));
        panelFiltrosCitas = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));

        lblBuscarPaciente = new JLabel("Buscar Paciente:");
        txtBuscarPaciente = new JTextField(18);
        btnBuscarCitas = new JButton("Buscar");
        btnModificarCita = new JButton("Modificar Cita");
        btnEliminarCita = new JButton("Eliminar Cita");

        String[] columnasCitas = {"Paciente", "Doctor", "Fecha / Hora", "Tipo Cita", "Síntomas", "Costo", "Factura"};
        modeloTablaCitas = new DefaultTableModel(columnasCitas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCitas = new JTable(modeloTablaCitas);
        scrollTablaCitas = new JScrollPane(tablaCitas);

        panelPacientesRegistrados = new JPanel(new BorderLayout(10, 12));
        panelFiltrosPacientes = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));

        lblBuscarListaPaciente = new JLabel("Buscar Paciente:");
        txtBuscarListaPaciente = new JTextField(18);
        btnBuscarPacientes = new JButton("Buscar");
        btnModificarPaciente = new JButton("Modificar Paciente");
        btnEliminarPaciente = new JButton("Eliminar Paciente");

        String[] columnasPacientes = {"ID", "Nombre Completo", "Edad", "Teléfono", "Restricciones / Notas"};
        modeloTablaPacientes = new DefaultTableModel(columnasPacientes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPacientes = new JTable(modeloTablaPacientes);
        scrollTablaPacientes = new JScrollPane(tablaPacientes);

        panelContenedorPaciente = new JPanel(new GridBagLayout());
        panelAgregarPaciente = new JPanel();
        lblTituloAgregarPaciente = new JLabel("REGISTRAR PACIENTE", SwingConstants.CENTER);

        txtNombrePaciente = new JTextField(22);
        spnEdadPaciente = new JSpinner(new SpinnerNumberModel(18, 0, 120, 1));
        txtTelefonoPaciente = new JTextField(22);

        txtRestriccionesPaciente = new JTextArea(3, 22);
        txtRestriccionesPaciente.setLineWrap(true);
        txtRestriccionesPaciente.setWrapStyleWord(true);
        scrollRestriccionesPaciente = new JScrollPane(txtRestriccionesPaciente);

        btnGuardarPaciente = new JButton("Registrar Paciente");
        btnLimpiarPaciente = new JButton("Limpiar Campos");

        panelContenedorCita = new JPanel(new GridBagLayout());
        panelAgendarCita = new JPanel();
        lblTituloAgendar = new JLabel("AGENDAR CITA MÉDICA", SwingConstants.CENTER);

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

        spnDia = new JSpinner(new SpinnerNumberModel(20, 1, 31, 1));

        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        spnMes = new JSpinner(new SpinnerListModel(meses));
        spnMes.setValue("Octubre");

        spnAno = new JSpinner(new SpinnerNumberModel(2026, 2026, 2030, 1));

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

        btnAgendar = new JButton("Agendar Cita");
        btnLimpiarFormulario = new JButton("Limpiar Campos");
    }

    @Override
    public void cargarImagenes() {
        imgRecargar = new ImageIcon(Objects.requireNonNull(getClass().getResource("/imagenes/reload_icon.png")));
        imgCerrarSesion = new ImageIcon(Objects.requireNonNull(getClass().getResource("/imagenes/logout.png")));
        imgFotoPerfil = new ImageIcon(Objects.requireNonNull(getClass().getResource(usuarioActual.getUrlFoto())));
    }

    @Override
    public void definirLayout() {
        setLayout(new BorderLayout());
        panelHeader.setLayout(new FlowLayout(FlowLayout.RIGHT, 14, 8));
        panelAgregarPaciente.setLayout(new BoxLayout(panelAgregarPaciente, BoxLayout.Y_AXIS));
        panelAgendarCita.setLayout(new BoxLayout(panelAgendarCita, BoxLayout.Y_AXIS));
    }

    @Override
    public void configurarComponenetes() {
        setBackground(COLOR_FONDO_GENERAL);

        Font fuenteMenu = new Font("Segoe UI", Font.BOLD, 13);
        Font fuenteSubMenu = new Font("Segoe UI", Font.BOLD, 13);
        Font fuenteTitulos = new Font("Segoe UI", Font.BOLD, 18);

        menuBarra.setBackground(COLOR_MENU_CLARO);
        menuBarra.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_BORDER));

        menuOpciones.setOpaque(true);
        menuOpciones.setBackground(COLOR_MENU_CLARO);
        menuOpciones.setForeground(COLOR_TEXTO_MAIN);
        menuOpciones.setFont(fuenteMenu);
        menuOpciones.setCursor(new Cursor(Cursor.HAND_CURSOR));
        menuOpciones.getPopupMenu().setBackground(COLOR_MENU_CLARO);
        menuOpciones.getPopupMenu().setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));

        itemActualizar.setOpaque(true);
        itemActualizar.setBackground(COLOR_MENU_CLARO);
        itemActualizar.setForeground(COLOR_TEXTO_MAIN);
        itemActualizar.setFont(fuenteSubMenu);
        itemActualizar.setBorder(new EmptyBorder(6, 12, 6, 12));
        itemActualizar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK));

        itemCerrarSesion.setOpaque(true);
        itemCerrarSesion.setBackground(COLOR_MENU_CLARO);
        itemCerrarSesion.setForeground(new Color(254, 202, 202));
        itemCerrarSesion.setFont(fuenteMenu);
        itemCerrarSesion.setBorder(new EmptyBorder(6, 12, 6, 12));
        itemCerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelHeader.setBackground(COLOR_FONDO_GENERAL);
        panelHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_BORDER));

        lblNombreUsuario.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNombreUsuario.setForeground(COLOR_TEXTO_MAIN);

        lblRolUsuario.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblRolUsuario.setForeground(COLOR_AZUL_ACCENT);

        configurarTabbedPaneOscuro();

        panelCitasProgramadas.setBackground(COLOR_FONDO_GENERAL);
        panelCitasProgramadas.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelFiltrosCitas.setBackground(COLOR_PANEL_SECUNDARIO);
        panelFiltrosCitas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));

        lblBuscarPaciente.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBuscarPaciente.setForeground(COLOR_TEXTO_MUTED);

        estilizarCampoTexto(txtBuscarPaciente);

        estilizarBotonAccionTabla(btnBuscarCitas, COLOR_AZUL_ACCENT);
        estilizarBotonAccionTabla(btnModificarCita, COLOR_AMBAR_WARNING);
        estilizarBotonAccionTabla(btnEliminarCita, COLOR_ROJO_DANGER);

        estilizarTabla(tablaCitas, scrollTablaCitas);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tablaCitas.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
        tablaCitas.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);

        panelPacientesRegistrados.setBackground(COLOR_FONDO_GENERAL);
        panelPacientesRegistrados.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelFiltrosPacientes.setBackground(COLOR_PANEL_SECUNDARIO);
        panelFiltrosPacientes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));

        lblBuscarListaPaciente.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBuscarListaPaciente.setForeground(COLOR_TEXTO_MUTED);

        estilizarCampoTexto(txtBuscarListaPaciente);

        estilizarBotonAccionTabla(btnBuscarPacientes, COLOR_AZUL_ACCENT);
        estilizarBotonAccionTabla(btnModificarPaciente, COLOR_AMBAR_WARNING);
        estilizarBotonAccionTabla(btnEliminarPaciente, COLOR_ROJO_DANGER);

        estilizarTabla(tablaPacientes, scrollTablaPacientes);
        tablaPacientes.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tablaPacientes.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        tablaPacientes.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaPacientes.getColumnModel().getColumn(0).setMaxWidth(70);
        tablaPacientes.getColumnModel().getColumn(1).setPreferredWidth(220);
        tablaPacientes.getColumnModel().getColumn(2).setPreferredWidth(65);
        tablaPacientes.getColumnModel().getColumn(2).setMaxWidth(80);
        tablaPacientes.getColumnModel().getColumn(3).setPreferredWidth(130);
        tablaPacientes.getColumnModel().getColumn(4).setPreferredWidth(350);

        panelContenedorPaciente.setBackground(COLOR_FONDO_GENERAL);
        panelContenedorPaciente.setBorder(new EmptyBorder(20, 20, 20, 20));

        panelAgregarPaciente.setBackground(COLOR_PANEL_SECUNDARIO);
        panelAgregarPaciente.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(24, 32, 24, 32)
        ));

        lblTituloAgregarPaciente.setFont(fuenteTitulos);
        lblTituloAgregarPaciente.setForeground(COLOR_TEXTO_MAIN);
        lblTituloAgregarPaciente.setAlignmentX(Component.CENTER_ALIGNMENT);

        estilizarCampoTexto(txtNombrePaciente);
        estilizarSpinner(spnEdadPaciente);
        estilizarCampoTexto(txtTelefonoPaciente);
        estilizarAreaTexto(txtRestriccionesPaciente, scrollRestriccionesPaciente);

        estilizarBotonPrimario(btnGuardarPaciente);
        estilizarBotonSecundario(btnLimpiarPaciente);

        panelContenedorCita.setBackground(COLOR_FONDO_GENERAL);
        panelContenedorCita.setBorder(new EmptyBorder(15, 20, 15, 20));

        panelAgendarCita.setBackground(COLOR_PANEL_SECUNDARIO);
        panelAgendarCita.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(20, 32, 20, 32)
        ));

        lblTituloAgendar.setFont(fuenteTitulos);
        lblTituloAgendar.setForeground(COLOR_TEXTO_MAIN);
        lblTituloAgendar.setAlignmentX(Component.CENTER_ALIGNMENT);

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

        estilizarBotonPrimario(btnAgendar);
        estilizarBotonSecundario(btnLimpiarFormulario);
    }

    private void estilizarTabla(JTable tabla, JScrollPane scroll) {
        tabla.setBackground(COLOR_PANEL_SECUNDARIO);
        tabla.setForeground(COLOR_TEXTO_MAIN);
        tabla.setGridColor(COLOR_BORDER);
        tabla.setRowHeight(32);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(COLOR_AZUL_ACCENT);
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowSelectionAllowed(true);
        tabla.setColumnSelectionAllowed(false);

        tabla.getTableHeader().setBackground(COLOR_TARJETA_DATOS);
        tabla.getTableHeader().setForeground(COLOR_TEXTO_MAIN);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 35));

        scroll.getViewport().setBackground(COLOR_FONDO_GENERAL);
        scroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
    }

    private void estilizarBotonAccionTabla(JButton boton, Color colorFondo) {
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(Color.WHITE);
        boton.setBackground(colorFondo);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(7, 16, 7, 16));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void configurarTabbedPaneOscuro() {
        tabbedPane.setBackground(COLOR_PANEL_SECUNDARIO);
        tabbedPane.setForeground(COLOR_TEXTO_MAIN);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.setFocusable(false);
        tabbedPane.setOpaque(true);

        tabbedPane.setUI(new BasicTabbedPaneUI() {
            @Override
            protected void installDefaults() {
                super.installDefaults();
                tabAreaInsets = new Insets(6, 14, 0, 14);
                contentBorderInsets = new Insets(1, 0, 0, 0);
                selectedTabPadInsets = new Insets(0, 0, 0, 0);
                tabInsets = new Insets(10, 20, 10, 20);
            }

            @Override
            protected void paintTabArea(Graphics g, int tabPlacement, int selectedIndex) {
                g.setColor(COLOR_PANEL_SECUNDARIO);
                g.fillRect(0, 0, tabPane.getWidth(), calculateTabAreaHeight(tabPlacement, runCount, maxTabHeight));
                super.paintTabArea(g, tabPlacement, selectedIndex);
            }

            @Override
            protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                Graphics2D g2 = (Graphics2D) g.create();
                if (isSelected) {
                    g2.setColor(COLOR_TARJETA_DATOS);
                    g2.fillRect(x, y, w, h);
                    g2.setColor(COLOR_AZUL_ACCENT);
                    g2.fillRect(x, y + h - 3, w, 3);
                } else {
                    g2.setColor(COLOR_PANEL_SECUNDARIO);
                    g2.fillRect(x, y, w, h);
                }
                g2.dispose();
            }

            @Override
            protected void paintTabBorder(Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                g.setColor(COLOR_BORDER);
                g.drawLine(x + w - 1, y + 6, x + w - 1, y + h - 6);
            }

            @Override
            protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {
                g.setColor(COLOR_BORDER);
                int top = calculateTabAreaHeight(tabPlacement, runCount, maxTabHeight);
                g.drawLine(0, top, tabPane.getWidth(), top);
            }

            @Override
            protected void paintFocusIndicator(Graphics g, int tabPlacement, Rectangle[] rects, int tabIndex, Rectangle iconRect, Rectangle textRect, boolean isSelected) {
            }

            @Override
            protected void paintText(Graphics g, int tabPlacement, Font font, FontMetrics metrics, int tabIndex, String title, Rectangle textRect, boolean isSelected) {
                g.setFont(font);
                g.setColor(isSelected ? COLOR_TEXTO_MAIN : COLOR_TEXTO_MUTED);
                g.drawString(title, textRect.x, textRect.y + metrics.getAscent());
            }
        });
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

    private void estilizarLista(JList<String> lista, JScrollPane scroll) {
        lista.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lista.setBackground(COLOR_FONDO_GENERAL);
        lista.setForeground(COLOR_TEXTO_MAIN);
        lista.setSelectionBackground(COLOR_AZUL_ACCENT);
        lista.setSelectionForeground(Color.WHITE);

        scroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1, true));
        scroll.getViewport().setBackground(COLOR_FONDO_GENERAL);
    }

    private void estilizarBotonPrimario(JButton boton) {
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(COLOR_AZUL_ACCENT);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(9, 18, 9, 18));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarBotonSecundario(JButton boton) {
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(COLOR_TARJETA_DATOS);
        boton.setForeground(COLOR_TEXTO_MAIN);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(8, 17, 8, 17)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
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

    @Override
    public void configurarImagenes() {
        if (imgRecargar != null) {
            Image img = imgRecargar.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            itemActualizar.setIcon(new ImageIcon(img));
        }
        if (imgCerrarSesion != null) {
            Image img = imgCerrarSesion.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            itemCerrarSesion.setIcon(new ImageIcon(img));
        }
        if (imgFotoPerfil != null) {
            Image img = imgFotoPerfil.getImage().getScaledInstance(36, 36, Image.SCALE_SMOOTH);
            lblFotoPerfil.setIcon(new ImageIcon(img));
        }
    }

    @Override
    public void agregarComponentes() {
        JPanel panelInfoUsuario = new JPanel();
        panelInfoUsuario.setLayout(new BoxLayout(panelInfoUsuario, BoxLayout.Y_AXIS));
        panelInfoUsuario.setOpaque(false);
        panelInfoUsuario.add(lblNombreUsuario);
        panelInfoUsuario.add(lblRolUsuario);

        panelHeader.add(lblFotoPerfil);
        panelHeader.add(panelInfoUsuario);

        panelFiltrosCitas.add(lblBuscarPaciente);
        panelFiltrosCitas.add(txtBuscarPaciente);
        panelFiltrosCitas.add(btnBuscarCitas);
        panelFiltrosCitas.add(btnModificarCita);
        panelFiltrosCitas.add(btnEliminarCita);

        panelCitasProgramadas.add(panelFiltrosCitas, BorderLayout.NORTH);
        panelCitasProgramadas.add(scrollTablaCitas, BorderLayout.CENTER);

        panelFiltrosPacientes.add(lblBuscarListaPaciente);
        panelFiltrosPacientes.add(txtBuscarListaPaciente);
        panelFiltrosPacientes.add(btnBuscarPacientes);
        panelFiltrosPacientes.add(btnModificarPaciente);
        panelFiltrosPacientes.add(btnEliminarPaciente);

        panelPacientesRegistrados.add(panelFiltrosPacientes, BorderLayout.NORTH);
        panelPacientesRegistrados.add(scrollTablaPacientes, BorderLayout.CENTER);

        Dimension dimEtiqueta = new Dimension(170, 26);

        panelAgregarPaciente.add(lblTituloAgregarPaciente);
        panelAgregarPaciente.add(Box.createRigidArea(new Dimension(0, 18)));
        panelAgregarPaciente.add(crearFila(crearEtiqueta("Nombre Completo (*):"), txtNombrePaciente, dimEtiqueta));
        panelAgregarPaciente.add(crearFila(crearEtiqueta("Edad (*):"), spnEdadPaciente, dimEtiqueta));
        panelAgregarPaciente.add(crearFila(crearEtiqueta("Teléfono (Opcional):"), txtTelefonoPaciente, dimEtiqueta));
        panelAgregarPaciente.add(crearFila(crearEtiqueta("Restricciones / Notas:"), scrollRestriccionesPaciente, dimEtiqueta));

        JPanel panelBotonesPaciente = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        panelBotonesPaciente.setOpaque(false);
        panelBotonesPaciente.add(btnLimpiarPaciente);
        panelBotonesPaciente.add(btnGuardarPaciente);
        panelAgregarPaciente.add(panelBotonesPaciente);

        panelContenedorPaciente.add(panelAgregarPaciente);

        panelAgendarCita.add(lblTituloAgendar);
        panelAgendarCita.add(Box.createRigidArea(new Dimension(0, 14)));
        panelAgendarCita.add(crearFila(crearEtiqueta("Paciente:"), scrollPacientes, dimEtiqueta));
        panelAgendarCita.add(crearFila(crearEtiqueta("Doctor:"), scrollDoctores, dimEtiqueta));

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

        panelAgendarCita.add(crearFila(crearEtiqueta("Fecha y Hora:"), panelFechaHora, dimEtiqueta));
        panelAgendarCita.add(crearFila(crearEtiqueta("Tipo de Cita:"), cmbTipoCita, dimEtiqueta));
        panelAgendarCita.add(crearFila(crearEtiqueta("Síntomas:"), scrollSintomas, dimEtiqueta));
        panelAgendarCita.add(crearFila(crearEtiqueta("Costo ($):"), spnCosto, dimEtiqueta));

        JPanel panelFactura = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        panelFactura.setOpaque(false);
        panelFactura.add(chkFactura);
        panelAgendarCita.add(panelFactura);

        JPanel panelBotonesAgendar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotonesAgendar.setOpaque(false);
        panelBotonesAgendar.add(btnLimpiarFormulario);
        panelBotonesAgendar.add(btnAgendar);
        panelAgendarCita.add(panelBotonesAgendar);

        panelContenedorCita.add(panelAgendarCita);

        tabbedPane.addTab("Citas Programadas", panelCitasProgramadas);
        tabbedPane.addTab("Pacientes Registrados", panelPacientesRegistrados);
        tabbedPane.addTab("Agregar Paciente", panelContenedorPaciente);
        tabbedPane.addTab("Agendar Cita", panelContenedorCita);

        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.setBackground(COLOR_FONDO_GENERAL);
        panelNorte.add(menuBarra, BorderLayout.NORTH);
        panelNorte.add(panelHeader, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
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

    public JMenuItem getItemActualizar() { return itemActualizar; }
    public JMenuItem getItemCerrarSesion() { return itemCerrarSesion; }
    public JTabbedPane getTabbedPane() { return tabbedPane; }

    public JTextField getTxtBuscarPaciente() { return txtBuscarPaciente; }
    public JButton getBtnBuscarCitas() { return btnBuscarCitas; }
    public JButton getBtnModificarCita() { return btnModificarCita; }
    public JButton getBtnEliminarCita() { return btnEliminarCita; }
    public JTable getTablaCitas() { return tablaCitas; }
    public DefaultTableModel getModeloTablaCitas() { return modeloTablaCitas; }

    public JTextField getTxtBuscarListaPaciente() { return txtBuscarListaPaciente; }
    public JButton getBtnBuscarPacientes() { return btnBuscarPacientes; }
    public JButton getBtnModificarPaciente() { return btnModificarPaciente; }
    public JButton getBtnEliminarPaciente() { return btnEliminarPaciente; }
    public JTable getTablaPacientes() { return tablaPacientes; }
    public DefaultTableModel getModeloTablaPacientes() { return modeloTablaPacientes; }

    public JTextField getTxtNombrePaciente() { return txtNombrePaciente; }
    public JSpinner getSpnEdadPaciente() { return spnEdadPaciente; }
    public JTextField getTxtTelefonoPaciente() { return txtTelefonoPaciente; }
    public JTextArea getTxtRestriccionesPaciente() { return txtRestriccionesPaciente; }
    public JButton getBtnGuardarPaciente() { return btnGuardarPaciente; }
    public JButton getBtnLimpiarPaciente() { return btnLimpiarPaciente; }

    public DefaultListModel<String> getModeloListaPacientes() { return modeloListaPacientes; }
    public JList<String> getLstPacientes() { return lstPacientes; }

    public DefaultListModel<String> getModeloListaDoctores() { return modeloListaDoctores; }
    public JList<String> getLstDoctores() { return lstDoctores; }

    public JSpinner getSpnDia() { return spnDia; }
    public JSpinner getSpnMes() { return spnMes; }
    public JSpinner getSpnAno() { return spnAno; }
    public JSpinner getSpnHora() { return spnHora; }

    public JComboBox<String> getCmbTipoCita() { return cmbTipoCita; }
    public JTextArea getTxtSintomas() { return txtSintomas; }
    public JCheckBox getChkFactura() { return chkFactura; }
    public JSpinner getSpnCosto() { return spnCosto; }
    public JButton getBtnAgendar() { return btnAgendar; }
    public JButton getBtnLimpiarFormulario() { return btnLimpiarFormulario; }
}