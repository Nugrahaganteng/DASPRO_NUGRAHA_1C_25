package tugasteori.pertemuan13;
import java.util.Scanner;

public class contoh2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] kota = {
            "Tokyo", "Osaka", "Sapporo",
            "Fukuoka", "Naha"
        };

        double[][] suhu = new double[5][7];


        for (int i = 0; i < suhu.length; i++) {
            System.out.println("\nKota " + kota[i]);

            for (int j = 0; j < suhu[i].length; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                suhu[i][j] = input.nextDouble();
            }
        }

     
        double tertinggi = suhu[0][0];
        double terendah = suhu[0][0];

        int kotaTertinggi = 0;
        int hariTertinggi = 0;

        int kotaTerendah = 0;
        int hariTerendah = 0;


        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {

                if (suhu[i][j] > tertinggi) {
                    tertinggi = suhu[i][j];
                    kotaTertinggi = i;
                    hariTertinggi = j;
                }

                if (suhu[i][j] < terendah) {
                    terendah = suhu[i][j];
                    kotaTerendah = i;
                    hariTerendah = j;
                }
            }
        }

     
        System.out.println("\n===== HASIL PENGUKURAN SUHU =====");

        System.out.println("Suhu Tertinggi : " + tertinggi + " derajat");
        System.out.println("Kota           : " + kota[kotaTertinggi]);
        System.out.println("Hari ke        : " + (hariTertinggi + 1));

        System.out.println("\nSuhu Terendah  : " + terendah + " derajat");
        System.out.println("Kota           : " + kota[kotaTerendah]);
        System.out.println("Hari ke        : " + (hariTerendah + 1));

        input.close();
    }
}
