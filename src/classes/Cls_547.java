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

    private static boolean id_8803(String var0, String var1) {
        return var1.toLowerCase().startsWith(var0.toLowerCase());
    }
}
