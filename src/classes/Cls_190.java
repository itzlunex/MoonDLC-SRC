package us.m0vy.moondlc.m0vyguard;

public final class Cls_190 {
    private final int id_3646;
    private final int id_3647;
    private final boolean id_3648;

    public Cls_190(int key, int action, boolean mouse) {
        this.id_3646 = key;
        this.id_3647 = action;
        this.id_3648 = mouse;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_190 that)) return false;
        return java.util.Objects.equals(this.id_3646, that.id_3646) && java.util.Objects.equals(this.id_3647, that.id_3647) && java.util.Objects.equals(this.id_3648, that.id_3648);
    }

    @Override
    public final String toString() {
        return "Cls_190[" + "id_3646=" + this.id_3646 + ", " + "id_3647=" + this.id_3647 + ", " + "id_3648=" + this.id_3648 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_3646, this.id_3647, this.id_3648);
    }

    public int key() {
        return this.id_3646;
    }

    public int action() {
        return this.id_3647;
    }

    public boolean mouse() {
        return this.id_3648;
    }

    private static String[] drqzg4iwcord(String var0) {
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
