package project.jobsheet10;


import java.util.Arrays;

public class Numbers {
    public static void main(String[] args) {
        // ===== Percobaan 3, Langkah 2: array dengan panjang baris berbeda =====
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        // ===== Langkah 3: tampilkan tiap baris =====
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        // ===== Soal 2: Arrays.toString langsung ke myNumbers =====
        System.out.println();
        System.out.println(Arrays.toString(myNumbers));

        // ===== Soal 3: deepToString =====
        System.out.println();
        System.out.println(Arrays.deepToString(myNumbers));

        // ===== Soal 5: panjang tiap baris =====
        System.out.println();
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }

        // ===== Soal 7: ganti baris ke-0 dengan array baru =====
        System.out.println();
        myNumbers[0] = new int[7];
        System.out.println(myNumbers.length);
        System.out.println(myNumbers[0].length);

        // ===== Diskusi 1: salin referensi =====
        System.out.println();
        int[][] salinan = myNumbers;
        salinan[0][0] = 99;
        System.out.println(myNumbers[0][0]);

        // ===== Diskusi 2: salin dengan perulangan =====
        int[][] salinanLoop = new int[myNumbers.length][];
        for (int i = 0; i < myNumbers.length; i++) {
            salinanLoop[i] = new int[myNumbers[i].length];
            for (int j = 0; j < myNumbers[i].length; j++) {
                salinanLoop[i][j] = myNumbers[i][j];
            }
        }
        salinanLoop[0][0] = 50;
        System.out.println("Pakai perulangan: " + myNumbers[0][0]);

        // ===== Diskusi 2: uji clone() =====
        int[][] hasilClone = myNumbers.clone();
        hasilClone[0][0] = 77;
        System.out.println("Pakai clone: " + myNumbers[0][0]);
    }
}