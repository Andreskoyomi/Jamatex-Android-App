package com.jamatex.app;

public class LoginResponse {
    private String mensaje;
    private String token;
    private UsuarioData usuario; // Debe llamarse "usuario" como en tu res.json

    public class UsuarioData {
        private int id;
        private String nombre;
        private String correo;
        private String rol;

        // Getters
        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public String getCorreo() { return correo; }
        public String getRol() { return rol; }
    }

    // Getters principales
    public String getMensaje() { return mensaje; }
    public String getToken() { return token; }
    public UsuarioData getUsuario() { return usuario; }
}