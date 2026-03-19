package com.jamatex.app;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE; // <-- Verifica que este import esté
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    @POST("/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("/usuarios")
    Call<List<Usuario>> getUsuarios(@Header("Authorization") String token);

    // ELIMINAR (D del CRUD)
    // Cambiamos a @DELETE y quitamos "/desactivar"
    @DELETE("/usuarios/{id}")
    Call<Void> eliminarUsuario(
            @Header("Authorization") String token,
            @Path("id") int idUsuario
    );

    @PUT("/usuarios/{id}")
    Call<Void> cambiarEstadoUsuario(
            @Header("Authorization") String token,
            @Path("id") int idUsuario,
            @Body EstadoRequest nuevoEstado
    );

    // Dentro de tu interface ApiService
    @POST("usuarios")
    Call<Void> crearUsuario(
            @Header("Authorization") String token,
            @Body CrearUsuarioRequest nuevoUsuario
    );
}