
SELECT r.id_ruta, r.origen, r.destino, r.hora_salida, b.placa, b.capacidad
FROM Rutas r
INNER JOIN Buses b ON r.id_bus = b.id_bus;

SELECT r.origen, r.destino, COUNT(bo.id_boleto) AS boletos_vendidos
FROM Rutas r
LEFT JOIN Boletos bo ON r.id_ruta = bo.id_ruta
GROUP BY r.origen, r.destino;

SELECT bo.id_boleto, u.nombre AS vendedor, p.nombre AS pasajero, p.dni, r.origen, r.destino, bo.asiento
FROM Boletos bo
INNER JOIN Usuarios u ON bo.id_usuario = u.id_usuario
INNER JOIN Pasajeros p ON bo.id_pasajero = p.id_pasajero
INNER JOIN Rutas r ON bo.id_ruta = r.id_ruta;
