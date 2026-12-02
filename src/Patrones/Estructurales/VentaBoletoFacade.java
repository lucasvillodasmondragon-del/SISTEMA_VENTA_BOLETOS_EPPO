package Patrones.Estructurales;

import InterfacesEspecializadas.ConsultarRutas;
import InterfacesEspecializadas.RegistrarBoleto;
import InterfacesEspecializadas.RegistrarPasajero;
import Model.Boletos;
import Model.Pasajeros;
import Model.Rutas;
import Model.Usuarios;
import Patrones.Creacionales.BoletoBuilder;
import java.sql.SQLException;
import java.util.List;

/**
 * Facade: simplifica la operación de registro de un boleto.
 */
public class VentaBoletoFacade {

    private final RegistrarPasajero pasajeroDAO;
    private final RegistrarBoleto boletoDAO;
    private final ConsultarRutas rutaDAO;

    public VentaBoletoFacade(
            RegistrarPasajero pasajeroDAO,
            RegistrarBoleto boletoDAO,
            ConsultarRutas rutaDAO) {

        this.pasajeroDAO = pasajeroDAO;
        this.boletoDAO = boletoDAO;
        this.rutaDAO = rutaDAO;
    }

    public List<Rutas> obtenerRutas() throws SQLException {
        return rutaDAO.listar();
    }

    public Boletos registrarBoleto(
            Usuarios usuario,
            String nombre,
            String dni,
            Rutas ruta,
            String asiento) throws SQLException {

        Pasajeros pasajero = new Pasajeros(nombre, dni);
        pasajeroDAO.insertar(pasajero);

        Boletos boleto = new BoletoBuilder()
                .reset()
                .registraUsuario(usuario)
                .registraPasajero(pasajero)
                .registraRuta(ruta)
                .registraAsiento(asiento)
                .getResultado();

        // Prototype: se obtiene una copia del boleto construido.
        // La copia es la instancia que se persiste y se devuelve a la vista.
        Boletos boletoFinal = boleto.clonar();
        boletoDAO.insertar(boletoFinal);

        return boletoFinal;
    }
}
