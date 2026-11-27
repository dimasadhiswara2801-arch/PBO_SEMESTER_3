package algoritma.pertemuan_8;

public class Employee {
    String nama;
    String jabatan;
    int gaji;

    void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("Jabatan : " + jabatan);
        System.out.println("Gaji    : " + gaji);
    }
}

// Kelas Anak 1 (Sub Class)
class Lecturer extends Employee {
    int tunjangan;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tunjangan: " + tunjangan);
    }
}

// Kelas Anak 2 (tambahan)
class Staff extends Employee {
    int lembur;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Lembur  : " + lembur);
    }
}

// Kelas Anak 3 (tambahan)
class Manager extends Employee {
    int bonus;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Bonus   : " + bonus);
    }
}

// Kelas Utama (Main Class)
class MainEmployee {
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
        Lecturer l = new Lecturer();
        Staff s = new Staff();
        Manager m = new Manager();

        System.out.println("=== INPUT DATA LECTURER ===");
        l.nama = inputTeks("Nama    : ");
        l.jabatan = inputTeks("Jabatan : ");
        l.gaji = inputAngka("Gaji    : ");
        l.tunjangan = inputAngka("Tunjangan: ");

        System.out.println("\n=== INPUT DATA STAFF ===");
        s.nama = inputTeks("Nama    : ");
        s.jabatan = inputTeks("Jabatan : ");
        s.gaji = inputAngka("Gaji    : ");
        s.lembur = inputAngka("Lembur  : ");

        System.out.println("\n=== INPUT DATA MANAGER ===");
        m.nama = inputTeks("Nama    : ");
        m.jabatan = inputTeks("Jabatan : ");
        m.gaji = inputAngka("Gaji    : ");
        m.bonus = inputAngka("Bonus   : ");

        System.out.println("\n========== HASIL ==========");
        System.out.println("--- Lecturer ---");
        l.tampilkanInfo();
        System.out.println("\n--- Staff ---");
        s.tampilkanInfo();
        System.out.println("\n--- Manager ---");
        m.tampilkanInfo();
    }
}