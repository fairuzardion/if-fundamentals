import java.util.Scanner;

public class Factorial{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        int input = scan.nextInt();

        int result = 0;

        for(int i = 0; i < input; i++){
            result *= i;
        }

        System.out.print("The factorial of" + n + " = " + result);
    }
}