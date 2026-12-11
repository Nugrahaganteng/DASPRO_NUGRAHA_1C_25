package project.jobsheet14;

public class Percobaan1_Pertanyaan2 {

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        int[] angka = {0, 1, 5};

        for (int i = 0; i < angka.length; i++) {
            System.out.println("n = " + angka[i]);
            System.out.println("Rekursif : " + faktorialRekursif(angka[i]));
            System.out.println("Iteratif : " + faktorialIteratif(angka[i]));
            System.out.println();
        }
    }
}