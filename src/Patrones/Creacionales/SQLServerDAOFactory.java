package Patrones.Creacionales;

import DAOImplement.BoletasDAOImpl;
import DAOImplement.PasajeroDAOImpl;
import DAOImplement.RutasDAOImpl;
import InterfacesEspecializadas.ConsultarRutas;
import InterfacesEspecializadas.RegistrarBoleto;
import InterfacesEspecializadas.RegistrarPasajero;

/**
 * Fábrica concreta de la Abstract Factory para SQL Server.
 */
public class SQLServerDAOFactory implements DAOAbstractFactory {

    @Override
    public RegistrarPasajero crearPasajeroDAO() {
        return new PasajeroDAOImpl();
    }

    @Override
    public RegistrarBoleto crearBoletoDAO() {
        return new BoletasDAOImpl();
    }

    @Override
    public ConsultarRutas crearRutaDAO() {
        return new RutasDAOImpl();
    }
}
