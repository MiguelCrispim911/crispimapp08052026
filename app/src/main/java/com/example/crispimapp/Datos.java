package com.example.crispimapp;

import android.content.Context;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class Datos {

    private static Context context;
    // Caché en memoria para evitar leer el disco constantemente
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    private static ArrayList<Contacto> listaContactos = new ArrayList<>();
    private static ArrayList<Pasatiempo> listaPasatiempos = new ArrayList<>();
    private static ArrayList<PreferenciasCul> listaPreferencias = new ArrayList<>();
    private static boolean cargado = false;

    public static void inicializarDatos(Context ctx) {
        context = ctx.getApplicationContext();
        if (!cargado) {
            listaUsuarios = cargarUsuarios();
            listaContactos = cargarContactos();
            listaPasatiempos = cargarPasatiempos();
            listaPreferencias = cargarPreferencias();
            cargado = true;
        }
    }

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

    // ========== BÚSQUEDA EN CACHÉ ==========

    public static Usuario buscarUsuario(long id) {
        for (Usuario u : listaUsuarios) if (u.getId() == id) return u;
        return null;
    }

    public static Contacto buscarContacto(long id) {
        for (Contacto c : listaContactos) if (c.getId() == id) return c;
        return null;
    }

    public static Pasatiempo buscarPasatiempo(long id) {
        for (Pasatiempo p : listaPasatiempos) if (p.getId() == id) return p;
        return null;
    }

    public static PreferenciasCul buscarPreferencias(long id) {
        for (PreferenciasCul pr : listaPreferencias) if (pr.getId() == id) return pr;
        return null;
    }

    public static boolean existeContacto(long id) { return buscarContacto(id) != null; }
    public static boolean existeUsuario(long id) { return buscarUsuario(id) != null; }

    // ========== AGREGAR / ACTUALIZAR (RAM + DISCO) ==========

    public static void agregarOActualizarContacto(Contacto c) {
        boolean encontrado = false;
        for (int i = 0; i < listaContactos.size(); i++) {
            if (listaContactos.get(i).getId() == c.getId()) {
                listaContactos.set(i, c);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) listaContactos.add(c);
        guardarContactosEnArchivo();
    }

    public static void agregarOActualizarPasatiempo(Pasatiempo p) {
        boolean encontrado = false;
        for (int i = 0; i < listaPasatiempos.size(); i++) {
            if (listaPasatiempos.get(i).getId() == p.getId()) {
                listaPasatiempos.set(i, p);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) listaPasatiempos.add(p);
        guardarPasatiemposEnArchivo();
    }

    public static void agregarOActualizarPreferencia(PreferenciasCul pr) {
        boolean encontrado = false;
        for (int i = 0; i < listaPreferencias.size(); i++) {
            if (listaPreferencias.get(i).getId() == pr.getId()) {
                listaPreferencias.set(i, pr);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) listaPreferencias.add(pr);
        guardarPreferenciasEnArchivo();
    }

    public static boolean agregarUsuario(Usuario u) {
        if (existeUsuario(u.getId())) return false;
        listaUsuarios.add(u);
        guardarUsuariosEnArchivo();
        return true;
    }

    // ========== CARGA (DISCO -> RAM) ==========

    private static ArrayList<Usuario> cargarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(context.openFileInput("usuarios.txt")))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = desencriptar(linea).split("\\|");
                if (d.length >= 8) {
                    Usuario u = new Usuario();
                    u.setId(Long.parseLong(d[0])); u.setNombre(d[1]); u.setApellido(d[2]);
                    u.setCorreo(d[3]); u.setTelefono(d[4]); u.setDireccion(d[5]);
                    u.setSexo(Boolean.parseBoolean(d[6])); u.setContrasena(d[7]);
                    lista.add(u);
                }
            }
        } catch (Exception e) {}
        return lista;
    }

    private static ArrayList<Contacto> cargarContactos() {
        ArrayList<Contacto> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(context.openFileInput("contactos.txt")))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = desencriptar(linea).split("\\|");
                if (d.length >= 7) {
                    Contacto c = new Contacto();
                    c.setId(Long.parseLong(d[0])); c.setNombre(d[1]); c.setApellido(d[2]);
                    c.setCorreo(d[3]); c.setTelefono(d[4]); c.setDireccion(d[5]);
                    c.setSexo(Boolean.parseBoolean(d[6]));
                    lista.add(c);
                }
            }
        } catch (Exception e) {}
        return lista;
    }

    private static ArrayList<Pasatiempo> cargarPasatiempos() {
        ArrayList<Pasatiempo> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(context.openFileInput("pasatiempos.txt")))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = desencriptar(linea).split("\\|");
                if (d.length >= 11) {
                    Pasatiempo p = new Pasatiempo();
                    p.setId(Long.parseLong(d[0])); p.setJuegos(Boolean.parseBoolean(d[1]));
                    p.setSeries(Boolean.parseBoolean(d[2])); p.setRedes(Boolean.parseBoolean(d[3]));
                    p.setDeporte(Boolean.parseBoolean(d[4])); p.setCine(Boolean.parseBoolean(d[5]));
                    p.setMusica(Boolean.parseBoolean(d[6])); p.setLeer(Boolean.parseBoolean(d[7]));
                    p.setDibujar(Boolean.parseBoolean(d[8])); p.setViajar(Boolean.parseBoolean(d[9]));
                    p.setEstudiar(Boolean.parseBoolean(d[10]));
                    lista.add(p);
                }
            }
        } catch (Exception e) {}
        return lista;
    }

    private static ArrayList<PreferenciasCul> cargarPreferencias() {
        ArrayList<PreferenciasCul> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(context.openFileInput("preferencias.txt")))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = desencriptar(linea).split("\\|");
                if (d.length >= 11) {
                    PreferenciasCul pr = new PreferenciasCul();
                    pr.setId(Long.parseLong(d[0])); pr.setComidaEspanola(Boolean.parseBoolean(d[1]));
                    pr.setComidaJaponesa(Boolean.parseBoolean(d[2])); pr.setComidaVenezolana(Boolean.parseBoolean(d[3]));
                    pr.setComidaArabe(Boolean.parseBoolean(d[4])); pr.setComidaRapida(Boolean.parseBoolean(d[5]));
                    pr.setComidaSaludable(Boolean.parseBoolean(d[6])); pr.setComidaItaliana(Boolean.parseBoolean(d[7]));
                    pr.setComidaColombiana(Boolean.parseBoolean(d[8])); pr.setComidaPeruana(Boolean.parseBoolean(d[9]));
                    pr.setComidaChina(Boolean.parseBoolean(d[10]));
                    lista.add(pr);
                }
            }
        } catch (Exception e) {}
        return lista;
    }

    // ========== GUARDADO (RAM -> DISCO) ==========

    private static void guardarUsuariosEnArchivo() {
        try (OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("usuarios.txt", Context.MODE_PRIVATE))) {
            for (Usuario u : listaUsuarios) {
                String l = u.getId() + "|" + u.getNombre() + "|" + u.getApellido() + "|" + u.getCorreo() + "|" + u.getTelefono() + "|" + u.getDireccion() + "|" + u.isSexo() + "|" + u.getContrasena();
                osw.write(encriptar(l) + "\n");
            }
        } catch (Exception e) {}
    }

    private static void guardarContactosEnArchivo() {
        try (OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("contactos.txt", Context.MODE_PRIVATE))) {
            for (Contacto c : listaContactos) {
                String l = c.getId() + "|" + c.getNombre() + "|" + c.getApellido() + "|" + c.getCorreo() + "|" + c.getTelefono() + "|" + c.getDireccion() + "|" + c.isSexo();
                osw.write(encriptar(l) + "\n");
            }
        } catch (Exception e) {}
    }

    private static void guardarPasatiemposEnArchivo() {
        try (OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("pasatiempos.txt", Context.MODE_PRIVATE))) {
            for (Pasatiempo p : listaPasatiempos) {
                String l = p.getId() + "|" + p.isJuegos() + "|" + p.isSeries() + "|" + p.isRedes() + "|" + p.isDeporte() + "|" + p.isCine() + "|" + p.isMusica() + "|" + p.isLeer() + "|" + p.isDibujar() + "|" + p.isViajar() + "|" + p.isEstudiar();
                osw.write(encriptar(l) + "\n");
            }
        } catch (Exception e) {}
    }

    private static void guardarPreferenciasEnArchivo() {
        try (OutputStreamWriter osw = new OutputStreamWriter(context.openFileOutput("preferencias.txt", Context.MODE_PRIVATE))) {
            for (PreferenciasCul pr : listaPreferencias) {
                String l = pr.getId() + "|" + pr.isComidaEspanola() + "|" + pr.isComidaJaponesa() + "|" + pr.isComidaVenezolana() + "|" + pr.isComidaArabe() + "|" + pr.isComidaRapida() + "|" + pr.isComidaSaludable() + "|" + pr.isComidaItaliana() + "|" + pr.isComidaColombiana() + "|" + pr.isComidaPeruana() + "|" + pr.isComidaChina();
                osw.write(encriptar(l) + "\n");
            }
        } catch (Exception e) {}
    }

    public static ArrayList<Usuario> obtenerTodosUsuarios() { return listaUsuarios; }
    public static ArrayList<Contacto> obtenerTodosContactos() { return listaContactos; }
}
