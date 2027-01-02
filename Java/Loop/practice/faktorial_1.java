import java.util.Scanner;

public class faktorial_1{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);
    
    System.out.println("Masukkan ingin faktorial berapa: ");
    int n = scan.nextInt();
    

    if(n <= 0){

      System.out.println("Masukkan angka setidaknya 1.");

    } else {

    long faktorial = 1;

    for(int i = 1; i <= n; i++){
      faktorial *= i;
      System.out.println("Faktorial ke-" + i + "! = " + faktorial);
    }
   }
  }
}
