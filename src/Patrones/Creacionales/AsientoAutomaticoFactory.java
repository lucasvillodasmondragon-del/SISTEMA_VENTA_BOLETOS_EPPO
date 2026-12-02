package Patrones.Creacionales;

import Patrones.Comportamiento.AsientoAutomatico;
import Patrones.Comportamiento.EstrategiaAsiento;

/**
 * Creador concreto del patron Factory Method para asignacion automatica.
 */
public class AsientoAutomaticoFactory extends AsientoFactory {

    @Override
    protected EstrategiaAsiento crearEstrategia() {
        return new AsientoAutomatico();
    }
}
