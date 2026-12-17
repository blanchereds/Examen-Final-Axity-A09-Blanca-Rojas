-- Categorias de vehiculos
INSERT INTO categorias (nombre)
VALUES
    ('Economico'),
    ('Sedan'),
    ('SUV');

-- Vehiculos disponibles
INSERT INTO vehiculos
    (marca, modelo, placas, categoria_id, precio_dia)
VALUES
    ('Nissan', 'March', 'ABC-123', 1, 500.00),
    ('Nissan', 'Versa', 'DEF-456', 2, 700.00),
    ('Toyota', 'RAV4', 'GHI-789', 3, 1000.00);

-- Clientes de prueba
INSERT INTO clientes
    (nombre_completo, direccion, fecha_nacimiento, telefono)
VALUES
    ('Juan Perez', 'Ciudad de Mexico', '1995-05-10', '5500000001'),
    ('Ana Garcia', 'Ciudad de Mexico', '1998-08-15', '5500000002');

-- Empleado de prueba
INSERT INTO empleados
    (numero_empleado, nombre_completo, fecha_nacimiento,
    telefono, password_hash)
VALUES
    ('EMP001', 'Carlos Lopez', '1990-03-15',
    '5500000003', '$2b$12$o03DQZCfKubPQO9dgpPt5eLunzZ3nkG0h/xjvyXu6yoklZO8mlE8W');