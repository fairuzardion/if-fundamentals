import java.util.Scanner;

public class Studi_Kasus_Palindrome_Angka {
    
    public static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    
    System.out.print("Masukkan angka untuk mengecek palindrome: ");
    long angka = scan.nextLong();

    if(angka < 0){
        System.out.println("Masukkan angka lebih dari 0.");
        return;
    }

    long reverse = 0;

    for(long i = angka; i > 0; i /= 10){
        long digit = i % 10;
        reverse = (reverse * 10) + digit;
    }

    System.out.println("hasil dibalik: " + reverse);
    System.out.println("Status palindrome: " + (angka == reverse));
    
    scan.close();
    }
}