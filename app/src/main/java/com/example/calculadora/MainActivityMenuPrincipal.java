package com.example.calculadora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityMenuPrincipal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_menu_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vistaprincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
    public void irCalculadora(View v) {
        Intent i = new Intent(this, MainActivityCalculadora.class);
        startActivity(i);
    }

    public void irAgenda(View v) {
        Intent i = new Intent(this, MainActivityCrearContacto.class);
        startActivity(i);
    }

    public void logout(View v) {
        finish();
    }
}
