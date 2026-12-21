import java.util.Scanner;

public class Studi_Kasus_Ganjil_Genap_Array {
  public static void main(String args[]) {
    Scanner scan = new Scanner(System.in);

    int arr[] = new int[10];
      
    System.out.println("Masukkan 10 bilangan: ");
    int input_1 = scan.nextInt();
    int input_2 = scan.nextInt();
    int input_3 = scan.nextInt();
    int input_4 = scan.nextInt();
    int input_5 = scan.nextInt();
    int input_6 = scan.nextInt();
    int input_7 = scan.nextInt();
    int input_8 = scan.nextInt();
    int input_9 = scan.nextInt();
    int input_10 = scan.nextInt();

    arr[0] = input_1;
    arr[1] = input_2;
    arr[2] = input_3;
    arr[3] = input_4;
    arr[4] = input_5;
    arr[5] = input_6;
    arr[6] = input_7;
    arr[7] = input_8;
    arr[8] = input_9;
    arr[9] = input_10;
    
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
