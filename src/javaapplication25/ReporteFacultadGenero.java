/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication25;

/**
 *
 * @author juanr
 */
public class ReporteFacultadGenero {
    private String facultad;
    private String genero;
    private int total;

    public ReporteFacultadGenero(String facultad, String genero, int total) {
        this.facultad = facultad;
        this.genero = genero;
        this.total = total;
    }

    public String getFacultad() { return facultad; }
    public String getGenero() { return genero; }
    public int getTotal() { return total; }
}