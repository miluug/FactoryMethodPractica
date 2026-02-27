package org.example;
public class ReportePDF implements Reporte{

    public void generar() {
        System.out.println("Reporte en pdf generado. ");
    }

    public String getTipo() {
        return "PDF";
    }
}