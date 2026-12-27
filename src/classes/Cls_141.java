package us.m0vy.moondlc.m0vyguard;

import java.io.File;

public abstract class Cls_141 {
    public final Cls_399 id_2780 = this.getClass().getAnnotation(Cls_399.class);
    public final File id_2781 = new File(Cls_586.id_2782, this.id_2780.name() + "." + this.id_2780.fileType());

    public Cls_399 id_2785() {
        return this.id_2780;
    }

    public File id_2786() {
        return this.id_2781;
    }

    public abstract void id_2787();

    public abstract void id_1431();

    private static String[] id_2789(String var0) {
        return var0.split("\b\u000f", -1);
    }

    private static String[] v4o5ql15(String var0) {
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
