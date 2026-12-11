package pertemuan_01;

import java.lang.Math;
import java.util.Scanner;

public class luassegitigas {
    static int LuasSegitiga (int a, int t){
        return (a * t) /2;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a;
        int t;

        System.out.print("Masukkan Alas = ");
        a = input.nextInt();
        System.out.print("Masukkan Tinggi = ");
        t = input.nextInt();
        int luas = LuasSegitiga(a, t);

        System.out.println("Alas = " + a);
        System.out.println("Tinggi = " + t);
        System.out.println("luas Segitiga = " + Math.ceil (luas));

        input.close();
    }

}
