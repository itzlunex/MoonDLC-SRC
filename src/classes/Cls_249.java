package us.m0vy.moondlc.m0vyguard;

import net.minecraft.screen.slot.SlotActionType;

public class Cls_249 extends Cls_384 {
    private final SlotActionType id_5030;
    private final int id_5031;
    private final int Cls_073;
    private final int id_5032;

    public Cls_249(SlotActionType var1, int var2, int var3, int var4) {
        this.id_5030 = var1;
        this.id_5031 = var2;
        this.Cls_073 = var3;
        this.id_5032 = var4;
    }

    public int id_5033() {
        return this.id_5032;
    }

    public int id_0165() {
        return this.id_5031;
    }

    public SlotActionType Cls_279() {
        return this.id_5030;
    }

    public int id_5034() {
        return this.Cls_073;
    }

    private static String[] rmh730f9ui(String var0) {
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
