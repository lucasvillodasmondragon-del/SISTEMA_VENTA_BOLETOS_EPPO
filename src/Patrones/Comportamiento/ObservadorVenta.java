package Patrones.Comportamiento;

import Model.Boletos;

/** Observer: contrato para recibir avisos cuando se registra una venta. */
public interface ObservadorVenta {
    void ventaRegistrada(Boletos boleto);
}
