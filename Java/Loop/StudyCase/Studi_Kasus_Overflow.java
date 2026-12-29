import java.util.Scanner;

public class Studi_Kasus_Overflow{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        long hasil = 1;
        System.out.println("Masukkan jumlah angka minimal 1.:");
        int n = scan.nextInt();
        boolean overflow = false;

        for(int i = 2; i <= n; i++){
            if(hasil > Long.MAX_VALUE / i){
                overflow = true;
                break;
            };
            hasil *= i;
        }

        if(overflow){
            System.out.println("Overflow nilai " + n + " melebihi batas!");
        } else {
            System.out.println(n + "! = " + hasil);
        }
    } 
}