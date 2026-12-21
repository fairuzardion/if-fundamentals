package Basic;
import java.util.Scanner;

public class Factorial{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        int input = scan.nextInt();

        if(input < 1){
            System.out.println("Input harus lebih besar dari 0.");
        } else{
            
        int result = 1;

        for(int i = 1; i <= input; i++){
            result *= i;
        }

        System.out.print("The factorial of: " + input + " is " + result);
        }
    }
}
