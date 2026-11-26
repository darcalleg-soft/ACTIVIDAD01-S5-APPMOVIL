package com.actividad01s5appmovil;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

/**
 * Utilidades compartidas por todas las pantallas. El diseño vive por completo en los XML;
 * aquí solo se ajustan las barras del sistema (Android 15+ dibuja de borde a borde).
 */
public final class Pantalla {

    private static final int BARRAS = WindowInsetsCompat.Type.systemBars()
            | WindowInsetsCompat.Type.displayCutout()
            | WindowInsetsCompat.Type.ime();

    private Pantalla() {
    }

    /** Pantallas blancas: el contenido deja espacio a la barra de estado, navegación y teclado. */
    public static void bordeABorde(Activity activity, View raiz) {
        WindowCompat.enableEdgeToEdge(activity.getWindow());
        WindowCompat.getInsetsController(activity.getWindow(), raiz).setAppearanceLightStatusBars(true);
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets b = insets.getInsets(BARRAS);
            v.setPadding(b.left, b.top, b.right, b.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /**
     * Pantalla con cabecera de color: el fondo azul sube bajo la barra de estado y solo se
     * baja el primer texto. El menú inferior gestiona por sí mismo la barra de navegación.
     */
    public static void bordeABordeConCabecera(Activity activity, View raiz, View primerElemento) {
        WindowCompat.enableEdgeToEdge(activity.getWindow());
        WindowCompat.getInsetsController(activity.getWindow(), raiz).setAppearanceLightStatusBars(false);
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) primerElemento.getLayoutParams();
        int margenOriginal = params.topMargin;
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets b = insets.getInsets(BARRAS);
            params.topMargin = margenOriginal + b.top;
            primerElemento.setLayoutParams(params);
            v.setPadding(b.left, 0, b.right, 0);
            return insets;
        });
    }

    /** Muestra un aviso para las opciones que no forman parte de la actividad. */
    public static void aviso(View vista) {
        CharSequence nombre = vista instanceof TextView
                ? ((TextView) vista).getText()
                : vista.getContentDescription();
        String texto = vista.getContext().getString(R.string.mensaje_opcion,
                String.valueOf(nombre).replace('\n', ' '));
        Toast.makeText(vista.getContext(), texto, Toast.LENGTH_SHORT).show();
    }

    public static String texto(TextInputLayout campo) {
        return campo.getEditText() == null ? "" : campo.getEditText().getText().toString().trim();
    }

    /** Muestra el error si el campo está vacío. Devuelve true si tiene texto. */
    public static boolean requerido(TextInputLayout campo) {
        boolean ok = !texto(campo).isEmpty();
        campo.setError(ok ? null : campo.getContext().getString(R.string.error_requerido));
        return ok;
    }
}
