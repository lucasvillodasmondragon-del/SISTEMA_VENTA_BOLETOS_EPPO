package Patrones.Creacionales;

/**
 * Singleton: mantiene una única instancia de la configuración de EPO.
 */
public class ConfiguracionEPO {

    private static ConfiguracionEPO instancia;

    private final String url =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=EPO;"
            + "user=sa;"
            + "password=12345678;"
            + "encrypt=false;";

    private ConfiguracionEPO() {
    }

    public static ConfiguracionEPO getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionEPO();
        }
        return instancia;
    }

    public String getUrl() {
        return url;
    }
}
