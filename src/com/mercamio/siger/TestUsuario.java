package com.mercamio.siger;

public class TestUsuario {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(
                0,
                "Juan",
                "Prueba",
                "1099999999",
                "juan.prueba@mercamio.com",
                "clavePrueba123",
                "3000000001",
                "Activo",
                1,
                1
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        if (usuarioDAO.insertarUsuario(usuario)) {
            System.out.println("Usuario insertado correctamente.");
        } else {
            System.out.println("No fue posible insertar el usuario.");
        }
    }
}