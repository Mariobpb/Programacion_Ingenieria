START TRANSACTION;

INSERT INTO empleados (nombre, edad, telefono, domicilio, salario_base, turno, url_foto)
VALUES ('Carlos Mendoza', 35, '3312345678', 'Av. Patria 1200, Zapopan', 18500.00, 'Matutino', '/imagenes/default_foto.png');

INSERT INTO usuarios (id_usuario, username, contrasena, rol)
VALUES (LAST_INSERT_ID(), 'admin_carlos', 'admin123', 'ADMINISTRADOR');

COMMIT;