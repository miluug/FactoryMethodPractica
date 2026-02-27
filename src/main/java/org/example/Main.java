package org.example;

public class Main {
    public static void main(String[] args) {
        ReporteFactory fabrica = new PDFFactory();
        fabrica.generarReporte();

        fabrica = new ExcelFactory();
        fabrica.generarReporte();

        fabrica = new HTMLFactory();
        fabrica.generarReporte();

        fabrica = new CSVFactory();
        fabrica.generarReporte();
    }
}