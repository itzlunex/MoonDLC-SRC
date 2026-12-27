package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_238;
import net.minecraft.class_243;

public final class Cls_173 {
    private final class_243 id_2264;
    private final class_238 id_3294;

    public Cls_173(class_243 point, class_238 box) {
        this.id_2264 = point;
        this.id_3294 = box;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_173 that)) return false;
        return java.util.Objects.equals(this.id_2264, that.id_2264) && java.util.Objects.equals(this.id_3294, that.id_3294);
    }

    @Override
    public final String toString() {
        return "Cls_173[" + "id_2264=" + this.id_2264 + ", " + "id_3294=" + this.id_3294 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_2264, this.id_3294);
    }

    public class_238 box() {
        return this.id_3294;
    }

    public class_243 point() {
        return this.id_2264;
    }

    private static String[] e5ko4hafmwui9(String var0) {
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
