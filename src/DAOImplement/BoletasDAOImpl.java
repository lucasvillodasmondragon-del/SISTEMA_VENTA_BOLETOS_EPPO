package DAOImplement;

import DAO.Conexion;
import Interfaces.DAO;
import InterfacesEspecializadas.RegistrarBoleto;
import Model.Boletos;
import Model.Pasajeros;
import Model.Rutas;
import Model.Usuarios;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BoletasDAOImpl extends Conexion implements DAO<Boletos>, RegistrarBoleto {

    @Override
    public void insertar(Boletos dato) throws SQLException {
        try {
            conectar();
            String sql = "INSERT INTO Boletos (id_usuario, id_pasajero, id_ruta, asiento) VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, dato.getUsuario().getId());
                ps.setInt(2, dato.getPasajero().getId());
                ps.setInt(3, dato.getRuta().getId());
                ps.setString(4, dato.getAsiento());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        dato.setId(rs.getInt(1));
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar boleto: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void actualizar(Boletos dato) throws SQLException {
        try {
            conectar();
            String sql = "UPDATE Boletos SET id_usuario=?, id_pasajero=?, id_ruta=?, asiento=? WHERE id_boleto=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, dato.getUsuario().getId());
                ps.setInt(2, dato.getPasajero().getId());
                ps.setInt(3, dato.getRuta().getId());
                ps.setString(4, dato.getAsiento());
                ps.setInt(5, dato.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar boleto: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try {
            conectar();
            try (PreparedStatement ps = conexion.prepareStatement("DELETE FROM Boletos WHERE id_boleto=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al eliminar boleto: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public Boletos buscar(Integer id) throws SQLException {
        try {
            conectar();
            String sql = "SELECT id_boleto, id_usuario, id_pasajero, id_ruta, asiento FROM Boletos WHERE id_boleto=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Boletos boleto = new Boletos(
                                new Usuarios(rs.getInt("id_usuario")),
                                new Pasajeros(rs.getInt("id_pasajero")),
                                new Rutas(rs.getInt("id_ruta"))
                        );
                        boleto.setId(rs.getInt("id_boleto"));
                        boleto.setAsiento(rs.getString("asiento"));
                        return boleto;
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al buscar boleto: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return null;
    }

    @Override
    public List<Boletos> listar() throws SQLException {
        List<Boletos> lista = new ArrayList<>();

        try {
            conectar();
            String sql = "SELECT "
                    + "b.id_boleto, b.asiento, "
                    + "u.id_usuario, u.nombre AS nombre_usuario, "
                    + "p.id_pasajero, p.nombre AS nombre_pasajero, p.dni, "
                    + "r.id_ruta, r.origen, r.destino, r.hora_salida, r.id_bus "
                    + "FROM Boletos b "
                    + "JOIN Usuarios u ON b.id_usuario = u.id_usuario "
                    + "JOIN Pasajeros p ON b.id_pasajero = p.id_pasajero "
                    + "JOIN Rutas r ON b.id_ruta = r.id_ruta "
                    + "ORDER BY b.id_boleto";

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Usuarios usuario = new Usuarios(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre_usuario"),
                            null,
                            null
                    );

                    Pasajeros pasajero = new Pasajeros(
                            rs.getInt("id_pasajero"),
                            rs.getString("nombre_pasajero"),
                            rs.getString("dni")
                    );

                    Rutas ruta = new Rutas(
                            rs.getInt("id_ruta"),
                            rs.getString("origen"),
                            rs.getString("destino"),
                            rs.getTime("hora_salida").toLocalTime(),
                            rs.getInt("id_bus")
                    );

                    Boletos boleto = new Boletos(
                            rs.getInt("id_boleto"),
                            usuario,
                            pasajero,
                            ruta
                    );
                    boleto.setAsiento(rs.getString("asiento"));

                    lista.add(boleto);
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar boletos: " + e.getMessage(), e);
        } finally {
            cerrar();
        }

        return lista;
    }
}
