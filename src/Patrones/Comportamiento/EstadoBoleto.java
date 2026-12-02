package Patrones.Comportamiento;

/** State: contrato para el comportamiento permitido según el estado del boleto. */
public interface EstadoBoleto {
    String nombre();
    EstadoBoleto confirmar();
    EstadoBoleto anular();
}
