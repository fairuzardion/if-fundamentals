import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        String input = scan.next();
        String temp = "";

        for(int i = input.length(); i >= 0; i--){
            temp += input.charAt(i);
        }

        System.out.print((temp == input) ? "palindrome" : "not a palindrome");
    }
}