package project.jobsheet11;

public class TotalBelanja25  {

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int i = 0; i < harga.length; i++) {
            total = total + harga[i];
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total 1 harga : " + hitungTotalBelanja(15000));
        System.out.println("Total 3 harga : " + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 harga : " + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}
