package Patrones.Comportamiento;

public class AsientoAutomatico implements EstrategiaAsiento {

    private static int siguiente = 1;

    @Override
    public String asignarAsiento(String asiento) {
        String resultado = "A-" + siguiente;
        siguiente++;
        return resultado;
    }
}
