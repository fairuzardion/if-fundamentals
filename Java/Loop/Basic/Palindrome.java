import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        String input = scan.next();
        String temp = "";

        for(int i = input.length() - 1; i >= 0; i--){
            temp += input.charAt(i);
        }

        System.out.print(temp.equals(input) ? "palindrome" : "not a palindrome");
    }
}
