package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1041;
import net.minecraft.class_310;

public class Cls_807 implements Cls_412 {
    private static final int id_8911 = 1754501090;
    private static final int id_10146 = -838070630;
    private static final int podmceuoe2u = 317068351;
    private static final int n2xfubj9 = 1740189216;



    public float id_7597() {
        int var1 = -898685672;
        var1 = Integer.rotateLeft(var1 * -1450297311, 20) ^ -1293884075;
        int var2 = var1 ^ 126131917;
        if ((var2 ^ var1) != 126131917) {
            int var10000 = (-840188971 ^ var1) - 1696115413;
        }

        return id_11450(mc).method_4502();
    }

    public Number id_10706() {
        int var1 = 2139213870;
        var1 = Integer.rotateLeft(var1 * 710272251, 11) ^ 2015459690;
        int var2 = var1 ^ 622273565;
        if ((var2 ^ var1) != 622273565) {
            int var10000 = (1519842355 ^ var1) - 654909847;
        }

        return mc.method_22683().method_4502();
    }

    public float id_7596() {
        int var1 = Cls_088.id_1803(-1733046989);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 402220135;
        if ((var2 ^ var1) != 402220135) {
            int var10000 = (Integer.rotateLeft(-1890932396 ^ var1, 4) - 1583882343) * -1890932395;
        }

        return mc.method_22683().method_4486();
    }

    private static String[] odz4n8c3hi5(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    private static CallSite r0fiwqm7lwi7y(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ podmceuoe2u ^ var1.hashCode() ^ var5 + n2xfubj9 ^ var8 * -2097811635 ^ podmceuoe2u, 14) ^ n2xfubj9
                );
            }

            String[] var9 = odz4n8c3hi5(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_9341(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1044087304;
            var15 = Integer.rotateLeft(var15 * -529985525, 8) ^ 1466170006;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 15);
            int var16 = var15 ^ 248928956;
            if ((var16 ^ var15) != 248928956) {
                int var10000 = (-820893884 ^ var15) + 1679990694;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_8911 ^ var1.hashCode() ^ var5 + id_10146 + var8 * 1494219587) + id_8911) ^ id_10146);
            }

            String[] var9 = Cls_565(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public double id_1359() {
        int var1 = 247451033;
        var1 = Integer.rotateLeft(var1 * -1159986063, 6) ^ -424636150;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -1463180269;
        if ((var2 ^ var1) != -1463180269) {
            int var10000 = (-1502189174 ^ var1) + 750707114;
        }

        return mc.method_22683().method_4495();
    }

    public Number id_11451() {
        int var1 = Cls_088.id_1803(-791731776);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1076085201;
        if ((var2 ^ var1) != -1076085201) {
            int var10000 = Integer.rotateRight(1863524335 ^ var1, 16) - 2007924012;
        }

        return mc.method_22683().method_4486();
    }

    public Number id_11452() {
        int var1 = -541530683;
        var1 = Integer.rotateLeft(var1 * 1628659305, 14) ^ -377711173;
        int var2 = var1 ^ -821420832;
        if ((var2 ^ var1) != -821420832) {
            int var10000 = (280164645 ^ var1) + -753730857;
        }

        return id_11453(mc).method_4495();
    }

    private static class_1041 id_11450(class_310 var0) {
        int var1 = -1175185462;
        var1 = Integer.rotateLeft(var1 * 1158338571, 5) ^ -1622052972;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1556867003;
        if ((var2 ^ var1) != -1556867003) {
            int var10000 = (448794511 ^ var1) + -587205652;
        }

        return var0.method_22683();
    }

    private static class_1041 id_11453(class_310 var0) {
        int var1 = -874509597;
        var1 = Integer.rotateLeft(var1 * -1192422383, 21) ^ 1549740935;
        int var2 = var1 ^ 95369670;
        if ((var2 ^ var1) != 95369670) {
            int var10000 = (-833670363 ^ var1) + 802449356;
        }

        return var0.method_22683();
    }

    private static String[] Cls_565(String var0) {
        int var1 = Cls_088.id_1803(386260270);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ 958066454;
        if ((var2 ^ var1) != 958066454) {
            int var10000 = (Integer.rotateLeft(773796408 ^ var1, 8) + -1708870653) * 773796409;
        }

        return var0.split("\u0007\u0018", -1);
    }
}
