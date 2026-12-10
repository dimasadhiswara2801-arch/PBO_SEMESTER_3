<<<<<<< HEAD
# Pertemuan 9 — Inheritance (`extends` & `super`), Operator `instanceof`, Ternary Operator, & Switch Expression

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_9` yang mengembangkan sistem kasir **GYM DIMSKUYY** menggunakan pewarisan kelas (*inheritance*), operator `instanceof`, operator ternary, serta *switch expression*.

---

## 1. `Jamoprasional.java`

* **Tujuan Program:** Berperan sebagai kelas induk (*superclass*) yang menyimpan dan memformat jam operasional gym (`08.00 - 23.00`)[cite: 39].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan mendefinisikan *class* `Jamoprasional` dengan atribut *private* `buka = 8` dan `tutup = 23`.
  * Menyediakan *getter* (`getBuka()`, `getTutup()`), *setter* (`setBuka(int buka)`, `setTutup(int tutup)`), serta `getKeterangan()` yang mengembalikan string berformat `"%02d.00 - %02d.00"` menggunakan `String.format`[cite: 39].
* **Konsep Dasar:**
  * Enkapsulasi (`private`, *getter*/*setter*), kelas induk (*superclass*), dan `String.format`[cite: 39].

---

## 2. `Paketharian.java`

* **Tujuan Program:** Merepresentasikan paket kunjungan harian gym sebagai *subclass* dari `Jamoprasional` serta menghitung tarif dan diskon berdasarkan lama hari[cite: 41].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan dideklarasikan dengan `public class Paketharian extends Jamoprasional`.
  * Memiliki atribut *private* `nama` (`String`) dan `hari` (`int`), serta *constructor* `Paketharian(String nama, int hari)` yang memanggil `super()` di baris pertama.
  * Menyediakan *getter* dan *setter* untuk `nama` dan `hari`, `getHargaAwal()` (`25000 * hari`), `getDiskon()` menggunakan operator ternary `(hari >= 5) ? 10 : 0`, serta `hitungTotal()`.
  * Melakukan *override* (`@Override`) terhadap `getKeterangan()` dari kelas induk dengan mengembalikan `super.getKeterangan()`[cite: 41].
* **Konsep Dasar:**
  * Pewarisan kelas (`extends`), pemanggilan konstruktor induk (`super()`), anotasi `@Override` dengan `super.getKeterangan()`, dan operator ternary (`? :`)[cite: 41].

---

## 3. `Paketmember.java`

* **Tujuan Program:** Merepresentasikan paket keanggotaan gym (1, 2, atau 3 bulan) sebagai *subclass* dari `Jamoprasional` dengan perhitungan tanggal berakhir, diskon member, dan harga paket[cite: 42].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan dideklarasikan dengan `public class Paketmember extends Jamoprasional`.
  * Memiliki atribut *private* `nama`, `paket`, `masuk` (`LocalDate`), dan `adaDiskon` (`boolean`), serta *constructor* yang memanggil `super()`.
  * Menentukan `getHargaAwal()` menggunakan sintaks modern *switch expression* (`return switch (paket) { case 1 -> 150000; case 2 -> 400000; default -> 1400000; };`).
  * Menghitung `getKeluar()` dengan `masuk.plusMonths(paket)`, menentukan `getDiskon()` dengan operator ternary `adaDiskon ? 20 : 0`, menghitung `hitungTotal()`, serta meng-*override* `getKeterangan()` dengan `super.getKeterangan()`[cite: 42].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), `super()` / `super.getKeterangan()`, *switch expression* (`case ->`), operator ternary, dan manipulasi tanggal `LocalDate.plusMonths()`[cite: 42].

---

## 4. `Maingym_3.java` (Class `Maingym`)

* **Tujuan Program:** Menjalankan sistem kasir **GYM DIMSKUYY** serta memverifikasi hubungan pewarisan objek `Paketharian` dan `Paketmember` terhadap `Jamoprasional` menggunakan operator `instanceof` sebelum memulai transaksi[cite: 40].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan mendefinisikan *class* `Maingym`.
  * Di dalam `main`, membuat objek `paketHarian`, `jamOperasional`, dan `paketMember`, lalu memeriksa kondisi `if (paketHarian instanceof Jamoprasional && paketMember instanceof Jamoprasional)` sebelum memanggil `jalankanKasir(...)` dan menutup `Scanner` dengan `input.close()`.
  * `jalankanKasir(...)` menampilkan jam operasional dan menu (`1. Paket Harian`, `2. Paket Member`), membaca pilihan dan nama pengguna, lalu meneruskannya ke `prosesPaketHarian(...)` atau `prosesPaketMember(...)`.
  * `prosesPaketHarian(...)` dan `prosesPaketMember(...)` memvalidasi input pengguna, memperbarui atribut objek, dan memanggil `cetakStrukHarian(...)` atau `cetakStrukMember(...)` untuk mencetak struk pembayaran[cite: 40].
* **Konsep Dasar:**
  * Pengecekan tipe objek pada hierarki pewarisan menggunakan operator `instanceof`, validasi input, dan koordinasi antarobjek[cite: 40].
=======
# Pertemuan 9 — Inheritance (`extends` & `super`), Operator `instanceof`, Ternary Operator, & Switch Expression

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_9` yang mengembangkan sistem kasir **GYM DIMSKUYY** menggunakan pewarisan kelas (*inheritance*), operator `instanceof`, operator ternary, serta *switch expression*.

---

## 1. `Jamoprasional.java`

* **Tujuan Program:** Berperan sebagai kelas induk (*superclass*) yang menyimpan dan memformat jam operasional gym (`08.00 - 23.00`)[cite: 39].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan mendefinisikan *class* `Jamoprasional` dengan atribut *private* `buka = 8` dan `tutup = 23`.
  * Menyediakan *getter* (`getBuka()`, `getTutup()`), *setter* (`setBuka(int buka)`, `setTutup(int tutup)`), serta `getKeterangan()` yang mengembalikan string berformat `"%02d.00 - %02d.00"` menggunakan `String.format`[cite: 39].
* **Konsep Dasar:**
  * Enkapsulasi (`private`, *getter*/*setter*), kelas induk (*superclass*), dan `String.format`[cite: 39].

---

## 2. `Paketharian.java`

* **Tujuan Program:** Merepresentasikan paket kunjungan harian gym sebagai *subclass* dari `Jamoprasional` serta menghitung tarif dan diskon berdasarkan lama hari[cite: 41].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan dideklarasikan dengan `public class Paketharian extends Jamoprasional`.
  * Memiliki atribut *private* `nama` (`String`) dan `hari` (`int`), serta *constructor* `Paketharian(String nama, int hari)` yang memanggil `super()` di baris pertama.
  * Menyediakan *getter* dan *setter* untuk `nama` dan `hari`, `getHargaAwal()` (`25000 * hari`), `getDiskon()` menggunakan operator ternary `(hari >= 5) ? 10 : 0`, serta `hitungTotal()`.
  * Melakukan *override* (`@Override`) terhadap `getKeterangan()` dari kelas induk dengan mengembalikan `super.getKeterangan()`[cite: 41].
* **Konsep Dasar:**
  * Pewarisan kelas (`extends`), pemanggilan konstruktor induk (`super()`), anotasi `@Override` dengan `super.getKeterangan()`, dan operator ternary (`? :`)[cite: 41].

---

## 3. `Paketmember.java`

* **Tujuan Program:** Merepresentasikan paket keanggotaan gym (1, 2, atau 3 bulan) sebagai *subclass* dari `Jamoprasional` dengan perhitungan tanggal berakhir, diskon member, dan harga paket[cite: 42].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan dideklarasikan dengan `public class Paketmember extends Jamoprasional`.
  * Memiliki atribut *private* `nama`, `paket`, `masuk` (`LocalDate`), dan `adaDiskon` (`boolean`), serta *constructor* yang memanggil `super()`.
  * Menentukan `getHargaAwal()` menggunakan sintaks modern *switch expression* (`return switch (paket) { case 1 -> 150000; case 2 -> 400000; default -> 1400000; };`).
  * Menghitung `getKeluar()` dengan `masuk.plusMonths(paket)`, menentukan `getDiskon()` dengan operator ternary `adaDiskon ? 20 : 0`, menghitung `hitungTotal()`, serta meng-*override* `getKeterangan()` dengan `super.getKeterangan()`[cite: 42].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), `super()` / `super.getKeterangan()`, *switch expression* (`case ->`), operator ternary, dan manipulasi tanggal `LocalDate.plusMonths()`[cite: 42].

---

## 4. `Maingym_3.java` (Class `Maingym`)

* **Tujuan Program:** Menjalankan sistem kasir **GYM DIMSKUYY** serta memverifikasi hubungan pewarisan objek `Paketharian` dan `Paketmember` terhadap `Jamoprasional` menggunakan operator `instanceof` sebelum memulai transaksi[cite: 40].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_9` dan mendefinisikan *class* `Maingym`.
  * Di dalam `main`, membuat objek `paketHarian`, `jamOperasional`, dan `paketMember`, lalu memeriksa kondisi `if (paketHarian instanceof Jamoprasional && paketMember instanceof Jamoprasional)` sebelum memanggil `jalankanKasir(...)` dan menutup `Scanner` dengan `input.close()`.
  * `jalankanKasir(...)` menampilkan jam operasional dan menu (`1. Paket Harian`, `2. Paket Member`), membaca pilihan dan nama pengguna, lalu meneruskannya ke `prosesPaketHarian(...)` atau `prosesPaketMember(...)`.
  * `prosesPaketHarian(...)` dan `prosesPaketMember(...)` memvalidasi input pengguna, memperbarui atribut objek, dan memanggil `cetakStrukHarian(...)` atau `cetakStrukMember(...)` untuk mencetak struk pembayaran[cite: 40].
* **Konsep Dasar:**
  * Pengecekan tipe objek pada hierarki pewarisan menggunakan operator `instanceof`, validasi input, dan koordinasi antarobjek[cite: 40].
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
