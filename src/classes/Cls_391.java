package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_746;

public class Cls_391 extends Cls_500 {
    private final int id_6750;
    private static final int id_6751 = 857117643;
    private static final int id_6752 = -1264801838;

    public Cls_391(int var1) {
        if (var1 >= 0 && var1 <= (8)) {
            this.id_6750 = var1;
        } else {
            throw new IllegalArgumentException("Hotbar Slot ID must be between 0 and 8");
        }
    }

    private static class_1661 id_4939(class_746 var0) {
        return var0.method_31548();
    }

    @Override
    public int Cls_649() {
        return 36 + this.id_6750;
    }

    @Override
    public class_1799 Cls_184() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return mc.field_1724 != null && id_4939(mc.field_1724) != null ? Cls_232(mc.field_1724.method_31548(), this.id_6750) : class_1799.field_8037;
        }
    }

    private static String id_3173(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -877323298 ^ var2 ^ var5 * -421375851 ^ id_6751, 14) ^ id_6752);
        }

        return new String(var4);
    }

    public int id_5805() {
        return this.id_6750;
    }

    private static String[] id_6757(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private static class_1799 Cls_232(class_1661 var0, int var1) {
        return var0.method_5438(var1);
    }

    private static String[] prbjwsfjvp(String var0) {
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
