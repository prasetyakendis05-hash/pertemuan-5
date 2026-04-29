import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TampilData {
    public static void main(String[] args) {
        try {
            Connection conn = Koneksi.koneksiDB();
            Statement stat = conn.createStatement();
            String sql = "SELECT * FROM datamhs";
            ResultSet rs = stat.executeQuery(sql);

            System.out.println("\n--- DAFTAR MAHASISWA ---");
            while (rs.next()) {
                System.out.println("NIM: " + rs.getString("nim") + 
                                   " | Nama: " + rs.getString("nama") + 
                                   " | Semester: " + rs.getInt("sem"));
            }
        } catch (Exception e) {
            System.out.println("Gagal Menampilkan Data: " + e.getMessage());
        }
    }
}