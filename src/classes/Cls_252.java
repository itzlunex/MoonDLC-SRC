package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;

public class Cls_252 extends Cls_419 {
    private final class_4587 id_5122;

    public Cls_252(class_293 var1, class_4587 var2) {
        super(var1);
        this.id_5122 = var2;
    }

    public Cls_252(class_4587 var1) {
        super(class_290.field_1576);
        this.id_5122 = var1;
    }

    @Override
    public void id_0253() {
        RenderSystem.setShader(class_10142.field_53876);
        Cls_097.id_1959();
        this.id_1190();
        Cls_097.id_1960();
        if (id_1191 == this) {
            id_1191 = null;
        }
    }

    public class_4587 id_1963() {
        return this.id_5122;
    }

    private static String[] x01kgws81ti213(String var0) {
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
