package com.example.crispimapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivityListarUsuarios extends AppCompatActivity {

    TextView tvUsuariosListados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_listar_usuarios);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvUsuariosListados = findViewById(R.id.tvUsuariosListados);
        listarUsuarios();
    }

    private void listarUsuarios() {
        StringBuilder sb = new StringBuilder();
        ArrayList<Usuario> usuarios = Datos.obtenerTodosUsuarios();

        for (Usuario u : usuarios) {
            sb.append("Cédula: ").append(u.getId()).append("\n");
            sb.append("Nombre: ").append(u.getNombre()).append(" ").append(u.getApellido()).append("\n");
            sb.append("Correo: ").append(u.getCorreo()).append("\n");
            sb.append("Teléfono: ").append(u.getTelefono()).append("\n");
            sb.append("Dirección: ").append(u.getDireccion()).append("\n");
            sb.append("Sexo: ").append(u.isSexo() ? "Masculino" : "Femenino").append("\n");
            sb.append("-----------------------------\n");
        }

        if (usuarios.isEmpty()) {
            tvUsuariosListados.setText("No hay usuarios registrados.");
        } else {
            tvUsuariosListados.setText(sb.toString());
        }
    }

    public void volver(View view) {
        finish();
    }
}
