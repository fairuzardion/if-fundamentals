# Variable

Variable adalah tempat untuk menyimpan nilai di memori, supaya bisa dipakai lagi nanti.

## Cara membuat

```java
int umur;              // deklarasi
umur = 19;             // pengisian nilai
String nama = "Budi";  // deklarasi sekaligus inisialisasi
```

## Aturan penamaan

- Boleh huruf, angka, `_`, dan `$`, tapi tidak boleh diawali angka.
- Tidak boleh memakai keyword seperti `int` atau `class`.
- Huruf besar dan kecil dibedakan (`nilai` beda dengan `Nilai`).
- Kebiasaan di Java memakai camelCase, contoh `jumlahGenap`.

## Jenis variable

- **Local**: dibuat di dalam method, wajib diisi sebelum dipakai.
- **Instance**: dibuat di dalam class, dimiliki tiap object.
- **Static**: ditandai `static`, dipakai bersama oleh semua object.

Tambahkan `final` kalau nilainya tidak boleh diubah: `final double PI = 3.14159;`
