import java.util.Scanner;

public class ganjil_genap{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);

    int jumlah_n = scan.nextInt();
    
    if(jumlah_n <= 0){
      System.out.println("Masukkan jumlah angka setidaknya 1.");
    } else {
    int jumlah_Ganjil = 0;
    int jumlah_Genap = 0;

    String angka_Ganjil = "";
    String angka_Genap = "";

    int angka_ke = 1;

    for(int i = 0; i < jumlah_n; i++){
      System.out.println("masukkan angka ke-" + angka_ke + ":");
      angka_ke++;
      int input = scan.nextInt();
        if(input % 2 == 0){
          jumlah_Genap++;
          angka_Genap += input + " ";
        } else {
          jumlah_Ganjil++;
          angka_Ganjil += input + " ";
        }
      }

    System.out.println("angka ganjil: " + angka_Ganjil);
    System.out.println("angka genap: " + angka_Genap);
    System.out.println("jumlah ganjil: " + jumlah_Ganjil);
    System.out.println("jumlah genap: " + jumlah_Genap);
    }
  }
}
