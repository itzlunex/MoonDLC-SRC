package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_5944;

public class Cls_182 extends Cls_733 {
    public Cls_182(class_2960 var1, class_293 var2) {
        super(var1, var2);
    }

    @Override
    public void Cls_756(class_5944 var1) {
        if (ChamsModule.id_3561 != null) {
            ChamsModule.id_3561.id_2120(var1, Color.WHITE, 0.0F);
        }
    }

    private static String[] ss05kin06oo(String var0) {
        return var0.split("\b\u0012", -1);
    }
}
