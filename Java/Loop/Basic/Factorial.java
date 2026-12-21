import java.util.Scanner;

public class Factorial{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        int input = scan.nextInt();

        if(input < 0 || input > 20){
            System.out.println("Input harus antara 0 sampai 20.");
        } else{
            long result = 1;

            for(int i = 1; i <= input; i++){
                result *= i;
            }

            System.out.print("The factorial of: " + input + " is " + result);
        }
    }
}
