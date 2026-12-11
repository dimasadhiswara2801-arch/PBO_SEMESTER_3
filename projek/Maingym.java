package projek;

import java.time.LocalDate;
import java.util.Scanner;

public class Maingym {
    public static double hitungTotalDenganDiskon(double hargaAwal, int persenDiskon) {
        return hargaAwal * (100 - persenDiskon) / 100;
    }

    // Referensi bertipe superclass Jamoprasional (Polymorphism)
    public static void cetakStrukHarian(Paketharian harian, Jamoprasional jam) {
        Jamoprasional layanan = harian;
        double hargaAwal = layanan.getHargaAwal();
        int diskon = layanan.getDiskon();
        double total = hitungTotalDenganDiskon(hargaAwal, diskon);

        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama   : " + harian.getNama());
        System.out.println("Tanggal: " + LocalDate.now());
        System.out.println("Layanan: Paket Harian (" + harian.getHari() + " hari)");
        System.out.printf("Harga  : Rp%.0f%n", hargaAwal);
        System.out.println("Diskon : " + diskon + "%");
        System.out.printf("Total  : Rp%.0f%n", total);
        System.out.println("Jam operasional: " + jam.getKeterangan());
        System.out.println("Terima kasih telah berkunjung ke GYM DIMSKUYY!");
    }

    // Referensi bertipe superclass Jamoprasional (Polymorphism)
    public static void cetakStrukMember(Paketmember member, Jamoprasional jam) {
        Jamoprasional layanan = member;
        double hargaAwal = layanan.getHargaAwal();
        int diskon = layanan.getDiskon();
        double total = hitungTotalDenganDiskon(hargaAwal, diskon);

        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama   : " + member.getNama());
        System.out.println("Tanggal: " + LocalDate.now());
        System.out.println("Layanan: Member " + member.getPaket() + " Bulan");
        System.out.println("Masuk  : " + member.getMasuk());
        System.out.println("Keluar : " + member.getKeluar());
        System.out.printf("Harga  : Rp%.0f%n", hargaAwal);
        System.out.println("Diskon : " + diskon + "%");
        System.out.printf("Total  : Rp%.0f%n", total);
        System.out.println("Jam operasional: " + jam.getKeterangan());
        System.out.println("Terima kasih telah berkunjung ke GYM DIMSKUYY!");
    }

    public static void prosesPaketHarian(Scanner input, String nama, Paketharian harian, Jamoprasional jam) {
        System.out.print("Jumlah hari: ");
        int hari = input.nextInt();
        if (hari <= 0) {
            System.out.println("Jumlah hari tidak valid!");
            return;
        }
        harian.setNama(nama);
        harian.setHari(hari);
        cetakStrukHarian(harian, jam);
    }

    public static void prosesPaketMember(Scanner input, String nama, Paketmember member, Jamoprasional jam) {
        System.out.println("1. 1 Bulan\n2. 2 Bulan\n3. 3 Bulan");
        System.out.print("Pilih Bulan: ");
        int paket = input.nextInt();
        if (paket < 1 || paket > 3) {
            System.out.println("Paket tidak valid!");
            return;
        }

        System.out.print("Diskon member? (1 = Ya, 2 = Tidak): ");
        int pilihDiskon = input.nextInt();
        if (pilihDiskon != 1 && pilihDiskon != 2) {
            System.out.println("Pilihan diskon tidak valid!");
            return;
        }

        member.setNama(nama);
        member.setPaket(paket);
        member.setMasuk(LocalDate.now());
        member.setAdaDiskon(pilihDiskon == 1);
        cetakStrukMember(member, jam);
    }

    public static void jalankanKasir(Scanner input, Paketharian harian, Paketmember member, Jamoprasional jam) {
        System.out.println("=== KASIR GYM DIMSKUYY ===");
        System.out.println("Jam operasional: " + jam.getKeterangan());
        System.out.println("1. Paket Harian\n2. Paket Member");
        System.out.print("Pilih: ");
        int pilih = input.nextInt();
        input.nextLine();

        if (pilih != 1 && pilih != 2) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Nama: ");
        String nama = input.nextLine();

        if (pilih == 1) prosesPaketHarian(input, nama, harian, jam);
        else prosesPaketMember(input, nama, member, jam);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Paketharian paketHarian = new Paketharian("", 0);
        Jamoprasional jamOperasional = new Jamoprasional();
        Paketmember paketMember = new Paketmember("", 1, LocalDate.now());

        if (paketHarian instanceof Jamoprasional && paketMember instanceof Jamoprasional) {
            jalankanKasir(input, paketHarian, paketMember, jamOperasional);
        }
        input.close();
    }
}