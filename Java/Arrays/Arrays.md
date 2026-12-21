# Arrays

Array menyimpan banyak nilai bertipe sama dalam satu variable. Ukurannya tetap dan index mulai dari `0`.

```java
int[] kosong = new int[5];       // isinya 0 semua
int[] angka = {10, 20, 30};
System.out.println(angka[0]);    // 10
System.out.println(angka.length); // 3
```

Mengakses index di luar batas (`angka[3]`) memunculkan `ArrayIndexOutOfBoundsException`.

## Perulangan pada array

```java
for (int i = 0; i < angka.length; i++) {
    System.out.println(angka[i]);
}

for (int nilai : angka) {   // for-each
    System.out.println(nilai);
}
```

## Array 2 dimensi

```java
int[][] matriks = {{1, 2}, {3, 4}};
System.out.println(matriks[1][0]); // 3
```

Contoh pemakaian: [RPGFighter](../Tasks/RPGFighter.java).
