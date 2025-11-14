/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication25;
import java.sql.*;
/**
 *
 * @author juanr
 */
public class conexionclas {

    public static final String URL = "jdbc:mysql://localhost:3306/unillanos";
    public static final String USER = "root";
    public static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ----------- MÉTODO PARA INSERTAR REGISTRO COMPLETO -----------------
    public void insertarDatos(
        String ANIO,
        String PERIODO,
        String TIPO_HECHO,
        String GENERO,
        String ESTADO_CIVIL,
        String FECHA_NACIMIENTO,
        String PAIS,
        String CIUDAD_NACIMIENTO,
        String CIUDAD_RESIDENCIA,
        String DEPARTAMENTO_COLEGIO,
        String MUNICIPIO_COLEGIO,
        String COLEGIO,
        String NATURALEZA_COLEGIO,
        String SNIES,
        String PROGRAMA,
        String FACULTAD,
        String MODALIDAD,
        String METODOLOGIA,
        String SEDE
    ) throws SQLException {

        String sql = "INSERT INTO admitidos_unillanos_limpio_total ("
                + "ANIO, PERIODO, TIPO_HECHO, GENERO, ESTADO_CIVIL, FECHA_NACIMIENTO, PAIS, "
                + "CIUDAD_NACIMIENTO, CIUDAD_RESIDENCIA, DEPARTAMENTO_COLEGIO, MUNICIPIO_COLEGIO, "
                + "COLEGIO, NATURALEZA_COLEGIO, SNIES, PROGRAMA, FACULTAD, MODALIDAD, METODOLOGIA, SEDE"
                + ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ANIO);
            ps.setString(2, PERIODO);
            ps.setString(3, TIPO_HECHO);
            ps.setString(4, GENERO);
            ps.setString(5, ESTADO_CIVIL);
            ps.setString(6, FECHA_NACIMIENTO);
            ps.setString(7, PAIS);
            ps.setString(8, CIUDAD_NACIMIENTO);
            ps.setString(9, CIUDAD_RESIDENCIA);
            ps.setString(10, DEPARTAMENTO_COLEGIO);
            ps.setString(11, MUNICIPIO_COLEGIO);
            ps.setString(12, COLEGIO);
            ps.setString(13, NATURALEZA_COLEGIO);
            ps.setString(14, SNIES);
            ps.setString(15, PROGRAMA);
            ps.setString(16, FACULTAD);
            ps.setString(17, MODALIDAD);
            ps.setString(18, METODOLOGIA);
            ps.setString(19, SEDE);

            ps.executeUpdate();
            System.out.println("Registro insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar datos: " + e.getMessage());
        }
    }
    public static void probarConexion() {
    try (Connection con = getConnection()) {
        if (con != null) {
            System.out.println("✅ Conexión exitosa a la base de datos");
        }
    } catch (SQLException e) {
        System.out.println("❌ Error al conectar: " + e.getMessage());
    }
}
}
