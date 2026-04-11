package com.example.agenda;

import java.util.ArrayList;

public class DataRepository {
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    private static ArrayList<HistorialEntry> listaHistorialCalculadora = new ArrayList<>();

    public static void agregarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public static ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public static void agregarHistorialCalculadora(HistorialEntry entry) {

        listaHistorialCalculadora.add(0, entry);
    }

    public static ArrayList<HistorialEntry> getListaHistorialCalculadora() {
        return listaHistorialCalculadora;
    }


    private static ArrayList<Credencial> listaCredenciales = new ArrayList<>();

    public static void agregarCredencial(Credencial credencial) {
        listaCredenciales.add(credencial);
    }

    public static ArrayList<Credencial> getListaCredenciales() {
        return listaCredenciales;
    }
}