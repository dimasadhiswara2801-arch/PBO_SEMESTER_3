package algoritma.pertemuan_4;
import java.util.Scanner;
public class latihan {
    static final int tarif_harian =25000;

    static double hitungharian(int hari){
        double total = tarif_harian * hari;
        if (hari >= 5){
            total = Math.round(total * 0.9);
        }
        return total;
    }

    static int hitungmember(int paket){
        switch (paket){
            case 1: return 150000;
            case 2: return 400000;
            case 3: return 1400000;
            default: return 0;

        }
    }
    
    static void cetakstruk(String nama, String layanan, double total){
        System.out.println("=== STRUK GYM ===");
        System.out.printf("%-10s: %s%n", "nama", nama);
        System.out.printf("%-10s: %s%n", "layanan", layanan);
        System.out.printf("%-10s: Rp %,.0f%n", "total", total);
    }

    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n1. harian 2. member 0. keluar");
            System.out.print("pilih : ");
            pilihan = kbd.nextInt();
            kbd.nextLine();

            if (pilihan == 1 || pilihan == 2){
                System.out.print("nama : ");
                String nama = kbd.nextLine();

                if (pilihan == 1){
                    System.out.print("jumlah hari : ");
                    int hari = kbd.nextInt();
                    cetakstruk(nama, hari + " hari", hitungharian(hari));
                } else {
                    System.out.print("paket (1.1bln, 2.3bln, 3.1thn) : ");
                    int paket = kbd.nextInt();
                    cetakstruk(nama, "member paket " + paket, hitungmember(paket));
                }
            }
        } while (pilihan != 0);

        kbd.close();
        System.out.println("terima kasih telah menggunakan program ini");
        
    }
}
