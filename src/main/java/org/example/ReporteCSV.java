package org.example;

public class ReporteCSV implements Reporte {

    public void generar(){
        System.out.println("Reporte en CSV generado. ");
    }

    public String getTipo(){
        return "CSV";
    }
}