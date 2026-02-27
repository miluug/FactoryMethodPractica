package org.example;

public class ExcelFactory extends ReporteFactory {

    public Reporte crearReporte(){
        return new ReporteExcel();
    }
}