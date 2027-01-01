import java.util.Scanner;

public class fibonacci_1{
  public static void main(String[] args){
    
    Scanner scan = new Scanner(System.in);

    int n = scan.nextInt();

    int basis = 0;
    int baris_1 = 1;

    if(basis == 0){
      System.out.print(basis + " ");
    }

    if(baris_1 == 1){
      System.out.print(1 + " ");
    }

    for(int i = 0; i < n - 2; i++){
      int baris_3 = basis + baris_1;
      basis = baris_1;
      baris_1 = baris_3;
      System.out.print(baris_3 + " ");
    }
  }
}
