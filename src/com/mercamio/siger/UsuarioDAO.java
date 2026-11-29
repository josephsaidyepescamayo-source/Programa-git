
package com.mercamio.siger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    // Metodo para insertar usuarios
    public boolean insertarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario "
                + "(nombre, apellido, documento, correo, contraseña, telefono, estado, id_rol, id_sede) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

                pstmt.setString(1, usuario.getNombre());
                pstmt.setString(2, usuario.getApellido());
                pstmt.setString(3, usuario.getDocumento());
                pstmt.setString(4, usuario.getCorreo());
                pstmt.setString(5, usuario.getContrasenaHash());
                pstmt.setString(6, usuario.getTelefono());
                pstmt.setString(7, usuario.getEstado());
                pstmt.setInt(8, usuario.getIdRol());
                pstmt.setInt(9, usuario.getIdSede());

                return pstmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    // Metodo para consultar usuarios
    public void consultarUsuarios() {

        String sql = "SELECT id_usuario, nombre, apellido, documento, "
                + "correo, telefono, estado, id_rol, id_sede FROM usuario";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql);
                 ResultSet resultado = pstmt.executeQuery()) {

                System.out.println("\n=== LISTADO DE USUARIOS ===");

                while (resultado.next()) {

                    System.out.println("ID: " + resultado.getInt("id_usuario"));
                    System.out.println("Nombre: " + resultado.getString("nombre"));
                    System.out.println("Apellido: " + resultado.getString("apellido"));
                    System.out.println("Documento: " + resultado.getString("documento"));
                    System.out.println("Correo: " + resultado.getString("correo"));
                    System.out.println("Telefono: " + resultado.getString("telefono"));
                    System.out.println("Estado: " + resultado.getString("estado"));
                    System.out.println("Rol: " + resultado.getInt("id_rol"));
                    System.out.println("Sede: " + resultado.getInt("id_sede"));
                    System.out.println("----------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios: " + e.getMessage());
        }
    }

    // Metodo para actualizar usuarios
    public boolean actualizarUsuario(Usuario usuario) {

        String sql = "UPDATE usuario SET nombre = ?, apellido = ?, "
                + "correo = ?, telefono = ?, estado = ?, "
                + "id_rol = ?, id_sede = ? WHERE id_usuario = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

                pstmt.setString(1, usuario.getNombre());
                pstmt.setString(2, usuario.getApellido());
                pstmt.setString(3, usuario.getCorreo());
                pstmt.setString(4, usuario.getTelefono());
                pstmt.setString(5, usuario.getEstado());
                pstmt.setInt(6, usuario.getIdRol());
                pstmt.setInt(7, usuario.getIdSede());
                pstmt.setInt(8, usuario.getIdUsuario());

                return pstmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    // Metodo para eliminar usuarios
    public boolean eliminarUsuario(int idUsuario) {

        String sql = "DELETE FROM usuario WHERE id_usuario = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {

                pstmt.setInt(1, idUsuario);

                return pstmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
}
