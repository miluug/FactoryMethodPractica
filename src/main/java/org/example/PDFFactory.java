package org.example;

public class PDFFactory extends ReporteFactory {

    public Reporte crearReporte() {
        return new ReportePDF();
    }
}