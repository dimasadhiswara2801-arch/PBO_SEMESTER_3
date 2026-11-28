# Pertemuan 7 — Call Stack, Call Frames, Manajemen Memori (Stack & Heap) & Latihan OOP

Dokumentasi latihan bahasa pemrograman **Java** pada package `algoritma.pertemuan_7`.

---

## 1. `A_TypicalCallingSequence.java`

* **Tujuan Program:** Memvisualisasikan alur urutan pemanggilan *method* (*calling sequence*) serta proses *push* dan *pop* *call frame* pada *call stack*[cite: 29].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_7` dan mendefinisikan *class* `A_TypicalCallingSequence`[cite: 29].
  * Menyediakan *method* `tampilkanCallStack(String posisi)` yang membaca *stack trace* thread saat ini menggunakan `Thread.currentThread().getStackTrace()` dan mencetak urutan *method* dari atas ke bawah menggunakan `StringBuilder`[cite: 29].
  * Di dalam `main`, program memanggil `m2()`, kemudian `m2()` memanggil `m3()` lalu `m4()` secara berurutan[cite: 29].
  * Setiap kali *method* masuk, *frame*-nya di-*push* ke *stack*; setelah *method* selesai, *frame*-nya di-*pop* dan kendali kembali ke *method* pemanggil[cite: 29].
* **Konsep Dasar:**
  * *Call stack*, *call frame*, *push* & *pop* *frame*, serta inspeksi *stack trace* runtime di Java[cite: 29].

---

## 2. `B_CallFramesSimpleVariables.java`

* **Tujuan Program:** Menunjukkan bagaimana parameter dan variabel lokal tipe primitif berada di dalam *call frame* masing-masing *method* dan tidak lagi dapat diakses setelah *frame* tersebut di-*pop*[cite: 30].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_7` dan mendefinisikan *class* `B_CallFramesSimpleVariables`[cite: 30].
  * Di dalam `main`, mendeklarasikan variabel primitif `int x = 5` dan `int y`[cite: 30].
  * Memanggil `persegi(x)` sehingga *frame* `persegi` di-*push* dengan parameter `n` dan variabel lokal `temp = n * n` (`25`), mencetak isi *frame* dan *call stack*, lalu mengembalikan `temp` dan me-*pop* *frame* `persegi`[cite: 30].
  * Nilai kembalian disimpan ke `y` di *frame* `main`, sementara `n` dan `temp` sudah hilang bersama *frame* `persegi`[cite: 30].
* **Konsep Dasar:**
  * Siklus hidup variabel primitif/lokal di *call frame*, *pass-by-value*, dan nilai kembalian (*return value*)[cite: 30].

---

## 3. `C_CallFramesReferenceVariables.java`

* **Tujuan Program:** Memperagakan perbedaan variabel referensi di *call stack* dengan objek di *heap*, *aliasing* dua referensi ke satu objek, serta pelepasan referensi untuk *Garbage Collector*[cite: 31].
* **Alur & Detail Kode:**
  * Berada di dalam *package* `algoritma.pertemuan_7` dan mendefinisikan *class* `C_CallFramesReferenceVariables` beserta *static inner class* `Mahasiswa` (dengan *constructor* dan override `toString()`)[cite: 31].
  * Menginstansiasi objek `String` (`str1`, `str2`, `str3`) dengan operator `new`, lalu meneruskannya ke *method* `printAll(String s1, String s2, String s3)` yang menampilkan isi objek dan *call stack*[cite: 31].
  * Membuat objek `Mahasiswa mhs = new Mahasiswa("Budi", 2024001)` dan menyalin referensinya ke `Mahasiswa mhs2 = mhs`; perubahan `mhs2.nama = "Siti"` terlihat pada keduanya karena menunjuk objek yang sama di *heap* (dibuktikan dengan `System.identityHashCode(...)`)[cite: 31].
  * Mengatur `mhs = null` dan `mhs2 = null` lalu memanggil `System.gc()` sebagai ilustrasi objek yang tidak lagi memiliki referensi dan siap dibersihkan *Garbage Collector*[cite: 31].
* **Konsep Dasar:**
  * *Stack* vs *heap*, variabel referensi, *object aliasing*, `System.identityHashCode()`, override `toString()`, dan *Garbage Collection*[cite: 31].

---

## 4. `quizeasy.java` & `Maineasy.java`

* **Tujuan Program:** Menyimpan dan menampilkan data buku (judul, penulis, tahun terbit) menggunakan *class* model (`quizeasy`) dan *class* utama (`Maineasy`)[cite: 32, 34].
* **Alur & Detail Kode:**
  * `quizeasy.java` mendefinisikan atribut `judul`, `penulis`, dan `tahunTerbit`, *constructor* berparameter dengan keyword `this`, serta *method* `tampilkanInfo()` untuk mencetak data buku[cite: 34].
  * `Maineasy.java` membuat dua objek `buku1` dan `buku2` menggunakan `new quizeasy(...)` di dalam `main`, lalu memanggil `tampilkanInfo()` pada masing-masing objek[cite: 32].
* **Konsep Dasar:**
  * Pembuatan *class* dan objek, *constructor* berparameter, dan pemanggilan *method* instans[cite: 32, 34].

---

## 5. `quizsedang.java` & `Mainsedang.java`

* **Tujuan Program:** Mengelola data penilaian mahasiswa (NIM, nama, nilai tugas, UTS, UAS) dengan enkapsulasi, validasi rentang nilai `0–100`, perhitungan nilai akhir berbobot, dan penentuan status kelulusan[cite: 33, 35].
* **Alur & Detail Kode:**
  * `quizsedang.java` mendeklarasikan atribut *private* (`nim`, `nama`, `nilaiTugas`, `nilaiUTS`, `nilaiUAS`), *constructor*, *getter* (`getNim()`, `getNama()`, `getNilaiTugas()`, `getNilaiUTS()`, `getNilaiUAS()`), serta *setter* nilai (`setNilaiTugas`, `setNilaiUTS`, `setNilaiUAS`) yang memvalidasi input berada pada rentang `0` hingga `100`[cite: 35].
  * Menyediakan `hitungNilaiAkhir()` dengan bobot Tugas 30%, UTS 30%, dan UAS 40%, `tentukanStatus()` yang mengembalikan `"LULUS"` jika nilai akhir `>= 60` (selain itu `"TIDAK LULUS"`), serta `tampilkanData()` untuk mencetak rekap nilai[cite: 35].
  * `Mainsedang.java` membuat objek `mhs1` (`quizsedang`), mengisi nilai tugas (`80`), UTS (`75`), dan UAS (`90`) lewat *setter*, lalu memanggil `mhs1.tampilkanData()`[cite: 33].
* **Konsep Dasar:**
  * *Encapsulation* (`private`), *getter* & *setter* dengan validasi kondisi, perhitungan bobot nilai, dan logika kelulusan[cite: 33, 35].
