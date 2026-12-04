package pertemuan_10;

/**
 * Superclass: induk semua hewan.
 * - private   : hanya bisa diakses di class ini
 * - protected : bisa diakses class ini + subclass + package yang sama
 * - public    : bisa diakses dari mana saja
 */
public abstract class Hewan {
    private String nama;     // private: subclass harus lewat getNama()
    private String jenis;    // private: Mamalia / Burung / Ikan

    public Hewan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    // private: detail internal untuk merapikan tampilan
    private void cetak(String label, String isi) {
        System.out.printf("%-16s: %s%n", label, isi);
    }

    // protected: dipakai subclass. 0 meter = tidak bisa
    protected String meter(int jarak) {
        return jarak > 0 ? jarak + " meter" : "tidak bisa";
    }

    // ===== 3 KEBIASAAN (default: tidak bisa) -> di-OVERRIDE oleh subclass =====
    protected String berjalan() {
        return "tidak bisa";
    }

    protected String terbang() {
        return "tidak bisa";
    }

    protected String berenang() {
        return "tidak bisa";
    }

    // ===== Method abstract: wajib di-override oleh subclass =====
    protected abstract String habitat();
    protected abstract int jumlahKaki();
    protected abstract String berkembangBiak();
    
    // Menampilkan data hewan dengan rapi
    protected void tampilkan() {
        cetak("Nama", nama);
        cetak("Habitat", habitat());
        cetak("Jenis", jenis);
        cetak("Jumlah kaki", String.valueOf(jumlahKaki()));
        
        System.out.println(nama + " bergerak dengan cara:");
        System.out.println("  Terbang  : " + terbang());
        System.out.println("  Berjalan : " + berjalan());
        System.out.println("  Berenang : " + berenang());

        System.out.println();
        System.out.println("=====================================");
    }
}
