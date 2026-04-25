package com.example.crispimapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityMenuAdmin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu_admin);
    }

    public void irCrearUsuario(View v) {
        Intent i = new Intent(this, MainActivityCrearUsuario.class);
        startActivity(i);
    }

    public void irBuscarUsuario(View v) {
        Intent i = new Intent(this, MainActivityBuscarUsuario.class);
        startActivity(i);
    }

    public void irListarUsuarios(View v) {
        Intent i = new Intent(this, MainActivityListarUsuarios.class);
        startActivity(i);
    }

    public void volver(View v) {
        finish();
    }
}
