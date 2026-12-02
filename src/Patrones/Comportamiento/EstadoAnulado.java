package Patrones.Comportamiento;

public class EstadoAnulado implements EstadoBoleto {
    public String nombre() { return "ANULADO"; }
    public EstadoBoleto confirmar() { throw new IllegalStateException("Un boleto anulado no puede emitirse."); }
    public EstadoBoleto anular() { return this; }
}
