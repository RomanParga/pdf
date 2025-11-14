/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication25;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author juanr
 */
public class ReportesCrud {

    // ===============================
    // REPORTE 1: Admitidos por Programa
    // ===============================
    
    public List<ReportePrograma> reportePorPrograma() {

        List<ReportePrograma> lista = new ArrayList<>();
        String sql = "SELECT PROGRAMA, COUNT(*) AS TOTAL_ADMITIDOS "
                   + "FROM admitidos_unillanos_limpio_total "
                   + "GROUP BY PROGRAMA "
                   + "ORDER BY TOTAL_ADMITIDOS DESC";

        try (Connection con = conexionclas.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReportePrograma r = new ReportePrograma(
                        rs.getString("PROGRAMA"),
                        rs.getInt("TOTAL_ADMITIDOS")
                );
                lista.add(r);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error en reportePorPrograma: " + e.getMessage());
        }

        return lista;
    }


    // ===============================
    // REPORTE 2: Hombres y Mujeres por Facultad
    // ===============================
    public List<ReporteFacultadGenero> reporteFacultadGenero() {

        List<ReporteFacultadGenero> lista = new ArrayList<>();
        String sql = "SELECT FACULTAD, GENERO, COUNT(*) AS TOTAL "
                   + "FROM admitidos_unillanos_limpio_total "
                   + "GROUP BY FACULTAD, GENERO "
                   + "ORDER BY FACULTAD, GENERO";

        try (Connection con = conexionclas.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReporteFacultadGenero r = new ReporteFacultadGenero(
                        rs.getString("FACULTAD"),
                        rs.getString("GENERO"),
                        rs.getInt("TOTAL")
                );
                lista.add(r);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error en reporteFacultadGenero: " + e.getMessage());
        }

        return lista;
    }

}
