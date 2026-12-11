package project.jobsheet12;


import java.util.Scanner;

public class Pegawai_25 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println();
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            int totalPegawai = 0;

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }

                totalPegawai += jam[i][j];
                totalPerHari[j] += jam[i][j];
            }
            sc.nextLine();

            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println("--- " + nama[i] + " ---");
            System.out.println("Total jam kerja     : " + totalPegawai);
            System.out.println("Jam terbanyak sehari: " + terbanyak);
            System.out.println("Status              : " + status);
        }

        System.out.println();
        System.out.println("=== Total jam kerja seluruh pegawai per hari ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");
                sc.close();
    }
}