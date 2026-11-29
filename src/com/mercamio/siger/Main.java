package com.mercamio.siger;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(
                1,
                "Carlos",
                "Perez",
                "123456789",
                "carlos@mercamio.com",
                "clave123",
                "3001234567",
                "Activo",
                1,
                1
        );

        System.out.println("=== SIGER-MERCAMIO ===");
        System.out.println("Usuario: " + usuario.getNombre() + " " + usuario.getApellido());
        System.out.println("Correo: " + usuario.getCorreo());

        Incidente incidente = new Incidente(
                1,
                new Date(),
                "Seguridad",
                "Incidente de prueba",
                "Sede principal",
                "Pendiente",
                "Alta"
        );

        System.out.println("Incidente: " + incidente.getDescripcion());
        System.out.println("Estado: " + incidente.getEstado());
        System.out.println("Sistema ejecutado correctamente.");
    }
}