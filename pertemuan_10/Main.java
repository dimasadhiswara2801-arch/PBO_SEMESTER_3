package pertemuan_10;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== KEBUN BINATANG ===");
        // POLYMORPHISM: variabel bertipe Hewan, objek aslinya bermacam-macam
        Hewan[] kebunBinatang = {
            new Berjalan("Kucing", "Mamalia", 500),
            new Terbang("Kenari", "Burung", 300, 20),
            new Berenang("Koi", "Ikan", 100)
        };

        for (Hewan h : kebunBinatang) {
            h.tampilkan();
        }
        input.close();
    }
}
