package Patrones.Creacionales;

import Model.Boletos;
import Model.Pasajeros;
import Model.Rutas;
import Model.Usuarios;

/**
 * Builder: construye un boleto paso a paso.
 */
public class BoletoBuilder {

    private Boletos boleto;

    public BoletoBuilder reset() {
        boleto = new Boletos();
        return this;
    }

    public BoletoBuilder registraUsuario(Usuarios usuario) {
        boleto.setUsuario(usuario);
        return this;
    }

    public BoletoBuilder registraPasajero(Pasajeros pasajero) {
        boleto.setPasajero(pasajero);
        return this;
    }

    public BoletoBuilder registraRuta(Rutas ruta) {
        boleto.setRuta(ruta);
        return this;
    }

    public BoletoBuilder registraAsiento(String asiento) {
        boleto.setAsiento(asiento);
        return this;
    }

    public Boletos getResultado() {
        if (boleto == null) {
            throw new IllegalStateException("Primero debe ejecutarse reset().");
        }

        if (boleto.getUsuario() == null
                || boleto.getPasajero() == null
                || boleto.getRuta() == null
                || boleto.getAsiento() == null
                || boleto.getAsiento().trim().isEmpty()) {
            throw new IllegalStateException(
                    "El boleto necesita usuario, pasajero, ruta y asiento."
            );
        }

        return boleto;
    }
}
