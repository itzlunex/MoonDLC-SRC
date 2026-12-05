package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
    private static final int k1f446rq7nx = 1598919053;
    private static final int vo17bko2l445 = -289417349;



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
        int var2 = 1685705735;
        var2 = Integer.rotateLeft(var2 * 1954865843, 19) ^ 710412500;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1399225517;
        if ((var3 ^ var2) != 1399225517) {
            int var10000 = (924821674 ^ var2) + 658266467;
        }

        return class_3532.method_16439(var1, id_6800, id_8361);
    }

    private static class_9779 id_5589(class_310 var0) {
        int var1 = id_7551.id_8364(-89190626);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1658439772;
        if ((var2 ^ var1) != 1658439772) {
            int var10000 = Integer.rotateRight(-1737046206 ^ var1, 6) + 2059386937;
        }

        return var0.method_61966();
    }

    private static class_1309 id_8213() {
        int var0 = 448325753;
        var0 = Integer.rotateLeft(var0 * 2018695827, 3) ^ 2099510816;
        int var1 = var0 ^ 1962757600;
        if ((var1 ^ var0) != 1962757600) {
            int var10000 = (1850058137 ^ var0) + 113101935;
        }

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
        int var1 = 1177648644;
        var1 = Integer.rotateLeft(var1 * -244560981, 9) ^ -1822648447;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -494767192;
        if ((var2 ^ var1) != -494767192) {
            int var10000 = (-1531769428 ^ var1) - -598156877;
        }

        return false;
    }

    private static CallSite clgf5axmppz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ k1f446rq7nx ^ var1.hashCode() ^ var5 + vo17bko2l445 ^ var8 * -753830599 ^ k1f446rq7nx, 15)
                        ^ vo17bko2l445
                );
            }

            String[] var9 = mjq27d6hpt(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public class_1309 id_1493() {
        return id_4035;
    }

    public boolean id_8365() {
        int var3 = 1330102139;
        var3 = Integer.rotateLeft(var3 * 1726860899, 11) ^ -1983094980;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 5);
        int var4 = var3 ^ 532221657;
        if ((var4 ^ var3) != 532221657) {
            int var10000 = (1358868898 ^ var3) + 1768031962;
        }

        if (id_8366().Cls_696().id_0179()) {
            return mc.field_1687 != null && mc.field_1765 instanceof class_3966 var1 && var1.method_17783() == class_240.field_1331
                ? var1.method_17782() instanceof class_1309
                : false;
        } else {
            return id_8213() != null;
        }
    }

    public class_243 id_1500(class_1309 var1) {
        int var9 = 81874425;
        var9 = Integer.rotateLeft(var9 * 1999161945, 8) ^ -617604034;
        var9 = System.identityHashCode(this) ^ var9;
        var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 6);
        int var10 = var9 ^ 998663288;
        if ((var10 ^ var9) != 998663288) {
            int var10000 = (1063725441 ^ var9) - -1966089199;
        }

        float var2 = id_5589(mc).method_60637(false);
        double var3 = Cls_798.id_1130(var1.field_6014, id_4532(var1), var2);
        double var5 = Cls_798.id_1130(var1.field_6036, var1.method_23318(), var2);
        double var7 = Cls_798.id_1130(var1.field_5969, var1.method_23321(), var2);
        return new class_243(var3, var5, var7);
    }

    public float id_1494() {
        int var1 = 651235110;
        var1 = Integer.rotateLeft(var1 * 786687003, 10) ^ -699858304;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 284613971;
        if ((var2 ^ var1) != 284613971) {
            int var10000 = (908579445 ^ var1) + 1770621437;
        }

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
        int var1 = id_7551.id_8364(212726238);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 67615390;
        if ((var2 ^ var1) != 67615390) {
            int var10000 = Integer.rotateLeft(145378112 ^ var1, 4) + 284998651;
        }

        return var0.method_23317();
    }

    private static String[] mjq27d6hpt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static TargetEspModule id_8366() {
        int var0 = id_7551.id_8364(1833347947);
        int var1 = var0 ^ 381552366;
        if ((var1 ^ var0) != 381552366) {
            int var10000 = Integer.rotateLeft(2079894917 ^ var0, 18) - 125477462;
            var10000 = (int)(-5095255938939163825L ^ var0 ^ -432201415768088763L);
        }

        return TargetEspModule.Cls_479();
    }
}
