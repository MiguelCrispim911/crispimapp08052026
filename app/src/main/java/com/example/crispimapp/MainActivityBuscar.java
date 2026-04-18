package com.example.crispimapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivityBuscar extends AppCompatActivity {

    EditText edtBuscarId2, edtId2, edtNombre2, edtApellido2, edtDireccion2, edtTelefono2, edtCorreo2;
    RadioButton rs21, rs22;
    RadioGroup radioSexo2;
    CheckBox cjuegos2, cseries2, credes2, cdeporte2, ccine2, cmusica2, clectura2, cdibujo2, cviajar2, cestudiar2;

    CheckBox ccomida_espanola2, ccomida_japonesa2, ccomidavenezolana2, ccomida_arabe2, ccomida_rapida2, ccomida_saludable2,ccomida_italiana2, ccomida_colombiana2, ccomida_peruana2, ccomida_china2;

    Button bguardar2, bvolver3, beditar2, bbuscar2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_buscar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vistaprincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            habilitarEdicion(false);
            return insets;
        });

        edtBuscarId2 = findViewById(R.id.edtBuscarId2);
        edtId2 = findViewById(R.id.edtId2);
        edtNombre2 = findViewById(R.id.edtNombre2);
        edtApellido2 = findViewById(R.id.edtApellido2);
        edtDireccion2 = findViewById(R.id.edtDireccion2);
        edtTelefono2 = findViewById(R.id.edtTelefono2);
        edtCorreo2 = findViewById(R.id.edtCorreo2);

        bguardar2 = findViewById(R.id.bguardar2);
        rs21 = findViewById(R.id.rs21);
        rs22 = findViewById(R.id.rs22);
        radioSexo2 = findViewById(R.id.radioSexo2);
        cjuegos2 = findViewById(R.id.cjuegos2);
        cseries2 = findViewById(R.id.cseries2);
        credes2 = findViewById(R.id.credes2);
        cdeporte2 = findViewById(R.id.cdeporte2);
        ccine2 = findViewById(R.id.ccine2);
        cmusica2 = findViewById(R.id.cmusica2);
        clectura2 = findViewById(R.id.clectura2);
        cdibujo2 = findViewById(R.id.cdibujo2);
        cviajar2 = findViewById(R.id.cviajar2);
        cestudiar2 = findViewById(R.id.cestudiar2);

        ccomida_espanola2 = findViewById(R.id.ccomida_espanola2);
        ccomida_japonesa2 = findViewById(R.id.ccomida_japonesa2);
        ccomidavenezolana2 = findViewById(R.id.ccomidavenezolana2);
        ccomida_arabe2 = findViewById(R.id.ccomida_arabe2);
        ccomida_rapida2 = findViewById(R.id.ccomida_rapida2);
        ccomida_saludable2 = findViewById(R.id.ccomida_saludable2);
        ccomida_italiana2 = findViewById(R.id.ccomida_italiana2);
        ccomida_colombiana2 = findViewById(R.id.ccomida_colombiana2);
        ccomida_peruana2 = findViewById(R.id.ccomida_peruana2);
        ccomida_china2 = findViewById(R.id.ccomida_china2);

        // Inicializar Datos DESPUÉS de inicializar todos los componentes
        Datos.inicializarDatos(this);
    }

    public void buscarContacto(View v) {
        String idText = edtBuscarId2.getText().toString().trim();
        if (idText.isEmpty()) {
            Toast.makeText(this, "Ingrese un ID", Toast.LENGTH_SHORT).show();
            return;
        }

        long id;
        try {
            id = Long.parseLong(idText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Buscar en los tres ArrayLists
        Contacto c = Datos.buscarContacto(id);
        Pasatiempo p = Datos.buscarPasatiempo(id);
        PreferenciasCul pr = Datos.buscarPreferencias(id);

        if (c == null) {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
            return;
        }

        // Mostrar info del usuario
        edtId2.setText(String.valueOf(c.getId()));
        edtNombre2.setText(c.getNombre());
        edtApellido2.setText(c.getApellido());
        edtDireccion2.setText(c.getDireccion());
        edtTelefono2.setText(c.getTelefono());
        edtCorreo2.setText(c.getCorreo());

        if (c.isSexo()) {
            rs21.setChecked(true);
            rs22.setChecked(false);
        } else {
            rs21.setChecked(false);
            rs22.setChecked(true);
        }

        // Pasatiempos
        if (p != null) {
            cmusica2.setChecked(p.isMusica());
            ccine2.setChecked(p.isCine());
            cdeporte2.setChecked(p.isDeporte());
            credes2.setChecked(p.isRedes());
            cseries2.setChecked(p.isSeries());
            cjuegos2.setChecked(p.isJuegos());
            cdibujo2.setChecked(p.isDibujar());
            clectura2.setChecked(p.isLeer());
            cviajar2.setChecked(p.isViajar());
            cestudiar2.setChecked(p.isEstudiar());

        } else {
            cmusica2.setChecked(false);
            ccine2.setChecked(false);
            cdeporte2.setChecked(false);
            credes2.setChecked(false);
            cseries2.setChecked(false);
            cjuegos2.setChecked(false);
            cdibujo2.setChecked(false);
            clectura2.setChecked(false);
            cviajar2.setChecked(false);
            cestudiar2.setChecked(false);
        }

        // Preferencias culinarias
        if (pr != null) {
            ccomida_arabe2.setChecked(pr.isComidaArabe());
            ccomida_japonesa2.setChecked(pr.isComidaJaponesa());
            ccomida_espanola2.setChecked(pr.isComidaEspanola());
            ccomida_italiana2.setChecked(pr.isComidaItaliana());
            ccomida_rapida2.setChecked(pr.isComidaRapida());
            ccomida_saludable2.setChecked(pr.isComidaSaludable());
            ccomida_china2.setChecked(pr.isComidaChina());
            ccomida_peruana2.setChecked(pr.isComidaPeruana());
            ccomida_colombiana2.setChecked(pr.isComidaColombiana());
            ccomidavenezolana2.setChecked(pr.isComidaVenezolana());
        } else {
            ccomida_arabe2.setChecked(false);
            ccomida_japonesa2.setChecked(false);
            ccomida_espanola2.setChecked(false);
            ccomida_italiana2.setChecked(false);
            ccomida_rapida2.setChecked(false);
            ccomida_saludable2.setChecked(false);
            ccomida_china2.setChecked(false);
            ccomida_peruana2.setChecked(false);
            ccomida_colombiana2.setChecked(false);
            ccomidavenezolana2.setChecked(false);
        }
        habilitarEdicion(false);
    }

    public void volver(View v) {
        finish();
    }

    public void habilitarEdicion(boolean estado){
        edtId2.setEnabled(false);

        edtNombre2.setEnabled(estado);
        edtApellido2.setEnabled(estado);
        edtDireccion2.setEnabled(estado);
        edtTelefono2.setEnabled(estado);
        edtCorreo2.setEnabled(estado);

        rs21.setEnabled(estado);
        rs22.setEnabled(estado);

        cmusica2.setEnabled(estado);
        ccine2.setEnabled(estado);
        cdeporte2.setEnabled(estado);
        credes2.setEnabled(estado);
        cseries2.setEnabled(estado);
        cjuegos2.setEnabled(estado);
        cdibujo2.setEnabled(estado);
        clectura2.setEnabled(estado);
        cviajar2.setEnabled(estado);
        cestudiar2.setEnabled(estado);

        ccomida_arabe2.setEnabled(estado);
        ccomida_japonesa2.setEnabled(estado);
        ccomida_espanola2.setEnabled(estado);
        ccomida_italiana2.setEnabled(estado);
        ccomida_rapida2.setEnabled(estado);
        ccomida_saludable2.setEnabled(estado);
        ccomida_china2.setEnabled(estado);
        ccomida_peruana2.setEnabled(estado);
        ccomida_colombiana2.setEnabled(estado);
        ccomidavenezolana2.setEnabled(estado);

        bguardar2.setEnabled(estado);
    }

    public void editar(View v){
        habilitarEdicion(true);
    }

    public void guardar2(View v){

        String idText = edtId2.getText().toString().trim();

        if(idText.isEmpty()){
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = Long.parseLong(idText);

        String nombre = edtNombre2.getText().toString().trim();
        String apellido = edtApellido2.getText().toString().trim();
        String direccion = edtDireccion2.getText().toString().trim();
        String telefono = edtTelefono2.getText().toString().trim();
        String correo = edtCorreo2.getText().toString().trim();

        if(nombre.isEmpty() || apellido.isEmpty() || direccion.isEmpty()
                || telefono.isEmpty() || correo.isEmpty()){
            Toast.makeText(this, "Campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean sexo = rs21.isChecked();

        // Guardar Contacto
        Contacto c = Datos.buscarContacto(id);
        if(c != null){
            c.setNombre(nombre);
            c.setApellido(apellido);
            c.setDireccion(direccion);
            c.setTelefono(telefono);
            c.setCorreo(correo);
            c.setSexo(sexo);
            Datos.agregarOActualizarContacto(c); // Guardar en archivo
        }

        // Guardar Pasatiempo
        Pasatiempo p = Datos.buscarPasatiempo(id);
        if(p != null){
            p.setMusica(cmusica2.isChecked());
            p.setCine(ccine2.isChecked());
            p.setDeporte(cdeporte2.isChecked());
            p.setRedes(credes2.isChecked());
            p.setSeries(cseries2.isChecked());
            p.setJuegos(cjuegos2.isChecked());
            p.setDibujar(cdibujo2.isChecked());
            p.setLeer(clectura2.isChecked());
            p.setViajar(cviajar2.isChecked());
            p.setEstudiar(cestudiar2.isChecked());
            Datos.agregarOActualizarPasatiempo(p); // Guardar en archivo
        }

        // Guardar Preferencias
        PreferenciasCul pr = Datos.buscarPreferencias(id);
        if(pr != null){
            pr.setComidaArabe(ccomida_arabe2.isChecked());
            pr.setComidaJaponesa(ccomida_japonesa2.isChecked());
            pr.setComidaEspanola(ccomida_espanola2.isChecked());
            pr.setComidaItaliana(ccomida_italiana2.isChecked());
            pr.setComidaRapida(ccomida_rapida2.isChecked());
            pr.setComidaSaludable(ccomida_saludable2.isChecked());
            pr.setComidaChina(ccomida_china2.isChecked());
            pr.setComidaPeruana(ccomida_peruana2.isChecked());
            pr.setComidaColombiana(ccomida_colombiana2.isChecked());
            pr.setComidaVenezolana(ccomidavenezolana2.isChecked());
            Datos.agregarOActualizarPreferencia(pr); // Guardar en archivo
        }

        Toast.makeText(this, "Usuario actualizado", Toast.LENGTH_SHORT).show();

        habilitarEdicion(false);
    }

}
