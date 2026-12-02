package Patrones.Comportamiento;

import Controlador.BoletoController;
import Model.Boletos;
import Model.Rutas;
import Model.Usuarios;

/** Concrete Command: encapsula la solicitud de generar y registrar un boleto. */
public class ComandoGenerarBoleto implements Comando<Boletos> {
    private final BoletoController controlador;
    private final Usuarios usuario;
    private final String nombre;
    private final String dni;
    private final Rutas ruta;
    private final String asiento;

    public ComandoGenerarBoleto(BoletoController controlador, Usuarios usuario,
            String nombre, String dni, Rutas ruta, String asiento) {
        this.controlador = controlador;
        this.usuario = usuario;
        this.nombre = nombre;
        this.dni = dni;
        this.ruta = ruta;
        this.asiento = asiento;
    }

    @Override public Boletos ejecutar() throws Exception {
        return controlador.generarBoleto(usuario, nombre, dni, ruta, asiento);
    }
}
