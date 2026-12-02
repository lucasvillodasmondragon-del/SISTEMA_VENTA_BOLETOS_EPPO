package Patrones.Estructurales;

import InterfacesEspecializadas.RegistrarBoleto;
import Model.Boletos;
import java.sql.SQLException;

/** Adapter: adapta el contrato antiguo del módulo de ventas al DAO actual. */
public class AdaptadorRegistroBoleto {
    public interface RegistroBoletoAntiguo {
        void guardarBoleto(Boletos boleto) throws SQLException;
    }

    private final RegistroBoletoAntiguo servicioAntiguo;

    public AdaptadorRegistroBoleto(RegistrarBoleto daoActual) {
        this.servicioAntiguo = boleto -> daoActual.insertar(boleto);
    }

    public void registrar(Boletos boleto) throws SQLException {
        servicioAntiguo.guardarBoleto(boleto);
    }
}
