package algoritma.pertemuan_7;

public class quizsedang {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    // Constructor
    public quizsedang(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    // Getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    // Setter dengan validasi nilai 0-100
    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("Gagal: Nilai tugas tidak valid (harus 0-100).");
        }
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("Gagal: Nilai UTS tidak valid (harus 0-100).");
        }
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        } else {
            System.out.println("Gagal: Nilai UAS tidak valid (harus 0-100).");
        }
    }

    // Method menghitung nilai akhir (Tugas 30%, UTS 30%, UAS 40%)
    public double hitungNilaiAkhir() {
        return (this.nilaiTugas * 0.30) + (this.nilaiUTS * 0.30) + (this.nilaiUAS * 0.40);
    }

    // Method menentukan status kelulusan (LULUS jika >= 60)
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Method menampilkan data
    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + (int) nilaiTugas);
        System.out.println("Nilai UTS    : " + (int) nilaiUTS);
        System.out.println("Nilai UAS    : " + (int) nilaiUAS);
        System.out.println();
        System.out.printf("Nilai Akhir  : %.2f\n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }
}

