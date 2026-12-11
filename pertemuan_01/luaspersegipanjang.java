package pertemuan_01;

import java.lang.Math;
import java.util.Scanner;

public class luaspersegipanjang {
    static int LuasPP (int p, int l){
        return p * l;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p;
        int l;

        System.out.print("Masukkan panjang = ");
        p = input.nextInt();
        System.out.print("Masukkan lebar = ");
        l = input.nextInt();
        int luas = LuasPP(p,l);

        System.out.println("Panjang = " + p);
        System.out.println("Lebar = " + l);
        System.out.println("luas Persegi Panjang = " + Math.ceil (luas));

        input.close();
    }
}

