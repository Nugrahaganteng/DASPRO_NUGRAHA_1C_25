package project.quiz2_daspro_264107020265;

import java.util.Scanner;

public class pola_25_nugrahaalgeio {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String jawab;

        do {
            System.out.print("Masukkan n (1-9): ");
            int n = scan.nextInt();

            if (n < 1 || n > 9) {
                System.out.println("Error: n harus 1 sampai 9");
            } else {
           
                System.out.println("Pola A:");
                for (int i = 1; i <= n; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                        if (j < i) System.out.print(" ");
                    }
                    System.out.println();
                }

              
                System.out.println();
                System.out.println("Pola B:");
                int r = 1;
                while (r <= n) {
                    int s = 1;
                    while (s <= n - r) {
                        System.out.print(" ");
                        s++;
                    }
                    int b = 1;
                    while (b <= 2 * r - 1) {
                        System.out.print("*");
                        b++;
                    }
                    System.out.println();
                    r++;
                }
            }

            System.out.print("Ulangi? (y/t): ");
            jawab = scan.next();
            System.out.println();
        } while (jawab.equalsIgnoreCase("y"));
        scan.close();
    }
}