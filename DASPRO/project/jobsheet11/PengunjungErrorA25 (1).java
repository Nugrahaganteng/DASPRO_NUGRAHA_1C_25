package project.jobsheet11;

public class PengunjungErrorA25 {

    static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra", 1);
    }
}
