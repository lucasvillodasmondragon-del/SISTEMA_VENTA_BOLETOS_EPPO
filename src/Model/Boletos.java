package Model;

import Patrones.Creacionales.PrototipoBoleto;

public class Boletos implements PrototipoBoleto {

    private int id;
    private Usuarios usuario;
    private Pasajeros pasajero;
    private Rutas Ruta;
    private String asiento;

    public Boletos() {
    }

    public Boletos(Usuarios usuario, Pasajeros pasajero, Rutas Ruta) {
        this.usuario = usuario;
        this.pasajero = pasajero;
        this.Ruta = Ruta;
    }

    public Boletos(int id, Usuarios usuario, Pasajeros pasajero, Rutas Ruta) {
        this.id = id;
        this.usuario = usuario;
        this.pasajero = pasajero;
        this.Ruta = Ruta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public Pasajeros getPasajero() {
        return pasajero;
    }

    public void setPasajero(Pasajeros pasajero) {
        this.pasajero = pasajero;
    }

    public Rutas getRuta() {
        return Ruta;
    }

    public void setRuta(Rutas Ruta) {
        this.Ruta = Ruta;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }


    /**
     * Prototype: crea una nueva instancia con los mismos datos del boleto.
     * Las entidades relacionadas se comparten porque representan registros
     * ya identificados del sistema.
     */
    @Override
    public Boletos clonar() {
        Boletos copia = new Boletos();
        copia.setId(this.id);
        copia.setUsuario(this.usuario);
        copia.setPasajero(this.pasajero);
        copia.setRuta(this.Ruta);
        copia.setAsiento(this.asiento);
        return copia;
    }

    /**
     * Experto en Información (GRASP): el boleto conoce sus propios datos
     * y construye una representación de su información.
     */
    public String getResumen() {
        String rutaTexto = Ruta != null
                ? Ruta.getOrigen() + " - " + Ruta.getDestino()
                : "Sin ruta";

        String pasajeroTexto = pasajero != null
                ? pasajero.getNombre()
                : "Sin pasajero";

        return "ID: " + id + "\n"
                + "Pasajero: " + pasajeroTexto + "\n"
                + "Ruta: " + rutaTexto + "\n"
                + "Hora salida: "
                + (Ruta != null ? Ruta.getHoraSalida() : "-") + "\n"
                + "Asiento: " + (asiento != null ? asiento : "-") + "\n";
    }
}
