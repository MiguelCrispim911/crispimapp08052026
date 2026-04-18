package com.example.calculadora;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.OutputStreamWriter;

public class MainActivityCrearPasatiempo extends AppCompatActivity {
    CheckBox cjuegos, cseries, credes, cdeporte, ccine, cmusica, clectura, cdibujo, cviajar, cestudiar;
    long idContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_crear_pasatiempo);

        String idStr = getIntent().getStringExtra("id_contacto");
        idContacto = Long.parseLong(idStr);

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
        guardarPasatiempoEnArchivo(p);
        Toast.makeText(this, "Pasatiempos guardados", Toast.LENGTH_SHORT).show();
        finish();
    }

    public void guardarPasatiempoEnArchivo(Pasatiempo p) {
        String nombreArchivo = "pasatiempos.txt";
        String datos = p.getId() + "|" + p.isJuegos() + "|" + p.isSeries() + "|" +
                      p.isRedes() + "|" + p.isDeporte() + "|" + p.isCine() + "|" +
                      p.isMusica() + "|" + p.isLeer() + "|" + p.isDibujar() + "|" +
                      p.isViajar() + "|" + p.isEstudiar() + "\n";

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
