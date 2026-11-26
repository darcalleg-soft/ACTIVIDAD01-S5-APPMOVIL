package com.actividad01s5appmovil;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/** Pantalla 1: el cliente elige ingresar con contraseña o con huella. */
public class BienvenidaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bienvenida);
        Pantalla.bordeABorde(this, findViewById(R.id.raiz));

        findViewById(R.id.tarjetaContrasena).setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
        // Simulación: la huella da acceso directo a la pantalla de inicio.
        findViewById(R.id.tarjetaHuella).setOnClickListener(v -> InicioActivity.abrir(this));

        findViewById(R.id.enlaceNoSoy).setOnClickListener(Pantalla::aviso);
        findViewById(R.id.tarjetaProductos).setOnClickListener(Pantalla::aviso);
        findViewById(R.id.tarjetaPacificId).setOnClickListener(Pantalla::aviso);
    }
}
