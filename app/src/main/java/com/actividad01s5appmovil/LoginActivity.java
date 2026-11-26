package com.actividad01s5appmovil;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

/** Pantalla 2: ingreso con contraseña (validación local, sin autenticación real). */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout campoContrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        Pantalla.bordeABorde(this, findViewById(R.id.raiz));

        campoContrasena = findViewById(R.id.campoContrasena);
        campoContrasena.getEditText().setOnEditorActionListener((v, accion, evento) -> {
            if (accion == EditorInfo.IME_ACTION_DONE) {
                iniciarSesion();
                return true;
            }
            return false;
        });

        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());
        findViewById(R.id.botonIniciarSesion).setOnClickListener(v -> iniciarSesion());
        findViewById(R.id.enlaceOlvide).setOnClickListener(v ->
                startActivity(new Intent(this, RecuperarActivity.class)));

        findViewById(R.id.enlaceNoSoy).setOnClickListener(Pantalla::aviso);
        findViewById(R.id.tarjetaProductos).setOnClickListener(Pantalla::aviso);
        findViewById(R.id.tarjetaPacificId).setOnClickListener(Pantalla::aviso);
    }

    private void iniciarSesion() {
        if (Pantalla.requerido(campoContrasena)) {
            InicioActivity.abrir(this);
        }
    }
}
