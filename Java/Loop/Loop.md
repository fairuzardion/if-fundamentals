# Looping

Looping adalah cara untuk mengulang sebuah eksekusi tanpa menulis kodenya berkali-kali.

```java
System.out.println("test");
System.out.println("test");
System.out.println("test");
```

Itu sama dengan:

```java
int x = 0;
while (x < 3) {
    System.out.println("test");
    x++;
}
```

## Jenis loop

```java
// for: jumlah perulangan sudah diketahui
for (int i = 0; i < 3; i++) { }

// while: cek kondisi dulu, baru jalan
while (kondisi) { }

// do-while: jalan minimal satu kali
do { } while (kondisi);
```

`break` menghentikan loop, `continue` lompat ke putaran berikutnya.

## Latihan

- Dasar: [Basic](Basic)
- Studi kasus: [StudyCase](StudyCase)
