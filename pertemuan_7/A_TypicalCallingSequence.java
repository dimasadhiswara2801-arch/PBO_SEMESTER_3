package algoritma.pertemuan_7;

public class A_TypicalCallingSequence {
    static void tampilkanCallStack(String posisi) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder("   [CALL STACK @ " + posisi + "] atas -> bawah: ");
        for (int i = 2; i < stack.length; i++) {
            sb.append(stack[i].getMethodName());
            if (i < stack.length - 1) sb.append(" -> ");
        }
        System.out.println(sb);
    }
    static void m2() {
        System.out.println("-> m2 dipanggil oleh main (frame m2 di-PUSH)");
        tampilkanCallStack("m2");
        m3();
        System.out.println("<- kembali ke m2 (frame m3 sudah di-POP)");
        m4();
        System.out.println("<- kembali ke m2 (frame m4 sudah di-POP)");
        System.out.println("<- m2 selesai (frame m2 di-POP), kontrol kembali ke main");
    }
    static void m3() {
        System.out.println("   -> m3 dipanggil oleh m2 (frame m3 di-PUSH)");
        tampilkanCallStack("m3");
        System.out.println("   <- m3 selesai (frame m3 di-POP)");
    }
    static void m4() {
        System.out.println("   -> m4 dipanggil oleh m2 (frame m4 di-PUSH)");
        tampilkanCallStack("m4");
        System.out.println("   <- m4 selesai (frame m4 di-POP)");
    }

    public static void main(String[] args) {
        System.out.println("=== A. A TYPICAL CALLING SEQUENCE ===");
        System.out.println("-> main dimulai (frame main di-PUSH)");
        tampilkanCallStack("main");
        m2();
        System.out.println("<- main selesai (frame main di-POP), kontrol kembali ke sistem operasi");
    }
}
