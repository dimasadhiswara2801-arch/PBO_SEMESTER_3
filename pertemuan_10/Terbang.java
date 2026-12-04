package pertemuan_10;

/** Hewan yang kebiasaannya TERBANG (contoh: burung kenari). */
public class Terbang extends Hewan {
    protected int tinggiTerbang;   // protected: bisa dipakai subclass
    private int jarakJalan;        // private: khusus Terbang

    public Terbang(String nama, String jenis, int tinggiTerbang, int jarakJalan) {
        super(nama, jenis);
        this.tinggiTerbang = tinggiTerbang;
        this.jarakJalan = jarakJalan;
    }

    @Override
    protected String terbang() {
        return meter(tinggiTerbang);
    }

    @Override
    protected String berjalan() {
        return meter(jarakJalan);
    }

    // berenang() tidak di-override -> pakai default "tidak bisa"

    @Override
    protected String habitat() {
        return "Udara dan Darat";
    }

    @Override
    protected int jumlahKaki() {
        return 2;
    }

    @Override
    protected String berkembangBiak() {
        return "Bertelur ";
    }


}
