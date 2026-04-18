package com.example.crispimapp;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class Datos {

    private static Context context;

    public static void inicializarDatos(Context ctx) {
        context = ctx;
    }

    // ========== BÚSQUEDA ==========

    public static Usuario buscarUsuario(long id) {
        ArrayList<Usuario> usuarios = obtenerTodosUsuarios();
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public static Contacto buscarContacto(long id) {
        ArrayList<Contacto> contactos = obtenerTodosContactos();
        for (Contacto c : contactos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public static Pasatiempo buscarPasatiempo(long id) {
        ArrayList<Pasatiempo> pasatiempos = obtenerTodosPasatiempos();
        for (Pasatiempo p : pasatiempos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static PreferenciasCul buscarPreferencias(long id) {
        ArrayList<PreferenciasCul> preferencias = obtenerTodasPreferencias();
        for (PreferenciasCul pr : preferencias) {
            if (pr.getId() == id) {
                return pr;
            }
        }
        return null;
    }

    // ========== EXISTENCIA ==========

    public static boolean existeUsuario(long id) {
        return buscarUsuario(id) != null;
    }

    public static boolean existeContacto(long id) {
        return buscarContacto(id) != null;
    }

    // ========== AGREGAR / GUARDAR ==========

    /**
     * Intenta guardar un usuario. Si ya existe, retorna false.
     */
    public static boolean agregarUsuario(Usuario u) {
        if (existeUsuario(u.getId())) {
            return false; // No guarda, ya existe
        }

        ArrayList<Usuario> usuarios = obtenerTodosUsuarios();
        usuarios.add(u);
        guardarUsuariosEnArchivo(usuarios);
        return true; // Guardó correctamente
    }

    /**
     * Agrega o actualiza un contacto (reemplaza la línea si existe)
     */
    public static void agregarOActualizarContacto(Contacto c) {
        ArrayList<Contacto> contactos = obtenerTodosContactos();
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getId() == c.getId()) {
                contactos.set(i, c); // Reemplaza
                guardarContactosEnArchivo(contactos);
                return;
            }
        }
        // Si no existe, agrega
        contactos.add(c);
        guardarContactosEnArchivo(contactos);
    }

    /**
     * Agrega o actualiza un pasatiempo (reemplaza la línea si existe)
     */
    public static void agregarOActualizarPasatiempo(Pasatiempo p) {
        ArrayList<Pasatiempo> pasatiempos = obtenerTodosPasatiempos();
        for (int i = 0; i < pasatiempos.size(); i++) {
            if (pasatiempos.get(i).getId() == p.getId()) {
                pasatiempos.set(i, p); // Reemplaza
                guardarPasatiemposEnArchivo(pasatiempos);
                return;
            }
        }
        // Si no existe, agrega
        pasatiempos.add(p);
        guardarPasatiemposEnArchivo(pasatiempos);
    }

    /**
     * Agrega o actualiza una preferencia (reemplaza la línea si existe)
     */
    public static void agregarOActualizarPreferencia(PreferenciasCul pr) {
        ArrayList<PreferenciasCul> preferencias = obtenerTodasPreferencias();
        for (int i = 0; i < preferencias.size(); i++) {
            if (preferencias.get(i).getId() == pr.getId()) {
                preferencias.set(i, pr); // Reemplaza
                guardarPreferenciasEnArchivo(preferencias);
                return;
            }
        }
        // Si no existe, agrega
        preferencias.add(pr);
        guardarPreferenciasEnArchivo(preferencias);
    }

    // ========== OBTENER LISTAS COMPLETAS (Lee del archivo) ==========

    public static ArrayList<Usuario> obtenerTodosUsuarios() {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        try {
            InputStreamReader isr = new InputStreamReader(context.openFileInput("usuarios.txt"));
            BufferedReader br = new BufferedReader(isr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length >= 8) {
                    Usuario u = new Usuario();
                    u.setId(Long.parseLong(datos[0]));
                    u.setNombre(datos[1]);
                    u.setApellido(datos[2]);
                    u.setCorreo(datos[3]);
                    u.setTelefono(datos[4]);
                    u.setDireccion(datos[5]);
                    u.setSexo(Boolean.parseBoolean(datos[6]));
                    u.setContrasena(datos[7]); // Agregar contraseña
                    usuarios.add(u);
                }
            }
            br.close();
            isr.close();
        } catch (Exception e) {
            // Archivo no existe, retorna lista vacía
        }
        return usuarios;
    }

    public static ArrayList<Contacto> obtenerTodosContactos() {
        ArrayList<Contacto> contactos = new ArrayList<>();
        try {
            InputStreamReader isr = new InputStreamReader(context.openFileInput("contactos.txt"));
            BufferedReader br = new BufferedReader(isr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length >= 7) {
                    Contacto c = new Contacto();
                    c.setId(Long.parseLong(datos[0]));
                    c.setNombre(datos[1]);
                    c.setApellido(datos[2]);
                    c.setCorreo(datos[3]);
                    c.setTelefono(datos[4]);
                    c.setDireccion(datos[5]);
                    c.setSexo(Boolean.parseBoolean(datos[6]));
                    contactos.add(c);
                }
            }
            br.close();
            isr.close();
        } catch (Exception e) {
            // Archivo no existe, retorna lista vacía
        }
        return contactos;
    }

    public static ArrayList<Pasatiempo> obtenerTodosPasatiempos() {
        ArrayList<Pasatiempo> pasatiempos = new ArrayList<>();
        try {
            InputStreamReader isr = new InputStreamReader(context.openFileInput("pasatiempos.txt"));
            BufferedReader br = new BufferedReader(isr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length >= 11) {
                    Pasatiempo p = new Pasatiempo();
                    p.setId(Long.parseLong(datos[0]));
                    p.setJuegos(Boolean.parseBoolean(datos[1]));
                    p.setSeries(Boolean.parseBoolean(datos[2]));
                    p.setRedes(Boolean.parseBoolean(datos[3]));
                    p.setDeporte(Boolean.parseBoolean(datos[4]));
                    p.setCine(Boolean.parseBoolean(datos[5]));
                    p.setMusica(Boolean.parseBoolean(datos[6]));
                    p.setLeer(Boolean.parseBoolean(datos[7]));
                    p.setDibujar(Boolean.parseBoolean(datos[8]));
                    p.setViajar(Boolean.parseBoolean(datos[9]));
                    p.setEstudiar(Boolean.parseBoolean(datos[10]));
                    pasatiempos.add(p);
                }
            }
            br.close();
            isr.close();
        } catch (Exception e) {
            // Archivo no existe, retorna lista vacía
        }
        return pasatiempos;
    }

    public static ArrayList<PreferenciasCul> obtenerTodasPreferencias() {
        ArrayList<PreferenciasCul> preferencias = new ArrayList<>();
        try {
            InputStreamReader isr = new InputStreamReader(context.openFileInput("preferencias.txt"));
            BufferedReader br = new BufferedReader(isr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length >= 11) {
                    PreferenciasCul pr = new PreferenciasCul();
                    pr.setId(Long.parseLong(datos[0]));
                    pr.setComidaEspanola(Boolean.parseBoolean(datos[1]));
                    pr.setComidaJaponesa(Boolean.parseBoolean(datos[2]));
                    pr.setComidaVenezolana(Boolean.parseBoolean(datos[3]));
                    pr.setComidaArabe(Boolean.parseBoolean(datos[4]));
                    pr.setComidaRapida(Boolean.parseBoolean(datos[5]));
                    pr.setComidaSaludable(Boolean.parseBoolean(datos[6]));
                    pr.setComidaItaliana(Boolean.parseBoolean(datos[7]));
                    pr.setComidaColombiana(Boolean.parseBoolean(datos[8]));
                    pr.setComidaPeruana(Boolean.parseBoolean(datos[9]));
                    pr.setComidaChina(Boolean.parseBoolean(datos[10]));
                    preferencias.add(pr);
                }
            }
            br.close();
            isr.close();
        } catch (Exception e) {
            // Archivo no existe, retorna lista vacía
        }
        return preferencias;
    }

    // ========== GUARDAR LISTAS COMPLETAS EN ARCHIVOS (Métodos privados) ==========

    private static void guardarUsuariosEnArchivo(ArrayList<Usuario> usuarios) {
        try {
            OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("usuarios.txt", Context.MODE_PRIVATE));
            for (Usuario u : usuarios) {
                String datos = u.getId() + "|" + u.getNombre() + "|" + u.getApellido() + "|" +
                              u.getCorreo() + "|" + u.getTelefono() + "|" + u.getDireccion() + "|" +
                              u.isSexo() + "|" + u.getContrasena() + "\n";
                osw.write(datos);
            }
            osw.flush();
            osw.close();
        } catch (Exception e) {
            android.util.Log.e("Datos", "Error al guardar usuarios: " + e.getMessage());
        }
    }

    private static void guardarContactosEnArchivo(ArrayList<Contacto> contactos) {
        try {
            OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("contactos.txt", Context.MODE_PRIVATE));
            for (Contacto c : contactos) {
                String datos = c.getId() + "|" + c.getNombre() + "|" + c.getApellido() + "|" +
                              c.getCorreo() + "|" + c.getTelefono() + "|" + c.getDireccion() + "|" +
                              c.isSexo() + "\n";
                osw.write(datos);
            }
            osw.flush();
            osw.close();
        } catch (Exception e) {
            android.util.Log.e("Datos", "Error al guardar contactos: " + e.getMessage());
        }
    }

    private static void guardarPasatiemposEnArchivo(ArrayList<Pasatiempo> pasatiempos) {
        try {
            OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("pasatiempos.txt", Context.MODE_PRIVATE));
            for (Pasatiempo p : pasatiempos) {
                String datos = p.getId() + "|" + p.isJuegos() + "|" + p.isSeries() + "|" +
                              p.isRedes() + "|" + p.isDeporte() + "|" + p.isCine() + "|" +
                              p.isMusica() + "|" + p.isLeer() + "|" + p.isDibujar() + "|" +
                              p.isViajar() + "|" + p.isEstudiar() + "\n";
                osw.write(datos);
            }
            osw.flush();
            osw.close();
        } catch (Exception e) {
            android.util.Log.e("Datos", "Error al guardar pasatiempos: " + e.getMessage());
        }
    }

    private static void guardarPreferenciasEnArchivo(ArrayList<PreferenciasCul> preferencias) {
        try {
            OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("preferencias.txt", Context.MODE_PRIVATE));
            for (PreferenciasCul pr : preferencias) {
                String datos = pr.getId() + "|" + pr.isComidaEspanola() + "|" + pr.isComidaJaponesa() + "|" +
                              pr.isComidaVenezolana() + "|" + pr.isComidaArabe() + "|" + pr.isComidaRapida() + "|" +
                              pr.isComidaSaludable() + "|" + pr.isComidaItaliana() + "|" + pr.isComidaColombiana() + "|" +
                              pr.isComidaPeruana() + "|" + pr.isComidaChina() + "\n";
                osw.write(datos);
            }
            osw.flush();
            osw.close();
        } catch (Exception e) {
            android.util.Log.e("Datos", "Error al guardar preferencias: " + e.getMessage());
        }
    }
}
