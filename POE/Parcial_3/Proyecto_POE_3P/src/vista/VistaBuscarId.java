package vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VistaBuscarId extends JDialog implements FormatoVista {
    private JPanel panelPrincipal;
    private JLabel lblTitulo;
    private JLabel lblInstruccion;
    private JTextField txtId;
    private JButton btnBuscar;
    private JButton btnCancelar;

    private final Color COLOR_FONDO_GENERAL = new Color(15, 23, 42);
    private final Color COLOR_PANEL_SECUNDARIO = new Color(30, 41, 59);
    private final Color COLOR_TEXTO_MAIN = new Color(248, 250, 252);
    private final Color COLOR_TEXTO_MUTED = new Color(148, 163, 184);
    private final Color COLOR_AZUL_ACCENT = new Color(59, 130, 246);
    private final Color COLOR_ROJO_DANGER = new Color(225, 29, 72);
    private final Color COLOR_BORDER = new Color(71, 85, 105);

    public VistaBuscarId(Dialog padre) {
        super(padre, "Buscar Empleado por ID", true);
        setSize(360, 220);
        setLocationRelativeTo(padre);
        setResizable(false);

        prepararVista();
    }

    public void prepararVista() {
        instanciarComponentes();
        definirLayout();
        configurarComponenetes();
        agregarComponentes();
    }

    @Override
    public void mostrarVentana() {
        setVisible(true);
    }

    @Override
    public void instanciarComponentes() {
        panelPrincipal = new JPanel();
        lblTitulo = new JLabel("BUSCAR EMPLEADO", SwingConstants.CENTER);
        lblInstruccion = new JLabel("Ingresa el ID del empleado:", SwingConstants.CENTER);
        txtId = new JTextField(15);
        btnBuscar = new JButton("Buscar");
        btnCancelar = new JButton("Cancelar");
    }

    @Override
    public void cargarImagenes() { }

    @Override
    public void definirLayout() {
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
    }

    @Override
    public void configurarComponenetes() {
        panelPrincipal.setBackground(COLOR_PANEL_SECUNDARIO);
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(COLOR_TEXTO_MAIN);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblInstruccion.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblInstruccion.setForeground(COLOR_TEXTO_MUTED);
        lblInstruccion.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtId.setForeground(COLOR_TEXTO_MAIN);
        txtId.setBackground(COLOR_FONDO_GENERAL);
        txtId.setCaretColor(COLOR_TEXTO_MAIN);
        txtId.setHorizontalAlignment(SwingConstants.CENTER);
        txtId.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        txtId.setMaximumSize(new Dimension(220, 36));
        txtId.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBuscar.setBackground(COLOR_AZUL_ACCENT);
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorder(new EmptyBorder(8, 18, 8, 18));
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancelar.setBackground(COLOR_ROJO_DANGER);
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(new EmptyBorder(8, 18, 8, 18));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void configurarImagenes() { }

    @Override
    public void agregarComponentes() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        panelBotones.setOpaque(false);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnBuscar);

        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 12)));
        panelPrincipal.add(lblInstruccion);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 8)));
        panelPrincipal.add(txtId);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 18)));
        panelPrincipal.add(panelBotones);

        add(panelPrincipal);
    }

    public JTextField getTxtId() { return txtId; }
    public JButton getBtnBuscar() { return btnBuscar; }
    public JButton getBtnCancelar() { return btnCancelar; }
}