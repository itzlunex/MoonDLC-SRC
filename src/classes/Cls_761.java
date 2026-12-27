package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_742;

public final class Cls_761 {
    public final class_742 id_1776;
    public final class_1007 id_10948;
    public final class_10055 id_7470;
    public final class_243 id_8179;
    public final Cls_783 id_2952;
    public final String id_10949;
    public final long Cls_249;

    public Cls_761(class_742 player, class_1007 renderer, class_10055 state, class_243 position, Cls_783 target, String name, long spawnTime) {
        this.id_1776 = player;
        this.id_10948 = renderer;
        this.id_7470 = state;
        this.id_8179 = position;
        this.id_2952 = target;
        this.id_10949 = name;
        this.Cls_249 = spawnTime;
    }

    public String name() {
        return this.id_10949;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_761 that)) return false;
        return java.util.Objects.equals(this.id_1776, that.id_1776) && java.util.Objects.equals(this.id_10948, that.id_10948) && java.util.Objects.equals(this.id_7470, that.id_7470) && java.util.Objects.equals(this.id_8179, that.id_8179) && java.util.Objects.equals(this.id_2952, that.id_2952) && java.util.Objects.equals(this.id_10949, that.id_10949) && java.util.Objects.equals(this.Cls_249, that.Cls_249);
    }

    public Cls_783 target() {
        return this.id_2952;
    }

    @Override
    public final String toString() {
        return "Cls_761[" + "id_1776=" + this.id_1776 + ", " + "id_10948=" + this.id_10948 + ", " + "id_7470=" + this.id_7470 + ", " + "id_8179=" + this.id_8179 + ", " + "id_2952=" + this.id_2952 + ", " + "id_10949=" + this.id_10949 + ", " + "Cls_249=" + this.Cls_249 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_1776, this.id_10948, this.id_7470, this.id_8179, this.id_2952, this.id_10949, this.Cls_249);
    }

    public class_243 position() {
        return this.id_8179;
    }

    public class_10055 state() {
        return this.id_7470;
    }

    public class_742 player() {
        return this.id_1776;
    }

    public class_1007 renderer() {
        return this.id_10948;
    }

    public float alphaFactor(long var1, long var3, float var5) {
        float var6 = Math.max(0.0F, (float)(var1 - this.Cls_249));
        float var7 = Math.max(0.0F, (float)var3 - var6);
        float var8 = Math.max(1.0F, var5);
        float var9 = var5 <= 0.0F ? 1.0F : class_3532.method_15363(var6 / var8, 0.0F, 1.0F);
        float var10 = var5 <= 0.0F ? 1.0F : jhbduroi8ndcgh(var7 / var8, 0.0F, 1.0F);
        return ya4z8uqhg8h9opw(Math.min(var9, var10));
    }

    public long spawnTime() {
        return this.Cls_249;
    }

    private static float jhbduroi8ndcgh(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static float ya4z8uqhg8h9opw(float var0) {
        return PositionRenderModule.id_10134(var0);
    }

    private static String[] d7sy9vib6dll9(String var0) {
        return var0.split("\u0001\u0017", -1);
    }
}
