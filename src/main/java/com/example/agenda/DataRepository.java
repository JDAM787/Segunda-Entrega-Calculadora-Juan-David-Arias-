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

    public static void guardarDatos(android.content.Context context) {
        try {
            java.io.ObjectOutputStream oosUsr = new java.io.ObjectOutputStream(context.openFileOutput("usuarios.dat", android.content.Context.MODE_PRIVATE));
            oosUsr.writeObject(listaUsuarios);
            oosUsr.close();

            java.io.ObjectOutputStream oosHist = new java.io.ObjectOutputStream(context.openFileOutput("historial.dat", android.content.Context.MODE_PRIVATE));
            oosHist.writeObject(listaHistorialCalculadora);
            oosHist.close();

            java.io.ObjectOutputStream oosCred = new java.io.ObjectOutputStream(context.openFileOutput("credenciales.dat", android.content.Context.MODE_PRIVATE));
            oosCred.writeObject(listaCredenciales);
            oosCred.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void cargarDatos(android.content.Context context) {
        try {
            java.io.ObjectInputStream oisUsr = new java.io.ObjectInputStream(context.openFileInput("usuarios.dat"));
            listaUsuarios = (ArrayList<Usuario>) oisUsr.readObject();
            oisUsr.close();
        } catch (Exception e) {
            if (listaUsuarios == null) listaUsuarios = new ArrayList<>();
        }

        try {
            java.io.ObjectInputStream oisHist = new java.io.ObjectInputStream(context.openFileInput("historial.dat"));
            listaHistorialCalculadora = (ArrayList<HistorialEntry>) oisHist.readObject();
            oisHist.close();
        } catch (Exception e) {
            if (listaHistorialCalculadora == null) listaHistorialCalculadora = new ArrayList<>();
        }

        try {
            java.io.ObjectInputStream oisCred = new java.io.ObjectInputStream(context.openFileInput("credenciales.dat"));
            listaCredenciales = (ArrayList<Credencial>) oisCred.readObject();
            oisCred.close();
        } catch (Exception e) {
            if (listaCredenciales == null) listaCredenciales = new ArrayList<>();
        }
    }
}