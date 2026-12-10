package pertemuan_10;

public class Berjalan extends Hewan {
    private int jarakJalan;   

    public Berjalan(String nama, String jenis, int jarakJalan) {
        super(nama, jenis);
        this.jarakJalan = jarakJalan;
    }

    @Override
    protected String berjalan() {
        return meter(jarakJalan);
    }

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
