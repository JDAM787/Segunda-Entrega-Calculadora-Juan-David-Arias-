package com.example.agenda;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Serializable {
    private String nombre, apellido, email, sexo, telefono;
    private int cedula;
    private ArrayList<ItemOpcion> hobbies;

    public Usuario(String nombre, String apellido, int cedula, String email, String telefono, String sexo, ArrayList<ItemOpcion> hobbies) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.email = email;
        this.telefono = telefono;
        this.sexo = sexo;
        this.hobbies = hobbies;
    }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getCedula() { return cedula; }
    public void setCedula(int cedula) { this.cedula = cedula; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public ArrayList<ItemOpcion> getHobbies() { return hobbies; }
    public void setHobbies(ArrayList<ItemOpcion> hobbies) { this.hobbies = hobbies; }
}
