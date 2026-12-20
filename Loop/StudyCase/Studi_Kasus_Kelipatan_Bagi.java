import java.util.Scanner;

public class Studi_Kasus_Kelipatan_Bagi{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan angka kelipatan: ");
        int angka_Pembagi = scan.nextInt();
        System.out.println("Masukkan jumlah angka: ");
        int suku_Ke_n = scan.nextInt();

        String hasilKelipatan = "";
        int penampungKelipatan = 0;
        int jumlah_Kelipatan_Dari = 0;

        if(angka_Pembagi < 1 || suku_Ke_n < 1){
                System.out.println("Angka harus lebih besar dari 0 setidaknya 1.");
                return;
        }

        System.out.println("Masukkan isi angka: ");
        for(int i = 0; i < suku_Ke_n; i++){
            int penampung_Angka = scan.nextInt();
            if(penampung_Angka % angka_Pembagi == 0){
                hasilKelipatan += penampung_Angka + " ";
                penampungKelipatan += penampung_Angka;
                jumlah_Kelipatan_Dari++;
            }
        }

        double rata2 = 0;

        if(jumlah_Kelipatan_Dari > 0){
            rata2 = (double)penampungKelipatan / jumlah_Kelipatan_Dari;
        } else {
            System.out.println(penampungKelipatan);
        }

        System.out.println("Kelipatan dari " + angka_Pembagi + " adalah: " + hasilKelipatan);
        System.out.println("Rata-rata dari kelipatan: " + rata2);

        scan.close();
    }
}