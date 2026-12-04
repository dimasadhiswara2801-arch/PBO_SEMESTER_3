package pertemuan_10;

/** Hewan yang kebiasaannya BERENANG (contoh: ikan koi). */
public class Berenang extends Hewan {
    protected int jarakRenang;   // protected

    public Berenang(String nama, String jenis, int jarakRenang) {
        super(nama, jenis);
        this.jarakRenang = jarakRenang;
    }

    @Override
    protected String berenang() {
        return meter(jarakRenang);
    }

    // berjalan() & terbang() tidak di-override -> pakai default "tidak bisa"

    @Override
    protected String habitat() {
        return "Air";
    }

    @Override
    protected int jumlahKaki() {
        return 0;
    }

    @Override
    protected String berkembangBiak() {
        return "Bertelur ";
    }


}
