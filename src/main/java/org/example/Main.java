package org.example;



import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Conectamos a la base de datos
        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword())) {
            System.out.println("Conectado con suceso!");


            //Creamos la sentencia sql
            String sql = "SELECT SALARIO, COUNT(*) AS veces FROM EMPLEADO" +
                    " GROUP BY SALARIO "+
                    " ORDER BY SALARIO ";
            //La ejecutamos
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                double salario = (rs.getDouble("salario"));
                int veces = (rs.getInt("veces"));
                System.out.println(salario+" sale estas veces "+veces);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}