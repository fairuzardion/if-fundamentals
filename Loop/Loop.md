Apa itu looping?

Looping adalah cara untuk memudahkan kita mengulang sebuah eksekusi tanpa menulis berkali-kali.

Contohnya:

```java
System.out.println("test");
System.out.println("test");
System.out.println("test");
System.out.println("test");
System.out.println("test");
```
Itu sama dengan:
```java

int x = 5;
while(x < 5){
    System.out.println("test");
    x++;
}
```
