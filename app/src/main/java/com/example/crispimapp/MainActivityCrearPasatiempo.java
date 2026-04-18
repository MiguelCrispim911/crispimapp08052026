package com.example.crispimapp;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivityCrearPasatiempo extends AppCompatActivity {
    CheckBox cjuegos, cseries, credes, cdeporte, ccine, cmusica, clectura, cdibujo, cviajar, cestudiar;
    long idContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_crear_pasatiempo);

        // Inicializar Datos si no está inicializado
        Datos.inicializarDatos(this);

        String idStr = getIntent().getStringExtra("id_contacto");
        if (idStr != null) {
            idContacto = Long.parseLong(idStr);
        }

        cjuegos = findViewById(R.id.cjuegos);
        cseries = findViewById(R.id.cseries);
        credes = findViewById(R.id.credes);
        cdeporte = findViewById(R.id.cdeporte);
        ccine = findViewById(R.id.ccine);
        cmusica = findViewById(R.id.cmusica);
        clectura = findViewById(R.id.clectura);
        cdibujo = findViewById(R.id.cdibujo);
        cviajar = findViewById(R.id.cviajar);
        cestudiar = findViewById(R.id.cestudiar);

        // Cargar si ya existe
        Pasatiempo p = Datos.buscarPasatiempo(idContacto);
        if (p != null) {
            cjuegos.setChecked(p.isJuegos());
            cseries.setChecked(p.isSeries());
            credes.setChecked(p.isRedes());
            cdeporte.setChecked(p.isDeporte());
            ccine.setChecked(p.isCine());
            cmusica.setChecked(p.isMusica());
            clectura.setChecked(p.isLeer());
            cdibujo.setChecked(p.isDibujar());
            cviajar.setChecked(p.isViajar());
            cestudiar.setChecked(p.isEstudiar());
        }
    }

    public void guardarPasatiempo(View v) {
        Pasatiempo p = new Pasatiempo();
        p.setId(idContacto);
        p.setJuegos(cjuegos.isChecked());
        p.setSeries(cseries.isChecked());
        p.setRedes(credes.isChecked());
        p.setDeporte(cdeporte.isChecked());
        p.setCine(ccine.isChecked());
        p.setMusica(cmusica.isChecked());
        p.setLeer(clectura.isChecked());
        p.setDibujar(cdibujo.isChecked());
        p.setViajar(cviajar.isChecked());
        p.setEstudiar(cestudiar.isChecked());

        Datos.agregarOActualizarPasatiempo(p);
        Toast.makeText(this, "Pasatiempos guardados", Toast.LENGTH_SHORT).show();
        finish();
    }
}
