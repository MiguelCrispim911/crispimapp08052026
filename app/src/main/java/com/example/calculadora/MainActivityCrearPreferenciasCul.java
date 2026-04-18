package com.example.calculadora;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.OutputStreamWriter;

public class MainActivityCrearPreferenciasCul extends AppCompatActivity {
    CheckBox ccomida_espanola, ccomida_japonesa, ccomidavenezolana, ccomida_arabe, ccomida_rapida, ccomida_saludable, ccomida_italiana, ccomida_colombiana, ccomida_peruana, ccomida_china;
    long idContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_crear_preferencias_cul);

        String idStr = getIntent().getStringExtra("id_contacto");
        idContacto = Long.parseLong(idStr);

        ccomida_espanola = findViewById(R.id.ccomida_espanola);
        ccomida_japonesa = findViewById(R.id.ccomida_japonesa);
        ccomidavenezolana = findViewById(R.id.ccomidavenezolana);
        ccomida_arabe = findViewById(R.id.ccomida_arabe);
        ccomida_rapida = findViewById(R.id.ccomida_rapida);
        ccomida_saludable = findViewById(R.id.ccomida_saludable);
        ccomida_italiana = findViewById(R.id.ccomida_italiana);
        ccomida_colombiana = findViewById(R.id.ccomida_colombiana);
        ccomida_peruana = findViewById(R.id.ccomida_peruana);
        ccomida_china = findViewById(R.id.ccomida_china);

        // Cargar si ya existe
        PreferenciasCul pr = Datos.buscarPreferencias(idContacto);
        if (pr != null) {
            ccomida_espanola.setChecked(pr.isComidaEspanola());
            ccomida_japonesa.setChecked(pr.isComidaJaponesa());
            ccomidavenezolana.setChecked(pr.isComidaVenezolana());
            ccomida_arabe.setChecked(pr.isComidaArabe());
            ccomida_rapida.setChecked(pr.isComidaRapida());
            ccomida_saludable.setChecked(pr.isComidaSaludable());
            ccomida_italiana.setChecked(pr.isComidaItaliana());
            ccomida_colombiana.setChecked(pr.isComidaColombiana());
            ccomida_peruana.setChecked(pr.isComidaPeruana());
            ccomida_china.setChecked(pr.isComidaChina());
        }
    }

    public void guardarPreferencia(View v) {
        PreferenciasCul pr = new PreferenciasCul();
        pr.setId(idContacto);
        pr.setComidaEspanola(ccomida_espanola.isChecked());
        pr.setComidaJaponesa(ccomida_japonesa.isChecked());
        pr.setComidaVenezolana(ccomidavenezolana.isChecked());
        pr.setComidaArabe(ccomida_arabe.isChecked());
        pr.setComidaRapida(ccomida_rapida.isChecked());
        pr.setComidaSaludable(ccomida_saludable.isChecked());
        pr.setComidaItaliana(ccomida_italiana.isChecked());
        pr.setComidaColombiana(ccomida_colombiana.isChecked());
        pr.setComidaPeruana(ccomida_peruana.isChecked());
        pr.setComidaChina(ccomida_china.isChecked());

        Datos.agregarOActualizarPreferencia(pr);
        guardarPreferenciaEnArchivo(pr);
        Toast.makeText(this, "Preferencias guardadas", Toast.LENGTH_SHORT).show();
        finish();
    }

    public void guardarPreferenciaEnArchivo(PreferenciasCul pr) {
        String nombreArchivo = "preferencias.txt";
        String datos = pr.getId() + "|" + pr.isComidaEspanola() + "|" + pr.isComidaJaponesa() + "|" +
                      pr.isComidaVenezolana() + "|" + pr.isComidaArabe() + "|" + pr.isComidaRapida() + "|" +
                      pr.isComidaSaludable() + "|" + pr.isComidaItaliana() + "|" + pr.isComidaColombiana() + "|" +
                      pr.isComidaPeruana() + "|" + pr.isComidaChina() + "\n";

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
