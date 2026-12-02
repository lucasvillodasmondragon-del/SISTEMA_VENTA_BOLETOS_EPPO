package DAOImplement;

import DAO.Conexion;
import Interfaces.DAO;
import InterfacesEspecializadas.RegistrarPasajero;
import Model.Pasajeros;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PasajeroDAOImpl extends Conexion implements DAO<Pasajeros>, RegistrarPasajero {

    @Override
    public void insertar(Pasajeros dato) throws SQLException {
        try {
            conectar();
            String sql = "INSERT INTO Pasajeros(nombre, dni) VALUES (?, ?)";

            try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, dato.getNombre());
                ps.setString(2, dato.getDni());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        dato.setId(rs.getInt(1));
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar pasajero: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void actualizar(Pasajeros dato) throws SQLException {
        try {
            conectar();
            String sql = "UPDATE Pasajeros SET nombre=?, dni=? WHERE id_pasajero=?";
            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, dato.getNombre());
                ps.setString(2, dato.getDni());
                ps.setInt(3, dato.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar pasajero: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try {
            conectar();
            try (PreparedStatement ps = conexion.prepareStatement("DELETE FROM Pasajeros WHERE id_pasajero=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al eliminar pasajero: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public Pasajeros buscar(Integer id) throws SQLException {
        try {
            conectar();
            String sql = "SELECT id_pasajero, nombre, dni FROM Pasajeros WHERE id_pasajero=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Pasajeros(
                                rs.getInt("id_pasajero"),
                                rs.getString("nombre"),
                                rs.getString("dni")
                        );
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al buscar pasajero: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return null;
    }

    @Override
    public List<Pasajeros> listar() throws SQLException {
        List<Pasajeros> lista = new ArrayList<>();

        try {
            conectar();
            String sql = "SELECT id_pasajero, nombre, dni FROM Pasajeros";

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Pasajeros(
                            rs.getInt("id_pasajero"),
                            rs.getString("nombre"),
                            rs.getString("dni")
                    ));
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar pasajeros: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return lista;
    }
}
