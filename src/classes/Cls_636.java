package us.m0vy.moondlc.m0vyguard;

public final class Cls_636 {
    private static Cls_224 id_9622;
    private static Cls_224 id_9623;
    private static final int id_9624 = 1952082991;
    private static final int id_4742 = -440461186;

    private Cls_636() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Cls_224 id_3463() {
        return id_9622;
    }

    private static String id_5554(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 1352091339) + id_9624 ^ Integer.reverse(var2 + var5 * 652934333), 8) - id_4742);
        }

        return new String(var4);
    }

    private static String[] id_7080(String var0) {
        return var0.split("\u0006\u0011", -1);
    }

    public static void id_0015(Cls_224 var0) {
        id_9622 = var0;
    }

    public static Cls_224 id_9627() {
        return id_9623;
    }

    public static void id_9628(Cls_224 var0) {
        id_9623 = var0;
    }

    private static String[] pkialc8rc(String var0) {
        return var0.split("\u0004\u0015", -1);
    }
}
