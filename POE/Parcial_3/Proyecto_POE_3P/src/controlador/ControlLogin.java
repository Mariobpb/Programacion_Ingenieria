package controlador;

import dao.UsuarioDAO;
import dao.UsuarioDAOImp;
import modelo.Administrador;
import modelo.Usuario;
import vista.PanelGestionCitas;
import vista.PanelGestionEmpleados;
import vista.VistaLogin;
import vista.VistaPrincipal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControlLogin implements ActionListener {
    private VistaLogin ventanaLogin = null;
    private UsuarioDAO usuarioDAO;

    public ControlLogin(VistaLogin ventanaLogin) {
        this.ventanaLogin = ventanaLogin;
        this.usuarioDAO = new UsuarioDAOImp();
        ventanaLogin.getBtnIngresar().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ventanaLogin.getBtnIngresar()) {
            String username = ventanaLogin.getTxtUsuario().getText();
            String contrasena = ventanaLogin.getTxtContrasena().getText();

            boolean credencialesValidas = false;

            Usuario usuarioIniciado = usuarioDAO.consultarPorCuenta(username, contrasena);

            if (usuarioIniciado != null) {
                credencialesValidas = true;
                ventanaLogin.getLblMensaje().setText("");

                VistaPrincipal ventanaPrincipal = new VistaPrincipal(ventanaLogin, usuarioIniciado);

                String rol = usuarioIniciado.getRol().toUpperCase();

                if (rol.equals("ADMINISTRADOR")) {
                    System.out.println("Ingresando como ADMINISTRADOR");
                    PanelGestionEmpleados panelEmpleados = new PanelGestionEmpleados(new Administrador(usuarioIniciado));
                    panelEmpleados.mostrarVentana();

                    ventanaPrincipal.setPanelEmpleados(panelEmpleados);
                    new ControlAdmin(ventanaPrincipal);

                } else if (rol.equals("RECEPCIONISTA")) {
                    System.out.println("Ingresando como RECEPCIONISTA");
                    PanelGestionCitas panelCitas = new PanelGestionCitas(usuarioIniciado);
                    panelCitas.mostrarVentana();

                    ventanaPrincipal.setPanelCitas(panelCitas);
                    new ControlRecepcion(ventanaPrincipal);
                }

                ventanaPrincipal.mostrarVentana();
                ventanaLogin.setVisible(false);
            }

            if (!credencialesValidas) {
                ventanaLogin.getLblMensaje().setText("Credenciales Incorrectas");
            }
        }
    }
}