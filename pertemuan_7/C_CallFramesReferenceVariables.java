package algoritma.pertemuan_7;

public class C_CallFramesReferenceVariables {
    static void tampilkanCallStack(String posisi) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder("   [CALL STACK @ " + posisi + "] atas -> bawah: ");
        for (int i = 2; i < stack.length; i++) {
            sb.append(stack[i].getMethodName());
            if (i < stack.length - 1) sb.append(" -> ");
        }
        System.out.println(sb);
    }
    // Class contoh: objeknya akan hidup di heap
    static class Mahasiswa {
        String nama;
        int nim;
        Mahasiswa(String nama, int nim) {   // frame constructor di-PUSH lalu di-POP
            this.nama = nama;
            this.nim = nim;
        }
        @Override
        public String toString() {
            return "Mahasiswa[" + nama + ", " + nim + "]";
        }
    }
    // Frame printAll: return address ke main, s1, s2, s3 (semuanya referensi)
    static void printAll(String s1, String s2, String s3) {
        System.out.println("   Frame printAll: s1, s2, s3 menunjuk objek String di heap");
        System.out.println("   " + s1.toString());   // frame toString di-PUSH lalu di-POP
        System.out.println("   " + s2.toString());
        System.out.println("   " + s3.toString());
        tampilkanCallStack("printAll");
    }
    public static void main(String[] args) {
        System.out.println("=== C. CALL FRAMES - REFERENCE VARIABLES ===");

        String str1;                             // awalnya belum menunjuk objek apa pun
        System.out.println("   str1 awal (sebelum new)       : belum menunjuk objek");
        str1 = new String("Halo");               // constructor di-PUSH -> objek di heap -> di-POP
        System.out.println("   str1 setelah constructor      : menunjuk \"" + str1 + "\" di heap");

        String str2 = new String("Memory");      // constructor di-PUSH lalu di-POP
        String str3 = new String("Management");  // constructor di-PUSH lalu di-POP

        printAll(str1, str2, str3);              // frame printAll di-PUSH lalu di-POP

        // Dua variabel referensi menunjuk SATU objek di heap
        Mahasiswa mhs = new Mahasiswa("Budi", 2024001);
        Mahasiswa mhs2 = mhs;
        mhs2.nama = "Siti";
        System.out.println("   mhs  -> " + mhs);
        System.out.println("   mhs2 -> " + mhs2 + "  (objek yang sama di heap)");
        System.out.println("   Identity hash: mhs=" + System.identityHashCode(mhs)
                + ", mhs2=" + System.identityHashCode(mhs2));

        // Memory Deallocation
        mhs = null;
        mhs2 = null;                             // tidak ada referensi lagi -> layak di-garbage collect
        System.gc();
        System.out.println("   mhs & mhs2 = null -> objek tanpa referensi dibersihkan Garbage Collector.");
        System.out.println("   main selesai -> frame main di-POP, kontrol kembali ke OS.");
    }
}
