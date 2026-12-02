package Patrones.Estructurales;

import Model.Boletos;

/** Implementor del patrón Bridge: define cómo se entrega la información del boleto. */
public interface CanalEmision {
    void enviar(String contenido);
}
