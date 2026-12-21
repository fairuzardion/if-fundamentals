import java.util.Scanner;

// Mencetak n suku pertama deret Fibonacci.
public class Fibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        long current = 0;
        long next = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(current + " ");
            long sum = current + next;
            current = next;
            next = sum;
        }
    }
}
