import java.util.Scanner;

public class Studi_Kasus_Ganjil_Genap_Inside_For {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        
        int jumlah_Ganjil = 0;
        int jumlah_Genap = 0;

        String hasil_Ganjil = "";
        String hasil_Genap = "";

        System.out.println("Masukkan 10 angka: ");

        for(int i = 0; i < 10; i++){
            int input = scan.nextInt();

            if(input % 2 == 0){
                jumlah_Genap += 1;
                hasil_Genap += input + " ";
            } else {
                jumlah_Ganjil += 1;
                hasil_Ganjil += input + " ";
            }
        }

        System.out.println("Bilangan ganjil: " + hasil_Ganjil);
        System.out.println("Bilangan genap: " + hasil_Genap);
        System.out.println("Jumlah ganjil: " + jumlah_Ganjil);
        System.out.println("Jumlah genap: " + jumlah_Genap);
    }
}
