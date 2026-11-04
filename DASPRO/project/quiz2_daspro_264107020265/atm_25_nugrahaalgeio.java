package project.quiz2_daspro_264107020265;

import java.util.Scanner;

public class atm_25_nugrahaalgeio {

    static String formatRupiah(int val) {
        return "Rp " + String.format("%,d", val).replace(',', '.');
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int saldo = 1000000;
        int pilih;

        do {
            System.out.println("===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilihan: ");
            pilih = scan.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("Saldo Anda: " + formatRupiah(saldo));
                    break;
                case 2:
                    System.out.print("Nominal setor: ");
                    int setor = scan.nextInt();
                    if (setor <= 0) {
                        System.out.println("Error: nominal tidak valid");
                    } else {
                        saldo += setor;
                        System.out.println("Setor berhasil. Saldo: " + formatRupiah(saldo));
                    }
                    break;
                case 3:
                    System.out.print("Nominal tarik: ");
                    int tarik = scan.nextInt();
                    if (tarik <= 0) {
                        System.out.println("Error: nominal tidak valid");
                    } else if (tarik > saldo) {
                        System.out.println("Error: saldo tidak cukup");
                    } else {
                        saldo -= tarik;
                        System.out.println("Tarik berhasil. Saldo: " + formatRupiah(saldo));
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
            System.out.println();
        } while (pilih != 4);
        scan.close();
    }
}