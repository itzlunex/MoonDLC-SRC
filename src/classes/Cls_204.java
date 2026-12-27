package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

public final class Cls_204 {
    public final class_243 id_0503;
    public final float Cls_633;
    public final float id_4069;
    public final float id_4070;
    public final float id_4071;

    public Cls_204(class_243 position, float size, float alpha, float bodyYaw, float spinYaw) {
        this.id_0503 = position;
        this.Cls_633 = size;
        this.id_4069 = alpha;
        this.id_4070 = bodyYaw;
        this.id_4071 = spinYaw;
    }

    public float size() {
        return this.Cls_633;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_204 that)) return false;
        return java.util.Objects.equals(this.id_0503, that.id_0503) && java.util.Objects.equals(this.Cls_633, that.Cls_633) && java.util.Objects.equals(this.id_4069, that.id_4069) && java.util.Objects.equals(this.id_4070, that.id_4070) && java.util.Objects.equals(this.id_4071, that.id_4071);
    }

    @Override
    public final String toString() {
        return "Cls_204[" + "id_0503=" + this.id_0503 + ", " + "Cls_633=" + this.Cls_633 + ", " + "id_4069=" + this.id_4069 + ", " + "id_4070=" + this.id_4070 + ", " + "id_4071=" + this.id_4071 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_0503, this.Cls_633, this.id_4069, this.id_4070, this.id_4071);
    }

    public class_243 position() {
        return this.id_0503;
    }

    public float alpha() {
        return this.id_4069;
    }

    private static String[] fs2v9xh9z(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float spinYaw() {
        return this.id_4071;
    }

    public float bodyYaw() {
        return this.id_4070;
    }
}
