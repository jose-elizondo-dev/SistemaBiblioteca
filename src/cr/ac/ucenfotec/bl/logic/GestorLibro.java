package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.libro.Libro;
import cr.ac.ucenfotec.bl.entities.libro.DAOLibro;
import java.util.ArrayList;

public class GestorLibro {
    private DAOLibro daoLibro;

    public GestorLibro() {
        this.daoLibro = new DAOLibro();
    }

    public int registrarLibro(String titulo, String autor) throws Exception {
        Libro libro = new Libro(titulo, autor);
        int idGenerado = daoLibro.insertar(libro);
        System.out.println("Libro registrado en BD con ID: " + idGenerado);
        return idGenerado;
    }

    public ArrayList<Libro> obtenerCatalogoCompleto() throws Exception {
        return daoLibro.listarTodos();
    }

    public void actualizarEstadoLibro(int idLibro, boolean disponible) throws Exception {
        daoLibro.actualizarDisponibilidad(idLibro, disponible);
    }

    public Libro buscarLibro(int idLibro) throws Exception {
        return daoLibro.buscarPorId(idLibro);
    }
}