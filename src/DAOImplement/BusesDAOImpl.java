package DAOImplement;

import DAO.Conexion;
import Interfaces.DAO;
import Model.Buses;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para las operaciones de persistencia de buses.
 */
public class BusesDAOImpl extends Conexion implements DAO<Buses> {

    @Override
    public void insertar(Buses dato) throws SQLException {
        try {
            conectar();
            String sql = "INSERT INTO Buses(placa, capacidad) VALUES (?, ?)";

            try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, dato.getPlaca());
                ps.setInt(2, dato.getCapacidad());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        dato.setId(rs.getInt(1));
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar bus: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void actualizar(Buses dato) throws SQLException {
        try {
            conectar();
            String sql = "UPDATE Buses SET placa=?, capacidad=? WHERE id_bus=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, dato.getPlaca());
                ps.setInt(2, dato.getCapacidad());
                ps.setInt(3, dato.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar bus: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try {
            conectar();
            try (PreparedStatement ps = conexion.prepareStatement("DELETE FROM Buses WHERE id_bus=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al eliminar bus: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public Buses buscar(Integer id) throws SQLException {
        try {
            conectar();
            String sql = "SELECT id_bus, placa, capacidad FROM Buses WHERE id_bus=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Buses(
                                rs.getInt("id_bus"),
                                rs.getString("placa"),
                                rs.getInt("capacidad")
                        );
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al buscar bus: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return null;
    }

    @Override
    public List<Buses> listar() throws SQLException {
        List<Buses> lista = new ArrayList<>();

        try {
            conectar();
            String sql = "SELECT id_bus, placa, capacidad FROM Buses ORDER BY id_bus";

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Buses(
                            rs.getInt("id_bus"),
                            rs.getString("placa"),
                            rs.getInt("capacidad")
                    ));
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar buses: " + e.getMessage(), e);
        } finally {
            cerrar();
        }

        return lista;
    }
}
