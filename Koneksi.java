import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    public static Connection koneksiDB() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/datamhs";
            String user = "root";
            String pass = "";
            Connection mysqlkoneksi = DriverManager.getConnection(url, user, pass);
            return mysqlkoneksi;
        } catch (Exception e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
            return null;
        }
    }

    // WAJIB ADA INI AGAR BISA DI-RUN
    public static void main(String[] args) {
        Connection test = koneksiDB();
        if (test != null) {
            System.out.println("Koneksi Berhasil!");
        } else {
            System.out.println("Koneksi Gagal!");
        }
    }
}