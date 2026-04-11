package com.example.agenda;

import java.io.Serializable;

public class ItemOpcion implements Serializable {
    private String nombre;

    public ItemOpcion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
