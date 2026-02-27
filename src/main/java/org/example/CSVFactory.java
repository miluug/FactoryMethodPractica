package org.example;

public class CSVFactory extends ReporteFactory {

    public Reporte crearReporte(){
        return new ReporteCSV();
    }
}