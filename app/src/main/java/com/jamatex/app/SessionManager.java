package com.jamatex.app;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    // 1. LAS LLAVES (Van arriba del todo)
    private static final String PREF_NAME = "JamatexSession";
    private static final String KEY_TOKEN = "user_token";
    private static final String KEY_ROLE = "user_role"; // <-- Nueva
    private static final String KEY_NAME = "user_name"; // <-- Nueva

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    // 2. EL CONSTRUCTOR
    public SessionManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    // 3. LOS MÉTODOS (Las funciones de la caja de herramientas)

    // Este reemplaza al anterior 'saveToken' para guardar TODO de una vez
    public void saveSession(String token, String role, String name) {
        editor.putString(KEY_TOKEN, token);
        editor.putString(KEY_ROLE, role);
        editor.putString(KEY_NAME, name);
        editor.apply();
    }

    public String getToken() {
        return sharedPreferences.getString(KEY_TOKEN, null);
    }

    public String getRole() {
        return sharedPreferences.getString(KEY_ROLE, null);
    }

    public String getName() {
        return sharedPreferences.getString(KEY_NAME, null);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}