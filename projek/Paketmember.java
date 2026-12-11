package projek;

import java.time.LocalDate;

public class Paketmember extends Jamoprasional {
    private String nama;
    private int paket;
    private LocalDate masuk;
    private boolean adaDiskon;

    public Paketmember(String nama, int paket, LocalDate masuk) {
        super();
        this.nama = nama;
        this.paket = paket;
        this.masuk = masuk;
    }

    public String getNama() { return nama; }
    public int getPaket() { return paket; }
    public LocalDate getMasuk() { return masuk; }
    public boolean isAdaDiskon() { return adaDiskon; }
    public void setNama(String nama) { this.nama = nama; }
    public void setPaket(int paket) { this.paket = paket; }
    public void setMasuk(LocalDate masuk) { this.masuk = masuk; }
    public void setAdaDiskon(boolean adaDiskon) { this.adaDiskon = adaDiskon; }

    @Override
    public double getHargaAwal() {
        return switch (paket) {
            case 1 -> 150000;
            case 2 -> 400000;
            default -> 1400000;
        };
    }

    public LocalDate getKeluar() { return masuk.plusMonths(paket); }

    @Override
    public int getDiskon() { return adaDiskon ? 20 : 0; }

    @Override
    public double hitungTotal() { return getHargaAwal() * (100 - getDiskon()) / 100; }

    @Override
    public String getKeterangan() { return super.getKeterangan(); }
}