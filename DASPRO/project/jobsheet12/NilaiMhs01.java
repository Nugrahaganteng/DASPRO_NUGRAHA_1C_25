package project.jobsheet12;

import java.util.Scanner;

public class NilaiMhs01 {

    static Scanner sc = new Scanner(System.in);

    public static double inputNilai(String label) {
        System.out.print(label + ": ");
        double nilai = sc.nextDouble();
        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println();
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilai("Nilai Kuis");
            double uts = inputNilai("Nilai UTS");
            double uas = inputNilai("Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai("Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;
            sc.nextLine();

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + na);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        System.out.println();
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }
}