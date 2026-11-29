package com.mercamio.siger;

public class Usuario {

    private int idUsuario;
    private String nombre;
    private String apellido;
    private String documento;
    private String correo;
    private String contrasenaHash;
    private String telefono;
    private String estado;
    private int idRol;
    private int idSede;

    public Usuario(int idUsuario, String nombre, String apellido,
                  String documento, String correo, String contrasenaHash,
                  String telefono, String estado, int idRol, int idSede) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.correo = correo;
        this.contrasenaHash = contrasenaHash;
        this.telefono = telefono;
        this.estado = estado;
        this.idRol = idRol;
        this.idSede = idSede;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEstado() {
        return estado;
    }

    public int getIdRol() {
        return idRol;
    }

    public int getIdSede() {
        return idSede;
    }
}