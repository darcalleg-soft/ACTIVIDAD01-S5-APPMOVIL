package com.actividad01s5appmovil;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

/** Pantalla 3: recuperación de contraseña con cédula o pasaporte. */
public class RecuperarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperar);
        Pantalla.bordeABorde(this, findViewById(R.id.raiz));

        TextInputLayout campoCedula = findViewById(R.id.campoCedula);
        findViewById(R.id.botonAtras).setOnClickListener(v -> finish());
        findViewById(R.id.botonContinuar).setOnClickListener(v -> {
            if (!Pantalla.requerido(campoCedula)) return;
            if (Pantalla.texto(campoCedula).length() < 10) {
                campoCedula.setError(getString(R.string.error_cedula));
                return;
            }
            Toast.makeText(this, R.string.mensaje_recuperar, Toast.LENGTH_SHORT).show();
        });
    }
}
