package algoritma.pertemuan_7;

public class Mainsedang {
    public static void main(String[] args) {
        // Membuat objek mahasiswa
        quizsedang mhs1 = new quizsedang("12345", "Dimas", 0, 0, 0);
        // Memasukkan nilai
        mhs1.setNilaiTugas(80);
        mhs1.setNilaiUTS(75);
        mhs1.setNilaiUAS(90);

        // Menampilkan data
        mhs1.tampilkanData();
    }
}
