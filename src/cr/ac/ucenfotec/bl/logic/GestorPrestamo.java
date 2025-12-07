package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.prestamo.Prestamo;
import cr.ac.ucenfotec.bl.entities.prestamo.DAOPrestamo;

public class GestorPrestamo {
    private DAOPrestamo daoPrestamo;

    public GestorPrestamo() {
        this.daoPrestamo = new DAOPrestamo();
    }

    public void registrarPrestamo(Prestamo prestamo) throws Exception {
        daoPrestamo.insertar(prestamo);
        System.out.println("Préstamo registrado en BD: " + prestamo.getIdPrestamo());
    }
}