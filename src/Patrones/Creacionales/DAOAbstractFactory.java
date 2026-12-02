package Patrones.Creacionales;

import InterfacesEspecializadas.ConsultarRutas;
import InterfacesEspecializadas.RegistrarBoleto;
import InterfacesEspecializadas.RegistrarPasajero;

/**
 * Abstract Factory: define una familia de objetos de acceso a datos
 * que necesita el módulo de venta de boletos.
 */
public interface DAOAbstractFactory {

    RegistrarPasajero crearPasajeroDAO();

    RegistrarBoleto crearBoletoDAO();

    ConsultarRutas crearRutaDAO();
}
