package project.jobsheet11;

import java.util.Scanner;

public class HitungBalokTukar25  {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan panjang");
        int p = input.nextInt();
        System.out.println("Masukkan lebar");
        int l = input.nextInt();
        System.out.println("Masukkan tinggi");
        int t = input.nextInt();

        System.out.println("hitungVolume(t, p, l) = " + hitungVolume(t, p, l));
        System.out.println("hitungVolume(p, l, t) = " + hitungVolume(p, l, t));

        System.out.println("kurang(10, 3) = " + kurang(10, 3));
        System.out.println("kurang(3, 10) = " + kurang(3, 10));

        input.close();
    }
}
