import java.util.Scanner;

public class palindrome_text{
  public static void main(String[] args){

    Scanner scan = new Scanner(System.in);

    String input = scan.nextLine();

    String reverse = "";

    for(int i = input.length() - 1; i >= 0; i--){
      reverse += input.charAt(i);
    }

    if(reverse.equalsIgnoreCase(input)){
      System.out.println(input + " adalah palindrome");
    } else {
      System.out.println(input + " tidak palindrome");
    }
  }
}
