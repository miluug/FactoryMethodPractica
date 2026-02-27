package org.example;

public class HTMLFactory extends ReporteFactory {

    public Reporte crearReporte(){
        return new ReporteHTML();
    }
}