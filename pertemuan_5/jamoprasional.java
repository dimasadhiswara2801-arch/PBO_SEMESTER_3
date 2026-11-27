package algoritma.pertemuan_5;


public class jamoprasional {
    private int buka = 8, tutup = 23;

    public int getBuka() { return buka; }
    public int getTutup() { return tutup; }
    public void setBuka(int buka) { this.buka = buka; }
    public void setTutup(int tutup) { this.tutup = tutup; }

    public String getKeterangan() {
        return String.format("%02d.00 - %02d.00", buka, tutup);
    }
}
