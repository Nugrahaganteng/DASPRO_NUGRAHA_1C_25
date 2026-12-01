package project.jobsheet11;

import java.util.Scanner;

public class KafeDiskon25  {

    public static int hitungTotalHarga25(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon = diskon + (total * 10 / 100);
        }

        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nomor menu: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item: ");
        int banyakItem = sc.nextInt();
        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();
        System.out.print("Apakah member (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");

        int total = hitungTotalHarga25(pilihanMenu, banyakItem);
        int diskon = hitungDiskon(total, kodePromo, isMember);
        int bayar = total - diskon;

        System.out.println("\nTotal harga   : Rp" + total);
        System.out.println("Besar diskon  : Rp" + diskon);
        System.out.println("Total dibayar : Rp" + bayar);

        sc.close();
    }
}
