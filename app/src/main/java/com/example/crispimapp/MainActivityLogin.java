package com.example.crispimapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivityLogin extends AppCompatActivity {

    EditText etLoginCedula, etLoginContrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Cargar datos desde archivos al iniciar la app
        Datos.inicializarDatos(this);

        etLoginCedula = findViewById(R.id.etLoginCedula);
        etLoginContrasena = findViewById(R.id.etLoginContrasena);
    }

    public void ingresar(View view) {
        String cedulaStr = etLoginCedula.getText().toString().trim();
        String contrasena = etLoginContrasena.getText().toString().trim();

        if (cedulaStr.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            long cedula = Long.parseLong(cedulaStr);
            boolean loginExitoso = false;

            ArrayList<Usuario> usuarios = Datos.obtenerTodosUsuarios();
            for (Usuario u : usuarios) {
                if (u.getId() == cedula && u.getContrasena().equals(contrasena)) {
                    loginExitoso = true;
                    break;
                }
            }

            if (loginExitoso) {
                Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(this, MainActivityMenuPrincipal.class);
                startActivity(i);
                finish();
            } else {
                Toast.makeText(this, "Cédula o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "La cédula debe ser numérica", Toast.LENGTH_SHORT).show();
        }
    }

    public void volver(View view) {
        finish();
    }
}
