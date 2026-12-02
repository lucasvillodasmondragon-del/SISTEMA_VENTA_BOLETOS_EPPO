package Patrones.Comportamiento;

public class EstadoPendiente implements EstadoBoleto {
    public String nombre() { return "PENDIENTE"; }
    public EstadoBoleto confirmar() { return new EstadoEmitido(); }
    public EstadoBoleto anular() { return new EstadoAnulado(); }
}
