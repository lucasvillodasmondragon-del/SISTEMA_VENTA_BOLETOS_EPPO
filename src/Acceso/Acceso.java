package Acceso;

import DAO.Conexion;
import Model.Usuarios;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Acceso extends Conexion {

    private Usuarios usuarioLogueado;

    public boolean verificarAcceso(String correo, String clave) throws SQLException {
        boolean acceso = false;

        try {
            conectar();

            String sql = "SELECT id_usuario, nombre, correo "
                    + "FROM Usuarios "
                    + "WHERE correo = ? AND [contraseña] = ?";

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setString(1, correo);
                ps.setString(2, clave);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        usuarioLogueado = new Usuarios(
                                rs.getInt("id_usuario"),
                                rs.getString("nombre"),
                                rs.getString("correo"),
                                null
                        );
                        acceso = true;
                    }
                }
            }
        } catch (Exception e) {
            throw new SQLException("Error al verificar el acceso: " + e.getMessage(), e);
        } finally {
            cerrar();
        }

        return acceso;
    }

    public Usuarios getUsuarioLogueado() {
        return usuarioLogueado;
    }
}
