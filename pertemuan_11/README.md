## Soal 1 — Tebak Output (try, catch, finally)

Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.
```java
package pertemuan_11;

public class soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
} 
```
output:

```java
A
C
D
E
```
###### Alasan

- Array angka hanya punya 3 elemen dengan indeks valid 0, 1, dan 2. Mengakses angka[3] melebihi batas array.
- Program mencetak "A" lebih dulu, karena baris itu dieksekusi sebelum error terjadi.
- Saat angka[3] diakses, Java melempar ArrayIndexOutOfBoundsException. Eksekusi di dalam blok try langsung berhenti saat itu juga, sehingga System.out.println("B") dilewati.
- Alur loncat ke blok catch yang cocok dengan tipe exception tersebut, lalu mencetak "C".
- Blok finally selalu dieksekusi, terjadi exception atau tidak, jadi "D" tercetak.
- Exception sudah ditangani oleh catch, jadi program berlanjut normal ke baris setelah try-catch-finally dan mencetak "E".

---
## Soal 2 — Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. int hasil = 15 / 0;
2. String nama = null; System.out.println(nama.length());
3. int nilai = Integer.parseInt("sepuluh");
4. int[] data = {1, 2}; System.out.println(data[5]);

#### JAWAB:

1. ArithmeticException (pembagian dengan nol)
2. NullPointerException (memanggil length() pada null)
3. NumberFormatException ("sepuluh" bukan angka)
4. ArrayIndexOutOfBoundsException (indeks 5, padahal panjang array 2)

---
## Soal 3 — Cari dan Perbaiki Bug (Debugging)
---
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

### Belum di perbaiki
```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### Sudah di perbaiki
```java
package pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
        sc.next(); // membuang input salah dari buffer
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    }
}
    sc.close();
}
}
```

##### Output
```java
Masukkan umur: 20
Umur: 20
```

---

## Soal 4 — Penggunaan throw dan throws
---
Buatlah sebuah method public static void tarikSaldo(int saldo, int jumlah) throws Exception dengan ketentuan:

- Jika jumlah <= 0, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
- Jika jumlah > saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
- Jika valid, tampilkan "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah).

Kemudian panggil method tersebut dari main() di dalam blok try-catch (uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan tampilkan pesan error menggunakan e.getMessage().

#### Jawab
```java
package pertemuan_11;

public class soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```
#### Output
```java
Error: Saldo tidak mencukupi
```
##### Alasan
---
## Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)
---
Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:

1. Tangani jika user memasukkan bukan angka (InputMismatchException).
2. Tangani jika b bernilai 0 (ArithmeticException).
3. Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan.

#### Jawab
```java
package pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break; // pembagian berhasil, keluar dari loop
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka bulat!");
                sc.next(); // buang input salah dari buffer
            } catch (ArithmeticException e) {
                System.out.println("Bilangan b tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```
#### Output 
```java
Masukkan bilangan a: 8
Masukkan bilangan b: 3
Hasil 8 / 3 = 2
--- Proses pengecekan selesai ---
```



