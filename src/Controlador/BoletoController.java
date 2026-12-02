package Controlador;

import Model.Boletos;
import Model.Rutas;
import Model.Usuarios;
import Patrones.Creacionales.AsientoAutomaticoFactory;
import Patrones.Creacionales.AsientoFactory;
import Patrones.Creacionales.AsientoManualFactory;
import Patrones.Estructurales.VentaBoletoFacade;
import java.sql.SQLException;
import java.util.List;

/**
 * GRASP Controller: coordina la operación de generación del boleto.
 */
public class BoletoController {

    private final VentaBoletoFacade facade;

    public BoletoController(VentaBoletoFacade facade) {
        this.facade = facade;
    }

    public List<Rutas> obtenerRutas() throws SQLException {
        return facade.obtenerRutas();
    }

    public Boletos generarBoleto(
            Usuarios usuario,
            String nombre,
            String dni,
            Rutas ruta,
            String asiento) throws SQLException {

        // Factory Method: se selecciona el creador concreto y este crea
        // la estrategia de asiento mediante el metodo de fabrica sobrescrito.
        AsientoFactory creador;
        if (asiento == null || asiento.trim().isEmpty()) {
            creador = new AsientoAutomaticoFactory();
        } else {
            creador = new AsientoManualFactory();
        }
        String asientoFinal = creador.asignarAsiento(asiento);

        return facade.registrarBoleto(
                usuario,
                nombre,
                dni,
                ruta,
                asientoFinal
        );
    }
}
