package modelo;

public class Administrador extends Usuario {
    public Administrador(Usuario u) {
        super(u.getIdEmpleado(), u.getNombre(), u.getEdad(), u.getTelefono(), u.getUrlFoto(), u.getDomicilio(), u.getSalarioBase(), u.getTurno(), u.getUsuario(), u.getContrasena(), u.getRol());
    }

    public Administrador(String nombre, int edad, long telefono, String domicilio, double salarioBase, String turno, String usuario, String contrasena) {
        super(nombre, edad, telefono, domicilio, salarioBase, turno, usuario, contrasena, "ADMINISTRADOR");
    }

    public Administrador(String nombre, int edad, long telefono, String urlFoto, String domicilio, double salarioBase, String turno, String usuario, String contrasena) {
        super(nombre, edad, telefono, urlFoto, domicilio, salarioBase, turno, usuario, contrasena, "ADMINISTRADOR");
    }
}