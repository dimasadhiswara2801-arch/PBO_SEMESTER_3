package algoritma.pertemuan_8;

public class Fruits {
    String nama;
    String warna;
    int harga;

    void tampilkanInfo() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna    : " + warna);
        System.out.println("Harga    : Rp" + harga + "/kg");
    }
}

// Kelas Anak 1 (Sub Class)
class Apple extends Fruits {
    String asal;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Asal     : " + asal);
    } 
    
}

// Kelas Anak 2
class Banana extends Fruits {
    int jumlahSisir;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jml Sisir: " + jumlahSisir);
    }
}

// Kelas Anak 3
class Orange extends Fruits {
    String rasa;

    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Rasa     : " + rasa);
    }
}

// Kelas Utama (Main Class)
class MainFruits {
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
        Apple a = new Apple();
        Banana b = new Banana();
        Orange o = new Orange();

        System.out.println("=== INPUT DATA APEL ===");
        a.nama = inputTeks("Nama Buah: ");
        a.warna = inputTeks("Warna    : ");
        a.harga = inputAngka("Harga    : Rp");
        a.asal = inputTeks("Asal     : ");

        System.out.println("\n=== INPUT DATA PISANG ===");
        b.nama = inputTeks("Nama Buah: ");
        b.warna = inputTeks("Warna    : ");
        b.harga = inputAngka("Harga    : Rp");
        b.jumlahSisir = inputAngka("Jml Sisir: ");

        System.out.println("\n=== INPUT DATA JERUK ===");
        o.nama = inputTeks("Nama Buah: ");
        o.warna = inputTeks("Warna    : ");
        o.harga = inputAngka("Harga    : Rp");
        o.rasa = inputTeks("Rasa     : ");

        System.out.println("\n========== HASIL ==========");
        System.out.println("--- APEL ---");
        a.tampilkanInfo();
        System.out.println("\n--- PISANG ---");
        b.tampilkanInfo();
        System.out.println("\n--- JERUK ---");
        o.tampilkanInfo();
    }
}