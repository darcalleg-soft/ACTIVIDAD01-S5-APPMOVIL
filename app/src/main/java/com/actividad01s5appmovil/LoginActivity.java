package com.actividad01s5appmovil;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

/**
 * Pantalla de inicio de sesión. Todo el diseño vive en res/layout/activity_login.xml;
 * aquí solo se ajustan las barras del sistema y se valida el formulario de forma local
 * (no existe autenticación real: la actividad tiene fines académicos).
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout campoUsuario;
    private TextInputLayout campoContrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        ajustarBarrasDelSistema();

        campoUsuario = findViewById(R.id.campoUsuario);
        campoContrasena = findViewById(R.id.campoContrasena);

        findViewById(R.id.botonIngresar).setOnClickListener(v -> ingresar());
        campoContrasena.getEditText().setOnEditorActionListener((v, accion, evento) -> {
            if (accion == EditorInfo.IME_ACTION_DONE) {
                ingresar();
                return true;
            }
            return false;
        });

        // Opciones secundarias: solo muestran un aviso de demostración.
        int[] opciones = {R.id.botonHuella, R.id.enlaceOlvide, R.id.enlaceRegistro,
                R.id.botonAyuda, R.id.iconoUbicanos, R.id.iconoContactanos,
                R.id.iconoSeguridad, R.id.iconoServicios};
        for (int id : opciones) {
            findViewById(id).setOnClickListener(this::avisoDemostracion);
        }
    }

    /**
     * Android 15+ dibuja la app de borde a borde. El amarillo de la cabecera se extiende
     * bajo la barra de estado y el contenido deja espacio para la navegación y el teclado.
     */
    private void ajustarBarrasDelSistema() {
        WindowCompat.enableEdgeToEdge(getWindow());
        View raiz = findViewById(R.id.raiz);
        WindowCompat.getInsetsController(getWindow(), raiz).setAppearanceLightStatusBars(true);

        View logo = findViewById(R.id.logo);
        View desplazamiento = findViewById(R.id.desplazamiento);
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) logo.getLayoutParams();
        int margenSuperior = params.topMargin;

        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout()
                    | WindowInsetsCompat.Type.ime());
            params.topMargin = margenSuperior + barras.top;
            logo.setLayoutParams(params);
            desplazamiento.setPadding(barras.left, 0, barras.right, barras.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    private void ingresar() {
        boolean usuarioOk = validarRequerido(campoUsuario);
        boolean claveOk = validarRequerido(campoContrasena);
        if (claveOk && texto(campoContrasena).length() < 6) {
            campoContrasena.setError(getString(R.string.error_contrasena_corta));
            claveOk = false;
        }
        if (usuarioOk && claveOk) {
            Toast.makeText(this, R.string.mensaje_demo, Toast.LENGTH_SHORT).show();
        }
    }

    private void avisoDemostracion(View vista) {
        CharSequence nombre = vista instanceof TextView
                ? ((TextView) vista).getText()
                : vista.getContentDescription();
        Toast.makeText(this, getString(R.string.mensaje_opcion, nombre), Toast.LENGTH_SHORT).show();
    }

    private boolean validarRequerido(TextInputLayout campo) {
        boolean ok = !texto(campo).isEmpty();
        campo.setError(ok ? null : getString(R.string.error_requerido));
        return ok;
    }

    private static String texto(TextInputLayout campo) {
        return campo.getEditText() == null ? "" : campo.getEditText().getText().toString().trim();
    }
}
