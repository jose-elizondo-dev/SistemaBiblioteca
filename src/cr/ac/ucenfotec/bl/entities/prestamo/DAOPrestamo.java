package cr.ac.ucenfotec.bl.entities.prestamo;

import cr.ac.ucenfotec.dl.Connector;

public class DAOPrestamo {

    public void insertar(Prestamo prestamo) throws Exception {
        String sql = "INSERT INTO prestamos (id_libro, id_usuario, fecha_prestamo, estado) VALUES (?, ?, ?, ?)";
        var pst = Connector.getConnection().getPreparedStatement(sql);
        pst.setInt(1, prestamo.getLibro().getIdLibro());
        pst.setInt(2, prestamo.getUsuario().getIdUsuario());
        pst.setDate(3, java.sql.Date.valueOf(prestamo.getFechaPrestamo()));
        pst.setString(4, prestamo.isActivo() ? "ACTIVO" : "DEVUELTO");
        Connector.getConnection().executeUpdate(pst);
    }
}