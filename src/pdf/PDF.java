/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pdf;
import java.util.List;
import javaapplication25.ReporteFacultadGenero;
import javaapplication25.ReportePrograma;
import javaapplication25.ReportesCrud;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
/**
 *
 * @author juanr
 */
public class PDF {
    public void generarPDF(String archivo){
        ReportesCrud repo = new ReportesCrud();
        List<ReportePrograma> listaProgramas = repo.reportePorPrograma();
        List<ReporteFacultadGenero> listaFacGenero = repo.reporteFacultadGenero();

        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        try {
            PDPageContentStream cs = new PDPageContentStream(document, page);

            // --------------------------
            // TÍTULO PRINCIPAL
            // --------------------------
            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 18);
            cs.newLineAtOffset(180, 750);
            cs.showText("REPORTES UNILLANOS");
            cs.endText();

            float y = 700;  // posición vertical inicial

            // ==========================
            // REPORTE 1: Por Programa
            // ==========================
            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.newLineAtOffset(50, y);
            cs.showText("Admitidos por Programa:");
            cs.endText();

            y -= 25;

            for (ReportePrograma r : listaProgramas) {
                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 12);
                cs.newLineAtOffset(60, y);
                cs.showText(r.getPrograma() + " - " + r.getTotal());
                cs.endText();
                y -= 18;

                // Si se llena la página, crear nueva
                if (y < 50) {
                    cs.close();
                    page = new PDPage();
                    document.addPage(page);
                    cs = new PDPageContentStream(document, page);
                    y = 750;
                }
            }

            y -= 30;

            // ==========================
            // REPORTE 2: Facultad - Género
            // ==========================
            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 14);
            cs.newLineAtOffset(50, y);
            cs.showText("Hombres y Mujeres por Facultad:");
            cs.endText();

            y -= 25;

            for (ReporteFacultadGenero r : listaFacGenero) {
                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA, 12);
                cs.newLineAtOffset(60, y);
                cs.showText(r.getFacultad() + " | " + r.getGenero() + " | " + r.getTotal());
                cs.endText();

                y -= 18;

                if (y < 50) {
                    cs.close();
                    page = new PDPage();
                    document.addPage(page);
                    cs = new PDPageContentStream(document, page);
                    y = 750;
                }
            }

            cs.close();
            document.save(archivo);
            document.close();

            System.out.println("PDF generado correctamente: " + archivo);

        } catch (Exception e) {
            System.out.println("❌ Error generando PDF: " + e);
        }
        
    }
}
