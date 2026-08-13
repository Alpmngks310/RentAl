package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {

    private static Connection mysqlkonek;

    public static void setCenterAndFixed(javax.swing.JFrame frame) {
        frame.pack(); // Biar ukurannya presisi dulu
        frame.setResizable(false); // Kunci tombol maximize
        frame.setLocationRelativeTo(null); // Lempar ke tengah layar
    }

    public static Connection koneksiDB() {
        if (mysqlkonek == null) {
            try {
                // Memanggil driver MySQL secara otomatis
                Class.forName("com.mysql.jdbc.Driver");

                // Sesuaikan 'db_ferrari' dengan nama database kamu di phpMyAdmin
                String url = "jdbc:mysql://localhost:3306/db_rentalmobil";
                String user = "root";
                String pass = "";

                mysqlkonek = DriverManager.getConnection(url, user, pass);
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "Driver MySQL tidak ditemukan: " + e.getMessage());
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi ke Database Gagal: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}
