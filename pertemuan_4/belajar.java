package algoritma.pertemuan_4;

import java.util.Scanner;

public class belajar {
    public static void main(String[] args) {
        // P2: variabel dan konstanta
        final int TARIF_HARIAN = 25000;
        Scanner kbd = new Scanner(System.in);
        int pilihan;

        do {                                     
            System.out.println("\n1. Harian  2. Member  0. Keluar");
            System.out.print("Pilih : ");
            pilihan = kbd.nextInt();
            kbd.nextLine();                      

            if (pilihan == 1 || pilihan == 2) {  
                System.out.print("Nama  : ");
                String nama = kbd.nextLine();

                double total = 0;
                String layanan = "";

                if (pilihan == 1) {
                    System.out.print("Jumlah hari : ");
                    int hari = kbd.nextInt();

                    total = TARIF_HARIAN * hari;         
                    if (hari >= 5) {                     
                        total = Math.round(total * 0.9); 
                    }
                    layanan = hari + " hari";
                } else {
                    System.out.print("Paket (1=1bln, 2=3bln, 3=1thn) : ");
                    int paket = kbd.nextInt();

                    switch (paket) {                     
                        case 1:
                            total = 150000;
                            layanan = "Member 1 bulan";
                            break;
                        case 2:
                            total = 400000;
                            layanan = "Member 3 bulan";
                            break;
                        case 3:
                            total = 1400000;
                            layanan = "Member 1 tahun";
                            break;
                        default:
                            layanan = "Paket tidak valid";
                    }
                }
 
                
                System.out.println("--- STRUK ---");
                System.out.printf("%-10s: %s%n", "Nama", nama);
                System.out.printf("%-10s: %s%n", "Layanan", layanan);
                System.out.printf("%-10s: Rp %,.0f%n", "Total", total);
            }
        } while (pilihan != 0);
 
        kbd.close();                             
        System.out.println("Selesai.");
    }

}
