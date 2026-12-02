package Patrones.Creacionales;

import Patrones.Comportamiento.EstrategiaAsiento;

/**
 * Factory Method (GoF): creador abstracto.
 * Declara el metodo de fabrica que sera implementado por los creadores concretos.
 */
public abstract class AsientoFactory {

    /**
     * Factory Method: cada subclase decide que EstrategiaAsiento concreta crear.
     */
    protected abstract EstrategiaAsiento crearEstrategia();

    /**
     * Operacion del creador que trabaja con el producto creado por el Factory Method.
     */
    public String asignarAsiento(String asiento) {
        EstrategiaAsiento estrategia = crearEstrategia();
        return estrategia.asignarAsiento(asiento);
    }
}
