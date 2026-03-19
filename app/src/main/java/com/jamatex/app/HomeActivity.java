package com.jamatex.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvUsuarios;
    private UsuarioAdapter adapter;
    private SessionManager sessionManager;
    private TextView tvBienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        sessionManager = new SessionManager(this);
        tvBienvenida = findViewById(R.id.tvBienvenida);
        rvUsuarios = findViewById(R.id.rvUsuarios);

        // Configuramos el RecyclerView (Cómo se deben alinear los elementos)
        rvUsuarios.setLayoutManager(new LinearLayoutManager(this));

        // Ponemos el nombre del usuario en el título
        tvBienvenida.setText("Bienvenido, " + sessionManager.getName());

        // --- LLAMADA A LA API PARA TRAER USUARIOS ---
        obtenerUsuarios();

        // Botón de cerrar sesión
        Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        btnCerrarSesion.setOnClickListener(v -> {
            sessionManager.logout();
            startActivity(new Intent(HomeActivity.this, MainActivity.class));
            finish();
        });

        // --- NUEVO: Botón para ir a la pantalla de Registro ---
        // Asegúrate de que en tu activity_home.xml el botón tenga el id: btnIrARegistro
        Button btnIrARegistro = findViewById(R.id.btnIrARegistro);
        btnIrARegistro.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, RegistroUsuarioActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onContextItemSelected(null);
        super.onResume();
        // Cada vez que regresamos a esta pantalla (ej. al cerrar el registro)
        // llamamos de nuevo a la API para refrescar la lista
        obtenerUsuarios();
    }

    private void obtenerUsuarios() {
        // Obtenemos el token guardado
        String token = sessionManager.getToken();

        // Si tu API necesita el "Bearer ", asegúrate de enviarlo.
        // Si tu interface ApiService ya lo pone, envíalo directo.
        Call<List<Usuario>> call = RetrofitClient.getApiService().getUsuarios(token);

        call.enqueue(new Callback<List<Usuario>>() {
            @Override
            public void onResponse(Call<List<Usuario>> call, Response<List<Usuario>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Usuario> lista = response.body();

                    // Le pasamos la lista al Adaptador y lo conectamos al RecyclerView
                    adapter = new UsuarioAdapter(lista);
                    rvUsuarios.setAdapter(adapter);
                } else {
                    Toast.makeText(HomeActivity.this, "Error al obtener usuarios: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Usuario>> call, Throwable t) {
                Toast.makeText(HomeActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}