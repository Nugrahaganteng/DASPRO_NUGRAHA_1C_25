package project.jobsheet14;

import java.util.Scanner;

public class Tugas2 {

    // ubah angka jadi format dengan koma, contoh 90000,00
    static String format(double angka) {
        return String.format("%.2f", angka).replace('.', ',');
    }

    static double hitungDiskon(double harga, int tahap) {
        if (tahap == 0) {
            return harga;
        } else {
            double hargaSebelumnya = hitungDiskon(harga, tahap - 1);
            double hargaSekarang = hargaSebelumnya * 0.9;
            System.out.println("Harga setelah diskon tahap " + tahap + ": Rp" + format(hargaSekarang));
            return hargaSekarang;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahapan = sc.nextInt();
        System.out.println();

        double hargaAkhir = hitungDiskon(hargaAwal, tahapan);

        System.out.println();
        System.out.println("Harga akhir: Rp" + format(hargaAkhir));
    }
}