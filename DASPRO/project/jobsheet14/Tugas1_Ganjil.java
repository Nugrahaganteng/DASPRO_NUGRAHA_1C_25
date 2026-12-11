package project.jobsheet14;

import java.util.Scanner;

public class Tugas1_Ganjil {

    static int jumlahRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + jumlahRekursif(n - 1);
        }
    }

    static int jumlahIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + (2 * i - 1);
        }
        return total;
    }

    static void cetakDeret(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i - 1);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();
        System.out.println();

        System.out.println("Rekursif:");
        cetakDeret(n);
        System.out.println(" = " + jumlahRekursif(n));
        System.out.println();

        System.out.println("Iteratif:");
        cetakDeret(n);
        System.out.println(" = " + jumlahIteratif(n));
    }
}