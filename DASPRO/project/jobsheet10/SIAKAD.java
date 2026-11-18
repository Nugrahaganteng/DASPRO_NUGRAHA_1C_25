package project.jobsheet10;


import java.util.Scanner;

public class SIAKAD {
    public static void main(String[] args) {
        // ===== Percobaan 4, Langkah 1 dan 2: Scanner dan array nilai =====
        Scanner sc = new Scanner(System.in);

        // ===== Soal 1: jumlah mahasiswa dan matkul dari input =====
        // (versi awal Langkah 2: int[][] nilai = new int[4][3];)
        System.out.print("Jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();
        System.out.print("Jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

        // ===== Langkah 3: input nilai dengan nested loop =====
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0; // Langkah 4

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j]; // Langkah 4
            }

            // ===== Langkah 4: rata-rata tiap mahasiswa =====
            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        // ===== Langkah 5: rata-rata tiap mata kuliah =====
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }

        // ===== Pertanyaan Diskusi: totalPerSiswa dipindah ke luar loop =====
        // Caranya: hapus "double totalPerSiswa = 0;" di dalam loop luar Langkah 3,
        // lalu taruh di atas loop:
        // double totalPerSiswa = 0;
        // for (int i = 0; i < nilai.length; i++) { ... }
        // Hasilnya total menumpuk, jadi rata-rata mahasiswa ke-2 dan seterusnya salah.
        sc.close();
    }
}