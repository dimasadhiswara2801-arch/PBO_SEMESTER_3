package pertemuan_10;

public class Terbang extends Hewan {
    protected int tinggiTerbang;   
    private int jarakJalan;        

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
