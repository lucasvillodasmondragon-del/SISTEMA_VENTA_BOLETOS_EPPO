package DAO;

import Patrones.Creacionales.ConfiguracionEPO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    protected Connection conexion;

    public void conectar() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(
                    ConfiguracionEPO.getInstancia().getUrl()
            );
        }
    }

    public void cerrar() throws SQLException {
        if (conexion != null && !conexion.isClosed()) {
            conexion.close();
        }
    }
}
