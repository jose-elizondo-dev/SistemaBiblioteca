package cr.ac.ucenfotec.bl.entities.libro;

import cr.ac.ucenfotec.dl.Connector;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOLibro {

    public int insertar(Libro libro) throws Exception {
        String sql = "INSERT INTO libros (titulo, autor, disponible) VALUES (?, ?, ?)";
        var pst = Connector.getConnection().getPreparedStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
        pst.setString(1, libro.getTitulo());
        pst.setString(2, libro.getAutor());
        pst.setString(3, libro.isDisponible() ? "S" : "N");

        int affectedRows = Connector.getConnection().executeUpdate(pst);

        if (affectedRows > 0) {
            // Obtener el ID generado automáticamente
            ResultSet generatedKeys = pst.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
        }
        throw new Exception("No se pudo obtener el ID generado para el libro");
    }

    public ArrayList<Libro> listarTodos() throws Exception {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        var rs = Connector.getConnection().executeQuery(pst);

        while (rs.next()) {
            Libro libro = new Libro(
                    rs.getInt("id_libro"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    "S".equals(rs.getString("disponible"))
            );
            libros.add(libro);
        }
        return libros;
    }

    public void actualizarDisponibilidad(int idLibro, boolean disponible) throws Exception {
        String sql = "UPDATE libros SET disponible = ? WHERE id_libro = ?";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        pst.setString(1, disponible ? "S" : "N");
        pst.setInt(2, idLibro);
        Connector.getConnection().executeUpdate(pst);
    }

    public Libro buscarPorId(int idLibro) throws Exception {
        String sql = "SELECT * FROM libros WHERE id_libro = ?";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        pst.setInt(1, idLibro);
        var rs = Connector.getConnection().executeQuery(pst);

        if (rs.next()) {
            return new Libro(
                    rs.getInt("id_libro"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    "S".equals(rs.getString("disponible"))
            );
        }
        return null;
    }
}