package ctt.keuangan.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {
    private static Connection mysqlconfig;

    public static Connection configDB() throws SQLException {
        try {
            String url = "jdbc:mysql://127.0.0.1/pengeluarankeuangan";  // Tambahkan port 3306
            String user = "root";
            String pass = "";

            // Gunakan driver terbaru
            Class.forName("com.mysql.cj.jdbc.Driver");
            mysqlconfig = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
        }

        return mysqlconfig;
    }
}
