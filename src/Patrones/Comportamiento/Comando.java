package Patrones.Comportamiento;

/** Command: operación ejecutable del sistema. */
public interface Comando<T> {
    T ejecutar() throws Exception;
}
