package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.usuario.Usuario;
import cr.ac.ucenfotec.bl.entities.usuario.DAOUsuario;
import java.util.ArrayList;

public class GestorUsuario {
    private DAOUsuario daoUsuario;

    public GestorUsuario() {
        this.daoUsuario = new DAOUsuario();
    }

    public int registrarUsuario(String nombre) throws Exception {
        Usuario usuario = new Usuario(nombre);
        int idGenerado = daoUsuario.insertar(usuario);
        System.out.println("Usuario registrado en BD con ID: " + idGenerado);
        return idGenerado;
    }

    public Usuario buscarUsuario(int id) throws Exception {
        return daoUsuario.buscarPorId(id);
    }

    public ArrayList<Usuario> obtenerTodosUsuarios() throws Exception {
        return daoUsuario.listarTodos();
    }

    public void actualizarPrestamosActivos(int idUsuario, int prestamosActivos) throws Exception {
        daoUsuario.actualizarPrestamosActivos(idUsuario, prestamosActivos);
    }
}