package cr.ac.ucenfotec.bl.entities.usuario;

import cr.ac.ucenfotec.dl.Connector;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOUsuario {

    public int insertar(Usuario usuario) throws Exception {
        String sql = "INSERT INTO usuarios (nombre, prestamos_activos) VALUES (?, ?)";
        var pst = Connector.getConnection().getPreparedStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
        pst.setString(1, usuario.getNombre());
        pst.setInt(2, usuario.getPrestamosActivos());

        int affectedRows = Connector.getConnection().executeUpdate(pst);

        if (affectedRows > 0) {
            // Obtener el ID generado automáticamente
            ResultSet generatedKeys = pst.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
        }
        throw new Exception("No se pudo obtener el ID generado para el usuario");
    }

    public Usuario buscarPorId(int idUsuario) throws Exception {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        pst.setInt(1, idUsuario);
        var rs = Connector.getConnection().executeQuery(pst);

        if (rs.next()) {
            return new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getInt("prestamos_activos")
            );
        }
        return null;
    }

    public ArrayList<Usuario> listarTodos() throws Exception {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        var rs = Connector.getConnection().executeQuery(pst);

        while (rs.next()) {
            usuarios.add(new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getInt("prestamos_activos")
            ));
        }
        return usuarios;
    }

    public void actualizarPrestamosActivos(int idUsuario, int prestamosActivos) throws Exception {
        String sql = "UPDATE usuarios SET prestamos_activos = ? WHERE id_usuario = ?";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        pst.setInt(1, prestamosActivos);
        pst.setInt(2, idUsuario);
        Connector.getConnection().executeUpdate(pst);
    }
}