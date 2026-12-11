<<<<<<< HEAD
# Pertemuan 10 — Abstract Class, Abstract Method, Access Modifier (`private`, `protected`, `public`), & Polymorphism

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_10` dengan studi kasus sistem data **Kebun Binatang** (`Hewan`, `Berenang`, `Terbang`, dan `Main`).

---

## 1. `Hewan.java`

* **Tujuan Program:** Berperan sebagai *abstract class* induk yang mendefinisikan atribut dasar, perilaku bawaan, *abstract method* wajib, serta format tampilan informasi hewan.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan sebagai `public abstract class Hewan` dengan atribut *private* `nama` dan `jenis` serta *constructor* `Hewan(String nama, String jenis)` dan *getter* (`getNama()`, `getJenis()`).
  * Menyediakan *method* *private* `cetak(String label, String isi)` untuk merapikan cetak kolom dengan `System.out.printf("%-16s: %s%n", label, isi)`.
  * Menyediakan *method* *protected* `meter(int jarak)` (mengembalikan `"<jarak> meter"` jika `jarak > 0`, atau `"tidak bisa"` jika `0` atau kurang) serta perilaku bawaan `berjalan()`, `terbang()`, dan `berenang()` yang mengembalikan `"tidak bisa"`.
  * Mendeklarasikan *abstract method* *protected* `habitat()`, `jumlahKaki()`, dan `berkembangBiak()` yang wajib di-*override* oleh *subclass*.
  * Menyediakan *method* `tampilkan()` untuk mencetak informasi lengkap hewan (nama, habitat, jenis, jumlah kaki, serta kemampuan terbang, berjalan, dan berenang).
* **Konsep Dasar:**
  * *Abstract class* dan *abstract method*, *access modifier* (`private`, `protected`, `public`), *template/helper method* pada kelas induk, dan *conditional ternary operator*[cite: 48].

---

## 2. `Berenang.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk kategori hewan yang bergerak dengan cara berenang.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Berenang extends Hewan` serta atribut *protected* `jarakRenang`.
  * Memiliki *constructor* `Berenang(String nama, String jenis, int jarakRenang)` yang memanggil `super(nama, jenis)` dan menginisialisasi `this.jarakRenang = jarakRenang`.
  * Melakukan *override* (`@Override`) terhadap `berenang()` (mengembalikan `meter(jarakRenang)`), `habitat()` (`"Air"`), `jumlahKaki()` (`0`), dan `berkembangBiak()` (`"Bertelur "`).
* **Konsep Dasar:**
  * Pewarisan dari *abstract class* (`extends Hewan`), pemanggilan *constructor* induk dengan `super(nama, jenis)`, dan *method overriding*[cite: 47].

---

## 3. `Terbang.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk hewan yang dapat terbang sekaligus berjalan di darat.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Terbang extends Hewan` serta atribut `protected int tinggiTerbang` dan `private int jarakJalan`.
  * Memiliki *constructor* `Terbang(String nama, String jenis, int tinggiTerbang, int jarakJalan)` yang memanggil `super(nama, jenis)` dan mengisi kedua atribut tersebut.
  * Melakukan *override* (`@Override`) terhadap `terbang()` (`meter(tinggiTerbang)`), `berjalan()` (`meter(jarakJalan)`), `habitat()` (`"Udara dan Darat"`), `jumlahKaki()` (`2`), dan `berkembangBiak()` (`"Bertelur "`).
* **Konsep Dasar:**
  * *Inheritance* (`extends Hewan`), kombinasi *access modifier* `protected` dan `private`, serta *method overriding*[cite: 50].

---
## 4. `Berjalan.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk kategori hewan darat yang bergerak dengan cara berjalan[cite: 51].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Berjalan extends Hewan` serta atribut *private* `jarakJalan`.
  * Memiliki *constructor* `Berjalan(String nama, String jenis, int jarakJalan)` yang memanggil `super(nama, jenis)` dan mengisi `this.jarakJalan = jarakJalan`.
  * Melakukan *override* (`@Override`) terhadap `berjalan()` (mengembalikan `meter(jarakJalan)`), `habitat()` (`"Darat"`), `jumlahKaki()` (`4`), dan `berkembangBiak()` (`"Melahirkan "`).
* **Konsep Dasar:**
  * Pewarisan dari *abstract class* (`extends Hewan`), enkapsulasi atribut *private*, pemanggilan *constructor* induk dengan `super(nama, jenis)`, dan *method overriding*.

---
## 5. `Main.java`

* **Tujuan Program:** Menjalankan simulasi data **Kebun Binatang** menggunakan array bertipe *superclass* `Hewan` yang berisi berbagai objek *subclass* untuk mendemonstrasikan *polymorphism*.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan mendefinisikan *class* `Main` beserta *method* `main`.
  * Membuat objek `Scanner input = new Scanner(System.in)` dan mendeklarasikan array *polymorphic* `Hewan[] kebunBinatang` yang berisi instance `Berjalan` (`"Kucing"`, `"Mamalia"`, `500`), `Terbang` (`"Kenari"`, `"Burung"`, `300`, `20`), dan `Berenang` (`"Koi"`, `"Ikan"`, `100`).
  * Melakukan iterasi dengan *enhanced for loop* (`for (Hewan h : kebunBinatang)`) untuk memanggil `h.tampilkan()` pada tiap objek, lalu menutup `input` dengan `input.close()`.
* **Konsep Dasar:**
  * *Runtime polymorphism* melalui referensi bertipe *abstract superclass* (`Hewan[]`) yang menunjuk ke objek *subclass*, *enhanced for-each loop*, dan penutupan *resource* `Scanner`[cite: 49].
* **Catatan Teknis:** Pada `Main.java`, `new Berjalan(...)` dipanggil sebagai salah satu elemen array `Hewan[]`, sehingga pastikan kelas `Berjalan` juga tersedia di dalam *package* `pertemuan_10` saat dikompilasi[cite: 49].
=======
# Pertemuan 10 — Abstract Class, Abstract Method, Access Modifier (`private`, `protected`, `public`), & Polymorphism

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_10` dengan studi kasus sistem data **Kebun Binatang** (`Hewan`, `Berenang`, `Terbang`, dan `Main`).

---

## 1. `Hewan.java`

* **Tujuan Program:** Berperan sebagai *abstract class* induk yang mendefinisikan atribut dasar, perilaku bawaan, *abstract method* wajib, serta format tampilan informasi hewan.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan sebagai `public abstract class Hewan` dengan atribut *private* `nama` dan `jenis` serta *constructor* `Hewan(String nama, String jenis)` dan *getter* (`getNama()`, `getJenis()`).
  * Menyediakan *method* *private* `cetak(String label, String isi)` untuk merapikan cetak kolom dengan `System.out.printf("%-16s: %s%n", label, isi)`.
  * Menyediakan *method* *protected* `meter(int jarak)` (mengembalikan `"<jarak> meter"` jika `jarak > 0`, atau `"tidak bisa"` jika `0` atau kurang) serta perilaku bawaan `berjalan()`, `terbang()`, dan `berenang()` yang mengembalikan `"tidak bisa"`.
  * Mendeklarasikan *abstract method* *protected* `habitat()`, `jumlahKaki()`, dan `berkembangBiak()` yang wajib di-*override* oleh *subclass*.
  * Menyediakan *method* `tampilkan()` untuk mencetak informasi lengkap hewan (nama, habitat, jenis, jumlah kaki, serta kemampuan terbang, berjalan, dan berenang).
* **Konsep Dasar:**
  * *Abstract class* dan *abstract method*, *access modifier* (`private`, `protected`, `public`), *template/helper method* pada kelas induk, dan *conditional ternary operator*[cite: 48].

---

## 2. `Berenang.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk kategori hewan yang bergerak dengan cara berenang.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Berenang extends Hewan` serta atribut *protected* `jarakRenang`.
  * Memiliki *constructor* `Berenang(String nama, String jenis, int jarakRenang)` yang memanggil `super(nama, jenis)` dan menginisialisasi `this.jarakRenang = jarakRenang`.
  * Melakukan *override* (`@Override`) terhadap `berenang()` (mengembalikan `meter(jarakRenang)`), `habitat()` (`"Air"`), `jumlahKaki()` (`0`), dan `berkembangBiak()` (`"Bertelur "`).
* **Konsep Dasar:**
  * Pewarisan dari *abstract class* (`extends Hewan`), pemanggilan *constructor* induk dengan `super(nama, jenis)`, dan *method overriding*[cite: 47].

---

## 3. `Terbang.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk hewan yang dapat terbang sekaligus berjalan di darat.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Terbang extends Hewan` serta atribut `protected int tinggiTerbang` dan `private int jarakJalan`.
  * Memiliki *constructor* `Terbang(String nama, String jenis, int tinggiTerbang, int jarakJalan)` yang memanggil `super(nama, jenis)` dan mengisi kedua atribut tersebut.
  * Melakukan *override* (`@Override`) terhadap `terbang()` (`meter(tinggiTerbang)`), `berjalan()` (`meter(jarakJalan)`), `habitat()` (`"Udara dan Darat"`), `jumlahKaki()` (`2`), dan `berkembangBiak()` (`"Bertelur "`).
* **Konsep Dasar:**
  * *Inheritance* (`extends Hewan`), kombinasi *access modifier* `protected` dan `private`, serta *method overriding*[cite: 50].

---
## 4. `Berjalan.java`

* **Tujuan Program:** Merepresentasikan *subclass* dari `Hewan` untuk kategori hewan darat yang bergerak dengan cara berjalan[cite: 51].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan dideklarasikan dengan `public class Berjalan extends Hewan` serta atribut *private* `jarakJalan`.
  * Memiliki *constructor* `Berjalan(String nama, String jenis, int jarakJalan)` yang memanggil `super(nama, jenis)` dan mengisi `this.jarakJalan = jarakJalan`.
  * Melakukan *override* (`@Override`) terhadap `berjalan()` (mengembalikan `meter(jarakJalan)`), `habitat()` (`"Darat"`), `jumlahKaki()` (`4`), dan `berkembangBiak()` (`"Melahirkan "`).
* **Konsep Dasar:**
  * Pewarisan dari *abstract class* (`extends Hewan`), enkapsulasi atribut *private*, pemanggilan *constructor* induk dengan `super(nama, jenis)`, dan *method overriding*.

---
## 5. `Main.java`

* **Tujuan Program:** Menjalankan simulasi data **Kebun Binatang** menggunakan array bertipe *superclass* `Hewan` yang berisi berbagai objek *subclass* untuk mendemonstrasikan *polymorphism*.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_10` dan mendefinisikan *class* `Main` beserta *method* `main`.
  * Membuat objek `Scanner input = new Scanner(System.in)` dan mendeklarasikan array *polymorphic* `Hewan[] kebunBinatang` yang berisi instance `Berjalan` (`"Kucing"`, `"Mamalia"`, `500`), `Terbang` (`"Kenari"`, `"Burung"`, `300`, `20`), dan `Berenang` (`"Koi"`, `"Ikan"`, `100`).
  * Melakukan iterasi dengan *enhanced for loop* (`for (Hewan h : kebunBinatang)`) untuk memanggil `h.tampilkan()` pada tiap objek, lalu menutup `input` dengan `input.close()`.
* **Konsep Dasar:**
  * *Runtime polymorphism* melalui referensi bertipe *abstract superclass* (`Hewan[]`) yang menunjuk ke objek *subclass*, *enhanced for-each loop*, dan penutupan *resource* `Scanner`[cite: 49].
* **Catatan Teknis:** Pada `Main.java`, `new Berjalan(...)` dipanggil sebagai salah satu elemen array `Hewan[]`, sehingga pastikan kelas `Berjalan` juga tersedia di dalam *package* `pertemuan_10` saat dikompilasi[cite: 49].
>>>>>>> a1e19de4ecb87a18c677e0a8fd631f2f232ea1c6
