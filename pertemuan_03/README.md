<<<<<<< HEAD
# Pertemuan 3 — Percabangan (`if` / `else if` / `else`) & Operator Logika/Relasional

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_3`.

---

## 1. `bilanganterbesar.java`

* **Tujuan Program:** Membandingkan dua bilangan bulat yang dimasukkan pengguna dan menentukan mana yang lebih besar atau apakah keduanya sama besar.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `bilanganterbesar` beserta *method* `main`.
  * Membuat objek `Scanner input = new Scanner(System.in)` dan meminta pengguna memasukkan dua bilangan bulat (`int a` dan `int b`) lewat `input.nextInt()`.
  * Menggunakan struktur percabangan `if (a > b)` untuk mencetak `a` sebagai bilangan terbesar, `else if (b > a)` untuk mencetak `b` sebagai bilangan terbesar, dan `else` apabila `a` sama dengan `b`.
  * Menutup *scanner* menggunakan `input.close()` sebelum program berakhir.
* **Konsep Dasar:**
  * Percabangan bertingkat (`if - else if - else`) dan operator relasional lebih besar dari (`>`).
  * Pembacaan input bilangan bulat dengan `Scanner.nextInt()` serta penutupan *resource* scanner.[cite: 11]

---

## 2. `diskonpembelian.java`

* **Tujuan Program:** Menghitung potongan diskon dan total pembayaran akhir berdasarkan total pembelian yang diinput pengguna dengan aturan diskon bertingkat.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `diskonpembelian` beserta *method* `main`.
  * Membaca nilai `double total` dari pengguna melalui `Scanner` (`input.nextDouble()`).
  * Menentukan `persenDiskon` menggunakan `if - else if - else`: `20` untuk `total >= 1000000`, `10` untuk `total >= 500000`, `5` untuk `total >= 100000`, dan `0` jika di bawah `100000`.
  * Menghitung nominal `diskon = total * persenDiskon / 100` dan `totalBayar = total - diskon`.
  * Menampilkan rincian transaksi menggunakan `System.out.printf` dengan pemisah ribuan (`,`) dan nol angka desimal (`.0f`), serta karakter literal persen `%%` untuk mencetak simbol `%`.
* **Konsep Dasar:**
  * Logika seleksi rentang nilai dari batas terbesar ke terkecil (`>=`) menggunakan `if - else if - else`.
  * Operasi aritmatika persentase dan pengurangan, serta pemformatan angka mata uang (`%,.0f`) dan karakter `%` (`%%`) pada `System.out.printf`.[cite: 12]

---

## 3. `ganjilgenap.java`

* **Tujuan Program:** Menentukan apakah sebuah bilangan bulat yang dimasukkan pengguna termasuk bilangan GENAP atau GANJIL.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `ganjilgenap` beserta *method* `main`.
  * Membaca input bilangan bulat `int angka` menggunakan `Scanner` (`input.nextInt()`).
  * Memeriksa sisa pembagian dengan operator modulo (`angka % 2 == 0`): jika bernilai `true`, mencetak bahwa angka tersebut GENAP; jika `false`, masuk ke blok `else` dan mencetak GANJIL.
  * Menutup objek *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * Operator modulo (`%`) untuk mencari sisa hasil bagi dan operator kesamaan (`==`).
  * Percabangan dua kondisi (`if - else`) dan penggabungan *string* (`+`).[cite: 13]

---

## 4. `namahari.java`

* **Tujuan Program:** Mengonversi kode angka `0` sampai `6` yang diinput pengguna menjadi nama hari dalam bahasa Indonesia, atau menampilkan pesan tidak valid jika kode berada di luar rentang tersebut.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `namahari` beserta *method* `main`.
  * Menampilkan daftar pilihan kode (`0.Minggu` hingga `6.Sabtu`) dan membaca `int kode` melalui `Scanner`.
  * Mengecek nilai `kode` satu per satu menggunakan `if` (`kode == 0`) dan `else if` (`kode == 1` sampai `kode == 6`) untuk mencetak nama hari yang sesuai.
  * Menangani input di luar `0–6` dengan blok `else` yang mencetak pesan `"Kode tidak valid (masukkan 0 - 6)"`, lalu menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * Percabangan `if - else if - else` untuk pencocokan nilai tetap (`==`) dan penanganan kasus *invalid input* (*default fallback*).
  * Alternatif lain yang juga umum digunakan di Java untuk pencocokan nilai diskrit seperti ini adalah struktur `switch`.[cite: 14]
=======
# Pertemuan 3 — Percabangan (`if` / `else if` / `else`) & Operator Logika/Relasional

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_3`.

---

## 1. `bilanganterbesar.java`

* **Tujuan Program:** Membandingkan dua bilangan bulat yang dimasukkan pengguna dan menentukan mana yang lebih besar atau apakah keduanya sama besar.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `bilanganterbesar` beserta *method* `main`.
  * Membuat objek `Scanner input = new Scanner(System.in)` dan meminta pengguna memasukkan dua bilangan bulat (`int a` dan `int b`) lewat `input.nextInt()`.
  * Menggunakan struktur percabangan `if (a > b)` untuk mencetak `a` sebagai bilangan terbesar, `else if (b > a)` untuk mencetak `b` sebagai bilangan terbesar, dan `else` apabila `a` sama dengan `b`.
  * Menutup *scanner* menggunakan `input.close()` sebelum program berakhir.
* **Konsep Dasar:**
  * Percabangan bertingkat (`if - else if - else`) dan operator relasional lebih besar dari (`>`).
  * Pembacaan input bilangan bulat dengan `Scanner.nextInt()` serta penutupan *resource* scanner.[cite: 11]

---

## 2. `diskonpembelian.java`

* **Tujuan Program:** Menghitung potongan diskon dan total pembayaran akhir berdasarkan total pembelian yang diinput pengguna dengan aturan diskon bertingkat.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `diskonpembelian` beserta *method* `main`.
  * Membaca nilai `double total` dari pengguna melalui `Scanner` (`input.nextDouble()`).
  * Menentukan `persenDiskon` menggunakan `if - else if - else`: `20` untuk `total >= 1000000`, `10` untuk `total >= 500000`, `5` untuk `total >= 100000`, dan `0` jika di bawah `100000`.
  * Menghitung nominal `diskon = total * persenDiskon / 100` dan `totalBayar = total - diskon`.
  * Menampilkan rincian transaksi menggunakan `System.out.printf` dengan pemisah ribuan (`,`) dan nol angka desimal (`.0f`), serta karakter literal persen `%%` untuk mencetak simbol `%`.
* **Konsep Dasar:**
  * Logika seleksi rentang nilai dari batas terbesar ke terkecil (`>=`) menggunakan `if - else if - else`.
  * Operasi aritmatika persentase dan pengurangan, serta pemformatan angka mata uang (`%,.0f`) dan karakter `%` (`%%`) pada `System.out.printf`.[cite: 12]

---

## 3. `ganjilgenap.java`

* **Tujuan Program:** Menentukan apakah sebuah bilangan bulat yang dimasukkan pengguna termasuk bilangan GENAP atau GANJIL.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `ganjilgenap` beserta *method* `main`.
  * Membaca input bilangan bulat `int angka` menggunakan `Scanner` (`input.nextInt()`).
  * Memeriksa sisa pembagian dengan operator modulo (`angka % 2 == 0`): jika bernilai `true`, mencetak bahwa angka tersebut GENAP; jika `false`, masuk ke blok `else` dan mencetak GANJIL.
  * Menutup objek *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * Operator modulo (`%`) untuk mencari sisa hasil bagi dan operator kesamaan (`==`).
  * Percabangan dua kondisi (`if - else`) dan penggabungan *string* (`+`).[cite: 13]

---

## 4. `namahari.java`

* **Tujuan Program:** Mengonversi kode angka `0` sampai `6` yang diinput pengguna menjadi nama hari dalam bahasa Indonesia, atau menampilkan pesan tidak valid jika kode berada di luar rentang tersebut.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_3` dan mendefinisikan *class* `namahari` beserta *method* `main`.
  * Menampilkan daftar pilihan kode (`0.Minggu` hingga `6.Sabtu`) dan membaca `int kode` melalui `Scanner`.
  * Mengecek nilai `kode` satu per satu menggunakan `if` (`kode == 0`) dan `else if` (`kode == 1` sampai `kode == 6`) untuk mencetak nama hari yang sesuai.
  * Menangani input di luar `0–6` dengan blok `else` yang mencetak pesan `"Kode tidak valid (masukkan 0 - 6)"`, lalu menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * Percabangan `if - else if - else` untuk pencocokan nilai tetap (`==`) dan penanganan kasus *invalid input* (*default fallback*).
  * Alternatif lain yang juga umum digunakan di Java untuk pencocokan nilai diskrit seperti ini adalah struktur `switch`.[cite: 14]
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
