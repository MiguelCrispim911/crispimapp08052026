package com.example.crispimapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;

public class Datos {

    private static AdminSQLite admin;

    public static void inicializarDatos(Context ctx) {
        if (admin == null) {
            admin = new AdminSQLite(ctx, "administracion", null, 1);
        }
    }

    // ========== MÉTODOS PARA LA CONTRASEÑA ==========

    private static String encriptar(String datos) {
        if (datos == null) return "";
        return Base64.encodeToString(datos.getBytes(), Base64.NO_WRAP);
    }

    private static String desencriptar(String datos) {
        try {
            if (datos == null || datos.isEmpty()) return "";
            byte[] decode = Base64.decode(datos, Base64.NO_WRAP);
            return new String(decode);
        } catch (Exception e) {
            return datos;
        }
    }

    // ========== BÚSQUEDA EN BASE DE DATOS ==========

    public static Usuario buscarUsuario(long id) {
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE id = ?", new String[]{String.valueOf(id)});
        Usuario u = null;
        if (cursor.moveToFirst()) {
            u = new Usuario();
            u.setId(cursor.getLong(0));
            u.setNombre(cursor.getString(1));
            u.setApellido(cursor.getString(2));
            u.setCorreo(cursor.getString(3));
            u.setTelefono(cursor.getString(4));
            u.setDireccion(cursor.getString(5));
            u.setSexo(cursor.getInt(6) == 1);
            // Solo desencriptamos la contraseña
            u.setContrasena(desencriptar(cursor.getString(7)));
        }
        cursor.close();
        return u;
    }

    public static Contacto buscarContacto(long id) {
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM contactos WHERE id = ?", new String[]{String.valueOf(id)});
        Contacto c = null;
        if (cursor.moveToFirst()) {
            c = new Contacto();
            c.setId(cursor.getLong(0));
            c.setNombre(cursor.getString(1));
            c.setApellido(cursor.getString(2));
            c.setCorreo(cursor.getString(3));
            c.setTelefono(cursor.getString(4));
            c.setDireccion(cursor.getString(5));
            c.setSexo(cursor.getInt(6) == 1);
        }
        cursor.close();
        return c;
    }

    public static Pasatiempo buscarPasatiempo(long id) {
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM pasatiempos WHERE id = ?", new String[]{String.valueOf(id)});
        Pasatiempo p = null;
        if (cursor.moveToFirst()) {
            p = new Pasatiempo();
            p.setId(cursor.getLong(0));
            p.setJuegos(cursor.getInt(1) == 1);
            p.setSeries(cursor.getInt(2) == 1);
            p.setRedes(cursor.getInt(3) == 1);
            p.setDeporte(cursor.getInt(4) == 1);
            p.setCine(cursor.getInt(5) == 1);
            p.setMusica(cursor.getInt(6) == 1);
            p.setLeer(cursor.getInt(7) == 1);
            p.setDibujar(cursor.getInt(8) == 1);
            p.setViajar(cursor.getInt(9) == 1);
            p.setEstudiar(cursor.getInt(10) == 1);
        }
        cursor.close();
        return p;
    }

    public static PreferenciasCul buscarPreferencias(long id) {
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM preferencias WHERE id = ?", new String[]{String.valueOf(id)});
        PreferenciasCul pr = null;
        if (cursor.moveToFirst()) {
            pr = new PreferenciasCul();
            pr.setId(cursor.getLong(0));
            pr.setComidaEspanola(cursor.getInt(1) == 1);
            pr.setComidaJaponesa(cursor.getInt(2) == 1);
            pr.setComidaVenezolana(cursor.getInt(3) == 1);
            pr.setComidaArabe(cursor.getInt(4) == 1);
            pr.setComidaRapida(cursor.getInt(5) == 1);
            pr.setComidaSaludable(cursor.getInt(6) == 1);
            pr.setComidaItaliana(cursor.getInt(7) == 1);
            pr.setComidaColombiana(cursor.getInt(8) == 1);
            pr.setComidaPeruana(cursor.getInt(9) == 1);
            pr.setComidaChina(cursor.getInt(10) == 1);
        }
        cursor.close();
        return pr;
    }

    public static boolean existeContacto(long id) { return buscarContacto(id) != null; }
    public static boolean existeUsuario(long id) { return buscarUsuario(id) != null; }

    // ========== AGREGAR / ACTUALIZAR ==========

    public static void agregarOActualizarContacto(Contacto c) {
        SQLiteDatabase db = admin.getWritableDatabase();
        ContentValues registro = new ContentValues();
        registro.put("id", c.getId());
        registro.put("nombre", c.getNombre());
        registro.put("apellido", c.getApellido());
        registro.put("correo", c.getCorreo());
        registro.put("telefono", c.getTelefono());
        registro.put("direccion", c.getDireccion());
        registro.put("sexo", c.isSexo() ? 1 : 0);

        int cant = db.update("contactos", registro, "id = " + c.getId(), null);
        if (cant == 0) {
            db.insert("contactos", null, registro);
        }
    }

    public static void agregarOActualizarPasatiempo(Pasatiempo p) {
        SQLiteDatabase db = admin.getWritableDatabase();
        ContentValues registro = new ContentValues();
        registro.put("id", p.getId());
        registro.put("juegos", p.isJuegos() ? 1 : 0);
        registro.put("series", p.isSeries() ? 1 : 0);
        registro.put("redes", p.isRedes() ? 1 : 0);
        registro.put("deporte", p.isDeporte() ? 1 : 0);
        registro.put("cine", p.isCine() ? 1 : 0);
        registro.put("musica", p.isMusica() ? 1 : 0);
        registro.put("leer", p.isLeer() ? 1 : 0);
        registro.put("dibujar", p.isDibujar() ? 1 : 0);
        registro.put("viajar", p.isViajar() ? 1 : 0);
        registro.put("estudiar", p.isEstudiar() ? 1 : 0);

        int cant = db.update("pasatiempos", registro, "id = " + p.getId(), null);
        if (cant == 0) {
            db.insert("pasatiempos", null, registro);
        }
    }

    public static void agregarOActualizarPreferencia(PreferenciasCul pr) {
        SQLiteDatabase db = admin.getWritableDatabase();
        ContentValues registro = new ContentValues();
        registro.put("id", pr.getId());
        registro.put("comidaEspanola", pr.isComidaEspanola() ? 1 : 0);
        registro.put("comidaJaponesa", pr.isComidaJaponesa() ? 1 : 0);
        registro.put("comidaVenezolana", pr.isComidaVenezolana() ? 1 : 0);
        registro.put("comidaArabe", pr.isComidaArabe() ? 1 : 0);
        registro.put("comidaRapida", pr.isComidaRapida() ? 1 : 0);
        registro.put("comidaSaludable", pr.isComidaSaludable() ? 1 : 0);
        registro.put("comidaItaliana", pr.isComidaItaliana() ? 1 : 0);
        registro.put("comidaColombiana", pr.isComidaColombiana() ? 1 : 0);
        registro.put("comidaPeruana", pr.isComidaPeruana() ? 1 : 0);
        registro.put("comidaChina", pr.isComidaChina() ? 1 : 0);

        int cant = db.update("preferencias", registro, "id = " + pr.getId(), null);
        if (cant == 0) {
            db.insert("preferencias", null, registro);
        }
    }

    public static boolean agregarUsuario(Usuario u) {
        if (existeUsuario(u.getId())) return false;
        SQLiteDatabase db = admin.getWritableDatabase();
        ContentValues registro = new ContentValues();
        registro.put("id", u.getId());
        registro.put("nombre", u.getNombre());
        registro.put("apellido", u.getApellido());
        registro.put("correo", u.getCorreo());
        registro.put("telefono", u.getTelefono());
        registro.put("direccion", u.getDireccion());
        registro.put("sexo", u.isSexo() ? 1 : 0);
        // Solo encriptamos la contraseña al guardar
        registro.put("contrasena", encriptar(u.getContrasena()));
        db.insert("usuarios", null, registro);
        return true;
    }

    public static ArrayList<Usuario> obtenerTodosUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios", null);
        if (cursor.moveToFirst()) {
            do {
                Usuario u = new Usuario();
                u.setId(cursor.getLong(0));
                u.setNombre(cursor.getString(1));
                u.setApellido(cursor.getString(2));
                u.setCorreo(cursor.getString(3));
                u.setTelefono(cursor.getString(4));
                u.setDireccion(cursor.getString(5));
                u.setSexo(cursor.getInt(6) == 1);
                u.setContrasena(desencriptar(cursor.getString(7)));
                lista.add(u);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public static ArrayList<Contacto> obtenerTodosContactos() {
        ArrayList<Contacto> lista = new ArrayList<>();
        SQLiteDatabase db = admin.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM contactos", null);
        if (cursor.moveToFirst()) {
            do {
                Contacto c = new Contacto();
                c.setId(cursor.getLong(0));
                c.setNombre(cursor.getString(1));
                c.setApellido(cursor.getString(2));
                c.setCorreo(cursor.getString(3));
                c.setTelefono(cursor.getString(4));
                c.setDireccion(cursor.getString(5));
                c.setSexo(cursor.getInt(6) == 1);
                lista.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
