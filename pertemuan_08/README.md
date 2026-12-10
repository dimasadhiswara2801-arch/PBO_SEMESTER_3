<<<<<<< HEAD
# Pertemuan 8 — Inheritance (Pewarisan), `super`, & Method Overriding

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_8` yang menerapkan konsep pewarisan kelas (*inheritance*) dan *method overriding*.

---

## 1. `Employee.java` (termasuk `Lecturer`, `Staff`, `Manager`, dan `MainEmployee`)

* **Tujuan Program:** Mengelola data dan menampilkan informasi berbagai jenis pegawai (`Lecturer`, `Staff`, dan `Manager`) yang mewarisi atribut dan perilaku dasar dari kelas induk `Employee` berdasarkan input pengguna[cite: 36].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Employee` yang memiliki atribut `nama`, `jabatan`, dan `gaji` serta *method* `tampilkanInfo()`[cite: 36].
  * Mendefinisikan tiga *subclass* menggunakan keyword `extends Employee`: `Lecturer` (menambah `tunjangan`), `Staff` (menambah `lembur`), dan `Manager` (menambah `bonus`), yang masing-masing melakukan *override* pada `tampilkanInfo()` dan memanggil `super.tampilkanInfo()` sebelum mencetak atribut tambahan[cite: 36].
  * Pada kelas `MainEmployee`, membuat *method* bantuan `inputTeks(String label)` dan `inputAngka(String label)` (menggunakan `Integer.parseInt(sc.nextLine().trim())` untuk membaca angka setelah *nextLine* tanpa masalah *newline*)[cite: 36].
  * Di dalam `main`, membuat objek `l`, `s`, dan `m`, mengisi data masing-masing melalui input terminal, lalu memanggil `tampilkanInfo()` untuk menampilkan hasil rekap[cite: 36].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), *method overriding*, pemanggilan *method* superclass dengan `super`, serta parsing input angka dari *string* (`Integer.parseInt` + `.trim()`)[cite: 36].

---

## 2. `Fruits.java` (termasuk `Apple`, `Banana`, `Orange`, dan `MainFruits`)

* **Tujuan Program:** Menginput dan menampilkan informasi berbagai jenis buah (`Apple`, `Banana`, dan `Orange`) yang mewarisi sifat umum dari kelas induk `Fruits`[cite: 37].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Fruits` yang memiliki atribut `nama`, `warna`, dan `harga` serta *method* `tampilkanInfo()` (menampilkan harga per kg)[cite: 37].
  * Mendefinisikan tiga *subclass* dengan `extends Fruits`: `Apple` (atribut `asal`), `Banana` (atribut `jumlahSisir`), dan `Orange` (atribut `rasa`), yang masing-masing menimpa `tampilkanInfo()` dengan memanggil `super.tampilkanInfo()` lalu menambahkan informasi spesifik buah tersebut[cite: 37].
  * Pada kelas `MainFruits`, menyediakan *method* `inputTeks` dan `inputAngka`, lalu di dalam `main` membuat objek `a`, `b`, dan `o`, meminta input data tiap buah, dan mencetak hasilnya melalui `tampilkanInfo()`[cite: 37].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), *method overriding*, penggunaan `super`, dan penggunaan *helper method* *static* untuk input teks serta angka[cite: 37].

---

## 3. `Person.java` (termasuk `Student`, `Teacher`, dan `MainPerson`)

* **Tujuan Program:** Mengelola dan menampilkan biodata `Student` serta `Teacher` yang mewarisi atribut dasar dari kelas induk `Person`[cite: 38].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Person` yang memiliki atribut `nama`, `umur`, `alamat`, dan `status` serta *method* `tampilkanInfo()`[cite: 38].
  * Mendefinisikan dua *subclass* dengan `extends Person`: `Student` (menambah `nim` dan `jurusan`) dan `Teacher` (menambah `nidn` dan `mataKuliah`), yang keduanya melakukan *override* terhadap `tampilkanInfo()` dengan memanggil `super.tampilkanInfo()` terlebih dahulu[cite: 38].
  * Pada kelas `MainPerson`, menyediakan *method* `inputTeks` dan `inputAngka`, lalu di dalam `main` membuat objek `s` dan `t`, membaca input atribut dasar dan atribut khusus tiap peran, serta mencetak hasilnya lewat `tampilkanInfo()`[cite: 38].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), perluasan atribut (*subclass fields*), *method overriding* dengan `super`, dan pemisahan logika input/output pada kelas utama[cite: 38].
=======
# Pertemuan 8 — Inheritance (Pewarisan), `super`, & Method Overriding

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_8` yang menerapkan konsep pewarisan kelas (*inheritance*) dan *method overriding*.

---

## 1. `Employee.java` (termasuk `Lecturer`, `Staff`, `Manager`, dan `MainEmployee`)

* **Tujuan Program:** Mengelola data dan menampilkan informasi berbagai jenis pegawai (`Lecturer`, `Staff`, dan `Manager`) yang mewarisi atribut dan perilaku dasar dari kelas induk `Employee` berdasarkan input pengguna[cite: 36].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Employee` yang memiliki atribut `nama`, `jabatan`, dan `gaji` serta *method* `tampilkanInfo()`[cite: 36].
  * Mendefinisikan tiga *subclass* menggunakan keyword `extends Employee`: `Lecturer` (menambah `tunjangan`), `Staff` (menambah `lembur`), dan `Manager` (menambah `bonus`), yang masing-masing melakukan *override* pada `tampilkanInfo()` dan memanggil `super.tampilkanInfo()` sebelum mencetak atribut tambahan[cite: 36].
  * Pada kelas `MainEmployee`, membuat *method* bantuan `inputTeks(String label)` dan `inputAngka(String label)` (menggunakan `Integer.parseInt(sc.nextLine().trim())` untuk membaca angka setelah *nextLine* tanpa masalah *newline*)[cite: 36].
  * Di dalam `main`, membuat objek `l`, `s`, dan `m`, mengisi data masing-masing melalui input terminal, lalu memanggil `tampilkanInfo()` untuk menampilkan hasil rekap[cite: 36].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), *method overriding*, pemanggilan *method* superclass dengan `super`, serta parsing input angka dari *string* (`Integer.parseInt` + `.trim()`)[cite: 36].

---

## 2. `Fruits.java` (termasuk `Apple`, `Banana`, `Orange`, dan `MainFruits`)

* **Tujuan Program:** Menginput dan menampilkan informasi berbagai jenis buah (`Apple`, `Banana`, dan `Orange`) yang mewarisi sifat umum dari kelas induk `Fruits`[cite: 37].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Fruits` yang memiliki atribut `nama`, `warna`, dan `harga` serta *method* `tampilkanInfo()` (menampilkan harga per kg)[cite: 37].
  * Mendefinisikan tiga *subclass* dengan `extends Fruits`: `Apple` (atribut `asal`), `Banana` (atribut `jumlahSisir`), dan `Orange` (atribut `rasa`), yang masing-masing menimpa `tampilkanInfo()` dengan memanggil `super.tampilkanInfo()` lalu menambahkan informasi spesifik buah tersebut[cite: 37].
  * Pada kelas `MainFruits`, menyediakan *method* `inputTeks` dan `inputAngka`, lalu di dalam `main` membuat objek `a`, `b`, dan `o`, meminta input data tiap buah, dan mencetak hasilnya melalui `tampilkanInfo()`[cite: 37].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), *method overriding*, penggunaan `super`, dan penggunaan *helper method* *static* untuk input teks serta angka[cite: 37].

---

## 3. `Person.java` (termasuk `Student`, `Teacher`, dan `MainPerson`)

* **Tujuan Program:** Mengelola dan menampilkan biodata `Student` serta `Teacher` yang mewarisi atribut dasar dari kelas induk `Person`[cite: 38].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_8` dengan kelas induk `Person` yang memiliki atribut `nama`, `umur`, `alamat`, dan `status` serta *method* `tampilkanInfo()`[cite: 38].
  * Mendefinisikan dua *subclass* dengan `extends Person`: `Student` (menambah `nim` dan `jurusan`) dan `Teacher` (menambah `nidn` dan `mataKuliah`), yang keduanya melakukan *override* terhadap `tampilkanInfo()` dengan memanggil `super.tampilkanInfo()` terlebih dahulu[cite: 38].
  * Pada kelas `MainPerson`, menyediakan *method* `inputTeks` dan `inputAngka`, lalu di dalam `main` membuat objek `s` dan `t`, membaca input atribut dasar dan atribut khusus tiap peran, serta mencetak hasilnya lewat `tampilkanInfo()`[cite: 38].
* **Konsep Dasar:**
  * *Inheritance* (`extends`), perluasan atribut (*subclass fields*), *method overriding* dengan `super`, dan pemisahan logika input/output pada kelas utama[cite: 38].
>>>>>>> e97b6c9f90bcd1285dfc04138e135bf46ae535c5
