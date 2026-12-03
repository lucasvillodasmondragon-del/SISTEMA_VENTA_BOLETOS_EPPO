package DAOImplement;

import DAO.Conexion;
import Interfaces.DAO;
import InterfacesEspecializadas.ConsultarRutas;
import Model.Rutas;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class RutasDAOImpl extends Conexion implements DAO<Rutas>, ConsultarRutas {

    @Override
    public void insertar(Rutas dato) throws SQLException {
        try {
            conectar();
            String sql = "INSERT INTO Rutas(origen, destino, hora_salida, id_bus) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, dato.getOrigen());
                ps.setString(2, dato.getDestino());
                ps.setTime(3, Time.valueOf(dato.getHoraSalida()));
                ps.setInt(4, dato.getIdBus());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        dato.setId(rs.getInt(1));
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar ruta: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void actualizar(Rutas dato) throws SQLException {
        try {
            conectar();
            String sql = "UPDATE Rutas SET origen=?, destino=?, hora_salida=?, id_bus=? WHERE id_ruta=?";
            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, dato.getOrigen());
                ps.setString(2, dato.getDestino());
                ps.setTime(3, Time.valueOf(dato.getHoraSalida()));
                ps.setInt(4, dato.getIdBus());
                ps.setInt(5, dato.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar ruta: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try {
            conectar();
            try (PreparedStatement ps = conexion.prepareStatement("DELETE FROM Rutas WHERE id_ruta=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al eliminar ruta: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public Rutas buscar(Integer id) throws SQLException {
        try {
            conectar();
            String sql = "SELECT id_ruta, origen, destino, hora_salida, id_bus FROM Rutas WHERE id_ruta=?";
            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Rutas(
                                rs.getInt("id_ruta"),
                                rs.getString("origen"),
                                rs.getString("destino"),
                                rs.getTime("hora_salida").toLocalTime(),
                                rs.getInt("id_bus")
                        );
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al buscar ruta: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return null;
    }

    @Override
    public List<Rutas> listar() throws SQLException {
        List<Rutas> lista = new ArrayList<>();

        try {
            conectar();
            String sql = "SELECT id_ruta, origen, destino, hora_salida, id_bus FROM Rutas ORDER BY id_ruta";
            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Rutas(
                            rs.getInt("id_ruta"),
                            rs.getString("origen"),
                            rs.getString("destino"),
                            rs.getTime("hora_salida").toLocalTime(),
                            rs.getInt("id_bus")
                    ));
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar rutas: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return lista;
    }
}
// Revision de ThiagoCalderon: metodos DAO de rutas revisados
