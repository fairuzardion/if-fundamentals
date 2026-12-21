# Scanner

`Scanner` dipakai untuk membaca input dari keyboard.

```java
import java.util.Scanner;

public class ContohInput {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Umur: ");
        int umur = scan.nextInt();
        scan.nextLine(); // buang sisa enter

        System.out.print("Nama lengkap: ");
        String nama = scan.nextLine();

        System.out.println(nama + ", " + umur + " tahun");
        scan.close();
    }
}
```

| Method | Membaca |
|---|---|
| `nextInt()` | bilangan bulat |
| `nextLong()` | bilangan bulat besar |
| `nextDouble()` | desimal |
| `next()` | satu kata |
| `nextLine()` | satu baris penuh |

Setelah `nextInt()`, tombol enter masih tersisa. Panggil `nextLine()` sekali sebelum membaca teks.
