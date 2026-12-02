package Patrones.Comportamiento;

import Model.Boletos;
import java.util.ArrayList;
import java.util.List;

/** Subject Observer: notifica a los observadores suscritos a las ventas. */
public class NotificadorVentas {
    private final List<ObservadorVenta> observadores = new ArrayList<>();

    public void suscribir(ObservadorVenta observador) {
        if (observador != null && !observadores.contains(observador)) observadores.add(observador);
    }
    public void desuscribir(ObservadorVenta observador) { observadores.remove(observador); }
    public void notificar(Boletos boleto) {
        for (ObservadorVenta observador : new ArrayList<>(observadores)) {
            observador.ventaRegistrada(boleto);
        }
    }
}
