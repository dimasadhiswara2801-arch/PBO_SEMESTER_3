package algoritma.pertemuan_9;

public class Paketharian extends Jamoprasional {

    private String nama;
    private int hari;

    public Paketharian(String nama, int hari) {
        super();
        this.nama = nama;
        this.hari = hari;
    }

    public String getNama() { return nama; }
    public int getHari() { return hari; }
    public void setNama(String nama) { this.nama = nama; }
    public void setHari(int hari) { this.hari = hari; }

    public double getHargaAwal() { return 25000 * hari; }
    public int getDiskon() { return (hari >= 5) ? 10 : 0; }
    public double hitungTotal() { return getHargaAwal() * (100 - getDiskon()) / 100; }

    @Override
    public String getKeterangan() { return super.getKeterangan(); }
}

