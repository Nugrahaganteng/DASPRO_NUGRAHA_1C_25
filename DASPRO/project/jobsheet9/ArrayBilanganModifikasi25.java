import java.util.Arrays;

public class ArrayBilanganModifikasi25 {
    public static void main(String[] args) {
        
        int[] bil = {5, 13, -7, 17};

        System.out.println("=== Soal 2: inisialisasi langsung ===");
        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }

        
        System.out.println("\n=== Soal 3: tampilkan nilai dan double ===");
        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));
        }

        
        System.out.println("\n=== Soal 4: kondisi i <= 4 ===");
        try {
            for (int i = 0; i <= 4; i++) {
                System.out.println("bil[" + i + "] = " + bil[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n" + Arrays.toString(bil));
    }
}
