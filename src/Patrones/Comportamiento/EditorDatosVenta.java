package Patrones.Comportamiento;

/** Originator Memento: permite guardar y restaurar el formulario de venta. */
public class EditorDatosVenta {
    private String nombre = "";
    private String dni = "";
    private String asiento = "";
    private int idRuta;

    public void setDatos(String nombre, String dni, String asiento, int idRuta) {
        this.nombre = nombre == null ? "" : nombre;
        this.dni = dni == null ? "" : dni;
        this.asiento = asiento == null ? "" : asiento;
        this.idRuta = idRuta;
    }
    public MementoVenta guardar() {
        return new MementoVenta(nombre, dni, asiento, idRuta);
    }
    public void restaurar(MementoVenta m) {
        if (m == null) throw new IllegalArgumentException("La copia de seguridad es obligatoria.");
        nombre = m.getNombre(); dni = m.getDni(); asiento = m.getAsiento(); idRuta = m.getIdRuta();
    }
    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public String getAsiento() { return asiento; }
    public int getIdRuta() { return idRuta; }
}
