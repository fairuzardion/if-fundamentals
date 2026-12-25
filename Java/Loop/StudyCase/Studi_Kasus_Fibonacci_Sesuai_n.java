import java.util.Scanner;

public class Studi_Kasus_Fibonacci_Sesuai_n {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        int basis_Awal = 0;
        int baris_Kedua = 1;

        long result_Fib = 0;

        System.out.println("Urutan fibonacci: ");

        if (basis_Awal == 0)
            System.out.print(basis_Awal + " ");
        if (baris_Kedua == 1)
            System.out.print(baris_Kedua + " ");

        for (int i = 1; i < n + 2; i++) {
            int baris_Ketiga = basis_Awal + baris_Kedua;
            basis_Awal = baris_Kedua;
            baris_Kedua = baris_Ketiga;
            result_Fib = baris_Ketiga;
            i++;
            System.out.print(baris_Ketiga + " ");
        }
        System.out.println();
        System.out.println("suku ke-" + n + " adalah: " + (result_Fib));

    }
}