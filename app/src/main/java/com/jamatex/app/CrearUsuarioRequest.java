package com.jamatex.app;

public class CrearUsuarioRequest {
    private String nombre;
    private String correo;
    private String contrasena; // Así lo espera tu backend
    private String rol;

    public CrearUsuarioRequest(String nombre, String correo, String contrasena, String rol) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }
}