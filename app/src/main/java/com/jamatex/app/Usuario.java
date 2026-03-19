package com.jamatex.app;

public class Usuario {
    // Usamos exactamente los mismos nombres de tu base de datos
    private int id_usuario;
    private String nombre;
    private String correo;
    private String rol;
    private int estado; // 1 para activo, 0 para desactivado (tu borrado lógico)

    // Getters: Son necesarios para que el "Adaptador" pueda leer los datos
    public int getId_usuario() { return id_usuario; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getRol() { return rol; }
    public int getEstado() { return estado; }
    public void setEstado(int estado) {
        this.estado = estado;
    }
}