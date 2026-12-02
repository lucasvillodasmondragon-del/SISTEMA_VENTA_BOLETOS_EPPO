package Patrones.Comportamiento;

public class AsientoManual implements EstrategiaAsiento {

    @Override
    public String asignarAsiento(String asiento) {
        return asiento == null ? "" : asiento.trim();
    }
}
