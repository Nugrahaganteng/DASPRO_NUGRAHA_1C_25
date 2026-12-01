package project.jobsheet11;

import java.util.Scanner;

public class RekapLaundry25  {

    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-15s%-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-8s", hari[j]);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) {
                idx = i;
            }
        }
        System.out.println("Layanan dengan cucian terbanyak: " + layanan[idx]
                + " (" + totalPerLayanan(data, idx) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari = totalHari + data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxHari = j;
            }
        }
        return idxHari;
    }

    static void tampilPendapatan(int[][] data) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + pendapatan);
            totalSemua = totalSemua + pendapatan;
        }
        System.out.println("Total pendapatan 6 hari : Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, sc);

        System.out.println("\n=== REKAP LAUNDRY PAK RUDI ===");
        tampilTabel(data);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println();
        tampilPendapatan(data);

        sc.close();
    }
}
