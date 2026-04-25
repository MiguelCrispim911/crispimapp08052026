package com.example.crispimapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivityListarContactos extends AppCompatActivity {

    TextView tvContactosListados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_listar_contactos);

        tvContactosListados = findViewById(R.id.tvContactosListados);

        Datos.inicializarDatos(this);
        mostrarContactos();
    }

    private void mostrarContactos() {
        ArrayList<Contacto> lista = Datos.obtenerTodosContactos();
        if (lista.isEmpty()) {
            tvContactosListados.setText("No hay contactos registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Contacto c : lista) {
            sb.append("ID: ").append(c.getId()).append("\n");
            sb.append("Nombre: ").append(c.getNombre()).append(" ").append(c.getApellido()).append("\n");
            sb.append("Teléfono: ").append(c.getTelefono()).append("\n");
            sb.append("Correo: ").append(c.getCorreo()).append("\n");
            sb.append("Dirección: ").append(c.getDireccion()).append("\n");
            sb.append("Sexo: ").append(c.isSexo() ? "Masculino" : "Femenino").append("\n");

            // BUSCAR PASATIEMPOS
            Pasatiempo p = Datos.buscarPasatiempo(c.getId());
            sb.append("Pasatiempos: ");
            if (p != null) {
                StringBuilder ps = new StringBuilder();
                if (p.isJuegos()) ps.append("Juegos, ");
                if (p.isSeries()) ps.append("Series, ");
                if (p.isRedes()) ps.append("Redes, ");
                if (p.isDeporte()) ps.append("Deporte, ");
                if (p.isCine()) ps.append("Cine, ");
                if (p.isMusica()) ps.append("Música, ");
                if (p.isLeer()) ps.append("Lectura, ");
                if (p.isDibujar()) ps.append("Dibujo, ");
                if (p.isViajar()) ps.append("Viajar, ");
                if (p.isEstudiar()) ps.append("Estudiar, ");
                
                String res = ps.toString();
                if (res.endsWith(", ")) res = res.substring(0, res.length() - 2);
                sb.append(res.isEmpty() ? "Ninguno" : res).append("\n");
            } else {
                sb.append("No registrados\n");
            }

            // BUSCAR PREFERENCIAS CULINARIAS
            PreferenciasCul pr = Datos.buscarPreferencias(c.getId());
            sb.append("Comida Favorita: ");
            if (pr != null) {
                StringBuilder psc = new StringBuilder();
                if (pr.isComidaEspanola()) psc.append("Española, ");
                if (pr.isComidaJaponesa()) psc.append("Japonesa, ");
                if (pr.isComidaVenezolana()) psc.append("Venezolana, ");
                if (pr.isComidaArabe()) psc.append("Árabe, ");
                if (pr.isComidaRapida()) psc.append("Rápida, ");
                if (pr.isComidaSaludable()) psc.append("Saludable, ");
                if (pr.isComidaItaliana()) psc.append("Italiana, ");
                if (pr.isComidaColombiana()) psc.append("Colombiana, ");
                if (pr.isComidaPeruana()) psc.append("Peruana, ");
                if (pr.isComidaChina()) psc.append("China, ");

                String res = psc.toString();
                if (res.endsWith(", ")) res = res.substring(0, res.length() - 2);
                sb.append(res.isEmpty() ? "Ninguna" : res).append("\n");
            } else {
                sb.append("No registradas\n");
            }

            sb.append("----------------------------------\n\n");
        }
        tvContactosListados.setText(sb.toString());
    }

    public void volver(View v) {
        finish();
    }
}
