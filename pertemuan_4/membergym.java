package algoritma.pertemuan_4;

import java.util.Scanner;


public class membergym {
    // P2: variabel dan konstanta
    static final int TARIF_HARIAN = 25000;

    // P4: fungsi returning value + parameter
    static double hitungHarian(int hari) {
        double total = TARIF_HARIAN * hari;      // P2: ekspresi
        if (hari >= 5) {                         // P3: if
            total = Math.round(total * 0.9);     // P2: method Math, diskon 10%
        }
        return total;
    }

    // P4: fungsi returning value, P3: switch
    static int hitungMember(int paket) {
        switch (paket) {
            case 1:  return 150000;              // 1 bulan
            case 2:  return 400000;              // 3 bulan
            case 3:  return 1400000;             // 1 tahun
            default: return 0;
        }
    }

    // P4: fungsi void + 3 parameter
    static void cetakStruk(String nama, String layanan, double total) {
        System.out.println("--- STRUK ---");
        System.out.printf("%-10s: %s%n", "Nama", nama);        // P2: printf
        System.out.printf("%-10s: %s%n", "Layanan", layanan);
        System.out.printf("%-10s: Rp %,.0f%n", "Total", total);
    }

    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        int pilihan;

        
do {
    System.out.println("\n1. Harian  2. Member  0. Keluar");
    System.out.print("Pilih : ");
    pilihan = kbd.nextInt();
    kbd.nextLine();

    switch (pilihan) {
        case 1:
            System.out.print("Nama : ");
            String nama1 = kbd.nextLine();
            System.out.print("Jumlah hari : ");
            int hari = kbd.nextInt();

            cetakStruk(nama1, hari + " hari", hitungHarian(hari));
            break;

        case 2:
            System.out.print("Nama : ");
            String nama2 = kbd.nextLine();
            System.out.print("Paket (1=1bln, 2=3bln, 3=1thn) : ");
            int paket = kbd.nextInt();

            cetakStruk(nama2, "Member paket " + paket, hitungMember(paket));
            break;

        case 0:
            System.out.println("Terima kasih!");
            break;

        default:
            System.out.println("Pilihan tidak valid!");
    }

} while (pilihan != 0);

        
        kbd.close();                 // tutup Scanner supaya warning hilang
        System.out.println("Selesai.");
    

        System.out.println("Selesai.");
    }
}
