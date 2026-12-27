package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;

public class Cls_547 implements Cls_677 {
    public final String[] id_8800;
    public final String id_8801;

    public Cls_547(Cls_142 var1, String[] var2, String var3) {
        this.id_8800 = var2;
        this.id_8801 = var3;
    }

    @Override
    public Cls_714 validate(String var1) {
        for (String var5 : this.id_8800) {
            if (var5.equalsIgnoreCase(var1)) {
                return Cls_714.Cls_521(var1);
            }
        }

        return Cls_714.id_0857("Expected one of: " + this.id_8801);
    }

    @Override
    public List suggestions(String var1) {
        return Arrays.stream(this.id_8800).filter(s -> Cls_547.id_8803(var1, s)).toList();
    }

    private static String[] id_8804(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_8803(String var0, String var1) {
        return var1.toLowerCase().startsWith(var0.toLowerCase());
    }

    private static String[] s4v1ipqu(String var0) {
        return var0.split("\u0007\u000e", -1);
    }
}
