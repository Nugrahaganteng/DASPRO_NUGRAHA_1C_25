package tugasteori.pertemuan13;
import java.util.Scanner;

public class latihan1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] survei = new int[10][6];

        int totalKeseluruhan = 0;

      
        System.out.println("=== SURVEI KEPUASAN PELANGGAN ===");

        for (int i = 0; i < survei.length; i++) {

            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < survei[i].length; j++) {

                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    survei[i][j] = input.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Nilai harus antara 1 sampai 5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);

            }
        }

   
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < survei.length; i++) {

            int totalResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }

            double rataRata = (double) totalResponden / 6;

            System.out.println("Responden " + (i + 1) +
                    " : " + rataRata);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < 6; j++) {

            int totalPertanyaan = 0;

            for (int i = 0; i < 10; i++) {
                totalPertanyaan += survei[i][j];
            }

            double rataRata = (double) totalPertanyaan / 10;

            System.out.println("Pertanyaan " + (j + 1) +
                    " : " + rataRata);
        }

    
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                totalKeseluruhan += survei[i][j];
            }
        }

        double rataKeseluruhan = (double) totalKeseluruhan / 60;

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Total nilai : " + totalKeseluruhan);
        System.out.println("Rata-rata   : " + rataKeseluruhan);

        input.close();
    }
}
