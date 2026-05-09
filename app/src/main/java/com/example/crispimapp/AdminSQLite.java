package com.example.crispimapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public class AdminSQLite extends SQLiteOpenHelper {

    public AdminSQLite(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY, " +
                "nombre TEXT, " +
                "apellido TEXT, " +
                "correo TEXT, " +
                "telefono TEXT, " +
                "direccion TEXT, " +
                "sexo INTEGER, " +
                "contrasena TEXT)");

        db.execSQL("CREATE TABLE contactos (" +
                "id INTEGER PRIMARY KEY, " +
                "nombre TEXT, " +
                "apellido TEXT, " +
                "correo TEXT, " +
                "telefono TEXT, " +
                "direccion TEXT, " +
                "sexo INTEGER)");

        db.execSQL("CREATE TABLE pasatiempos (" +
                "id INTEGER PRIMARY KEY, " +
                "juegos INTEGER, " +
                "series INTEGER, " +
                "redes INTEGER, " +
                "deporte INTEGER, " +
                "cine INTEGER, " +
                "musica INTEGER, " +
                "leer INTEGER, " +
                "dibujar INTEGER, " +
                "viajar INTEGER, " +
                "estudiar INTEGER, " +
                "FOREIGN KEY(id) REFERENCES contactos(id))");

        db.execSQL("CREATE TABLE preferencias (" +
                "id INTEGER PRIMARY KEY, " +
                "comidaEspanola INTEGER, " +
                "comidaJaponesa INTEGER, " +
                "comidaVenezolana INTEGER, " +
                "comidaArabe INTEGER, " +
                "comidaRapida INTEGER, " +
                "comidaSaludable INTEGER, " +
                "comidaItaliana INTEGER, " +
                "comidaColombiana INTEGER, " +
                "comidaPeruana INTEGER, " +
                "comidaChina INTEGER, " +
                "FOREIGN KEY(id) REFERENCES contactos(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS preferencias");
        db.execSQL("DROP TABLE IF EXISTS pasatiempos");
        db.execSQL("DROP TABLE IF EXISTS contactos");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }
}
