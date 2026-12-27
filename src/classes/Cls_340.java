package us.m0vy.moondlc.m0vyguard;

import net.minecraft.item.ItemStack;

public class Cls_340 extends Cls_395 {
    public ItemStack id_6082;
    public int id_1496;

    public Cls_340(ItemStack var1, int var2) {
        this.id_6082 = var1;
        this.id_1496 = var2;
    }

    public ItemStack id_6083() {
        return this.id_6082;
    }

    public int id_6086() {
        return this.id_1496;
    }

    private static String[] n2v1549ne(String var0) {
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
