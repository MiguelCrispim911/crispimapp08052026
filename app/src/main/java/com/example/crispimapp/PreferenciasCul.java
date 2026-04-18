package com.example.crispimapp;

import android.widget.CheckBox;

import java.io.Serializable;

public class PreferenciasCul implements Serializable {

    private long id;

    private boolean comidaEspanola;
    private boolean comidaJaponesa;
    private boolean comidaVenezolana;
    private boolean comidaArabe;
    private boolean comidaRapida;
    private boolean comidaSaludable;

    private boolean comidaItaliana;
    private boolean comidaColombiana;
    private boolean comidaPeruana;
    private boolean comidaChina;


    public PreferenciasCul() {}

    // Getters y Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isComidaEspanola() {
        return comidaEspanola;
    }

    public void setComidaEspanola(boolean comidaEspanola) {
        this.comidaEspanola = comidaEspanola;
    }

    public boolean isComidaJaponesa() {
        return comidaJaponesa;
    }

    public void setComidaJaponesa(boolean comidaJaponesa) {
        this.comidaJaponesa = comidaJaponesa;
    }

    public boolean isComidaVenezolana() {
        return comidaVenezolana;
    }

    public void setComidaVenezolana(boolean comidaVenezolana) {
        this.comidaVenezolana = comidaVenezolana;
    }

    public boolean isComidaArabe() {
        return comidaArabe;
    }

    public void setComidaArabe(boolean comidaArabe) {
        this.comidaArabe = comidaArabe;
    }

    public boolean isComidaItaliana() {
        return comidaItaliana;
    }

    public void setComidaItaliana(boolean comidaItaliana) {
        this.comidaItaliana = comidaItaliana;
    }

    public boolean isComidaColombiana() {
        return comidaColombiana;
    }

    public void setComidaColombiana(boolean comidaColombiana) {
        this.comidaColombiana = comidaColombiana;
    }

    public boolean isComidaPeruana() {
        return comidaPeruana;
    }

    public void setComidaPeruana(boolean comidaPeruana) {
        this.comidaPeruana = comidaPeruana;
    }

    public boolean isComidaChina() {
        return comidaChina;
    }

    public void setComidaChina(boolean comidaChina) {
        this.comidaChina = comidaChina;
    }

    public boolean isComidaRapida() {
        return comidaRapida;
    }

    public void setComidaRapida(boolean comidaRapida) {
        this.comidaRapida = comidaRapida;
    }

    public boolean isComidaSaludable() {
        return comidaSaludable;
    }

    public void setComidaSaludable(boolean comidaSaludable) {
        this.comidaSaludable = comidaSaludable;
    }
}
