import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class TambahData {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- FORM INPUT MAHASISWA ---");
        System.out.print("NIM      : "); String nim = input.nextLine();
        System.out.print("Nama     : "); String nama = input.nextLine();
        System.out.print("Semester : "); int sem = input.nextInt();

        try {
            Connection conn = Koneksi.koneksiDB();
            String sql = "INSERT INTO datamhs (nim, nama, sem) VALUES (?, ?, ?)";
            PreparedStatement pStat = conn.prepareStatement(sql);
            
            pStat.setString(1, nim);
            pStat.setString(2, nama);
            pStat.setInt(3, sem);
            
            pStat.executeUpdate();
            System.out.println("Data Berhasil Disimpan ke Database!");
        } catch (Exception e) {
            System.out.println("Gagal Simpan: " + e.getMessage());
        }
    }
}