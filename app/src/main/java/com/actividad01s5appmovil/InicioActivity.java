package com.actividad01s5appmovil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

/** Pantalla 4: inicio de la banca después de ingresar (datos ficticios). */
public class InicioActivity extends AppCompatActivity {

    /** Abre el inicio y cierra las pantallas de acceso para que "atrás" no regrese al login. */
    public static void abrir(Activity origen) {
        Intent intent = new Intent(origen, InicioActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        origen.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);
        Pantalla.bordeABordeConCabecera(this, findViewById(R.id.raiz), findViewById(R.id.textoFecha));

        int[] opciones = {R.id.botonQr, R.id.enlaceVerTodos,
                R.id.favorito1, R.id.favorito2, R.id.favorito3};
        for (int id : opciones) {
            findViewById(id).setOnClickListener(Pantalla::aviso);
        }

        BottomNavigationView menu = findViewById(R.id.menuInferior);
        menu.setOnItemSelectedListener(item -> {
            if (item.getItemId() != R.id.menu_inicio) {
                Toast.makeText(this, getString(R.string.mensaje_opcion, item.getTitle()),
                        Toast.LENGTH_SHORT).show();
                return false;
            }
            return true;
        });
    }
}
