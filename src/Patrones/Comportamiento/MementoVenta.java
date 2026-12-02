package Patrones.Comportamiento;

/** Memento: conserva una instantánea inmutable de los datos introducidos para una venta. */
public final class MementoVenta {
    private final String nombre;
    private final String dni;
    private final String asiento;
    private final int idRuta;

    MementoVenta(String nombre, String dni, String asiento, int idRuta) {
        this.nombre = nombre; this.dni = dni; this.asiento = asiento; this.idRuta = idRuta;
    }
    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public String getAsiento() { return asiento; }
    public int getIdRuta() { return idRuta; }
}
