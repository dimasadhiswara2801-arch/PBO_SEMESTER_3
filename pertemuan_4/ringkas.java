package algoritma.pertemuan_4;

import java.util.Scanner;

public class ringkas {
    static final int TARIF = 25000;

    static double hitungHarian(int hari) {
        double total = TARIF * hari;
        if (hari >= 5) total *= 0.9;
        return Math.round(total);
    }

    
    static int hitungMember(int paket) {
    int harga;

    switch (paket) {
        case 1: harga = 150000; break;
        case 2: harga = 400000; break;
        case 3: harga = 1400000; break;
        default: return 0;
    }

    return (int) (harga * 0.8); // Diskon 20%
}

    static void cetakStruk(String nama, String layanan, double total) {
        System.out.println("\n=====STRUK GYM =====");
        System.out.println("Nama    : " + nama);
        System.out.println("Layanan : " + layanan);
        System.out.printf("Total   : Rp %,.0f%n", total);
    }

    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n1. Harian  ");
            System.out.println("2. Member  ");
            System.out.println("0. Keluar  ");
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
                    System.out.print("Paket (1/2/3) : ");
                    int paket = kbd.nextInt();
                    cetakStruk(nama2, "Member paket " + paket, hitungMember(paket));
                    break;

                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan salah!");
            }
        } while (pilihan != 0);

        kbd.close();
    }
}

