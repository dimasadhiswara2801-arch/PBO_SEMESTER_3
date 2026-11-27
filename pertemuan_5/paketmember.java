package algoritma.pertemuan_5;

import java.time.LocalDate;

public class paketmember {
    private String nama;
    private int paket; // 1, 2, atau 3 bulan
    private LocalDate masuk;
    private boolean adaDiskon; // diisi oleh kasir

    public paketmember(String nama, int paket, LocalDate masuk) {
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

    public double getHargaAwal() {
        switch (paket) {
            case 1: return 150000;
            case 2: return 400000;
            default: return 1400000;
        }
    }

    public LocalDate getKeluar() { return masuk.plusMonths(paket); }

    public int getDiskon() {
        if (adaDiskon) return 20;
        return 0;
    }

    public double hitungTotal() {
        return getHargaAwal() * (100 - getDiskon()) / 100;
    }
}