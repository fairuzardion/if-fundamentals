import java.util.Scanner;

public class Studi_Kasus_Factorial{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        if(n < 1){
            System.out.print("input minimal bernilai 1.");
            return;
        }

        long hasil = 1;
        for(int i = 1; i <= n; i++){
            
            hasil *= i;
            System.out.println(i + "! = " + hasil);
            
        }
    }
}
