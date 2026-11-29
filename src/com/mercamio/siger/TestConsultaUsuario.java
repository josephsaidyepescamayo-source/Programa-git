package com.mercamio.siger;

public class TestConsultaUsuario {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        usuarioDAO.consultarUsuarios();
    }
}