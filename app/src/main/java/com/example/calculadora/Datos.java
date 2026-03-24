package com.example.calculadora;

import java.util.ArrayList;

public class Datos {

    public static ArrayList<Contacto> contactos = new ArrayList<>();
    public static ArrayList<Pasatiempo> pasatiempos = new ArrayList<>();
    public static ArrayList<PreferenciasCul> preferencias = new ArrayList<>();

    public static ArrayList<Usuario> usuarios = new ArrayList<>();

    public static Contacto buscarContacto(long id) {
        for (Contacto c : contactos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public static Usuario buscarUsuario(long id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public static Pasatiempo buscarPasatiempo(long id) {
        for (Pasatiempo p : pasatiempos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static PreferenciasCul buscarPreferencias(long id) {
        for (PreferenciasCul pr : preferencias) {
            if (pr.getId() == id) {
                return pr;
            }
        }
        return null;
    }

    public static void agregarOActualizarContacto(Contacto c) {
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getId() == c.getId()) {
                contactos.set(i, c);
                return;
            }
        }
        contactos.add(c);
    }

    public static void agregarOActualizarPasatiempo(Pasatiempo p) {
        for (int i = 0; i < pasatiempos.size(); i++) {
            if (pasatiempos.get(i).getId() == p.getId()) {
                pasatiempos.set(i, p);
                return;
            }
        }
        pasatiempos.add(p);
    }

    public static void agregarOActualizarPreferencia(PreferenciasCul pr) {
        for (int i = 0; i < preferencias.size(); i++) {
            if (preferencias.get(i).getId() == pr.getId()) {
                preferencias.set(i, pr);
                return;
            }
        }
        preferencias.add(pr);
    }

    public static void agregarContacto(Contacto c, Pasatiempo p, PreferenciasCul pr) {
        agregarOActualizarContacto(c);
        agregarOActualizarPasatiempo(p);
        agregarOActualizarPreferencia(pr);
    }

    public static boolean existeUsuario(long id) {
        return buscarUsuario(id) != null;
    }

    public static boolean existeContacto(long id) {
        return buscarContacto(id) != null;
    }

    public static void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }
}
