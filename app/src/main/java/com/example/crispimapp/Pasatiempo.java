package com.example.crispimapp;

import java.io.Serializable;

public class Pasatiempo implements Serializable {

    private long id; // id del usuario (clave foránea)

    private boolean juegos;
    private boolean series;
    private boolean redes;
    private boolean deporte;
    private boolean cine;
    private boolean musica;

    private boolean leer;

    private boolean dibujar;

    private boolean viajar;

    private boolean estudiar;





    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isJuegos() {
        return juegos;
    }

    public void setJuegos(boolean juegos) {
        this.juegos = juegos;
    }

    public boolean isSeries() {
        return series;
    }

    public void setSeries(boolean series) {
        this.series = series;
    }

    public boolean isRedes() {
        return redes;
    }

    public void setRedes(boolean redes) {
        this.redes = redes;
    }

    public boolean isDeporte() {
        return deporte;
    }

    public void setDeporte(boolean deporte) {
        this.deporte = deporte;
    }

    public boolean isCine() {
        return cine;
    }

    public void setCine(boolean cine) {
        this.cine = cine;
    }

    public boolean isMusica() {
        return musica;
    }

    public void setMusica(boolean musica) {
        this.musica = musica;
    }

    public boolean isLeer() {
        return leer;
    }

    public void setLeer(boolean leer) {
        this.leer = leer;
    }

    public boolean isDibujar() {
        return dibujar;
    }

    public void setDibujar(boolean dibujar) {
        this.dibujar = dibujar;
    }

    public boolean isViajar() {
        return viajar;
    }

    public void setViajar(boolean viajar) {
        this.viajar = viajar;
    }

    public boolean isEstudiar() {
        return estudiar;
    }

    public void setEstudiar(boolean estudiar) {
        this.estudiar = estudiar;
    }
}
