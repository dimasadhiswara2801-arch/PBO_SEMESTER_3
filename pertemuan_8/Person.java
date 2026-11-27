package algoritma.pertemuan_8;

public class Person {
  String nama;
    int umur;
    String alamat;
    String status;

    void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("Umur    : " + umur);
        System.out.println("Alamat  : " + alamat);
        System.out.println("Status  : " + status);
    }
}

// Kelas Anak 1 (Sub Class)
class Student extends Person {
    String nim;
    String jurusan;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}

// Kelas Anak 2
class Teacher extends Person {
    String nidn;
    String mataKuliah;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIDN    : " + nidn);
        System.out.println("Mata Kuliah: " + mataKuliah);
    }
}

// Kelas Utama (Main Class)
class MainPerson {
    static java.util.Scanner sc = new java.util.Scanner(System.in);

    // Membaca input berupa teks
    static String inputTeks(String label) {
        System.out.print(label);
        return sc.nextLine();
    }

    // Membaca input berupa angka
    static int inputAngka(String label) {
        System.out.print(label);
        return Integer.parseInt(sc.nextLine().trim());
    }

    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();

        System.out.println("=== INPUT DATA STUDENT ===");
        s.nama = inputTeks("Nama    : ");
        s.umur = inputAngka("Umur    : ");
        s.alamat = inputTeks("Alamat  : ");
        s.status = inputTeks("Status  : ");
        s.nim = inputTeks("NIM     : ");
        s.jurusan = inputTeks("Jurusan : ");

        System.out.println("\n=== INPUT DATA TEACHER ===");
        t.nama = inputTeks("Nama    : ");
        t.umur = inputAngka("Umur    : ");
        t.alamat = inputTeks("Alamat  : ");
        t.status = inputTeks("Status  : ");
        t.nidn = inputTeks("NIDN    : ");
        t.mataKuliah = inputTeks("Mata Kuliah: ");

        System.out.println("\n========== HASIL ==========");
        System.out.println("--- Student ---");
        s.tampilkanInfo();
        System.out.println("\n--- Teacher ---");
        t.tampilkanInfo();
    }
}