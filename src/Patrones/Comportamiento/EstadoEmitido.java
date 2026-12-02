package Patrones.Comportamiento;

public class EstadoEmitido implements EstadoBoleto {
    public String nombre() { return "EMITIDO"; }
    public EstadoBoleto confirmar() { return this; }
    public EstadoBoleto anular() { return new EstadoAnulado(); }
}
