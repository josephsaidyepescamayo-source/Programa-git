package com.mercamio.siger;

import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Connection conexion = Conexion.conectar();

        if (conexion != null) {
            System.out.println("SIGER-Mercamio esta conectado a la base de datos.");

            try {
                conexion.close();
                System.out.println("Conexion cerrada correctamente.");
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion.");
            }
        } else {
            System.out.println("No fue posible establecer la conexion.");
        }
    }
}