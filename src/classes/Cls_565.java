package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2960;

public class Cls_565 {
    private final class_2960 id_7975;

    public Cls_565(String var1) {
        if (var1.contains(":")) {
            this.id_7975 = class_2960.method_60654(var1);
        } else if (var1.contains("/")) {
            this.id_7975 = Cls_126.id(var1);
        } else {
            this.id_7975 = Cls_126.id("icons/category/" + var1);
        }
    }

    public class_2960 id_6290() {
        return this.id_7975;
    }

    private static String[] lp7du6dpko(String var0) {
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
