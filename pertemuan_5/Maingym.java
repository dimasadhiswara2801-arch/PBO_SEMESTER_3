package algoritma.pertemuan_5;
import java.util.Scanner;
import java.time.LocalDate;

public class Maingym {
    // [b. Call Frames - Simple Variables]
    // Parameter formal (hargaAwal, persenDiskon) dan variabel lokal (totalAkhir)
    // berada di dalam call frame method ini selama dieksekusi.
    public static double hitungTotalDenganDiskon(double hargaAwal, int persenDiskon) {
        double totalAkhir = hargaAwal * (100 - persenDiskon) / 100;
        return totalAkhir;
    }

    // [c. Call Frames - Reference Variables]
    // Variabel referensi (harian, jam) berada di call frame stack,
    // menunjuk ke objek yang dialokasikan di area heap.
    public static void cetakStrukHarian(paketharian harian, jamoprasional jam) {
        double hargaAwal = harian.getHargaAwal();
        int diskon = harian.getDiskon();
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

    // [c. Call Frames - Reference Variables]
    public static void cetakStrukMember(paketmember member, jamoprasional jam) {
        double hargaAwal = member.getHargaAwal();
        int diskon = member.getDiskon();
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

    // [a. A typical calling sequence]
    // Memproses paket harian lalu memanggil method cetak struk (push & pop frame)
    public static void prosesPaketHarian(Scanner input, String nama, paketharian harian, jamoprasional jam) {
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

    // [a. A typical calling sequence]
    // Memproses paket member lalu memanggil method cetak struk (push & pop frame)
    public static void prosesPaketMember(Scanner input, String nama, paketmember member, jamoprasional jam) {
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

    // [a. A typical calling sequence]
    // Method koordinator alur transaksi yang dipanggil dari main
    public static void jalankanKasir(Scanner input, paketharian harian, paketmember member, jamoprasional jam) {
        System.out.println("=== KASIR GYM DIMSKUYY ===");
        System.out.println("Jam operasional: " + jam.getKeterangan());
        System.out.println("1. Paket Harian");
        System.out.println("2. Paket Member");
        System.out.print("Pilih: ");
        int pilih = input.nextInt();
        input.nextLine();

        if (pilih != 1 && pilih != 2) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Nama: ");
        String nama = input.nextLine();

        if (pilih == 1) {
            prosesPaketHarian(input, nama, harian, jam);
        } else {
            prosesPaketMember(input, nama, member, jam);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel referensi di call frame main; objek dibuat di heap
        paketharian paketHarian = new paketharian("", 0);
        jamoprasional jamOperasional = new jamoprasional();
        paketmember paketMember = new paketmember("", 1, LocalDate.now());

        // Memulai urutan pemanggilan method (calling sequence)
        jalankanKasir(input, paketHarian, paketMember, jamOperasional);

        input.close();
    }
}
