import java.util.Scanner;

class Studi_Kasus_Ganjil_Genap {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if(n < 1){
            System.out.print("Angka harus lebih besar dari 0.");
        } else {
            int jumlah_Ganjil = 0;
            int jumlah_Genap = 0;

            String result_Genap = "";
            String result_Ganjil = "";

            for(int i = 1; i <= n; i++){
                if(i % 2 == 0){
                    result_Genap += i + " ";
                    jumlah_Genap++;
                } else {
                    result_Ganjil += i + " ";
                    jumlah_Ganjil++;
                }
            }
            System.out.println("Genap: " + result_Genap);
            System.out.println("Ganjil: " + result_Ganjil);
            System.out.println("Jumlah Ganjil: " + jumlah_Ganjil);
            System.out.println("Jumlah Genap: " + jumlah_Genap);
        }
    }
}
