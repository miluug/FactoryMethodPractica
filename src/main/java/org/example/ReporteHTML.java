package org.example;

public class ReporteHTML implements Reporte{

    public void generar() {
        System.out.println("Reporte en html generado.");
    }

    public String getTipo() {
        return "HTML";
    }
}