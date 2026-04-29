import java.sql.*;
import java.util.Scanner;

public class ProsesData {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- MENU PERTEMUAN 6 ---");
        System.out.println("1. Cari Mahasiswa (SELECT)");
        System.out.println("2. Update Data (UPDATE)");
        System.out.println("3. Hapus Data (DELETE)");
        System.out.print("Pilih menu (1-3): ");
        int pil = input.nextInt(); 
        input.nextLine(); // Membersihkan buffer

        switch(pil) {
            case 1: cari(); break;
            case 2: update(); break;
            case 3: hapus(); break;
            default: System.out.println("Pilihan salah!");
        }
    }

    // 1. MENCARI DATA
    public static void cari() {
        System.out.print("Masukkan nama yang dicari: ");
        String namaCari = input.nextLine();
        try {
            Connection conn = Koneksi.koneksiDB();
            Statement st = conn.createStatement();
            // SQL untuk mencari data (SELECT)
            String sql = "SELECT * FROM datamhs WHERE nama LIKE '%" + namaCari + "%'";
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("\nData Ditemukan:");
                System.out.println("NIM  : " + rs.getString("nim"));
                System.out.println("Nama : " + rs.getString("nama"));
                System.out.println("Sem  : " + rs.getString("sem"));
            } else {
                System.out.println("Data tidak ditemukan!");
            }
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.toString());
        }
    }

    // 2. UPDATE DATA
    public static void update() {
        System.out.print("NIM mahasiswa yang akan diupdate: "); 
        String nim = input.nextLine();
        System.out.print("Nama Baru: "); 
        String namaBaru = input.nextLine();
        System.out.print("Semester Baru: "); 
        int semBaru = input.nextInt();

        try {
            Connection conn = Koneksi.koneksiDB();
            // SQL untuk update data
            String sql = "UPDATE datamhs SET nama=?, sem=? WHERE nim=?";
            PreparedStatement pS = conn.prepareStatement(sql);
            pS.setString(1, namaBaru);
            pS.setInt(2, semBaru);
            pS.setString(3, nim);

            if (pS.executeUpdate() > 0) {
                System.out.println("Update Berhasil!");
            } else {
                System.out.println("Update Gagal! NIM tidak ditemukan.");
            }
        } catch (SQLException e) {
            System.out.println("Error update: " + e.toString());
        }
    }

    // 3. HAPUS DATA
    public static void hapus() {
        System.out.print("NIM mahasiswa yang akan dihapus: "); 
        String nim = input.nextLine();
        try {
            Connection conn = Koneksi.koneksiDB();
            // SQL untuk hapus data (DELETE)
            String sql = "DELETE FROM datamhs WHERE nim=?";
            PreparedStatement pS = conn.prepareStatement(sql);
            pS.setString(1, nim);

            if (pS.executeUpdate() > 0) {
                System.out.println("Data Berhasil Dihapus!");
            } else {
                System.out.println("Data Gagal Dihapus! NIM tidak ditemukan.");
            }
        } catch (SQLException e) {
            System.out.println("Error hapus: " + e.toString());
        }
    }
}