# Percabangan

Percabangan membuat program memilih jalan berdasarkan syarat.

```java
int nilai = 75;

if (nilai >= 80) {
    System.out.println("A");
} else if (nilai >= 70) {
    System.out.println("B");
} else {
    System.out.println("C");
}
```

Kalau pilihannya nilai tertentu, bisa pakai `switch`:

```java
switch (pilihan) {
    case 1:
        System.out.println("Warrior");
        break;
    case 2:
        System.out.println("Mage");
        break;
    default:
        System.out.println("Tidak ada");
}
```

Ada juga bentuk singkat (ternary): `String status = (n % 2 == 0) ? "genap" : "ganjil";`
