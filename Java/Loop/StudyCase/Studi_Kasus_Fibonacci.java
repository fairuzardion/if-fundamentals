import java.util.Scanner;

// Mencetak n suku pertama deret Fibonacci beserta totalnya.
public class Studi_Kasus_Fibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if (n <= 0) {
            System.out.print("angka suku harus lebih besar dari 0.");
            return;
        }

        long current = 0;
        long next = 1;
        long total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print(current + " ");
            total += current;

            long sum = current + next;
            current = next;
            next = sum;
        }

        System.out.println();
        System.out.print("Total deret: " + total);
    }
}
