CREATE TABLE pacientes (
                           id_paciente INT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(150),
                           edad INT,
                           telefono VARCHAR(20),
                           restricciones TEXT
);

CREATE TABLE empleados (
                           id_empleado INT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(150),
                           edad INT,
                           telefono VARCHAR(20),
                           domicilio TEXT,
                           salario_base DOUBLE,
                           turno VARCHAR(20),
                           url_foto VARCHAR(255)
);

CREATE TABLE doctores (
                          id_doctor INT PRIMARY KEY,
                          especialidad VARCHAR(100),
                          titulo BOOLEAN,
                          CONSTRAINT fk_doctores_empleados FOREIGN KEY (id_doctor)
                              REFERENCES empleados(id_empleado) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE usuarios (
                          id_usuario INT PRIMARY KEY,
                          username VARCHAR(50),
                          contrasena VARCHAR(255),
                          rol VARCHAR(30),
                          CONSTRAINT fk_usuarios_empleados FOREIGN KEY (id_usuario)
                              REFERENCES empleados(id_empleado) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE citas (
                       id_cita INT AUTO_INCREMENT PRIMARY KEY,
                       id_paciente INT,
                       id_doctor INT,
                       fecha_hora DATETIME,
                       tipo_cita VARCHAR(100),
                       sintomas TEXT,
                       requiere_factura BOOLEAN,
                       costo DOUBLE,
                       CONSTRAINT fk_citas_pacientes FOREIGN KEY (id_paciente)
                           REFERENCES pacientes(id_paciente) ON DELETE CASCADE ON UPDATE CASCADE,
                       CONSTRAINT fk_citas_doctores FOREIGN KEY (id_doctor)
                           REFERENCES doctores(id_doctor) ON DELETE RESTRICT ON UPDATE CASCADE
);