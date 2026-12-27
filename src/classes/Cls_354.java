package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.BlockPos;

public class Cls_354 {
    public final BlockPos id_3479;
    public final Cls_349 id_3480;
    public final Cls_349 id_3481;
    public final long id_1982;
    public final boolean id_3478;

    public Cls_354(BlockPos var1, Cls_349 var2, Cls_349 var3, boolean var4) {
        this.id_3479 = var1;
        this.id_3480 = var2;
        this.id_3481 = var3;
        this.id_1982 = System.currentTimeMillis();
        this.id_3478 = var4;
    }

    private static String[] id_6255(String var0) {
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
