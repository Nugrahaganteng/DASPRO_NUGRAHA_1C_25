package project.jobsheet10;


import java.util.Scanner;

public class Survei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        int[][] hasil = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];
        double totalSemua = 0;

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                int jawaban;
                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = sc.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                hasil[i][j] = jawaban;
                totalSemua += jawaban;
            }
        }

        System.out.println("\nRata-rata setiap responden:");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double total = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                total += hasil[i][j];
            }
            System.out.println("Responden " + (i + 1) + ": " + total / JUMLAH_PERTANYAAN);
        }

        System.out.println("\nRata-rata setiap pertanyaan:");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double total = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                total += hasil[i][j];
            }
            System.out.println("Pertanyaan " + (j + 1) + ": " + total / JUMLAH_RESPONDEN);
        }

        System.out.println("\nRata-rata keseluruhan: " + totalSemua / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN));

        
        sc.close();
    }
}