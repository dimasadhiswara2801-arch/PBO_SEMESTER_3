package pertemuan_02;

import java.util.Scanner;

public class konversisuhu1 {
    public static void main(String[] args) {
        float celcius;
        double reamur;

        Scanner kbd = new Scanner(System.in);
        System.out.println("suhu dalam celcius :");
        celcius = kbd.nextFloat();

        reamur = 0.9 * celcius;

        System.out.println("Reamur = " + reamur);

        kbd.close();
    }
}
