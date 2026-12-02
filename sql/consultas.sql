
SELECT r.id_ruta, r.origen, r.destino, r.hora_salida, b.placa, b.capacidad
FROM Rutas r
INNER JOIN Buses b ON r.id_bus = b.id_bus;

SELECT r.origen, r.destino, COUNT(bo.id_boleto) AS boletos_vendidos
FROM Rutas r
LEFT JOIN Boletos bo ON r.id_ruta = bo.id_ruta
GROUP BY r.origen, r.destino;

