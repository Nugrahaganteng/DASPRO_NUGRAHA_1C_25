package project.jobsheet10;

public class Bioskop25 {
    public static void main(String[] args) {
        // ===== Percobaan 1, Langkah 2: deklarasi array =====
        String[][] penonton = new String[4][2];

        // ===== Langkah 3: isi elemen =====
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana"; // Soal 3: kalau baris ini dihapus, Hana tampil null (sesuai Kode 5)

        // ===== Langkah 4: tampilkan semua elemen =====
        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

        // ===== Soal 4 (dan 5): panjang array dan panjang tiap baris =====
        System.out.println();
        System.out.println(penonton.length);
        System.out.println(penonton[0].length);
        System.out.println(penonton[1].length);
        System.out.println(penonton[2].length);
        System.out.println(penonton[3].length);

        // ===== Soal 6: panjang tiap baris dengan for =====
        System.out.println();
        System.out.println(penonton.length);
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + penonton[i].length);
        }

        // ===== Soal 7: panjang tiap baris dengan foreach =====
        System.out.println();
        System.out.println(penonton.length);
        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        // ===== Soal 8: penonton baris ke-3 dengan for =====
        System.out.println();
        System.out.println("Penonton pada baris ke-3: ");
        for (int i = 0; i < penonton[2].length; i++) {
            System.out.println(penonton[2][i]);
        }

        // ===== Soal 9: penonton baris ke-3 dengan foreach =====
        System.out.println();
        System.out.println("Penonton pada baris ke-3: ");
        for (String i : penonton[2]) {
            System.out.println(i);
        }

        // ===== Soal 10: penonton tiap baris dengan String.join =====
        System.out.println();
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }

        // ===== Pertanyaan Diskusi: baris null vs elemen null =====
        // Dikomentari karena baris kedua bikin error (NullPointerException).
        // Hapus tanda // kalau mau mencobanya.
        // penonton[1][0] = null;
        // System.out.println(penonton[1].length);
        // penonton[1] = null;
        // System.out.println(penonton[1].length);
    }
}