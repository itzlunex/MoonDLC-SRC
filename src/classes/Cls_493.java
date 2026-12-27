package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;

public abstract class Cls_493 implements Cls_595 {
    public static final Cls_054 id_4042 = null;
    public static final Cls_054 id_8358 = null;
    public static class_1309 id_4035;
    public float id_8359 = 0.0F;
    public float id_8360 = 0.0F;
    public static float id_8361;
    public static float id_6800;
    private static double id_1133;
    private static double id_8362;
    private static double id_0405;
    private static double id_1899;
    private static double id_4067;
    private static double id_6392;

    private class_1309 id_8363() {
        if (TargetEspModule.Cls_479().Cls_696().id_0179()) {
            return mc.field_1687 != null
                    && mc.field_1765 instanceof class_3966 var1
                    && var1.method_17783() == class_240.field_1331
                    && var1.method_17782() instanceof class_1309 var4
                ? var4
                : null;
        } else {
            return Cls_052.id_1118();
        }
    }

    public float id_1501(float var1) {
        return class_3532.method_16439(var1, id_6800, id_8361);
    }

    private static class_9779 id_5589(class_310 var0) {
        return var0.method_61966();
    }

    private static class_1309 id_8213() {
        return Cls_052.id_1118();
    }

    public static double id_4037() {
        return id_0405;
    }

    public abstract void id_0448();

    public void id_8172(long var1, String var3, float var4, float var5, float var6) {
        this.id_8359 = (float)id_4042.id_1127();
        this.id_8360 = (float)id_8358.id_1127();
        id_8358.id_1128();

        double var7 = switch (var3) {
            case "In" -> var5;
            case "Out" -> var6;
            default -> var4;
        };
        id_8358.Cls_652(this.id_8365() ? var4 : var7, var1, Cls_381.id_4355);
        id_4042.id_1128();
        id_4042.Cls_652(this.id_8365() ? 1.0 : 0.0, var1, Cls_381.id_4355);
    }

    public void id_3804() {
        class_1309 var1 = this.id_8363();
        if (var1 != null) {
            id_4035 = var1;
        }
    }

    public static void id_8161() {
        float var0 = (float)id_4042.id_1127();
        float var1 = (float)id_4042.id_1132();
        boolean var2 = TargetEspModule.Cls_479().id_8088.id_0179();
        boolean var3 = var2 && var1 == 0.0 && var0 <= 0.9F;
        if (id_4035 != null && !var3) {
            id_1899 = Cls_798.id_7414((float)id_4035.field_6014, (float)id_4035.method_23317());
            id_4067 = Cls_798.id_7414((float)id_4035.field_6036, (float)id_4035.method_23318());
            id_6392 = Cls_798.id_7414((float)id_4035.field_5969, (float)id_4035.method_23321());
        }

        id_1133 = id_1899;
        id_8362 = id_4067;
        id_0405 = id_6392;
        id_6800 = id_8361;
        boolean var4 = mc.field_1724 != null && !mc.field_1724.method_24828() && !mc.field_1724.method_6101() && !mc.field_1724.method_5681();
        float var5 = var4 ? 1.15F : 1.0F;
        id_8361 = class_3532.method_16439(0.1F, id_8361, var5);
    }

    public abstract void Cls_562(Cls_657 var1);

    public boolean id_5399() {
        return false;
    }

    public class_1309 id_1493() {
        return id_4035;
    }

    public boolean id_8365() {
        if (id_8366().Cls_696().id_0179()) {
            return mc.field_1687 != null && mc.field_1765 instanceof class_3966 var1 && var1.method_17783() == class_240.field_1331
                ? var1.method_17782() instanceof class_1309
                : false;
        } else {
            return id_8213() != null;
        }
    }

    public class_243 id_1500(class_1309 var1) {
        float var2 = id_5589(mc).method_60637(false);
        double var3 = Cls_798.id_1130(var1.field_6014, id_4532(var1), var2);
        double var5 = Cls_798.id_1130(var1.field_6036, var1.method_23318(), var2);
        double var7 = Cls_798.id_1130(var1.field_5969, var1.method_23321(), var2);
        return new class_243(var3, var5, var7);
    }

    public float id_1494() {
        return (float)id_4042.id_1127();
    }

    public static double id_4040() {
        return id_8362;
    }

    public static double id_4036() {
        return id_1133;
    }

    public boolean id_4034() {
        return mc.field_1724 != null && mc.field_1687 != null ? id_4042.id_1127() > 0.0 : false;
    }

    private static double id_4532(class_1309 var0) {
        return var0.method_23317();
    }

    private static TargetEspModule id_8366() {
        return TargetEspModule.Cls_479();
    }
}
