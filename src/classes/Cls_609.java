package us.m0vy.moondlc.m0vyguard;

public final class Cls_609 implements Cls_714 {
    private final String id_9314;

    public Cls_609(String message) {
        this.id_9314 = message;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_609 that)) return false;
        return java.util.Objects.equals(this.id_9314, that.id_9314);
    }

    @Override
    public final String toString() {
        return "Cls_609[" + "id_9314=" + this.id_9314 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_9314);
    }

    public String message() {
        return this.id_9314;
    }

    private static String[] w08n1pytl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
