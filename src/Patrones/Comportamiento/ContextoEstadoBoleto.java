package Patrones.Comportamiento;

/** Contexto State: delega las transiciones al estado actual. */
public class ContextoEstadoBoleto {
    private EstadoBoleto estado = new EstadoPendiente();

    public String getEstado() { return estado.nombre(); }
    public void confirmar() { estado = estado.confirmar(); }
    public void anular() { estado = estado.anular(); }
}
