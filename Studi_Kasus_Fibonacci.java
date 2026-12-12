import java.util.Scanner;

public class Studi_Kasus_Fibonacci{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if(n <= 0){
            System.out.print("angka suku harus lebih besar dari 0.");
            return;
        } else {

        int basis = 0;
        int second_Line = 1;
        long total = 0;
        String fib = "";

        if(basis == 0) System.out.print(basis + " ");
        if(second_Line == 1) System.out.print(second_Line + " ");

        for(int i = 0; i <= n - 3; i++){
            
            int third_Line = basis + second_Line;
            basis = second_Line;
            second_Line = third_Line;

            fib += third_Line + " ";
            total += third_Line;
        }
        
            System.out.println(fib);
            System.out.print("Total deret: " + (total + 1));
        }
    }
}