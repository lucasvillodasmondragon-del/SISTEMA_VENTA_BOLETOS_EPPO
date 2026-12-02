package Patrones.Comportamiento;

import Model.Boletos;

/** Observador concreto: registra en consola un resumen de la venta. */
public class RegistroAuditoriaVenta implements ObservadorVenta {
    @Override public void ventaRegistrada(Boletos boleto) {
        System.out.println("[AUDITORÍA EPPO] Venta registrada: " + boleto.getResumen());
    }
}
