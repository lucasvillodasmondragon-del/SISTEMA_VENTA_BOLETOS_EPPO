package InterfacesEspecializadas;

import Model.Rutas;
import java.sql.SQLException;
import java.util.List;

public interface ConsultarRutas {
    List<Rutas> listar() throws SQLException;
}
