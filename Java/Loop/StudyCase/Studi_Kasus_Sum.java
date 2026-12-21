import java.util.Scanner;

public class Studi_Kasus_Sum {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka: ");
        int jumlah_Angka = scan.nextInt();

        if(jumlah_Angka < 1){
            System.out.println("Masukkan angka minimal 1.");
            return;
        }

        int jumlah_Positif = 0;
        int jumlah_Negatif = 0;
        int result_Sum = 0;

        System.out.println("Masukkan " + jumlah_Angka + " angka: ");
        for (int i = 0; i < jumlah_Angka; i++) {
            int isi_Angka = scan.nextInt();
            if (isi_Angka > 0) {
                result_Sum += isi_Angka;
                jumlah_Positif++;
            } else if (isi_Angka < 0) {
                jumlah_Negatif++;
            }
        }
        System.out.println("Hasil SUM: " + result_Sum);
        System.out.println("Jumlah positif: " + jumlah_Positif);
        System.out.println("Jumlah negatif: " + jumlah_Negatif);

        scan.close();
    }
}
