package org.example;

public class ReporteExcel implements Reporte {

    public void generar() {
        System.out.println("Reporte en excel generado.");
    }

    public String getTipo() {
        return "excel";
    }
}