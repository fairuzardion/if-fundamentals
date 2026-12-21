import java.util.Scanner;

public class Studi_Kasus_Ganjil_Genap_Array {
  public static void main(String args[]) {
    Scanner scan = new Scanner(System.in);

    int arr[] = new int[10];
      
    System.out.println("Masukkan 10 bilangan: ");
    for(int i = 0; i < arr.length; i++){
        arr[i] = scan.nextInt();
    }

    int jumlah_Ganjil = 0;
    int jumlah_Genap = 0;
    
    String hasil_Genap = "";
    String hasil_Ganjil = "";

    for(int i = 0; i < arr.length; i++){
        if(arr[i] % 2 == 0){
            jumlah_Genap += 1;
            hasil_Genap += arr[i] + " ";
        } else {
            jumlah_Ganjil += 1;
            hasil_Ganjil += arr[i] + " ";
        }
    }

    System.out.println("Bilangan genap: " + hasil_Genap);
    System.out.println("Bilangan ganjil: " + hasil_Ganjil);
    System.out.println("Jumlah genap: " + jumlah_Genap);
    System.out.println("Jumlah ganjil: " + jumlah_Ganjil);
  }
}
