package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class Cls_041 {
    private final Cls_046 id_0993;
    private final List id_0994;

    public Cls_041(Cls_046 command, List arguments) {
        this.id_0993 = command;
        this.id_0994 = arguments;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_041 that)) return false;
        return java.util.Objects.equals(this.id_0993, that.id_0993) && java.util.Objects.equals(this.id_0994, that.id_0994);
    }

    @Override
    public final String toString() {
        return "Cls_041[" + "id_0993=" + this.id_0993 + ", " + "id_0994=" + this.id_0994 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_0993, this.id_0994);
    }

    public List arguments() {
        return this.id_0994;
    }

    public Cls_046 command() {
        return this.id_0993;
    }

    private static String[] c90h1wsubcw(String var0) {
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
