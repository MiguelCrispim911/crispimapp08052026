package com.example.crispimapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityBuscarUsuario extends AppCompatActivity {

    EditText etBuscarIdUsuario, etCedulaU, etNombreU, etApellidoU, etCorreoU, etTelefonoU, etDireccionU;
    RadioButton rbMasculinoU, rbFemeninoU;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_buscar_usuario);

        etBuscarIdUsuario = findViewById(R.id.etBuscarIdUsuario);
        etCedulaU = findViewById(R.id.etCedulaU);
        etNombreU = findViewById(R.id.etNombreU);
        etApellidoU = findViewById(R.id.etApellidoU);
        etCorreoU = findViewById(R.id.etCorreoU);
        etTelefonoU = findViewById(R.id.etTelefonoU);
        etDireccionU = findViewById(R.id.etDireccionU);
        rbMasculinoU = findViewById(R.id.rbMasculinoU);
        rbFemeninoU = findViewById(R.id.rbFemeninoU);

        Datos.inicializarDatos(this);
    }

    public void buscarUsuario(View v) {
        String idText = etBuscarIdUsuario.getText().toString().trim();
        if (idText.isEmpty()) {
            Toast.makeText(this, "Ingrese una cédula para buscar", Toast.LENGTH_SHORT).show();
            return;
        }

        long id;
        try {
            id = Long.parseLong(idText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Busca directamente en el caché de Datos
        Usuario u = Datos.buscarUsuario(id);

        if (u != null) {
            etCedulaU.setText(String.valueOf(u.getId()));
            etNombreU.setText(u.getNombre());
            etApellidoU.setText(u.getApellido());
            etCorreoU.setText(u.getCorreo());
            etTelefonoU.setText(u.getTelefono());
            etDireccionU.setText(u.getDireccion());

            if (u.isSexo()) {
                rbMasculinoU.setChecked(true);
            } else {
                rbFemeninoU.setChecked(true);
            }
        } else {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        etCedulaU.setText("");
        etNombreU.setText("");
        etApellidoU.setText("");
        etCorreoU.setText("");
        etTelefonoU.setText("");
        etDireccionU.setText("");
        rbMasculinoU.setChecked(false);
        rbFemeninoU.setChecked(false);
    }

    public void volver(View v) {
        finish();
    }
}
