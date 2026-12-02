package Patrones.Creacionales;

import Patrones.Comportamiento.AsientoManual;
import Patrones.Comportamiento.EstrategiaAsiento;

/**
 * Creador concreto del patron Factory Method para asignacion manual.
 */
public class AsientoManualFactory extends AsientoFactory {

    @Override
    protected EstrategiaAsiento crearEstrategia() {
        return new AsientoManual();
    }
}
