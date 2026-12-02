package DAOImplement;

import DAO.Conexion;
import Interfaces.DAO;
import Model.Usuarios;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de usuarios. Mantiene las operaciones de persistencia separadas
 * de las vistas para favorecer SRP y alta cohesion.
 */
public class UsuarioDAOImpl extends Conexion implements DAO<Usuarios> {

    @Override
    public void insertar(Usuarios objeto) throws SQLException {
        try {
            conectar();
            String sql = "INSERT INTO Usuarios (nombre, correo, [contraseña]) VALUES (?, ?, ?)";

            try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, objeto.getNombre());
                ps.setString(2, objeto.getCorreo());
                ps.setString(3, objeto.getContraseña());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        objeto.setId(rs.getInt(1));
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al insertar usuario: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void actualizar(Usuarios objeto) throws SQLException {
        try {
            conectar();
            String sql = "UPDATE Usuarios SET nombre=?, correo=?, [contraseña]=? WHERE id_usuario=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, objeto.getNombre());
                ps.setString(2, objeto.getCorreo());
                ps.setString(3, objeto.getContraseña());
                ps.setInt(4, objeto.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al actualizar usuario: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        try {
            conectar();
            try (PreparedStatement ps = conexion.prepareStatement("DELETE FROM Usuarios WHERE id_usuario=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            throw new SQLException("Error al eliminar usuario: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
    }

    @Override
    public Usuarios buscar(Integer id) throws SQLException {
        try {
            conectar();
            String sql = "SELECT id_usuario, nombre, correo, [contraseña] FROM Usuarios WHERE id_usuario=?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Usuarios(
                                rs.getInt("id_usuario"),
                                rs.getString("nombre"),
                                rs.getString("correo"),
                                rs.getString("contraseña")
                        );
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al buscar usuario: " + e.getMessage(), e);
        } finally {
            cerrar();
        }
        return null;
    }

    @Override
    public List<Usuarios> listar() throws SQLException {
        List<Usuarios> lista = new ArrayList<>();

        try {
            conectar();
            String sql = "SELECT id_usuario, nombre, correo, [contraseña] FROM Usuarios ORDER BY id_usuario";

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Usuarios(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("contraseña")
                    ));
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al listar usuarios: " + e.getMessage(), e);
        } finally {
            cerrar();
        }

        return lista;
    }
}
