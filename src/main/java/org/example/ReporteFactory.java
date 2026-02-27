package org.example;
public abstract class ReporteFactory {

    public abstract Reporte crearReporte();

    public void generarReporte(){
        Reporte reporte = crearReporte();
        reporte.generar();

        System.out.println("Reporte de tipo: "+reporte.getTipo()+ " generado. ");
    }
}