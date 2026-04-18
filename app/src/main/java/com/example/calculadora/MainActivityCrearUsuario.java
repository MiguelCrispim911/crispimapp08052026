package com.example.calculadora;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.util.Patterns;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.OutputStreamWriter;

public class MainActivityCrearUsuario extends AppCompatActivity {

    EditText etCedula, etNombre, etApellido, etCorreo, etTelefono, etDireccion, etContrasena;
    RadioGroup rgSexo;
    RadioButton rs31, rs32;
    Button btnGuardar, bListarUsuarios;
    EditText etConfirmarContrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_crear_usuario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etCedula = findViewById(R.id.etCedula);
        etNombre = findViewById(R.id.etNombre);
        etApellido = findViewById(R.id.etApellido);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etDireccion = findViewById(R.id.etDireccion);
        etContrasena = findViewById(R.id.etContrasena);
        rgSexo = findViewById(R.id.rgSexo);
        rs31 = findViewById(R.id.rs31);
        rs32 = findViewById(R.id.rs32);
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena);
    }

    public void guardarUsuario(View view) {

        String cedula = etCedula.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String apellido = etApellido.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String direccion = etDireccion.getText().toString().trim();
        String contrasena = etContrasena.getText().toString().trim();
        String confirmar = etConfirmarContrasena.getText().toString().trim();

        int selectedId = rgSexo.getCheckedRadioButtonId();


        if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty() ||
                correo.isEmpty() || telefono.isEmpty() || direccion.isEmpty() ||
                contrasena.isEmpty() || confirmar.isEmpty() || selectedId == -1) {

            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }


        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "Correo no válido", Toast.LENGTH_SHORT).show();
            return;
        }


        if (contrasena.length() < 8) {
            Toast.makeText(this, "La contraseña debe tener mínimo 8 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }


        if (!contrasena.equals(confirmar)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario u = new Usuario();

        u.setId(Long.parseLong(cedula));
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setCorreo(correo);
        u.setTelefono(telefono);
        u.setDireccion(direccion);
        u.setContrasena(contrasena);


        if (selectedId == R.id.rs31) {
            u.setSexo(true);
        } else {
            u.setSexo(false);
        }


        if (Datos.existeUsuario(u.getId())) {
            Toast.makeText(this, "Usuario ya existe", Toast.LENGTH_SHORT).show();
            return;
        }

        Datos.agregarUsuario(u);
        guardarUsuarioEnArchivo(u);

        Toast.makeText(this, "Usuario creado correctamente", Toast.LENGTH_SHORT).show();

        limpiarCampos();
    }

    public void irAListaUsuarios(View view) {
        Intent intent = new Intent(this, MainActivityListarUsuarios.class);
        startActivity(intent);
    }

    public void volver(View view) {
        finish();
    }

    private void limpiarCampos() {
        etCedula.setText("");
        etNombre.setText("");
        etApellido.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        etDireccion.setText("");
        etContrasena.setText("");
        etConfirmarContrasena.setText("");
        rgSexo.clearCheck();
    }

    public void guardarUsuarioEnArchivo(Usuario u) {
        String nombreArchivo = "usuarios.txt";
        String datos = u.getId() + "|" + u.getNombre() + "|" + u.getApellido() + "|" +
                      u.getCorreo() + "|" + u.getTelefono() + "|" + u.getDireccion() + "|" +
                      u.isSexo() + "\n";

        try {
            OutputStreamWriter osw = new OutputStreamWriter(openFileOutput(nombreArchivo, Context.MODE_APPEND));
            osw.write(datos);
            osw.flush();
            osw.close();
        } catch (Exception e) {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
        }
    }
}
