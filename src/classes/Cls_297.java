package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_10185;
import net.minecraft.class_744;

public final class Cls_297 {
    private boolean id_5198;
    private boolean id_4791;
    private boolean Cls_181;
    private boolean id_4886;
    public static final Cls_297 id_1174 = new Cls_297(false, false, false, false);
    public static final Cls_297 id_5533 = new Cls_297(true, false, false, false);
    public static final Cls_297 id_5534 = new Cls_297(false, true, false, false);
    public static final Cls_297 id_5535 = new Cls_297(false, false, true, false);
    public static final Cls_297 id_5536 = new Cls_297(false, false, false, true);

    public Cls_297(float var1, float var2) {
        this(var1 > 0.0F, var1 < 0.0F, var2 > 0.0F, var2 < 0.0F);
    }

    public Cls_297(class_10185 var1) {
        this(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162());
    }

    public Cls_297(class_744 var1) {
        this(((Cls_692)var1).id_5538());
    }

    public Cls_297(boolean var1, boolean var2, boolean var3, boolean var4) {
        this.id_5198 = var1;
        this.id_4791 = var2;
        this.Cls_181 = var3;
        this.id_4886 = var4;
    }

    private static int id_3391() {
        return Cls_834.id_0661();
    }

    public boolean id_5539(Object var1) {
        if (this == var1) {
            int var9 = 1;
            if (Cls_834.id_0661() == 0) {
                var9 = 1 ^ '謠';
            }

            return var9 != 0;
        } else {
            return !(var1 instanceof Cls_297 var2) ? false : this.id_5198 == var2.id_5198 && this.id_4791 == var2.id_4791 && this.Cls_181 == var2.Cls_181 && this.id_4886 == var2.id_4886;
        }
    }

    public boolean id_5264() {
        return this.Cls_181;
    }

    public int id_5540() {
        int var1 = Boolean.hashCode(this.id_5198);
        var1 = (31) * var1 + Boolean.hashCode(this.id_4791);
        var1 = (31) * var1 + Boolean.hashCode(this.Cls_181);
        var1 = (31) * var1 + Boolean.hashCode(this.id_4886);
        int var9 = var1;
        if (id_3391() == 0) {
            var9 = var1 ^ 8968;
        }

        return var9;
    }

    public void id_5541(boolean var1) {
        this.Cls_181 = var1;
    }

    private static String[] id_5543(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean FragEffectsModule() {
        return this.id_4886;
    }

    public void id_5544(boolean var1) {
        this.id_5198 = var1;
    }

    public boolean id_3899() {
        if (!id_1573()) {
            Cls_834.id_0022();
        }

        return this.id_5198 || this.id_4791 || this.Cls_181 || this.id_4886;
    }

    private static boolean id_1573() {
        return Cls_834.id_0021();
    }

    public void id_5470(boolean var1) {
        this.id_4886 = var1;
    }

    public boolean id_5546() {
        return this.id_4791;
    }

    public void id_5547(boolean var1) {
        this.id_4791 = var1;
    }

    public boolean id_5548() {
        return this.id_5198;
    }
}
