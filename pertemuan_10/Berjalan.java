package pertemuan_10;

/** Hewan yang kebiasaannya BERJALAN (contoh: kucing). */
public class Berjalan extends Hewan {
    private int jarakJalan;   // private: khusus Berjalan

    public Berjalan(String nama, String jenis, int jarakJalan) {
        super(nama, jenis);
        this.jarakJalan = jarakJalan;
    }

    @Override
    protected String berjalan() {
        return meter(jarakJalan);
    }

    // terbang() & berenang() tidak di-override -> pakai default "tidak bisa"

    @Override
    protected String habitat() {
        return "Darat";
    }

    @Override
    protected int jumlahKaki() {
        return 4;
    }

    @Override
    protected String berkembangBiak() {
        return "Melahirkan ";
    }

    
}
