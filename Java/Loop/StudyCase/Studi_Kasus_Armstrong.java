import java.util.Scanner;

public class Studi_Kasus_Armstrong {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = scan.nextInt();

        if (angka < 1) {
            System.out.println("Masukkan angka setidaknya 1.");
            return;
        }

        else {

            int jumlah_Digit = 0;

            for (int i = angka; i > 0; i /= 10) {
                jumlah_Digit++;
            }

            long simpan_Pangkat = 0;
            for (int x = angka; x > 0; x /= 10) {
                int ambil_Angka_Belakang = x % 10;

                long hasil_Pangkat = 1;
                for (int y = 0; y < jumlah_Digit; y++) {
                    hasil_Pangkat *= ambil_Angka_Belakang;
                }
                simpan_Pangkat += hasil_Pangkat;
            }
            System.out.println("Total digit: " + jumlah_Digit);
            System.out.println("Total hasil pangkat: " + simpan_Pangkat);
            System.out.println("Apakah armstrong?: " + (angka == simpan_Pangkat));
        }

    }
}