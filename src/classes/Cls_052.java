package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.LivingEntity;
import us.movy.moondlc.Moondlc;

public class Cls_052 implements Cls_412 {
    private static String[] s2857umpfxoi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_504 id_1117(Moondlc var0) {
        return var0.getTargetManager();
    }

    public static LivingEntity id_1118() {
        return id_1119(id_1117(Moondlc.getInstance()));
    }

    private static LivingEntity id_1119(Cls_504 var0) {
        return var0.Cls_115();
    }
}
