import java.util.Scanner;

public class palindrome_angka{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);

    int input = scan.nextInt();
    
    int temp = input;

    int reverse = 0;

    for(int i = temp; i > 0; i /= 10){
      int balik = (reverse * 10) + (i % 10);
      reverse = balik;
    }

    System.out.println("is palindrome?: " + (reverse == input));
    System.out.println("and the reverse is: " + reverse);
  }
}
