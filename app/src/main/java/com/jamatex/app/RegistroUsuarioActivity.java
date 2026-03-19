package com.jamatex.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Estos son los imports vitales para Retrofit
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistroUsuarioActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etPassword, etRol;
    private Button btnGuardarUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asegúrate de que este nombre coincida con tu XML
        setContentView(R.layout.activity_registro_usuario);

        // Enlazamos con el XML
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        etRol = findViewById(R.id.etRol);
        btnGuardarUsuario = findViewById(R.id.btnGuardarUsuario);

        btnGuardarUsuario.setOnClickListener(v -> validarYRegistrar());
    }

    private void validarYRegistrar() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String rol = etRol.getText().toString().trim();

        if (nombre.isEmpty() || correo.isEmpty() || password.isEmpty() || rol.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Creamos el objeto (AQUÍ usamos el modelo del Paso 1)
        CrearUsuarioRequest nuevoUsuario = new CrearUsuarioRequest(nombre, correo, password, rol);

        // 2. Token
        SessionManager sessionManager = new SessionManager(this);
        String token = "Bearer " + sessionManager.getToken();

        // 3. Llamada
        Call<Void> call = RetrofitClient.getApiService().crearUsuario(token, nuevoUsuario);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegistroUsuarioActivity.this, "Usuario Creado", Toast.LENGTH_SHORT).show();
                    finish(); // Regresa a la lista
                } else {
                    Toast.makeText(RegistroUsuarioActivity.this, "Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(RegistroUsuarioActivity.this, "Error de red", Toast.LENGTH_SHORT).show();
            }
        });
    }
}