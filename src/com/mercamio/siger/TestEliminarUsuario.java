

package com.mercamio.siger;

public class TestEliminarUsuario {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        int idUsuario = 1;

        boolean eliminado = usuarioDAO.eliminarUsuario(idUsuario);

        if (eliminado) {
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("No fue posible eliminar el usuario.");
        }
    }
}
