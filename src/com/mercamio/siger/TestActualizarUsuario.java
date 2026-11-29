package com.mercamio.siger;

public class TestActualizarUsuario {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(
                1,
                "Juan",
                "Prueba Actualizada",
                "1099999999",
                "juan.prueba@mercamio.com",
                "clavePrueba123",
                "3000000001",
                "Activo",
                1,
                1
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        if (usuarioDAO.actualizarUsuario(usuario)) {
            System.out.println("Usuario actualizado correctamente.");
        } else {
            System.out.println("No fue posible actualizar el usuario.");
        }
    }
}