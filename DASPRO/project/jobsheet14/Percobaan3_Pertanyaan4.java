package project.jobsheet14;

import java.util.Scanner;

public class Percobaan3_Pertanyaan4 {

    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;
        double persen;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();
        System.out.print("Persentase laba (%) : ");
        persen = sc.nextDouble();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.println(hitungLaba(saldoAwal, tahun, persen));
        sc.close();
    }
}
