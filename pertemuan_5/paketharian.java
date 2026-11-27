package algoritma.pertemuan_5;

public class paketharian {
    private String nama;
    private int hari;

    public paketharian(String nama, int hari) {
        this.nama = nama;
        this.hari = hari;
    }

    public String getNama() { return nama; }
    public int getHari() { return hari; }
    public void setNama(String nama) { this.nama = nama; }
    public void setHari(int hari) { this.hari = hari; }

    public double getHargaAwal() { return 25000 * hari; }

    public int getDiskon() {
        if (hari >= 5) return 10;
        return 0;
    }

    public double hitungTotal() {
        return getHargaAwal() * (100 - getDiskon()) / 100;
    }
}

