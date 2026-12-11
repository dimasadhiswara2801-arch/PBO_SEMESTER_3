package pertemuan_01;

import java.lang.Math;
import java.util.Scanner;

public class kelilinglingkaran {
    static double hitunglingkaran (double jari){
        return 2*Math.PI*jari;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double jari;

        System.out.print("Masukkan Jari-Jari = ");
        jari = input.nextDouble();

        double keliling = hitunglingkaran(jari);

        System.out.println("Jari-jari = " + jari);
        System.out.println("keliling lingkaran =" + Math.round(keliling));

        input.close();
    }
}
