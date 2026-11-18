package project.jobsheet10;

import java.util.Scanner;

public class BioskopWithScanner25{
    public static void main(String[] args) {
        // ===== Percobaan 2, Langkah 1: kerangka =====
        Scanner sc = new Scanner(System.in);
        int baris = 0, kolom = 0, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        // ===== Soal 2: menu (Langkah 2 ada di dalam menu 1) =====
        while (true) {
            System.out.println("\nMenu");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                // ===== Langkah 2: input penonton dengan Scanner =====
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();

                    while (true) {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        // ===== Soal 3: baris atau kolom tidak tersedia =====
                        if (baris < 1 || baris > penonton.length) {
                            System.out.println("Baris tidak tersedia, pilih 1 sampai " + penonton.length);
                            continue;
                        }
                        if (kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Kolom tidak tersedia, pilih 1 sampai " + penonton[baris - 1].length);
                            continue;
                        }

                        // ===== Soal 4: kursi sudah terisi =====
                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1]);
                            continue;
                        }
                        break;
                    }

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = sc.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\nDaftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        // ===== Soal 5: kursi kosong tampil *** =====
                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                break;
            } else {
                System.out.println("Menu tidak ada");
            }
        }

        // ===== Pertanyaan Diskusi =====
        // 1. Kalau yang diketik huruf, nextInt() error InputMismatchException.
        //    Cara menanganinya (ganti pembacaan angka dengan ini):
        //    try {
        //        baris = sc.nextInt();
        //    } catch (java.util.InputMismatchException e) {
        //        System.out.println("Input harus angka!");
        //        sc.nextLine();
        //    }
        // 2. Kalau ukuran kursi dari pengguna, ganti new String[4][2] dengan:
        //    int jumlahBaris = sc.nextInt();
        //    int jumlahKolom = sc.nextInt();
        //    String[][] penonton = new String[jumlahBaris][jumlahKolom];
        sc.close();
    }
}