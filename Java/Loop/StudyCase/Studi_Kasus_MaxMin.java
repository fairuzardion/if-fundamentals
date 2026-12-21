import java.util.Scanner;

public class Studi_Kasus_MaxMin {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        System.out.print("Masukkan jumlah untuk suku ke-n: ");
        int n = scan.nextInt();

        int max = 0;
        int min = 0;

        if(n < 1){
            System.out.println("Masukkan angka minimal 1.");
            return;
        } else {
            int[] ArrInt = new int[n];

            System.out.println("Masukkan " + n + " angka: ");
            for(int i = 0; i < ArrInt.length; i++){
                int fillArrInt = scan.nextInt();
                ArrInt[i] = fillArrInt;
            }

            max = ArrInt[0];
            min = ArrInt[0];
            
            for(int i = 0; i < ArrInt.length; i++){

                if(ArrInt[i] > max){
                    max = ArrInt[i];
                } else if(ArrInt[i] < min){
                    min = ArrInt[i];
                }
            }
        }
        System.out.println("Nilai max: " + max);
        System.out.println("Nilai min: " + min);

        scan.close();
    }
}
