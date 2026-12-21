# Data Types

Tipe data menentukan jenis nilai yang bisa disimpan sebuah variable.

## Primitive

| Tipe | Ukuran | Isi | Contoh |
|---|---|---|---|
| `byte` | 8 bit | -128 sampai 127 | `byte a = 10;` |
| `short` | 16 bit | -32.768 sampai 32.767 | `short b = 1000;` |
| `int` | 32 bit | sekitar ±2,1 miliar | `int c = 50000;` |
| `long` | 64 bit | bilangan bulat besar | `long d = 10000000000L;` |
| `float` | 32 bit | desimal, ±7 digit presisi | `float e = 3.14f;` |
| `double` | 64 bit | desimal, ±15 digit presisi | `double f = 3.14;` |
| `char` | 16 bit | satu karakter | `char g = 'A';` |
| `boolean` | tergantung JVM | `true` / `false` | `boolean h = true;` |

## Reference

Contohnya `String`, array, dan object. Variable-nya menyimpan alamat (referensi) ke data.

## Casting

```java
int x = 7;
double y = x;          // otomatis (widening)
int z = (int) 9.8;     // manual (narrowing), hasilnya 9
double r = (double) x / 2;  // 3.5, bukan 3
```

Hati-hati **overflow**: faktorial 13 sudah tidak muat di `int`, dan faktorial 21 tidak muat di `long`.
