import Model.*;
import InterfacesEspecializadas.*;
import Patrones.Estructurales.*;
import Patrones.Comportamiento.*;
import Controlador.BoletoController;
import java.time.LocalTime;
import java.util.Arrays;

/** Prueba funcional sin conexión a SQL Server; usa DAO en memoria. */
public class PruebaPatronesEPPO {
    public static void main(String[] args) throws Exception {
        final int[] guardados = {0}, pasajeros = {0}, avisos = {0};
        RegistrarBoleto daoBoleto = boleto -> guardados[0]++;
        RegistrarPasajero daoPasajero = pasajero -> pasajeros[0]++;
        ConsultarRutas daoRuta = () -> Arrays.asList(
            new Rutas(1, "Piura", "Chiclayo", LocalTime.of(7, 0), 1)
        );

        VentaBoletoFacade facade = new VentaBoletoFacade(
            daoPasajero, new ProxyRegistroBoleto(daoBoleto), daoRuta
        );
        BoletoController controlador = new BoletoController(facade);

        NotificadorVentas notificador = new NotificadorVentas();
        notificador.suscribir(boleto -> avisos[0]++);

        Boletos boleto = new ComandoGenerarBoleto(
            controlador, new Usuarios(1, "Vendedor", "v@eppo.com", "x"),
            "Ana", "12345678", daoRuta.listar().get(0), ""
        ).ejecutar();
        notificador.notificar(boleto);

        if (guardados[0] != 1 || pasajeros[0] != 1 || avisos[0] != 1)
            throw new AssertionError("Falló el flujo Command/Proxy/Observer.");

        ContextoEstadoBoleto estado = new ContextoEstadoBoleto();
        estado.confirmar();
        if (!"EMITIDO".equals(estado.getEstado()))
            throw new AssertionError("Falló State.");

        EditorDatosVenta editor = new EditorDatosVenta();
        editor.setDatos("Ana", "12345678", "A-1", 1);
        HistorialVenta historial = new HistorialVenta();
        historial.guardar(editor.guardar());
        editor.setDatos("Otro", "0", "A-2", 2);
        editor.restaurar(historial.recuperarAnterior());
        if (!"Ana".equals(editor.getNombre()))
            throw new AssertionError("Falló Memento.");

        final String[] salida = {""};
        new EmisorBoleto(contenido -> salida[0] = contenido).emitir(boleto);
        if (!salida[0].contains("BOLETO DE VIAJE EPPO"))
            throw new AssertionError("Falló Bridge.");

        // Adapter: adapta el contrato antiguo a la interfaz RegistrarBoleto.
        final int[] adaptados = {0};
        AdaptadorRegistroBoleto adaptador = new AdaptadorRegistroBoleto(b -> adaptados[0]++);
        adaptador.registrar(boleto);
        if (adaptados[0] != 1) throw new AssertionError("Falló Adapter.");

        System.out.println("PRUEBA CORRECTA: patrones complementarios EPPO.");
    }
}
