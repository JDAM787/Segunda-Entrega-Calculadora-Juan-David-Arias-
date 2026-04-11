package com.example.agenda;

public class HistorialEntry {
    private String operacion;
    private String resultado;

    public HistorialEntry(String operacion, String resultado) {
        this.operacion = operacion;
        this.resultado = resultado;
    }

    public String getOperacion() {
        return operacion;
    }

    public String getResultado() {
        return resultado;
    }
}
