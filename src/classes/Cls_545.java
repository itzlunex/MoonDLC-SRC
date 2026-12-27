package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class Cls_545 implements Cls_677 {
    public final Cls_677 id_8175;
    public final Cls_142 id_0882;

    public Cls_545(Cls_142 var1, Cls_677 var2) {
        this.id_0882 = var1;
        this.id_8175 = var2;
    }

    @Override
    public Cls_714 validate(String var1) {
        return this.id_8175.validate(var1);
    }

    @Override
    public List suggestions(String var1) {
        String var2 = var1.toLowerCase();
        return this.id_0882.id_2800.stream().filter(s -> Cls_545.id_8783(var2, s)).toList();
    }

    private static boolean id_8783(String var0, String var1) {
        return var1.toLowerCase().startsWith(var0);
    }

    private static String[] id_8784(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] y9ak6sm4y8(String var0) {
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
