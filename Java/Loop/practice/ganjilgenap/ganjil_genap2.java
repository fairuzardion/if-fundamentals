import java.util.Scanner;

public class ganjil_genap2{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);

    System.out.println("Masukkan jumlah panjang angka: ");
    int jumlah_Panjang_Angka = scan.nextInt();


    if(jumlah_Panjang_Angka <= 0){
      System.out.println("Masukkan angka jumlah panjang setidaknya 1.");
    } else {

    int jumlah_Ganjil = 0;
    int jumlah_Genap = 0;
    String ganjil = "";
    String genap = "";

      for(int i = 1; i <= jumlah_Panjang_Angka; i++){
        System.out.println("Masukkan angka ke-" + i + ":");
        int angka = scan.nextInt();
        if(angka % 2 == 0){
          jumlah_Genap++;
          genap += angka + " ";
        } else {
          jumlah_Ganjil++;
          ganjil += angka + " ";
        }
      }

      System.out.println("Genap: " + genap);
      System.out.println("Ganjil: " + ganjil);
      System.out.println("Jumlah genap: " + jumlah_Genap);
      System.out.println("Jumlah ganjil: " + jumlah_Ganjil);
    }
  }
}
