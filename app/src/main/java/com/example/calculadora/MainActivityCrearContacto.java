package com.example.calculadora;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.OutputStreamWriter;

public class MainActivityCrearContacto extends AppCompatActivity {
    EditText edtId, edtNombre, edtApellido, edtDireccion, edtTelefono, edtCorreo;
    RadioGroup radioSexo;
    RadioButton rs1, rs2;
    Button btnIrPasatiempos, btnIrPreferencias, btnGuardarContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_crear_contacto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vistaprincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtId = findViewById(R.id.edtId);
        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);
        radioSexo = findViewById(R.id.radioSexo);
        rs1 = findViewById(R.id.rs1);
        rs2 = findViewById(R.id.rs2);

        btnIrPasatiempos = findViewById(R.id.btnIrPasatiempos);
        btnIrPreferencias = findViewById(R.id.btnIrPreferencias);
        btnGuardarContacto = findViewById(R.id.btnGuardarContacto);
    }

    public void guardar(View v) {
        String idStr = edtId.getText().toString().trim();
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String correo = edtCorreo.getText().toString().trim();
        String telefono = edtTelefono.getText().toString().trim();
        String direccion = edtDireccion.getText().toString().trim();

        if (idStr.isEmpty() || nombre.isEmpty() || apellido.isEmpty() ||
                correo.isEmpty() || telefono.isEmpty() || direccion.isEmpty() ||
                radioSexo.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "Formato de correo inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = Long.parseLong(idStr);

        if (Datos.existeContacto(id)) {
            Toast.makeText(this, "Error: Ya existe un contacto con el ID " + id, Toast.LENGTH_SHORT).show();
            return;
        }

        Contacto c = new Contacto();
        c.setId(id);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setCorreo(correo);
        c.setTelefono(telefono);
        c.setDireccion(direccion);
        c.setSexo(rs1.isChecked());

        Datos.agregarOActualizarContacto(c);

        guardarContactoEnArchivo(c);

        // BLOQUEAR campos y botón de guardar
        setCamposHabilitados(false);
        
        // ACTIVAR BOTONES de navegación extra
        btnIrPasatiempos.setEnabled(true);
        btnIrPreferencias.setEnabled(true);

        Toast.makeText(this, "Datos guardados. Ya puede completar pasatiempos y preferencias.", Toast.LENGTH_LONG).show();
    }

    private void setCamposHabilitados(boolean habilitado) {
        edtId.setEnabled(habilitado);
        edtNombre.setEnabled(habilitado);
        edtApellido.setEnabled(habilitado);
        edtDireccion.setEnabled(habilitado);
        edtTelefono.setEnabled(habilitado);
        edtCorreo.setEnabled(habilitado);
        rs1.setEnabled(habilitado);
        rs2.setEnabled(habilitado);
        btnGuardarContacto.setEnabled(habilitado);
    }

    private void limpiarFormulario() {
        edtId.setText("");
        edtNombre.setText("");
        edtApellido.setText("");
        edtDireccion.setText("");
        edtTelefono.setText("");
        edtCorreo.setText("");
        radioSexo.clearCheck();
        
        // Al limpiar, rehabilitamos los campos y bloqueamos los extras
        setCamposHabilitados(true);
        btnIrPasatiempos.setEnabled(false);
        btnIrPreferencias.setEnabled(false);
    }

    public void irPasatiempos(View v) {
        String idStr = edtId.getText().toString().trim();
        Intent intent = new Intent(this, MainActivityCrearPasatiempo.class);
        intent.putExtra("id_contacto", idStr);
        startActivity(intent);
    }

    public void irPreferencias(View v) {
        String idStr = edtId.getText().toString().trim();
        Intent intent = new Intent(this, MainActivityCrearPreferenciasCul.class);
        intent.putExtra("id_contacto", idStr);
        startActivity(intent);
    }

    public void irBuscar(View v) {
        // Al ir a buscar, limpiamos el formulario para que al volver esté vacío
        limpiarFormulario();
        startActivity(new Intent(this, MainActivityBuscar.class));
    }

    public void volver(View v) {
        finish();
    }

    public void guardarContactoEnArchivo(Contacto c) {
        String nombreArchivo = "contactos.txt";
        String datos = c.getId() + "|" + c.getNombre() + "|" + c.getApellido() + "|" +
                      c.getCorreo() + "|" + c.getTelefono() + "|" + c.getDireccion() + "|" +
                      c.isSexo() + "\n";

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
