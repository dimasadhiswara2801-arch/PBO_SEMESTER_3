<<<<<<< HEAD
# Pertemuan 4 — Perulangan (`do-while`), `switch`, & Modularisasi Method (`static`)

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_4` yang berfokus pada studi kasus sistem kasir/layanan Gym.

---

## 1. `belajar.java`

* **Tujuan Program:** Mengelola transaksi layanan gym (harian atau member) secara berulang menggunakan menu interaktif hingga pengguna memilih keluar (`0`), lalu mencetak struk transaksi.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `belajar` beserta *method* `main`.
  * Menetapkan konstanta `final int TARIF_HARIAN = 25000`, membuat objek `Scanner kbd = new Scanner(System.in)`, dan menjalankan menu di dalam perulangan `do { ... } while (pilihan != 0)`.
  * Membaca `pilihan` dengan `kbd.nextInt()` lalu memanggil `kbd.nextLine()` untuk membersihkan karakter *newline* tersisa sebelum membaca `nama` dengan `kbd.nextLine()`.
  * Jika `pilihan` bernilai `1` (Harian), membaca `jumlah hari`, menghitung `TARIF_HARIAN * hari`, dan memberikan potongan 10% (`Math.round(total * 0.9)`) jika `hari >= 5`.
  * Jika `pilihan` bernilai `2` (Member), membaca `paket` (`1` = 1 bulan Rp150.000, `2` = 3 bulan Rp400.000, `3` = 1 tahun Rp1.400.000) menggunakan `switch (paket)`.
  * Mencetak format struk (`Nama`, `Layanan`, dan `Total`) menggunakan `System.out.printf`, lalu menutup *scanner* dengan `kbd.close()` saat keluar dari loop.
* **Konsep Dasar:**
  * Konstanta (`final`), perulangan post-test `do-while`, dan penanganan *newline buffer* setelah `nextInt()` dengan `nextLine()`.
  * Percabangan `if-else` serta `switch-case` dan pembulatan dengan `Math.round()`.[cite: 15]

---

## 2. `kod.java`

* **Tujuan Program:** Mengimplementasikan sistem transaksi gym dengan memecah perhitungan biaya harian, perhitungan biaya member, dan pencetakan struk ke dalam *method* `static` terpisah.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `kod`.
  * Menyediakan *method* `static double hitungHarian(int hari)` yang menghitung tarif dasar `25000 * hari`, menerapkan diskon 10% (`*= 0.9`) jika `hari >= 5`, dan mengembalikan hasil `Math.round(total)`.
  * Menyediakan *method* `static int hitungMember(int paket)` dengan `switch (paket)` untuk menentukan harga dasar paket (`150000`, `400000`, `1400000`, atau `0` jika tidak valid) lalu mengembalikan `(int) (harga * 0.8)` (potongan 20%).
  * Menyediakan *method* `void` bernama `cetakStruk(String nama, String layanan, double total)` untuk menampilkan struk gym terformat.
  * Di dalam `main`, menjalankan loop `do-while` dengan `switch (pilihan)` untuk kasus `1` (Harian), `2` (Member), `0` (Keluar), dan `default` (Pilihan salah), lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Dekomposisi kode menjadi *method* dengan nilai balik (`return`) dan *method* `void` berparameter.
  * *Type casting* eksplisit `(int)` dari hasil perkalian desimal dan penggunaan `switch` pada menu utama.[cite: 16]

---

## 3. `latihan.java`

* **Tujuan Program:** Menyusun program layanan gym menggunakan *method* bantuan untuk menghitung biaya harian, biaya paket member, dan mencetak struk dengan alur menu berbasis `if` di dalam `do-while`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `latihan`.
  * Mendefinisikan konstanta `tarif_harian = 25000`, *method* `hitungharian(int hari)` (diskon 10% dengan `Math.round(total * 0.9)` untuk `hari >= 5`), *method* `hitungmember(int paket)` (mengembalikan langsung nilai `150000`, `400000`, `1400000`, atau `0`), dan *method* `cetakstruk(...)` dengan perataan kolom `%-10s`.
  * Di dalam `main`, menjalankan loop `do-while` selama `pilihan != 0`, memeriksa `if (pilihan == 1 || pilihan == 2)`, membaca `nama`, lalu memanggil logika sesuai `pilihan == 1` atau `else`.
  * Menutup *scanner* dengan `kbd.close()` dan mencetak pesan penutup setelah keluar dari perulangan.
* **Konsep Dasar:**
  * *Return* langsung di dalam blok `case` pada `switch` tanpa perlu `break`.
  * Operator logika OR (`||`) pada kondisi `if` serta kombinasi perulangan `do-while` dan *method* modular.[cite: 17]

---

## 4. `live.java`

* **Tujuan Program:** Versi latihan interaktif sistem transaksi gym dengan pemisahan *method* perhitungan dan pencetakan struk yang dijalankan berulang melalui `do-while` dan `switch`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `live`.
  * Memiliki *method* `hitungHarian(int hari)` (diskon 10% jika `hari >= 5` dengan `Math.round(total)`), `hitungMember(int paket)` (potongan 20% lewat `(int) (harga * 0.8)`), dan `cetakStruk(String Nama, String layanan, double total)`.
  * Di dalam `main`, mengulang menu (`1. Harian`, `2. Member`, `0. keluar`) menggunakan `do-while` dan `switch (pilihan)` untuk membaca input nama, jumlah hari, atau paket member, lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Penggunaan *method* `static` untuk memisahkan logika bisnis dari *method* `main`.
  * Perulangan menu interaktif dengan `do-while` dan seleksi pilihan menggunakan `switch`.
* **Catatan Teknis:** Pada `case 0:` di dalam `switch (pilihan)`, tidak terdapat pernyataan `break;`, sehingga setelah mencetak `"Terima kasih"` program akan turut menjalankan blok `default:` (`"pilihan salah"`) sebelum mengecek kondisi `while (pilihan != 0)`.[cite: 18]

---

## 5. `membergym.java`

* **Tujuan Program:** Menyajikan contoh terstruktur sistem kasir gym yang menggabungkan konsep variabel/konstanta, percabangan, `switch`, perulangan `do-while`, dan *method* `static` dengan komentar penanda pertemuan.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `membergym`.
  * Mendeklarasikan `static final int TARIF_HARIAN = 25000`, `hitungHarian(int hari)` (diskon 10% dengan `Math.round(total * 0.9)` jika `hari >= 5`), `hitungMember(int paket)` (`150000`, `400000`, `1400000`, atau `0` tanpa potongan tambahan), serta *method* `void` `cetakStruk(...)`.
  * Di dalam `main`, menjalankan loop `do-while` dengan `switch (pilihan)` untuk menangani pilihan `1` (Harian), `2` (Member), `0` (Keluar), dan `default` (Pilihan tidak valid), lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Integrasi konsep dasar pemrograman (`final`, ekspresi, `if`, `switch`, `printf`, `do-while`) dengan modularisasi *method* bertipe nilai balik dan `void`.[cite: 19]

---

## 6. `ringkas.java`

* **Tujuan Program:** Versi ringkas dari program transaksi gym dengan *method* perhitungan harian, perhitungan member berdiskon 20%, dan pencetakan struk di dalam menu berulang `do-while`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `ringkas`.
  * Mendefinisikan `TARIF = 25000`, `hitungHarian(int hari)` dengan diskon 10% untuk `hari >= 5` (`Math.round(total)`), `hitungMember(int paket)` dengan diskon 20% (`(int) (harga * 0.8)`), serta `cetakStruk(...)`.
  * Di dalam `main`, menjalankan perulangan `do-while` dan `switch (pilihan)` untuk memproses opsi `1`, `2`, `0`, atau pilihan salah, lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Penulisan ulang logika yang ringkas menggunakan *method* `static` dan struktur kontrol `do-while` + `switch`.[cite: 20]
=======
# Pertemuan 4 — Perulangan (`do-while`), `switch`, & Modularisasi Method (`static`)

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_4` yang berfokus pada studi kasus sistem kasir/layanan Gym.

---

## 1. `belajar.java`

* **Tujuan Program:** Mengelola transaksi layanan gym (harian atau member) secara berulang menggunakan menu interaktif hingga pengguna memilih keluar (`0`), lalu mencetak struk transaksi.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `belajar` beserta *method* `main`.
  * Menetapkan konstanta `final int TARIF_HARIAN = 25000`, membuat objek `Scanner kbd = new Scanner(System.in)`, dan menjalankan menu di dalam perulangan `do { ... } while (pilihan != 0)`.
  * Membaca `pilihan` dengan `kbd.nextInt()` lalu memanggil `kbd.nextLine()` untuk membersihkan karakter *newline* tersisa sebelum membaca `nama` dengan `kbd.nextLine()`.
  * Jika `pilihan` bernilai `1` (Harian), membaca `jumlah hari`, menghitung `TARIF_HARIAN * hari`, dan memberikan potongan 10% (`Math.round(total * 0.9)`) jika `hari >= 5`.
  * Jika `pilihan` bernilai `2` (Member), membaca `paket` (`1` = 1 bulan Rp150.000, `2` = 3 bulan Rp400.000, `3` = 1 tahun Rp1.400.000) menggunakan `switch (paket)`.
  * Mencetak format struk (`Nama`, `Layanan`, dan `Total`) menggunakan `System.out.printf`, lalu menutup *scanner* dengan `kbd.close()` saat keluar dari loop.
* **Konsep Dasar:**
  * Konstanta (`final`), perulangan post-test `do-while`, dan penanganan *newline buffer* setelah `nextInt()` dengan `nextLine()`.
  * Percabangan `if-else` serta `switch-case` dan pembulatan dengan `Math.round()`.[cite: 15]

---

## 2. `kod.java`

* **Tujuan Program:** Mengimplementasikan sistem transaksi gym dengan memecah perhitungan biaya harian, perhitungan biaya member, dan pencetakan struk ke dalam *method* `static` terpisah.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `kod`.
  * Menyediakan *method* `static double hitungHarian(int hari)` yang menghitung tarif dasar `25000 * hari`, menerapkan diskon 10% (`*= 0.9`) jika `hari >= 5`, dan mengembalikan hasil `Math.round(total)`.
  * Menyediakan *method* `static int hitungMember(int paket)` dengan `switch (paket)` untuk menentukan harga dasar paket (`150000`, `400000`, `1400000`, atau `0` jika tidak valid) lalu mengembalikan `(int) (harga * 0.8)` (potongan 20%).
  * Menyediakan *method* `void` bernama `cetakStruk(String nama, String layanan, double total)` untuk menampilkan struk gym terformat.
  * Di dalam `main`, menjalankan loop `do-while` dengan `switch (pilihan)` untuk kasus `1` (Harian), `2` (Member), `0` (Keluar), dan `default` (Pilihan salah), lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Dekomposisi kode menjadi *method* dengan nilai balik (`return`) dan *method* `void` berparameter.
  * *Type casting* eksplisit `(int)` dari hasil perkalian desimal dan penggunaan `switch` pada menu utama.[cite: 16]

---

## 3. `latihan.java`

* **Tujuan Program:** Menyusun program layanan gym menggunakan *method* bantuan untuk menghitung biaya harian, biaya paket member, dan mencetak struk dengan alur menu berbasis `if` di dalam `do-while`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `latihan`.
  * Mendefinisikan konstanta `tarif_harian = 25000`, *method* `hitungharian(int hari)` (diskon 10% dengan `Math.round(total * 0.9)` untuk `hari >= 5`), *method* `hitungmember(int paket)` (mengembalikan langsung nilai `150000`, `400000`, `1400000`, atau `0`), dan *method* `cetakstruk(...)` dengan perataan kolom `%-10s`.
  * Di dalam `main`, menjalankan loop `do-while` selama `pilihan != 0`, memeriksa `if (pilihan == 1 || pilihan == 2)`, membaca `nama`, lalu memanggil logika sesuai `pilihan == 1` atau `else`.
  * Menutup *scanner* dengan `kbd.close()` dan mencetak pesan penutup setelah keluar dari perulangan.
* **Konsep Dasar:**
  * *Return* langsung di dalam blok `case` pada `switch` tanpa perlu `break`.
  * Operator logika OR (`||`) pada kondisi `if` serta kombinasi perulangan `do-while` dan *method* modular.[cite: 17]

---

## 4. `live.java`

* **Tujuan Program:** Versi latihan interaktif sistem transaksi gym dengan pemisahan *method* perhitungan dan pencetakan struk yang dijalankan berulang melalui `do-while` dan `switch`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `live`.
  * Memiliki *method* `hitungHarian(int hari)` (diskon 10% jika `hari >= 5` dengan `Math.round(total)`), `hitungMember(int paket)` (potongan 20% lewat `(int) (harga * 0.8)`), dan `cetakStruk(String Nama, String layanan, double total)`.
  * Di dalam `main`, mengulang menu (`1. Harian`, `2. Member`, `0. keluar`) menggunakan `do-while` dan `switch (pilihan)` untuk membaca input nama, jumlah hari, atau paket member, lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Penggunaan *method* `static` untuk memisahkan logika bisnis dari *method* `main`.
  * Perulangan menu interaktif dengan `do-while` dan seleksi pilihan menggunakan `switch`.
* **Catatan Teknis:** Pada `case 0:` di dalam `switch (pilihan)`, tidak terdapat pernyataan `break;`, sehingga setelah mencetak `"Terima kasih"` program akan turut menjalankan blok `default:` (`"pilihan salah"`) sebelum mengecek kondisi `while (pilihan != 0)`.[cite: 18]

---

## 5. `membergym.java`

* **Tujuan Program:** Menyajikan contoh terstruktur sistem kasir gym yang menggabungkan konsep variabel/konstanta, percabangan, `switch`, perulangan `do-while`, dan *method* `static` dengan komentar penanda pertemuan.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `membergym`.
  * Mendeklarasikan `static final int TARIF_HARIAN = 25000`, `hitungHarian(int hari)` (diskon 10% dengan `Math.round(total * 0.9)` jika `hari >= 5`), `hitungMember(int paket)` (`150000`, `400000`, `1400000`, atau `0` tanpa potongan tambahan), serta *method* `void` `cetakStruk(...)`.
  * Di dalam `main`, menjalankan loop `do-while` dengan `switch (pilihan)` untuk menangani pilihan `1` (Harian), `2` (Member), `0` (Keluar), dan `default` (Pilihan tidak valid), lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Integrasi konsep dasar pemrograman (`final`, ekspresi, `if`, `switch`, `printf`, `do-while`) dengan modularisasi *method* bertipe nilai balik dan `void`.[cite: 19]

---

## 6. `ringkas.java`

* **Tujuan Program:** Versi ringkas dari program transaksi gym dengan *method* perhitungan harian, perhitungan member berdiskon 20%, dan pencetakan struk di dalam menu berulang `do-while`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_4` dan mendefinisikan *class* `ringkas`.
  * Mendefinisikan `TARIF = 25000`, `hitungHarian(int hari)` dengan diskon 10% untuk `hari >= 5` (`Math.round(total)`), `hitungMember(int paket)` dengan diskon 20% (`(int) (harga * 0.8)`), serta `cetakStruk(...)`.
  * Di dalam `main`, menjalankan perulangan `do-while` dan `switch (pilihan)` untuk memproses opsi `1`, `2`, `0`, atau pilihan salah, lalu menutup *scanner* dengan `kbd.close()`.
* **Konsep Dasar:**
  * Penulisan ulang logika yang ringkas menggunakan *method* `static` dan struktur kontrol `do-while` + `switch`.[cite: 20]
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
