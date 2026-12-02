package InterfacesEspecializadas;

import Model.Pasajeros;
import java.sql.SQLException;

public interface RegistrarPasajero {
    void insertar(Pasajeros pasajero) throws SQLException;
}
