import java.util.Scanner;

public class ContohScanner {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Umur: ");
        int umur = scan.nextInt();
        scan.nextLine(); // buang sisa enter

        System.out.print("Nama: ");
        String nama = scan.nextLine();

        System.out.println();
        System.out.println(nama + ", " + umur + " tahun");
    }
}
