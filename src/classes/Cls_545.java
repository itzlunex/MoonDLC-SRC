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
}
