package Patrones.Creacionales;

import Model.Boletos;

/**
 * Prototype: contrato para crear una copia de un boleto existente.
 */
public interface PrototipoBoleto {

    Boletos clonar();
}
