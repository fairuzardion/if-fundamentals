import java.util.Scanner;

public class palindrom{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);
    String input = scan.nextLine();

    String reverse = "";

    for(int i = input.length() - 1; i >= 0; i--){
      reverse += input.charAt(i);
    }

    if(reverse.equalsIgnoreCase(input)){
      System.out.println("Palindrome");
    } else {
      System.out.println("Tidak palindrom");
    }
  }
}
