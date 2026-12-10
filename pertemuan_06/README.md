<<<<<<< HEAD
# Pertemuan 6 — OOP Modularisasi, Enkapsulasi & Alur Eksekusi Method (Kasir Gym)

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_6` yang melanjutkan studi kasus sistem kasir **GYM DIMSKUYY** (`jamoprasional`, `paketharian`, `paketmember`, dan `Maingym`).

---

## 1. `jamoprasional_2.java` (Class `jamoprasional`)

* **Tujuan Program:** Merepresentasikan jam buka dan jam tutup gym serta menyediakannya dalam format keterangan waktu yang rapi[cite: 25].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `jamoprasional` dengan atribut *private* `buka = 8` dan `tutup = 23`.
  * Menyediakan *getter* (`getBuka()`, `getTutup()`) dan *setter* (`setBuka(int buka)`, `setTutup(int tutup)`) dengan keyword `this` untuk mengakses dan mengubah nilai atribut objek.
  * Menyediakan *method* `getKeterangan()` yang mengembalikan string berformat `"%02d.00 - %02d.00"` (misalnya `08.00 - 23.00`) menggunakan `String.format`[cite: 25].
* **Konsep Dasar:**
  * *Encapsulation* dengan *access modifier* `private` serta *getter* dan *setter*.
  * Pemformatan string dengan `String.format` dan *zero-padding* `%02d`[cite: 25].

---

## 2. `paketharian_2.java` (Class `paketharian`)

* **Tujuan Program:** Merepresentasikan data dan perhitungan transaksi paket kunjungan harian gym[cite: 27].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `paketharian` dengan atribut *private* `nama` (`String`) dan `hari` (`int`).
  * Memiliki *constructor* `paketharian(String nama, int hari)` untuk menginisialisasi nilai awal saat objek dibuat, serta *getter* dan *setter* untuk `nama` dan `hari`.
  * Menyediakan *method* `getHargaAwal()` (`25000 * hari`), `getDiskon()` (mengembalikan `10` jika `hari >= 5`, selain itu `0`), dan `hitungTotal()` (`getHargaAwal() * (100 - getDiskon()) / 100`)[cite: 27].
* **Konsep Dasar:**
  * *Constructor*, enkapsulasi atribut *private*, serta pemisahan logika harga awal, diskon, dan total di dalam *class* model[cite: 27].

---

## 3. `paketmember_2.java` (Class `paketmember`)

* **Tujuan Program:** Merepresentasikan data paket keanggotaan gym (1, 2, atau 3 bulan), tanggal mulai/berakhir, status diskon, serta perhitungan biaya[cite: 28].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `paketmember` dengan atribut *private* `nama` (`String`), `paket` (`int`), `masuk` (`LocalDate`), dan `adaDiskon` (`boolean`).
  * Memiliki *constructor* `paketmember(String nama, int paket, LocalDate masuk)` serta *getter* (`getNama()`, `getPaket()`, `getMasuk()`, `isAdaDiskon()`, `getKeluar()`) dan *setter* (`setNama`, `setPaket`, `setMasuk`, `setAdaDiskon`).
  * Menentukan `getHargaAwal()` menggunakan `switch (paket)` (`150000` untuk paket 1, `400000` untuk paket 2, dan `1400000` pada `default`), menghitung tanggal keluar dengan `masuk.plusMonths(paket)`, menentukan `getDiskon()` (`20` jika `adaDiskon` bernilai `true`, atau `0` jika `false`), dan menghitung `hitungTotal()`[cite: 28].
* **Konsep Dasar:**
  * Penggunaan `java.time.LocalDate` serta *method* `plusMonths()` untuk manipulasi tanggal.
  * Konvensi penamaan *getter* boolean (`isAdaDiskon()`) dan enkapsulasi aturan bisnis pada *class*[cite: 28].

---

## 4. `Maingym_2.java` (Class `Maingym`)

* **Tujuan Program:** Menjalankan alur kasir **GYM DIMSKUYY** dengan menghubungkan objek `paketharian`, `paketmember`, dan `jamoprasional` serta mencontohkan urutan pemanggilan *method* (*calling sequence*) dan *call frames*[cite: 26].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `Maingym`.
  * Di dalam `main`, membuat objek `paketHarian`, `jamOperasional`, dan `paketMember`, lalu memanggil `jalankanKasir(...)` dan menutup `Scanner` dengan `input.close()`.
  * `jalankanKasir(...)` menampilkan jam operasional dan menu (`1. Paket Harian`, `2. Paket Member`), membaca pilihan dan nama pengguna, lalu mengarahkan ke `prosesPaketHarian(...)` atau `prosesPaketMember(...)`.
  * `prosesPaketHarian(...)` memvalidasi `hari > 0`, memperbarui data `harian`, dan memanggil `cetakStrukHarian(...)`.
  * `prosesPaketMember(...)` memvalidasi pilihan bulan (`1–3`) dan pilihan diskon (`1` atau `2`), memperbarui data `member` dengan `LocalDate.now()`, dan memanggil `cetakStrukMember(...)`.
  * `hitungTotalDenganDiskon(double hargaAwal, int persenDiskon)` menghitung nilai akhir setelah diskon, dan dipakai oleh `cetakStrukHarian(...)` serta `cetakStrukMember(...)` untuk menampilkan struk beserta `LocalDate.now()` dan jam operasional[cite: 26].
* **Konsep Dasar:**
  * Koordinasi antarobjek dan pemanggilan *method* bertingkat (*calling sequence* / *push & pop* *call frame*).
  * Perbedaan variabel primitif/lokal pada *call frame* (*stack*) dan variabel referensi yang menunjuk ke objek di *heap*.
  * Validasi input pengguna menggunakan percabangan `if` dan *early return*[cite: 26].
=======
# Pertemuan 6 — OOP Modularisasi, Enkapsulasi & Alur Eksekusi Method (Kasir Gym)

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_6` yang melanjutkan studi kasus sistem kasir **GYM DIMSKUYY** (`jamoprasional`, `paketharian`, `paketmember`, dan `Maingym`).

---

## 1. `jamoprasional_2.java` (Class `jamoprasional`)

* **Tujuan Program:** Merepresentasikan jam buka dan jam tutup gym serta menyediakannya dalam format keterangan waktu yang rapi[cite: 25].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `jamoprasional` dengan atribut *private* `buka = 8` dan `tutup = 23`.
  * Menyediakan *getter* (`getBuka()`, `getTutup()`) dan *setter* (`setBuka(int buka)`, `setTutup(int tutup)`) dengan keyword `this` untuk mengakses dan mengubah nilai atribut objek.
  * Menyediakan *method* `getKeterangan()` yang mengembalikan string berformat `"%02d.00 - %02d.00"` (misalnya `08.00 - 23.00`) menggunakan `String.format`[cite: 25].
* **Konsep Dasar:**
  * *Encapsulation* dengan *access modifier* `private` serta *getter* dan *setter*.
  * Pemformatan string dengan `String.format` dan *zero-padding* `%02d`[cite: 25].

---

## 2. `paketharian_2.java` (Class `paketharian`)

* **Tujuan Program:** Merepresentasikan data dan perhitungan transaksi paket kunjungan harian gym[cite: 27].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `paketharian` dengan atribut *private* `nama` (`String`) dan `hari` (`int`).
  * Memiliki *constructor* `paketharian(String nama, int hari)` untuk menginisialisasi nilai awal saat objek dibuat, serta *getter* dan *setter* untuk `nama` dan `hari`.
  * Menyediakan *method* `getHargaAwal()` (`25000 * hari`), `getDiskon()` (mengembalikan `10` jika `hari >= 5`, selain itu `0`), dan `hitungTotal()` (`getHargaAwal() * (100 - getDiskon()) / 100`)[cite: 27].
* **Konsep Dasar:**
  * *Constructor*, enkapsulasi atribut *private*, serta pemisahan logika harga awal, diskon, dan total di dalam *class* model[cite: 27].

---

## 3. `paketmember_2.java` (Class `paketmember`)

* **Tujuan Program:** Merepresentasikan data paket keanggotaan gym (1, 2, atau 3 bulan), tanggal mulai/berakhir, status diskon, serta perhitungan biaya[cite: 28].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `paketmember` dengan atribut *private* `nama` (`String`), `paket` (`int`), `masuk` (`LocalDate`), dan `adaDiskon` (`boolean`).
  * Memiliki *constructor* `paketmember(String nama, int paket, LocalDate masuk)` serta *getter* (`getNama()`, `getPaket()`, `getMasuk()`, `isAdaDiskon()`, `getKeluar()`) dan *setter* (`setNama`, `setPaket`, `setMasuk`, `setAdaDiskon`).
  * Menentukan `getHargaAwal()` menggunakan `switch (paket)` (`150000` untuk paket 1, `400000` untuk paket 2, dan `1400000` pada `default`), menghitung tanggal keluar dengan `masuk.plusMonths(paket)`, menentukan `getDiskon()` (`20` jika `adaDiskon` bernilai `true`, atau `0` jika `false`), dan menghitung `hitungTotal()`[cite: 28].
* **Konsep Dasar:**
  * Penggunaan `java.time.LocalDate` serta *method* `plusMonths()` untuk manipulasi tanggal.
  * Konvensi penamaan *getter* boolean (`isAdaDiskon()`) dan enkapsulasi aturan bisnis pada *class*[cite: 28].

---

## 4. `Maingym_2.java` (Class `Maingym`)

* **Tujuan Program:** Menjalankan alur kasir **GYM DIMSKUYY** dengan menghubungkan objek `paketharian`, `paketmember`, dan `jamoprasional` serta mencontohkan urutan pemanggilan *method* (*calling sequence*) dan *call frames*[cite: 26].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_6` dan mendefinisikan *class* `Maingym`.
  * Di dalam `main`, membuat objek `paketHarian`, `jamOperasional`, dan `paketMember`, lalu memanggil `jalankanKasir(...)` dan menutup `Scanner` dengan `input.close()`.
  * `jalankanKasir(...)` menampilkan jam operasional dan menu (`1. Paket Harian`, `2. Paket Member`), membaca pilihan dan nama pengguna, lalu mengarahkan ke `prosesPaketHarian(...)` atau `prosesPaketMember(...)`.
  * `prosesPaketHarian(...)` memvalidasi `hari > 0`, memperbarui data `harian`, dan memanggil `cetakStrukHarian(...)`.
  * `prosesPaketMember(...)` memvalidasi pilihan bulan (`1–3`) dan pilihan diskon (`1` atau `2`), memperbarui data `member` dengan `LocalDate.now()`, dan memanggil `cetakStrukMember(...)`.
  * `hitungTotalDenganDiskon(double hargaAwal, int persenDiskon)` menghitung nilai akhir setelah diskon, dan dipakai oleh `cetakStrukHarian(...)` serta `cetakStrukMember(...)` untuk menampilkan struk beserta `LocalDate.now()` dan jam operasional[cite: 26].
* **Konsep Dasar:**
  * Koordinasi antarobjek dan pemanggilan *method* bertingkat (*calling sequence* / *push & pop* *call frame*).
  * Perbedaan variabel primitif/lokal pada *call frame* (*stack*) dan variabel referensi yang menunjuk ke objek di *heap*.
  * Validasi input pengguna menggunakan percabangan `if` dan *early return*[cite: 26].
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
