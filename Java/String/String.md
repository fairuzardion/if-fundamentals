# String

String adalah kumpulan karakter. Di Java, String adalah object dan **immutable** (isinya tidak bisa diubah).

```java
String s = "Informatika";
```

## Method yang sering dipakai

| Method | Fungsi | Hasil untuk `s` |
|---|---|---|
| `s.length()` | panjang | `11` |
| `s.charAt(0)` | karakter di index | `'I'` |
| `s.substring(0, 4)` | potong | `"Info"` |
| `s.toLowerCase()` | huruf kecil | `"informatika"` |
| `s.contains("form")` | mengandung | `true` |
| `s.indexOf('o')` | posisi pertama | `3` |

`trim()` dipakai untuk membuang spasi di awal dan akhir.

## Membandingkan String

Pakai `equals()`, bukan `==`. Operator `==` membandingkan referensi, bukan isi.

```java
if (input.equals("skill")) { }
if (input.equalsIgnoreCase("SKILL")) { }
```

## StringBuilder

Kalau menggabung teks berkali-kali di dalam loop, `StringBuilder` lebih efisien.

```java
String balik = new StringBuilder("abc").reverse().toString(); // "cba"
```
