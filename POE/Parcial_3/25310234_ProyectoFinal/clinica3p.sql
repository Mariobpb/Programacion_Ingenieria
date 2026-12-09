-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 07-12-2026 a las 21:59:50
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `clinica3p`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `citas`
--

CREATE TABLE `citas` (
  `id_cita` int(11) NOT NULL,
  `id_paciente` int(11) DEFAULT NULL,
  `id_doctor` int(11) DEFAULT NULL,
  `fecha` datetime DEFAULT NULL,
  `tipo_cita` varchar(100) DEFAULT NULL,
  `sintomas` text DEFAULT NULL,
  `requiere_factura` tinyint(1) DEFAULT NULL,
  `costo` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `citas`
--

INSERT INTO `citas` (`id_cita`, `id_paciente`, `id_doctor`, `fecha`, `tipo_cita`, `sintomas`, `requiere_factura`, `costo`) VALUES
(1, 1, 20, '2026-11-08 15:00:00', 'Consulta General', 'Fiebre', 1, 700),
(2, 44, 73, '2026-12-08 09:00:00', 'Especialidad', 'Dolor opresivo leve en el pecho y fatiga al caminar', 1, 900),
(3, 45, 75, '2026-12-08 11:00:00', 'Consulta General', 'Fiebre persistente de 38.5 grados y dolor de garganta', 0, 550),
(4, 48, 76, '2026-12-09 16:00:00', 'Urgencia', 'Esguince en tobillo derecho tras caída deportiva', 1, 800),
(5, 53, 78, '2026-12-10 17:00:00', 'Revisión / Rutina', 'Erupción cutánea en brazos y picazón', 0, 700),
(6, 46, 82, '2026-12-11 18:00:00', 'Especialidad', 'Control trimestral de glucosa y ajuste de dosis', 1, 850),
(7, 61, 79, '2026-10-20 08:00:00', 'Consulta General', 'hjfkvcymnch', 0, 500),
(8, 62, 81, '2026-12-10 13:00:00', 'Revisión / Rutina', 'y', 1, 50);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `doctores`
--

CREATE TABLE `doctores` (
  `id_doctor` int(11) NOT NULL,
  `especialidad` varchar(100) DEFAULT NULL,
  `titulo` tinyint(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `doctores`
--

INSERT INTO `doctores` (`id_doctor`, `especialidad`, `titulo`) VALUES
(20, 'Cardiología', 1),
(22, 'Medicina General', 1),
(73, 'Cardiología', 1),
(74, 'Neurología', 1),
(75, 'Pediatría', 1),
(76, 'Traumatología', 1),
(77, 'Medicina General', 0),
(78, 'Dermatología', 1),
(79, 'Proctólogo de Ancianos', 1),
(80, 'Oftalmología', 1),
(81, 'Medicina Interna', 0),
(82, 'Endocrinología', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleados`
--

CREATE TABLE `empleados` (
  `id_empleado` int(11) NOT NULL,
  `nombre` varchar(150) DEFAULT NULL,
  `edad` int(11) DEFAULT NULL,
  `telefono` bigint(20) DEFAULT NULL,
  `domicilio` text DEFAULT NULL,
  `salario_base` double DEFAULT NULL,
  `turno` varchar(20) DEFAULT NULL,
  `url_foto` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `empleados`
--

INSERT INTO `empleados` (`id_empleado`, `nombre`, `edad`, `telefono`, `domicilio`, `salario_base`, `turno`, `url_foto`) VALUES
(13, 'Laura Gómez', 34, 3310010001, 'Av. Vallarta 2450, Guadalajara', 19000, 'Matutino', '/imagenes/default_foto.png'),
(14, 'Roberto Silva', 41, 3310010002, 'Calle López Cotilla 890, Guadalajara', 19500, 'Vespertino', '/imagenes/default_foto.png'),
(16, 'Diego Hernández', 29, 3310010004, 'Av. Guadalupe 4100, Zapopan', 11500, 'Vespertino', '/imagenes/default_foto.png'),
(17, 'Valeria Castro', 24, 3310010005, 'Av. México 3100, Guadalajara', 11000, 'Matutino', '/imagenes/default_foto.png'),
(18, 'Fernanda Ruiz', 31, 3310010006, 'Av. Tepeyac 950, Zapopan', 12000, 'Vespertino', '/imagenes/default_foto.png'),
(20, 'Alejandro Navarro', 45, 3310010008, 'Av. Providencia 2800, Guadalajara', 28000, 'Matutino', '/imagenes/default_foto.png'),
(22, 'Ricardo Paredes', 50, 3310010010, 'Av. Naciones Unidas 5200, Zapopan', 30000, 'Matutino', '/imagenes/default_foto.png'),
(63, 'Roberto Salazar Méndez', 39, 3312000101, 'Av. Patria 1420, Zapopan', 19500, 'Matutino', '/imagenes/default_foto.png'),
(64, 'Valeria Morales Ríos', 33, 3312000102, 'Calle Morelos 415, Guadalajara', 18800, 'Vespertino', '/imagenes/default_foto.png'),
(65, 'Héctor Castillo Pineda', 44, 3312000103, 'Av. Américas 890, Guadalajara', 21000, 'Matutino', '/imagenes/default_foto.png'),
(66, 'Adriana Guzmán Solís', 36, 3312000104, 'Blvd. Puerta de Hierro 5100, Zapopan', 19200, 'Vespertino', '/imagenes/default_foto.png'),
(67, 'Camila Navarro Ochoa', 24, 3312000105, 'Calle Juárez 230, Tlaquepaque', 9500, 'Matutino', '/imagenes/default_foto.png'),
(68, 'Diego Vázquez Luna', 27, 3312000106, 'Av. López Mateos 3210, Zapopan', 9800, 'Vespertino', '/imagenes/default_foto.png'),
(69, 'Sofía Herrera Domínguez', 22, 3312000107, 'Calle Independencia 78, Tonalá', 9000, 'Matutino', '/imagenes/default_foto.png'),
(70, 'Mateo Delgado Cruz', 29, 3312000108, 'Av. Vallarta 4120, Guadalajara', 10200, 'Vespertino', '/imagenes/default_foto.png'),
(71, 'Paola Jiménez Estrada', 25, 3312000109, 'Calle Hidalgo 612, Zapopan', 9400, 'Matutino', '/imagenes/default_foto.png'),
(72, 'Emiliano Reyes Lozano', 31, 3312000110, 'Av. Revolución 1540, Guadalajara', 10500, 'Vespertino', '/imagenes/default_foto.png'),
(73, 'Dra. Gabriela Montoya Vela', 42, 3312000111, 'Av. Providencia 2345, Guadalajara', 28000, 'Matutino', '/imagenes/default_foto.png'),
(74, 'Dr. Alejandro Serrano Ortiz', 48, 3312000112, 'Calle Rubén Darío 1120, Guadalajara', 32000, 'Vespertino', '/imagenes/default_foto.png'),
(75, 'Dra. Natalia Cárdenas Soto', 35, 3312000113, 'Av. Terranova 670, Guadalajara', 26500, 'Matutino', '/imagenes/default_foto.png'),
(76, 'Dr. Fernando Aguilar Peña', 52, 3312000114, 'Av. Guadalupe 4890, Zapopan', 34000, 'Vespertino', '/imagenes/default_foto.png'),
(77, 'Dra. Ximena Treviño Lara', 31, 3312000115, 'Calle Manuel Acuña 1890, Guadalajara', 24000, 'Matutino', '/imagenes/default_foto.png'),
(78, 'Dr. Sebastián Ibarra Ponce', 45, 3312000116, 'Av. México 2980, Guadalajara', 31000, 'Vespertino', '/imagenes/default_foto.png'),
(79, 'Dra. Regina Espinoza Cortés', 38, 3312000117, 'Calle Colomos 2110, Guadalajara', 27500, 'Matutino', '/imagenes/default_foto.png'),
(80, 'Dr. Mauricio Sandoval Chávez', 41, 3312000118, 'Av. Tepeyac 950, Zapopan', 29000, 'Vespertino', '/imagenes/default_foto.png'),
(81, 'Dra. Daniela Figueroa Ramos', 29, 3312000119, 'Calle Beethoven 540, Zapopan', 22500, 'Matutino', '/imagenes/default_foto.png'),
(82, 'Dr. Patricio Meza Galindo', 55, 3312000120, 'Av. Lázaro Cárdenas 3400, Guadalajara', 35000, 'Vespertino', '/imagenes/default_foto.png');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pacientes`
--

CREATE TABLE `pacientes` (
  `id_paciente` int(11) NOT NULL,
  `nombre` varchar(150) DEFAULT NULL,
  `edad` int(11) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `restricciones` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pacientes`
--

INSERT INTO `pacientes` (`id_paciente`, `nombre`, `edad`, `telefono`, `restricciones`) VALUES
(1, 'Mario Bernardo Ponce Barrios', 22, '3323380639', 'Ninguna'),
(42, 'Luis Alberto Méndez', 34, '3314000201', 'Alergia a la penicilina'),
(43, 'María Fernanda Castro', 28, '3314000202', 'Ninguna'),
(44, 'José Antonio Ríos', 56, '3314000203', 'Hipertensión arterial controlada'),
(45, 'Ana Sofía Vargas', 19, '3314000204', 'Intolerancia a antiinflamatorios no esteroideos'),
(46, 'Carlos Eduardo Ortiz', 45, '3314000205', 'Diabetes mellitus tipo 2'),
(47, 'Laura Patricia Núñez', 62, '3314000206', 'Alergia a sulfamidas'),
(48, 'Miguel Ángel Paredes', 31, '3314000207', 'Ninguna'),
(49, 'Andrea Guadalupe Flores', 24, '3314000208', 'Asma bronquial leve'),
(50, 'Jorge Iván Morales', 50, '3314000209', 'Antecedente de gastritis crónica'),
(51, 'Karla Beatriz Romero', 37, '3314000210', 'Embarazo de 16 semanas'),
(52, 'Ricardo Daniel Silva', 41, '3314000211', 'Ninguna'),
(53, 'Diana Elizabeth Torres', 29, '3314000212', 'Alergia al látex'),
(54, 'Óscar Manuel Ramírez', 67, '3314000213', 'Marcapasos cardíaco'),
(55, 'Verónica Lizbeth Cruz', 33, '3314000214', 'Ninguna'),
(56, 'Francisco Javier Soto', 48, '3314000215', 'Alergia a mariscos y yodo'),
(57, 'Mónica Alejandra Peña', 26, '3314000216', 'Ninguna'),
(58, 'Ernesto Rubén Chávez', 53, '3314000217', 'Insuficiencia renal leve'),
(59, 'Claudia Marcela León', 39, '3314000218', 'Migraña crónica'),
(60, 'Guillermo Arturo Vega', 22, '3314000219', 'Ninguna'),
(61, 'Silvia Raquel Domínguez', 58, '3314000220', 'Hipotiroidismo en tratamiento'),
(62, 'Pepe', 21, '198401', 'AAAAAAAAAAAAAAA');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id_usuario` int(11) NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `contrasena` varchar(255) DEFAULT NULL,
  `rol` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id_usuario`, `username`, `contrasena`, `rol`) VALUES
(13, 'a', '1', 'ADMINISTRADOR'),
(14, 'admin_roberto', 'pass123', 'ADMINISTRADOR'),
(16, 'rec_diego', 'pass123', 'RECEPCIONISTA'),
(17, 'rec_valeria', 'pass123', 'RECEPCIONISTA'),
(18, 'rec_fernanda', 'pass123', 'RECEPCIONISTA'),
(63, 'rsalazar', 'admin123', 'ADMINISTRADOR'),
(64, 'vmorales', 'admin123', 'ADMINISTRADOR'),
(65, 'hcastillo', 'admin123', 'ADMINISTRADOR'),
(66, 'aguzman', 'admin123', 'ADMINISTRADOR'),
(67, 'cnavarro', 'recep123', 'RECEPCIONISTA'),
(68, 'dvazquez', 'recep123', 'RECEPCIONISTA'),
(69, 'sherrera', 'recep123', 'RECEPCIONISTA'),
(70, 'mdelgado', 'recep123', 'RECEPCIONISTA'),
(71, 'pjimenez', 'recep123', 'RECEPCIONISTA'),
(72, 'ereyes', 'recep123', 'RECEPCIONISTA');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `citas`
--
ALTER TABLE `citas`
  ADD PRIMARY KEY (`id_cita`),
  ADD KEY `fk_citas_pacientes` (`id_paciente`),
  ADD KEY `fk_citas_doctores` (`id_doctor`);

--
-- Indices de la tabla `doctores`
--
ALTER TABLE `doctores`
  ADD PRIMARY KEY (`id_doctor`);

--
-- Indices de la tabla `empleados`
--
ALTER TABLE `empleados`
  ADD PRIMARY KEY (`id_empleado`);

--
-- Indices de la tabla `pacientes`
--
ALTER TABLE `pacientes`
  ADD PRIMARY KEY (`id_paciente`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id_usuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `citas`
--
ALTER TABLE `citas`
  MODIFY `id_cita` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `empleados`
--
ALTER TABLE `empleados`
  MODIFY `id_empleado` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=83;

--
-- AUTO_INCREMENT de la tabla `pacientes`
--
ALTER TABLE `pacientes`
  MODIFY `id_paciente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=63;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `citas`
--
ALTER TABLE `citas`
  ADD CONSTRAINT `fk_citas_doctores` FOREIGN KEY (`id_doctor`) REFERENCES `doctores` (`id_doctor`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_citas_pacientes` FOREIGN KEY (`id_paciente`) REFERENCES `pacientes` (`id_paciente`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `doctores`
--
ALTER TABLE `doctores`
  ADD CONSTRAINT `fk_doctores_empleados` FOREIGN KEY (`id_doctor`) REFERENCES `empleados` (`id_empleado`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD CONSTRAINT `fk_usuarios_empleados` FOREIGN KEY (`id_usuario`) REFERENCES `empleados` (`id_empleado`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
