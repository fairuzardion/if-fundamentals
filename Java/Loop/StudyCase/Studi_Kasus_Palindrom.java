import java.util.Scanner;

public class Studi_Kasus_Palindrom{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine().toLowerCase().trim();

        String reverse = "";

        for(int i = input.length() - 1; i >= 0; i--){
            reverse += input.charAt(i);
        }

        if(reverse.equalsIgnoreCase(input)){
            System.out.print(input + " adalah palindrome.");
        } else {
            System.out.print(input + " bukan palindrome.");
        }

    }
}
