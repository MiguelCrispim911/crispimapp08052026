package com.example.crispimapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityMenuAgenda extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu_agenda);
    }

    public void irCrearContacto(View v) {
        Intent i = new Intent(this, MainActivityCrearContacto.class);
        startActivity(i);
    }

    public void irBuscarContacto(View v) {
        Intent i = new Intent(this, MainActivityBuscar.class);
        startActivity(i);
    }

    public void irListarContactos(View v) {
        Intent i = new Intent(this, MainActivityListarContactos.class);
        startActivity(i);
    }

    public void volver(View v) {
        finish();
    }
}
