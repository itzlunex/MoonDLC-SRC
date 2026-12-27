package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_243;

public final class Cls_824 {
    public final class_1309 JumpEffectModule;
    public final String id_9106;
    public final float id_9105;
    public final class_243 id_9103;
    public final long id_9102;
    public final long id_0075;

    public Cls_824(class_1309 var1, String var2, float var3, class_243 var4, long var5, long var7) {
        this.JumpEffectModule = var1;
        this.id_9106 = var2;
        this.id_9105 = var3;
        this.id_9103 = var4;
        this.id_9102 = var5;
        this.id_0075 = Math.max(1L, var7);
    }

    private static String[] id_2943(String var0) {
        return var0.split("\u0002\u0011", -1);
    }
}
