<<<<<<< HEAD
# Pertemuan 2 — Input/Output Terformat, Trigonometri & Konversi

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_2`.

---

## 1. `konversisuhu1.java`

* **Tujuan Program:** Membaca input suhu dalam satuan Celcius dari pengguna lalu mengonversinya ke satuan Reamur dan menampilkannya ke layar[cite: 8].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `konversisuhu1` beserta *method* `main`.
  * Mendeklarasikan variabel `float celcius` dan `double reamur`.
  * Membuat objek `Scanner kbd = new Scanner(System.in)`, menampilkan prompt `"suhu dalam celcius :"`, lalu membaca nilai pecahan dengan `kbd.nextFloat()`.
  * Menghitung konversi dengan `reamur = 0.9 * celcius` dan mencetak hasilnya melalui `System.out.println("Reamur = " + reamur)`.
* **Konsep Dasar:**
  * Penggunaan tipe data `float` dan `double` serta pembacaan input bertipe `float` menggunakan `Scanner.nextFloat()`.
  * Operasi perkalian antara bilangan desimal (`0.9`) dan variabel `float` yang dipromosikan ke `double`.
* **Catatan Teknis:** Secara matematis, faktor konversi Celcius ke Reamur umumnya adalah $\frac{4}{5}$ (`0.8`), sedangkan di kode tertulis `0.9`—kamu bisa menyesuaikannya jika mengikuti rumus standar. Selain itu, menutup objek `kbd` dengan `kbd.close()` di akhir program juga merupakan praktik yang baik.

---

## 2. `rapatkiri.java`

* **Tujuan Program:** Menampilkan teks dan angka dalam format tabel/kolom sederhana dengan pengaturan perataan teks (rata kanan dan rata kiri) menggunakan `System.out.printf`[cite: 9].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `rapatkiri` beserta *method* `main`.
  * Menetapkan variabel `String namaBarang = "Buku siksa neraka"` dan `int harga = 100000`.
  * Mencetak tiga variasi tampilan: penggabungan *string* biasa dengan `System.out.println`, format rata kanan untuk *string* (`%30s`) dan angka (`%10d`), serta format rata kiri untuk *string* (`%-30s`) dan angka rata kanan (`%10d`).
* **Konsep Dasar:**
  * Tipe data `String` (teks) dan `int` (bilangan bulat).
  * *Formatted output* dengan `System.out.printf`, *width specifier* (`30`, `10`), *conversion* (`%s` untuk string, `%d` untuk integer), tanda minus `-` untuk perataan kiri (*left-align*), dan karakter baris baru `\n`.

---

## 3. `trigonometri.java`

* **Tujuan Program:** Menghitung tinggi suatu objek (seperti menara) berdasarkan jarak horizontal `x` dan sudut elevasi dalam derajat menggunakan fungsi trigonometri[cite: 10].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `trigonometri` beserta *method* `main`.
  * Membuat objek `Scanner kbd = new Scanner(System.in)` dan mendeklarasikan `double x, derajat`.
  * Meminta input jarak `x` dan sudut dalam derajat menggunakan `kbd.nextDouble()`.
  * Mengonversi sudut dari derajat ke radian dengan `Math.toRadians(derajat)`, lalu menghitung `double y = x * Math.tan(radian)`.
  * Mencetak hasil dengan format dua angka desimal menggunakan `System.out.printf("Tinggi menara = %.2f\n", y)`.
* **Konsep Dasar:**
  * Fungsi trigonometri `Math.tan()` dan konversi sudut `Math.toRadians()` (karena fungsi trigonometri bawaan Java menerima argumen dalam satuan radian).
  * Pemformatan angka desimal dua tempat di belakang koma (`%.2f`) pada `System.out.printf`.
=======
# Pertemuan 2 — Input/Output Terformat, Trigonometri & Konversi

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_2`.

---

## 1. `konversisuhu1.java`

* **Tujuan Program:** Membaca input suhu dalam satuan Celcius dari pengguna lalu mengonversinya ke satuan Reamur dan menampilkannya ke layar[cite: 8].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `konversisuhu1` beserta *method* `main`.
  * Mendeklarasikan variabel `float celcius` dan `double reamur`.
  * Membuat objek `Scanner kbd = new Scanner(System.in)`, menampilkan prompt `"suhu dalam celcius :"`, lalu membaca nilai pecahan dengan `kbd.nextFloat()`.
  * Menghitung konversi dengan `reamur = 0.9 * celcius` dan mencetak hasilnya melalui `System.out.println("Reamur = " + reamur)`.
* **Konsep Dasar:**
  * Penggunaan tipe data `float` dan `double` serta pembacaan input bertipe `float` menggunakan `Scanner.nextFloat()`.
  * Operasi perkalian antara bilangan desimal (`0.9`) dan variabel `float` yang dipromosikan ke `double`.
* **Catatan Teknis:** Secara matematis, faktor konversi Celcius ke Reamur umumnya adalah $\frac{4}{5}$ (`0.8`), sedangkan di kode tertulis `0.9`—kamu bisa menyesuaikannya jika mengikuti rumus standar. Selain itu, menutup objek `kbd` dengan `kbd.close()` di akhir program juga merupakan praktik yang baik.

---

## 2. `rapatkiri.java`

* **Tujuan Program:** Menampilkan teks dan angka dalam format tabel/kolom sederhana dengan pengaturan perataan teks (rata kanan dan rata kiri) menggunakan `System.out.printf`[cite: 9].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `rapatkiri` beserta *method* `main`.
  * Menetapkan variabel `String namaBarang = "Buku siksa neraka"` dan `int harga = 100000`.
  * Mencetak tiga variasi tampilan: penggabungan *string* biasa dengan `System.out.println`, format rata kanan untuk *string* (`%30s`) dan angka (`%10d`), serta format rata kiri untuk *string* (`%-30s`) dan angka rata kanan (`%10d`).
* **Konsep Dasar:**
  * Tipe data `String` (teks) dan `int` (bilangan bulat).
  * *Formatted output* dengan `System.out.printf`, *width specifier* (`30`, `10`), *conversion* (`%s` untuk string, `%d` untuk integer), tanda minus `-` untuk perataan kiri (*left-align*), dan karakter baris baru `\n`.

---

## 3. `trigonometri.java`

* **Tujuan Program:** Menghitung tinggi suatu objek (seperti menara) berdasarkan jarak horizontal `x` dan sudut elevasi dalam derajat menggunakan fungsi trigonometri[cite: 10].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_2` dan mendefinisikan *class* `trigonometri` beserta *method* `main`.
  * Membuat objek `Scanner kbd = new Scanner(System.in)` dan mendeklarasikan `double x, derajat`.
  * Meminta input jarak `x` dan sudut dalam derajat menggunakan `kbd.nextDouble()`.
  * Mengonversi sudut dari derajat ke radian dengan `Math.toRadians(derajat)`, lalu menghitung `double y = x * Math.tan(radian)`.
  * Mencetak hasil dengan format dua angka desimal menggunakan `System.out.printf("Tinggi menara = %.2f\n", y)`.
* **Konsep Dasar:**
  * Fungsi trigonometri `Math.tan()` dan konversi sudut `Math.toRadians()` (karena fungsi trigonometri bawaan Java menerima argumen dalam satuan radian).
  * Pemformatan angka desimal dua tempat di belakang koma (`%.2f`) pada `System.out.printf`.
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
