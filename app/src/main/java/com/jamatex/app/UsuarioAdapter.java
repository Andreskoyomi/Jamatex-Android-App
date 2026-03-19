package com.jamatex.app;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    private List<Usuario> listaUsuarios;

    public UsuarioAdapter(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el diseño de la tarjeta (item_usuario.xml)
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = listaUsuarios.get(position);

        holder.txtNombre.setText(usuario.getNombre());
        holder.txtCorreo.setText(usuario.getCorreo());
        holder.txtRol.setText("Rol: " + usuario.getRol());

        // Lógica visual basada en el estado del usuario
        if (usuario.getEstado() == 0) {
            // SI ESTÁ INACTIVO (0) -> MOSTRAR BOTÓN PARA ACTIVAR
            holder.txtNombre.setTextColor(Color.GRAY);
            holder.btnDesactivar.setText("Activar");
            holder.btnDesactivar.setBackgroundColor(Color.parseColor("#4CAF50")); // Verde

            holder.btnDesactivar.setOnClickListener(v -> {
                // AQUÍ: Debe enviar un 1 para que el servidor lo active
                cambiarEstadoEnServidor(usuario, 1, v, holder);
            });
        } else {
            // SI ESTÁ ACTIVO (1) -> MOSTRAR BOTÓN PARA DESACTIVAR
            holder.txtNombre.setTextColor(Color.BLACK);
            holder.btnDesactivar.setText("Desactivar");
            holder.btnDesactivar.setBackgroundColor(Color.parseColor("#FF5252")); // Rojo

            holder.btnDesactivar.setOnClickListener(v -> {
                // AQUÍ: Debe enviar un 0 para que el servidor lo desactive
                cambiarEstadoEnServidor(usuario, 0, v, holder);
            });
        }
    }

    private void cambiarEstadoEnServidor(Usuario usuario, int nuevoEstado, View vista, UsuarioViewHolder holder) {
        SessionManager sessionManager = new SessionManager(vista.getContext());
        String token = "Bearer " + sessionManager.getToken();

        // Usamos el molde pequeño para enviar solo el estado
        EstadoRequest request = new EstadoRequest(nuevoEstado);

        // Llamada al ApiService (Asegúrate de que el nombre coincida con tu ApiService.java)
        Call<Void> call = RetrofitClient.getApiService().cambiarEstadoUsuario(token, usuario.getId_usuario(), request);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    // Si enviamos 1, el mensaje es "Activado", si enviamos 0 es "Desactivado"
                    String mensaje = (nuevoEstado == 1) ? "Usuario Activado" : "Usuario Desactivado";
                    Toast.makeText(vista.getContext(), mensaje, Toast.LENGTH_SHORT).show();

                    // Y actualizamos el objeto para que la app lo sepa
                    usuario.setEstado(nuevoEstado);

                    // Cambio visual inmediato
                    if (nuevoEstado == 1) {
                        holder.txtNombre.setTextColor(Color.BLACK);
                        holder.btnDesactivar.setText("Desactivar");
                        holder.btnDesactivar.setBackgroundColor(Color.parseColor("#FF5252"));
                    } else {
                        holder.txtNombre.setTextColor(Color.GRAY);
                        holder.btnDesactivar.setText("Activar");
                        holder.btnDesactivar.setBackgroundColor(Color.parseColor("#4CAF50"));
                    }
                } else {
                    Toast.makeText(vista.getContext(), "Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(vista.getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }

    // Clase interna para mapear los elementos del XML
    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtCorreo, txtRol;
        Button btnDesactivar;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreUsuario);
            txtCorreo = itemView.findViewById(R.id.txtCorreoUsuario);
            txtRol = itemView.findViewById(R.id.txtRolUsuario);
            btnDesactivar = itemView.findViewById(R.id.btnDesactivar);
        }
    }
}