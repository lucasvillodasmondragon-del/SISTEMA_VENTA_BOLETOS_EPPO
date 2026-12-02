
SELECT r.id_ruta, r.origen, r.destino, r.hora_salida, b.placa, b.capacidad
FROM Rutas r
INNER JOIN Buses b ON r.id_bus = b.id_bus;

