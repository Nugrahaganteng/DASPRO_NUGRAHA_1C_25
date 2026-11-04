package project.quiz2_daspro_264107020265;

import java.util.Locale;
import java.util.Scanner;

public class nilai_25_nugrahaalgeio {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int jmlData = 0;
        int total = 0;
        int max = 0;
        int min = 100;
        int lulus = 0;

        System.out.print("Nilai: ");
        int nilai = scan.nextInt();

        while (nilai != -1) {
            if (nilai < 0 || nilai > 100) {
                System.out.println("Error: nilai harus 0 sampai 100");
            } else {
                jmlData++;
                total += nilai;

                if (nilai > max) max = nilai;
                if (nilai < min) min = nilai;
                if (nilai >= 60) lulus++;
            }

            System.out.print("Nilai: ");
            nilai = scan.nextInt();
        }

        if (jmlData == 0) {
            System.out.println("Tidak ada data nilai yang valid");
        } else {
            double rata = (double) total / jmlData;

            System.out.println("===== REKAP NILAI =====");
            System.out.println("Banyak data : " + jmlData);
            System.out.println(String.format(Locale.US, "Rata-rata   : %.2f", rata));
            System.out.println("Nilai max   : " + max);
            System.out.println("Nilai min   : " + min);
            System.out.println("Jumlah lulus: " + lulus);

            scan.close();
        }
    }
}