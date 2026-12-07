package vista;

import modelo.Administrador;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.Objects;

public class PanelGestionEmpleados extends JPanel implements FormatoVista {
    private Administrador adminActual;

    private JMenuBar menuBarra;
    private JMenu menuOpciones;
    private JMenuItem itemActualizar;
    private JMenu menuAdmin;
    private JMenuItem itemAgregar;
    private JMenuItem itemConsultar;
    private JMenuItem itemCerrarSesion;
    private ImageIcon imgRecargar;
    private ImageIcon imgAgregarEmpleado;
    private ImageIcon imgCerrarSesion;

    private JSplitPane splitPane;
    private JPanel panelIzquierdoPerfil;
    private JPanel panelDerechoLista;

    private ImageIcon imgFotoPerfil;
    private JLabel lblFotoPerfil;
    private JLabel lblNombreAdmin;
    private JLabel lblRolAdmin;

    private JLabel lblUsuarioVal;
    private JLabel lblEdadVal;
    private JLabel lblTelefonoVal;
    private JLabel lblTurnoVal;
    private JLabel lblSalarioVal;
    private JLabel lblDomicilioVal;

    private JPanel panelFiltros;
    private JLabel lblBuscarNombre;
    private JTextField txtBuscarNombre;
    private JLabel lblFiltroTipo;
    private JComboBox<String> cmbFiltroTipo;
    private JButton btnConsultar;
    private JButton btnEliminar;

    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TARJETA_DATOS = new Color(51, 65, 85);
    private final Color COLOR_MENU_CLARO = new Color(100, 116, 139);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_ROJO_DANGER = new Color(225, 29, 72);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public PanelGestionEmpleados(Administrador adminActual) {
        this.adminActual = adminActual;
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
        menuAdmin = new JMenu("Opciones de Administrador");
        itemAgregar = new JMenuItem("Registrar Empleado");
        itemConsultar = new JMenuItem("Consultar Empleado");
        itemCerrarSesion = new JMenuItem("Cerrar Sesión");

        menuAdmin.add(itemAgregar);
        menuAdmin.add(itemConsultar);

        menuOpciones.add(itemActualizar);
        menuOpciones.add(menuAdmin);
        menuOpciones.addSeparator();
        menuOpciones.add(itemCerrarSesion);

        menuBarra.add(menuOpciones);

        panelIzquierdoPerfil = new JPanel();
        panelDerechoLista = new JPanel();

        lblFotoPerfil = new JLabel();
        lblNombreAdmin = new JLabel(adminActual.getNombre(), SwingConstants.CENTER);
        lblRolAdmin = new JLabel(adminActual.getRol(), SwingConstants.CENTER);

        lblUsuarioVal = new JLabel(adminActual.getUsuario());
        lblEdadVal = new JLabel(adminActual.getEdad() + " años");
        lblTelefonoVal = new JLabel(String.valueOf(adminActual.getTelefono()));
        lblTurnoVal = new JLabel(adminActual.getTurno() != null ? adminActual.getTurno() : "N/A");
        lblSalarioVal = new JLabel("$" + adminActual.getSalarioBase());
        lblDomicilioVal = new JLabel("<html>" + adminActual.getDomicilio() + "</html>");

        panelFiltros = new JPanel();
        lblBuscarNombre = new JLabel("Buscar por Nombre:");
        txtBuscarNombre = new JTextField(12);
        lblFiltroTipo = new JLabel("Tipo de Empleado:");

        String[] tipos = {"Todos", "Administrador", "Recepcionista", "Doctor"};
        cmbFiltroTipo = new JComboBox<>(tipos);
        btnConsultar = new JButton("Consultar");
        btnEliminar = new JButton("Eliminar Empleado");

        String[] columnas = {
                "ID", "Nombre", "Edad", "Teléfono", "Rol/Tipo", "Turno",
                "Salario Base", "Título/Cédula", "Especialidad"
        };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaEmpleados = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaEmpleados);

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzquierdoPerfil, panelDerechoLista);
    }

    @Override
    public void cargarImagenes() {
        imgFotoPerfil = new ImageIcon(Objects.requireNonNull(getClass().getResource(adminActual.getUrlFoto())));
        imgRecargar = new ImageIcon(Objects.requireNonNull(getClass().getResource("/imagenes/reload_icon.png")));
        imgAgregarEmpleado = new ImageIcon(Objects.requireNonNull(getClass().getResource("/imagenes/add_user.png")));
        imgCerrarSesion = new ImageIcon(Objects.requireNonNull(getClass().getResource("/imagenes/logout.png")));
    }

    @Override
    public void definirLayout() {
        setLayout(new BorderLayout());
        panelIzquierdoPerfil.setLayout(new BoxLayout(panelIzquierdoPerfil, BoxLayout.Y_AXIS));
        panelDerechoLista.setLayout(new BorderLayout(10, 10));
        panelFiltros.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 10));
    }

    @Override
    public void configurarComponenetes() {
        setBackground(COLOR_FONDO_GENERAL);

        menuBarra.setBackground(COLOR_MENU_CLARO);
        menuBarra.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_BORDER));

        Font fuenteMenu = new Font("Segoe UI", Font.BOLD, 13);
        Font fuenteSubMenu = new Font("Segoe UI", Font.BOLD, 13);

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

        menuAdmin.setOpaque(true);
        menuAdmin.setBackground(COLOR_MENU_CLARO);
        menuAdmin.setForeground(COLOR_TEXTO_MAIN);
        menuAdmin.setFont(fuenteSubMenu);
        menuAdmin.setBorder(new EmptyBorder(6, 12, 6, 12));
        menuAdmin.getPopupMenu().setBackground(COLOR_MENU_CLARO);
        menuAdmin.getPopupMenu().setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));

        itemAgregar.setOpaque(true);
        itemAgregar.setBackground(COLOR_MENU_CLARO);
        itemAgregar.setForeground(COLOR_TEXTO_MAIN);
        itemAgregar.setFont(fuenteSubMenu);
        itemAgregar.setBorder(new EmptyBorder(6, 12, 6, 12));

        itemConsultar.setOpaque(true);
        itemConsultar.setBackground(COLOR_MENU_CLARO);
        itemConsultar.setForeground(COLOR_TEXTO_MAIN);
        itemConsultar.setFont(fuenteSubMenu);
        itemConsultar.setBorder(new EmptyBorder(6, 12, 6, 12));

        itemCerrarSesion.setOpaque(true);
        itemCerrarSesion.setBackground(COLOR_MENU_CLARO);
        itemCerrarSesion.setForeground(new Color(254, 202, 202));
        itemCerrarSesion.setFont(fuenteMenu);
        itemCerrarSesion.setBorder(new EmptyBorder(6, 12, 6, 12));
        itemCerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelIzquierdoPerfil.setBackground(COLOR_PANEL_SECUNDARIO);
        panelIzquierdoPerfil.setBorder(new EmptyBorder(20, 20, 20, 20));
        panelIzquierdoPerfil.setPreferredSize(new Dimension(320, 0));

        lblFotoPerfil.setPreferredSize(new Dimension(110, 110));
        lblFotoPerfil.setMaximumSize(new Dimension(110, 110));
        lblFotoPerfil.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblNombreAdmin.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblNombreAdmin.setForeground(COLOR_TEXTO_MAIN);
        lblNombreAdmin.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblRolAdmin.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblRolAdmin.setForeground(COLOR_AZUL_ACCENT);
        lblRolAdmin.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelDerechoLista.setBackground(COLOR_FONDO_GENERAL);
        panelDerechoLista.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelFiltros.setBackground(COLOR_PANEL_SECUNDARIO);
        panelFiltros.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));

        lblBuscarNombre.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBuscarNombre.setForeground(COLOR_TEXTO_MUTED);

        txtBuscarNombre.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscarNombre.setForeground(COLOR_TEXTO_MAIN);
        txtBuscarNombre.setBackground(COLOR_FONDO_GENERAL);
        txtBuscarNombre.setCaretColor(COLOR_TEXTO_MAIN);
        txtBuscarNombre.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        lblFiltroTipo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblFiltroTipo.setForeground(COLOR_TEXTO_MUTED);

        cmbFiltroTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbFiltroTipo.setForeground(COLOR_TEXTO_MAIN);
        cmbFiltroTipo.setBackground(COLOR_FONDO_GENERAL);

        btnConsultar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnConsultar.setForeground(Color.WHITE);
        btnConsultar.setBackground(COLOR_AZUL_ACCENT);
        btnConsultar.setFocusPainted(false);
        btnConsultar.setBorder(new EmptyBorder(7, 16, 7, 16));
        btnConsultar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBackground(COLOR_ROJO_DANGER);
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBorder(new EmptyBorder(7, 16, 7, 16));
        btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        tablaEmpleados.setBackground(COLOR_PANEL_SECUNDARIO);
        tablaEmpleados.setForeground(COLOR_TEXTO_MAIN);
        tablaEmpleados.setGridColor(COLOR_BORDER);
        tablaEmpleados.setRowHeight(32);
        tablaEmpleados.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaEmpleados.setSelectionBackground(COLOR_AZUL_ACCENT);
        tablaEmpleados.setSelectionForeground(Color.WHITE);
        tablaEmpleados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaEmpleados.setRowSelectionAllowed(true);
        tablaEmpleados.setColumnSelectionAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tablaEmpleados.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tablaEmpleados.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        tablaEmpleados.getColumnModel().getColumn(0).setPreferredWidth(45);
        tablaEmpleados.getColumnModel().getColumn(0).setMaxWidth(60);
        tablaEmpleados.getColumnModel().getColumn(1).setPreferredWidth(190);
        tablaEmpleados.getColumnModel().getColumn(2).setPreferredWidth(55);
        tablaEmpleados.getColumnModel().getColumn(2).setMaxWidth(70);
        tablaEmpleados.getColumnModel().getColumn(3).setPreferredWidth(105);
        tablaEmpleados.getColumnModel().getColumn(4).setPreferredWidth(120);
        tablaEmpleados.getColumnModel().getColumn(5).setPreferredWidth(85);
        tablaEmpleados.getColumnModel().getColumn(6).setPreferredWidth(95);
        tablaEmpleados.getColumnModel().getColumn(7).setPreferredWidth(95);
        tablaEmpleados.getColumnModel().getColumn(8).setPreferredWidth(140);

        tablaEmpleados.getTableHeader().setBackground(COLOR_TARJETA_DATOS);
        tablaEmpleados.getTableHeader().setForeground(COLOR_TEXTO_MAIN);
        tablaEmpleados.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tablaEmpleados.getTableHeader().setPreferredSize(new Dimension(0, 35));

        scrollTabla.getViewport().setBackground(COLOR_FONDO_GENERAL);
        scrollTabla.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));

        splitPane.setBackground(COLOR_FONDO_GENERAL);
        splitPane.setDividerLocation(320);
        splitPane.setDividerSize(6);
        splitPane.setContinuousLayout(true);
        splitPane.setBorder(null);
    }

    @Override
    public void configurarImagenes() {
        if (imgFotoPerfil != null) {
            Image img = imgFotoPerfil.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
            lblFotoPerfil.setIcon(new ImageIcon(img));
        }
        if (imgRecargar != null) {
            Image img = imgRecargar.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            itemActualizar.setIcon(new ImageIcon(img));
        }
        if (imgAgregarEmpleado != null) {
            Image img = imgAgregarEmpleado.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            itemAgregar.setIcon(new ImageIcon(img));
        }
        if (imgCerrarSesion != null) {
            Image img = imgCerrarSesion.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            itemCerrarSesion.setIcon(new ImageIcon(img));
        }
    }

    @Override
    public void agregarComponentes() {
        add(menuBarra, BorderLayout.NORTH);

        panelIzquierdoPerfil.add(lblFotoPerfil);
        panelIzquierdoPerfil.add(Box.createRigidArea(new Dimension(0, 12)));
        panelIzquierdoPerfil.add(lblNombreAdmin);
        panelIzquierdoPerfil.add(Box.createRigidArea(new Dimension(0, 4)));
        panelIzquierdoPerfil.add(lblRolAdmin);
        panelIzquierdoPerfil.add(Box.createRigidArea(new Dimension(0, 15)));

        JSeparator sep = new JSeparator(JSeparator.HORIZONTAL);
        sep.setForeground(COLOR_BORDER);
        sep.setMaximumSize(new Dimension(280, 2));
        panelIzquierdoPerfil.add(sep);
        panelIzquierdoPerfil.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel panelGridDatos = new JPanel(new GridLayout(6, 1, 0, 10));
        panelGridDatos.setOpaque(false);

        panelGridDatos.add(crearBloqueDato("NOMBRE DE USUARIO", lblUsuarioVal));
        panelGridDatos.add(crearBloqueDato("EDAD", lblEdadVal));
        panelGridDatos.add(crearBloqueDato("TELÉFONO DE CONTACTO", lblTelefonoVal));
        panelGridDatos.add(crearBloqueDato("TURNO ASIGNADO", lblTurnoVal));
        panelGridDatos.add(crearBloqueDato("SALARIO BASE", lblSalarioVal));
        panelGridDatos.add(crearBloqueDato("DOMICILIO", lblDomicilioVal));

        panelIzquierdoPerfil.add(panelGridDatos);
        panelIzquierdoPerfil.add(Box.createVerticalGlue());

        panelFiltros.add(lblBuscarNombre);
        panelFiltros.add(txtBuscarNombre);
        panelFiltros.add(lblFiltroTipo);
        panelFiltros.add(cmbFiltroTipo);
        panelFiltros.add(btnConsultar);
        panelFiltros.add(btnEliminar);

        panelDerechoLista.add(panelFiltros, BorderLayout.NORTH);
        panelDerechoLista.add(scrollTabla, BorderLayout.CENTER);

        add(splitPane, BorderLayout.CENTER);
    }

    private JPanel crearBloqueDato(String etiqueta, JLabel lblValor) {
        JPanel bloque = new JPanel();
        bloque.setLayout(new BoxLayout(bloque, BoxLayout.Y_AXIS));
        bloque.setBackground(COLOR_TARJETA_DATOS);
        bloque.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));

        JLabel lblTitulo = new JLabel(etiqueta);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblTitulo.setForeground(COLOR_TEXTO_MUTED);

        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblValor.setForeground(COLOR_TEXTO_MAIN);

        bloque.add(lblTitulo);
        bloque.add(Box.createRigidArea(new Dimension(0, 2)));
        bloque.add(lblValor);

        return bloque;
    }

    public JButton getBtnConsultar() { return btnConsultar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JTextField getTxtBuscarNombre() { return txtBuscarNombre; }
    public JComboBox<String> getCmbFiltroTipo() { return cmbFiltroTipo; }
    public JTable getTablaEmpleados() { return tablaEmpleados; }
    public DefaultTableModel getModeloTabla() { return modeloTabla; }
    public JMenuBar getMenuBarra() { return menuBarra; }
    public JMenuItem getItemActualizar() { return itemActualizar; }
    public JMenuItem getItemAgregar() { return itemAgregar; }
    public JMenuItem getItemConsultar() { return itemConsultar; }
    public JMenuItem getItemCerrarSesion() { return itemCerrarSesion; }
}