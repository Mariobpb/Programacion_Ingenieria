START TRANSACTION;

INSERT INTO empleados (nombre, edad, telefono, domicilio, salario_base, turno, url_foto)
VALUES ('Nina Ponce Torres', 20, '3312345678', 'Av. QOOP 1940, Zapopan', 8000.00, 'Vespertino', '/imagenes/default_foto.png');

INSERT INTO usuarios (id_usuario, username, contrasena, rol)
VALUES (LAST_INSERT_ID(), 'recep_nina', 'recep123', 'RECEPCIONISTA');

COMMIT;