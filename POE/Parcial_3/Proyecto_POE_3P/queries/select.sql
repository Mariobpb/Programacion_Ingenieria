SELECT
    e.id_empleado,
    e.nombre,
    e.edad,
    e.telefono,
    e.turno,
    e.salario_base,
    u.username,
    u.contrasena,
    u.rol
FROM empleados e
         INNER JOIN usuarios u ON e.id_empleado = u.id_usuario
WHERE u.username='admin_carlos' AND u.contrasena='admin123';


ALTER TABLE empleados
    MODIFY COLUMN telefono bigint;


START TRANSACTION;

INSERT INTO empleados (nombre, edad, telefono, domicilio, salario_base, turno, url_foto) VALUES
                                                                                             ('Laura Gómez', 34, '3310010001', 'Av. Vallarta 2450, Guadalajara', 19000.00, 'Matutino', '/imagenes/default_foto.png'),
                                                                                             ('Roberto Silva', 41, '3310010002', 'Calle López Cotilla 890, Guadalajara', 19500.00, 'Vespertino', '/imagenes/default_foto.png'),
                                                                                             ('Ana Sofía Torres', 26, '3310010003', 'Av. Américas 1520, Guadalajara', 11500.00, 'Matutino', '/imagenes/default_foto.png'),
                                                                                             ('Diego Hernández', 29, '3310010004', 'Av. Guadalupe 4100, Zapopan', 11500.00, 'Vespertino', '/imagenes/default_foto.png'),
                                                                                             ('Valeria Castro', 24, '3310010005', 'Av. México 3100, Guadalajara', 11000.00, 'Matutino', '/imagenes/default_foto.png'),
                                                                                             ('Fernanda Ruiz', 31, '3310010006', 'Av. Tepeyac 950, Zapopan', 12000.00, 'Vespertino', '/imagenes/default_foto.png'),
                                                                                             ('Jorge Morales', 28, '3310010007', 'Calz. Federalismo Norte 1120, Guadalajara', 11500.00, 'Matutino', '/imagenes/default_foto.png'),
                                                                                             ('Dr. Alejandro Navarro', 45, '3310010008', 'Av. Providencia 2800, Guadalajara', 28000.00, 'Matutino', '/imagenes/default_foto.png'),
                                                                                             ('Dra. Mariana Ortega', 38, '3310010009', 'Av. Chapultepec 450, Guadalajara', 26500.00, 'Vespertino', '/imagenes/default_foto.png'),
                                                                                             ('Dr. Ricardo Paredes', 50, '3310010010', 'Av. Naciones Unidas 5200, Zapopan', 30000.00, 'Matutino', '/imagenes/default_foto.png');

SET @id_inicial = LAST_INSERT_ID();

INSERT INTO usuarios (id_usuario, username, contrasena, rol) VALUES
                                                                 (@id_inicial,     'admin_laura',   'pass123', 'ADMINISTRADOR'),
                                                                 (@id_inicial + 1, 'admin_roberto', 'pass123', 'ADMINISTRADOR'),
                                                                 (@id_inicial + 2, 'rec_ana',       'pass123', 'RECEPCIONISTA'),
                                                                 (@id_inicial + 3, 'rec_diego',     'pass123', 'RECEPCIONISTA'),
                                                                 (@id_inicial + 4, 'rec_valeria',   'pass123', 'RECEPCIONISTA'),
                                                                 (@id_inicial + 5, 'rec_fernanda',  'pass123', 'RECEPCIONISTA'),
                                                                 (@id_inicial + 6, 'rec_jorge',     'pass123', 'RECEPCIONISTA');

INSERT INTO doctores (id_doctor, especialidad, titulo) VALUES
                                                           (@id_inicial + 7, 'Cardiología', TRUE),
                                                           (@id_inicial + 8, 'Pediatría', TRUE),
                                                           (@id_inicial + 9, 'Medicina General', TRUE);

COMMIT;