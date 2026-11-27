package algoritma.pertemuan_3;

import java.util.Scanner;

public class diskonpembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        // Aturan diskon:
        // total belanja >= 1.000.000 -> diskon 20%
        // total belanja >=   500.000 -> diskon 10%
        // total belanja >=   100.000 -> diskon 5%
        // total belanja <    100.000 -> tidak ada diskon
        System.out.print("Masukkan total pembelian (Rp) : ");
        double total = input.nextDouble();
 
        double persenDiskon;
        if (total >= 1000000) {
            persenDiskon = 20;
        } else if (total >= 500000) {
            persenDiskon = 10;
        } else if (total >= 100000) {
            persenDiskon = 5;
        } else {
            persenDiskon = 0;
        }
 
        double diskon = total * persenDiskon / 100;
        double totalBayar = total - diskon;
 
        System.out.println("-----------------------------");
        System.out.printf("Total pembelian : Rp %,.0f%n", total);
        System.out.printf("Diskon (%.0f%%)   : Rp %,.0f%n", persenDiskon, diskon);
        System.out.printf("Total bayar     : Rp %,.0f%n", totalBayar);
        input.close();
    }
}
