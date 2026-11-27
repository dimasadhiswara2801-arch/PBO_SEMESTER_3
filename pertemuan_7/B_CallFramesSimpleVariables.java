package algoritma.pertemuan_7;

public class B_CallFramesSimpleVariables {
    static void tampilkanCallStack(String posisi) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder("   [CALL STACK @ " + posisi + "] atas -> bawah: ");
        for (int i = 2; i < stack.length; i++) {
            sb.append(stack[i].getMethodName());
            if (i < stack.length - 1) sb.append(" -> ");
        }
        System.out.println(sb);
    }
    static int persegi(int n) {          // n = parameter (ada di frame persegi)
        int temp = n * n;                // temp = variabel lokal (ada di frame persegi)
        System.out.println("   Frame persegi : n=" + n + ", temp=" + temp
                + ", return value=" + temp);
        tampilkanCallStack("persegi");
        return temp;                     // return value, lalu frame persegi di-POP
    }
    public static void main(String[] args) {
        System.out.println("=== B. CALL FRAMES - SIMPLE VARIABLES ===");
        int x = 5;                       // variabel sederhana di frame main
        int y;                           // belum diisi
        System.out.println("   Frame main (awal)  : args, x=" + x + ", y=(belum diisi)");

        y = persegi(x);                  // frame persegi di-PUSH, lalu di-POP

        System.out.println("   Frame main (akhir) : args, x=" + x + ", y=" + y);
        System.out.println("   Frame persegi sudah hilang, nilai n dan temp tidak bisa diakses lagi.");
    }
}
