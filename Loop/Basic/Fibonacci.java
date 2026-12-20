package Basic;
import java.util.Scanner;

public class Fibonacci{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        int initial_Values = 0;
        int second_Fib_Line = 1;

        if(initial_Values == 0) System.out.print(initial_Values + " ");
        if(second_Fib_Line == 1) System.out.print(second_Fib_Line + " ");

        for(int i = 1; i <= n; i++){
            int third_Fib_Line = initial_Values + second_Fib_Line;
            initial_Values = second_Fib_Line;
            second_Fib_Line = third_Fib_Line;
            System.out.print(third_Fib_Line + " ");
        }
    }
}