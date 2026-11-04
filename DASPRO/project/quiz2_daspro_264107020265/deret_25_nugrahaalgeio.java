package project.quiz2_daspro_264107020265;
import java.util.Scanner;
public class deret_25_nugrahaalgeio {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("masukan jumlah deret ");
    int deret = sc.nextInt();
    
    if (deret < 0) {
      System.out.println("eror: deret harus lebih dari 0");
    } else {
      String hasil = "";
      int jmlhgenap = 0;
      int jmlhganjil = 0;
      int jmlhlipat3 = 0;

      for (int i = 1; i <= deret; i++) {
        hasil += i + " ";
        if (i % 2 == 0) {
          jmlhgenap+= i;
        } else {
          jmlhganjil+= i;
        } 
        if (i % 3 == 0) {
          jmlhlipat3+= i;
        }
      }
      System.out.println("Deret: " + hasil);
      System.out.println("Jumlah bilangan genap: " + jmlhgenap);
      System.out.println("Jumlah bilangan ganjil: " + jmlhganjil);
      System.out.println("Jumlah bilangan kelipatan 3: " + jmlhlipat3);
      sc.close();
    }
  }
}