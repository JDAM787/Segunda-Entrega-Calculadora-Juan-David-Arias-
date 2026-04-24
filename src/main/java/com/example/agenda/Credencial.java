package com.example.agenda;
import java.io.Serializable;

public class Credencial implements Serializable {
    private String usuario;
    private String contrasena;

    public Credencial(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
}
