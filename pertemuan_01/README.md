<<<<<<< HEAD
# Pertemuan 1 (Versi Input Pengguna & Method `static`) — Perhitungan Bangun Datar Java

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_1` yang menggabungkan input dari pengguna (`Scanner`), *method* `static`, serta fungsi pembulatan dari kelas `Math`.

---

## 1. `kelilinglingkaran_2.java` (Class `kelilinglingkaran`)

* **Tujuan Program:** Membaca nilai jari-jari lingkaran dari pengguna, menghitung keliling lingkaran menggunakan *method* terpisah, lalu mencetak hasil pembulatannya ke layar.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `kelilinglingkaran` beserta *method* `static double hitunglingkaran(double jari)` yang mengembalikan `2 * Math.PI * jari`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, mendeklarasikan `double jari`, dan membaca input jari-jari menggunakan `input.nextDouble()`.
  * Memanggil `hitunglingkaran(jari)` untuk mendapatkan nilai `keliling`, lalu mencetak nilai `jari` serta `Math.round(keliling)` menggunakan `System.out.println` sebelum menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` bertipe kembalian `double`, input `Scanner.nextDouble()`, konstanta `Math.PI`, pembulatan terdekat dengan `Math.round()`, dan penutupan *scanner*[cite: 43].

---

## 2. `luaspersegipanjang_2.java` (Class `luaspersegipanjang`)

* **Tujuan Program:** Membaca input panjang dan lebar persegi panjang dari pengguna, menghitung luasnya melalui *method* `static`, dan menampilkan hasilnya dengan `Math.ceil()`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `luaspersegipanjang` dengan *method* `static int LuasPP(int p, int l)` yang mengembalikan `p * l`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, membaca bilangan bulat `int p` dan `int l` menggunakan `input.nextInt()`, lalu menghitung `int luas = LuasPP(p, l)`.
  * Mencetak `p`, `l`, dan `Math.ceil(luas)` ke konsol melalui `System.out.println`, kemudian menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` dengan parameter dan nilai balik `int`, input bilangan bulat dengan `Scanner.nextInt()`, dan fungsi pembulatan ke atas `Math.ceil()`[cite: 44].

---

## 3. `luassegitigas.java`

* **Tujuan Program:** Membaca input alas dan tinggi segitiga dari pengguna, menghitung luas segitiga menggunakan *method* `static`, dan menampilkan hasilnya dengan `Math.ceil()`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `luassegitigas` dengan *method* `static int LuasSegitiga(int a, int t)` yang mengembalikan `(a * t) / 2`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, membaca `int a` dan `int t` menggunakan `input.nextInt()`, lalu menghitung `int luas = LuasSegitiga(a, t)`.
  * Mencetak `a`, `t`, dan `Math.ceil(luas)` menggunakan `System.out.println`, lalu menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` bertipe `int`, urutan operasi aritmatika dengan tanda kurung `(a * t) / 2`, pembacaan input `Scanner.nextInt()`, dan `Math.ceil()`[cite: 45].
* **Catatan Teknis:** Karena `LuasSegitiga` mengembalikan tipe `int`, pembagian `(a * t) / 2` akan melakukan pembagian bilangan bulat (*integer division*) terlebih dahulu sebelum hasilnya dipromosikan ke `double` saat masuk ke `Math.ceil(luas)`. Jika ingin hasil pecahan tetap terjaga sebelum pembulatan ke atas, tipe kembalian dapat diubah menjadi `double` dengan pembagian `/ 2.0`[cite: 45].
=======
# Pertemuan 1 (Versi Input Pengguna & Method `static`) — Perhitungan Bangun Datar Java

Dokumentasi latihan bahasa pemrograman **Java** pada package `pertemuan_1` yang menggabungkan input dari pengguna (`Scanner`), *method* `static`, serta fungsi pembulatan dari kelas `Math`.

---

## 1. `kelilinglingkaran_2.java` (Class `kelilinglingkaran`)

* **Tujuan Program:** Membaca nilai jari-jari lingkaran dari pengguna, menghitung keliling lingkaran menggunakan *method* terpisah, lalu mencetak hasil pembulatannya ke layar.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `kelilinglingkaran` beserta *method* `static double hitunglingkaran(double jari)` yang mengembalikan `2 * Math.PI * jari`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, mendeklarasikan `double jari`, dan membaca input jari-jari menggunakan `input.nextDouble()`.
  * Memanggil `hitunglingkaran(jari)` untuk mendapatkan nilai `keliling`, lalu mencetak nilai `jari` serta `Math.round(keliling)` menggunakan `System.out.println` sebelum menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` bertipe kembalian `double`, input `Scanner.nextDouble()`, konstanta `Math.PI`, pembulatan terdekat dengan `Math.round()`, dan penutupan *scanner*[cite: 43].

---

## 2. `luaspersegipanjang_2.java` (Class `luaspersegipanjang`)

* **Tujuan Program:** Membaca input panjang dan lebar persegi panjang dari pengguna, menghitung luasnya melalui *method* `static`, dan menampilkan hasilnya dengan `Math.ceil()`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `luaspersegipanjang` dengan *method* `static int LuasPP(int p, int l)` yang mengembalikan `p * l`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, membaca bilangan bulat `int p` dan `int l` menggunakan `input.nextInt()`, lalu menghitung `int luas = LuasPP(p, l)`.
  * Mencetak `p`, `l`, dan `Math.ceil(luas)` ke konsol melalui `System.out.println`, kemudian menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` dengan parameter dan nilai balik `int`, input bilangan bulat dengan `Scanner.nextInt()`, dan fungsi pembulatan ke atas `Math.ceil()`[cite: 44].

---

## 3. `luassegitigas.java`

* **Tujuan Program:** Membaca input alas dan tinggi segitiga dari pengguna, menghitung luas segitiga menggunakan *method* `static`, dan menampilkan hasilnya dengan `Math.ceil()`.
* **Alur & Detail Kode:**
  * Berada di dalam *package* `pertemuan_1` dan mendefinisikan *class* `luassegitigas` dengan *method* `static int LuasSegitiga(int a, int t)` yang mengembalikan `(a * t) / 2`.
  * Di dalam `main`, membuat objek `Scanner input = new Scanner(System.in)`, membaca `int a` dan `int t` menggunakan `input.nextInt()`, lalu menghitung `int luas = LuasSegitiga(a, t)`.
  * Mencetak `a`, `t`, dan `Math.ceil(luas)` menggunakan `System.out.println`, lalu menutup *scanner* dengan `input.close()`.
* **Konsep Dasar:**
  * *Method* `static` bertipe `int`, urutan operasi aritmatika dengan tanda kurung `(a * t) / 2`, pembacaan input `Scanner.nextInt()`, dan `Math.ceil()`[cite: 45].
* **Catatan Teknis:** Karena `LuasSegitiga` mengembalikan tipe `int`, pembagian `(a * t) / 2` akan melakukan pembagian bilangan bulat (*integer division*) terlebih dahulu sebelum hasilnya dipromosikan ke `double` saat masuk ke `Math.ceil(luas)`. Jika ingin hasil pecahan tetap terjaga sebelum pembulatan ke atas, tipe kembalian dapat diubah menjadi `double` dengan pembagian `/ 2.0`[cite: 45].
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
