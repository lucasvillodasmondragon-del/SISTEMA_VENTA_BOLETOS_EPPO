package Patrones.Estructurales;

import InterfacesEspecializadas.RegistrarBoleto;
import Model.Boletos;
import java.sql.SQLException;

/** Proxy: valida los datos antes de permitir que el DAO persista el boleto. */
public class ProxyRegistroBoleto implements RegistrarBoleto {
    private final RegistrarBoleto destino;

    public ProxyRegistroBoleto(RegistrarBoleto destino) {
        if (destino == null) throw new IllegalArgumentException("El DAO destino es obligatorio.");
        this.destino = destino;
    }

    @Override
    public void insertar(Boletos boleto) throws SQLException {
        if (boleto == null || boleto.getUsuario() == null
                || boleto.getPasajero() == null || boleto.getRuta() == null
                || boleto.getAsiento() == null || boleto.getAsiento().trim().isEmpty()) {
            throw new IllegalArgumentException("No se puede registrar un boleto incompleto.");
        }
        destino.insertar(boleto);
    }
}
