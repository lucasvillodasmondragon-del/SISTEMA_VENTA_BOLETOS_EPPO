package Patrones.Comportamiento;

import java.util.ArrayDeque;
import java.util.Deque;

/** Caretaker Memento: conserva las instantáneas sin modificar su contenido. */
public class HistorialVenta {
    private final Deque<MementoVenta> historial = new ArrayDeque<>();
    public void guardar(MementoVenta memento) { historial.push(memento); }
    public MementoVenta recuperarAnterior() {
        if (historial.isEmpty()) return null;
        return historial.pop();
    }
}
