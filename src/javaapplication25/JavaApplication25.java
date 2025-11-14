/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication25;

import pdf.PDF;

       

/**
 *
 * @author juanr
 */
public class JavaApplication25 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      PDF pdf = new PDF();
        pdf.generarPDF("reportes_unillanos.pdf");
    }
    
}
