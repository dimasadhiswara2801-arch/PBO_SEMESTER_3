package projek;

public class Jamoprasional {
    private int buka = 8, tutup = 23;

    public int getBuka() { return buka; }
    public int getTutup() { return tutup; }
    public void setBuka(int buka) { this.buka = buka; }
    public void setTutup(int tutup) { this.tutup = tutup; }

    public String getKeterangan() {
        return String.format("%02d.00 - %02d.00", buka, tutup);
    }

    // Method umum untuk Polymorphism (di-override oleh subclass)
    public double getHargaAwal() { return 0; }
    public int getDiskon() { return 0; }
    public double hitungTotal() { return getHargaAwal() * (100 - getDiskon()) / 100; }
}
