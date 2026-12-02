/* ================================================================
   EPO - SQL SERVER 2019
   PROYECTO FINAL - DISEÑO DE PATRONES

   ESTE SCRIPT CREA LA BASE DESDE CERO.
   IMPORTANTE: ELIMINA LA BASE EPO SI YA EXISTE.

   Ejecutar con una cuenta con permisos para crear/eliminar bases.
   Después de ejecutar este script, NO volver a ejecutarlo si ya
   ingresaste datos desde NetBeans, porque volverá a crear la base.

   Compatibilidad con el proyecto Java:
   - Usuarios
   - Pasajeros
   - Buses
   - Rutas
   - Boletos
   - asiento en Boletos para Builder + Strategy
   ================================================================ */

USE master;
GO

/* ================================================================
   0. INICIO DESDE CERO
   ================================================================ */
IF DB_ID(N'EPO') IS NOT NULL
BEGIN
    ALTER DATABASE EPO SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE EPO;
END;
GO

CREATE DATABASE EPO;
GO

USE EPO;
GO

/* ================================================================
   1. TABLA USUARIOS
   ================================================================ */
CREATE TABLE dbo.Usuarios (
    id_usuario INT IDENTITY(1,1) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    [contraseña] VARCHAR(100) NOT NULL,
    CONSTRAINT PK_Usuarios PRIMARY KEY (id_usuario),
    CONSTRAINT UQ_Usuarios_Correo UNIQUE (correo)
);
GO

/* ================================================================
   2. TABLA PASAJEROS
   ================================================================ */
CREATE TABLE dbo.Pasajeros (
    id_pasajero INT IDENTITY(1,1) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    CONSTRAINT PK_Pasajeros PRIMARY KEY (id_pasajero),
    CONSTRAINT UQ_Pasajeros_DNI UNIQUE (dni)
);
GO

/* ================================================================
   3. TABLA BUSES
   ================================================================ */
CREATE TABLE dbo.Buses (
    id_bus INT IDENTITY(1,1) NOT NULL,
    placa VARCHAR(20) NOT NULL,
    capacidad INT NOT NULL,
    CONSTRAINT PK_Buses PRIMARY KEY (id_bus),
    CONSTRAINT UQ_Buses_Placa UNIQUE (placa),
    CONSTRAINT CK_Buses_Capacidad CHECK (capacidad > 0)
);
GO

/* ================================================================
   4. TABLA RUTAS
   ================================================================ */
CREATE TABLE dbo.Rutas (
    id_ruta INT IDENTITY(1,1) NOT NULL,
    origen VARCHAR(100) NOT NULL,
    destino VARCHAR(100) NOT NULL,
    hora_salida TIME NOT NULL,
    id_bus INT NOT NULL,
    CONSTRAINT PK_Rutas PRIMARY KEY (id_ruta),
    CONSTRAINT FK_Rutas_Buses FOREIGN KEY (id_bus)
        REFERENCES dbo.Buses(id_bus)
);
GO

/* ================================================================
   5. TABLA BOLETOS
   ================================================================ */
CREATE TABLE dbo.Boletos (
    id_boleto INT IDENTITY(1,1) NOT NULL,
    id_usuario INT NOT NULL,
    id_pasajero INT NOT NULL,
    id_ruta INT NOT NULL,
    fecha_compra DATETIME NOT NULL DEFAULT GETDATE(),
    asiento VARCHAR(10) NULL,

    CONSTRAINT PK_Boletos PRIMARY KEY (id_boleto),

    CONSTRAINT FK_Boletos_Usuarios FOREIGN KEY (id_usuario)
        REFERENCES dbo.Usuarios(id_usuario),

    CONSTRAINT FK_Boletos_Pasajeros FOREIGN KEY (id_pasajero)
        REFERENCES dbo.Pasajeros(id_pasajero),

    CONSTRAINT FK_Boletos_Rutas FOREIGN KEY (id_ruta)
        REFERENCES dbo.Rutas(id_ruta)
);
GO

/* ================================================================
   6. REGLA DE ASIENTOS
   No permite repetir el mismo asiento dentro de una misma ruta.
   ================================================================ */
CREATE UNIQUE INDEX UX_Boletos_Ruta_Asiento
ON dbo.Boletos(id_ruta, asiento)
WHERE asiento IS NOT NULL;
GO

/* ================================================================
   7. DATOS INICIALES
   Se dejan solamente los datos necesarios para iniciar el sistema.
   Pasajeros y Boletos quedan vacíos para registrarlos desde NetBeans.
   ================================================================ */

/* Usuario de prueba para el Login */
INSERT INTO dbo.Usuarios (nombre, correo, [contraseña])
VALUES ('Administrador EPPO', 'admin@eppo.com', '123456');
GO

/* Buses */
INSERT INTO dbo.Buses (placa, capacidad)
VALUES
    ('PRA-101', 40),
    ('PIU-202', 45),
    ('EPPO-303', 50);
GO

/* Rutas */
INSERT INTO dbo.Rutas (origen, destino, hora_salida, id_bus)
VALUES
    ('Piura', 'Chiclayo', '07:00:00', 1),
    ('Piura', 'Sullana',  '09:30:00', 2),
    ('Piura', 'Talara',   '13:00:00', 3);
GO

/* ================================================================
   8. COMPROBACIONES INICIALES
   ================================================================ */
SELECT DB_NAME() AS BaseActual;
GO

SELECT TABLE_NAME AS Tabla
FROM INFORMATION_SCHEMA.TABLES
WHERE TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME;
GO

SELECT * FROM dbo.Usuarios;
GO

SELECT * FROM dbo.Pasajeros;
GO

SELECT * FROM dbo.Buses;
GO

SELECT * FROM dbo.Rutas;
GO

SELECT * FROM dbo.Boletos;
GO

/* ================================================================
   9. PRUEBA DEL LOGIN
   ================================================================ */
SELECT
    id_usuario,
    nombre,
    correo
FROM dbo.Usuarios
WHERE correo = 'admin@eppo.com'
  AND [contraseña] = '123456';
GO

/* ================================================================
   10. CONSULTA DE RUTAS CON BUS
   ================================================================ */
SELECT
    r.id_ruta,
    r.origen,
    r.destino,
    r.hora_salida,
    r.id_bus,
    b.placa,
    b.capacidad
FROM dbo.Rutas AS r
INNER JOIN dbo.Buses AS b
    ON r.id_bus = b.id_bus
ORDER BY r.id_ruta;
GO

/* ================================================================
   11. CONSULTA COMPLETA DE BOLETOS
   Debe devolver 0 filas al iniciar desde cero.
   Luego mostrará lo registrado desde NetBeans.
   ================================================================ */
SELECT
    b.id_boleto,
    u.nombre AS usuario,
    u.correo,
    p.nombre AS pasajero,
    p.dni,
    r.origen,
    r.destino,
    r.hora_salida,
    r.id_bus,
    bs.placa,
    b.asiento,
    b.fecha_compra
FROM dbo.Boletos AS b
INNER JOIN dbo.Usuarios AS u
    ON b.id_usuario = u.id_usuario
INNER JOIN dbo.Pasajeros AS p
    ON b.id_pasajero = p.id_pasajero
INNER JOIN dbo.Rutas AS r
    ON b.id_ruta = r.id_ruta
INNER JOIN dbo.Buses AS bs
    ON r.id_bus = bs.id_bus
ORDER BY b.id_boleto;
GO

/* FIN */
