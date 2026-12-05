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
         INNER JOIN usuarios u ON e.id_empleado = u.id_usuario;