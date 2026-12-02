package InterfacesEspecializadas;

import Model.Boletos;
import java.sql.SQLException;

public interface RegistrarBoleto {
    void insertar(Boletos boleto) throws SQLException;
}
