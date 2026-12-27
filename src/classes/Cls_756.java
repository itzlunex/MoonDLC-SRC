package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.util.Identifier;

public class Cls_756 {
    public final Identifier Cls_428;
    public final Cls_828 id_6089;
    public final int id_1596;
    public final int id_5563;
    public Identifier id_5562;
    public List id_5564;

    public Cls_756(Identifier var1, Cls_828 var2, int var3, int var4, Identifier var5) {
        this.Cls_428 = var1;
        this.id_6089 = var2;
        this.id_1596 = var3;
        this.id_5563 = var4;
        this.id_5562 = var5;
    }

    private static String[] wxomuoew4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_397 id_0576(int var1) {
        return this.id_5564 != null && var1 >= 0 && var1 < this.id_5564.size() ? (Cls_397)this.id_5564.get(var1) : null;
    }
}
