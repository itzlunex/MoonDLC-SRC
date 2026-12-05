package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_746;

public class Cls_391 extends Cls_500 {
    private final int id_6750;
    private static final int id_6751 = 857117643;
    private static final int id_6752 = -1264801838;
    private static final int Cls_519 = -982419722;
    private static final int id_6753 = -1033684173;
    private static final int tkucva2 = 1408350087;
    private static final int qc6j32og = -590920878;

    public Cls_391(int var1) {
        if (var1 >= 0 && var1 <= (903739943 ^ 903739951)) {
            this.id_6750 = var1;
        } else {
            throw new IllegalArgumentException("Hotbar Slot ID".concat(" must be be").concat("tween 0 and 8"));
        }
    }



    private static class_1661 id_4939(class_746 var0) {
        int var1 = -1505260464;
        var1 = Integer.rotateLeft(var1 * -779780361, 16) ^ 1423022232;
        int var2 = var1 ^ 2097123905;
        if ((var2 ^ var1) != 2097123905) {
            int var10000 = (-625467887 ^ var1) + 1689317393;
        }

        return var0.method_31548();
    }

    @Override
    public int Cls_649() {
        int var1 = 1906842610;
        var1 = Integer.rotateLeft(var1 * 166818679, 28) ^ 2071129806;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 8);
        int var2 = var1 ^ -1000947095;
        if ((var2 ^ var1) != -1000947095) {
            int var10000 = (-1241589349 ^ var1) - 542926696;
        }

        return 359477727 + -359477691 + this.id_6750;
    }

    @Override
    public class_1799 Cls_184() {
        try {
            int var1 = 1009558140;
            var1 = Integer.rotateLeft(var1 * 240394727, 20) ^ -1240082721;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -999810729;
            if ((var2 ^ var1) != -999810729) {
                int var10000 = (-129713365 ^ var1) + 208160430;
            }

            if ((641 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return mc.field_1724 != null && id_4939(mc.field_1724) != null ? Cls_232(mc.field_1724.method_31548(), this.id_6750) : class_1799.field_8037;
        }
    }

    private static String id_3173(String var0, int var1, int var2, int var3) {
        int var6 = -703922008;
        var6 = Integer.rotateLeft(var6 * 1165932121, 16) ^ 906116870;
        var6 = Integer.rotateLeft(var1 ^ var6, 18);
        var6 = var2 ^ var6;
        int var7 = var6 ^ -117856369;
        if ((var7 ^ var6) != -117856369) {
            int var10000 = (787654439 ^ var6) + -1773330960;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -877323298 ^ var2 ^ var5 * -421375851 ^ id_6751, 14) ^ id_6752);
        }

        return new String(var4);
    }

    public int id_5805() {
        int var1 = id_6754.id_6755(-1539118155);
        int var2 = var1 ^ 1643207501;
        if ((var2 ^ var1) != 1643207501) {
            int var10000 = (Integer.rotateLeft(-978079496 ^ var1, 11) + -182448829) * -978079495;
        }

        return this.id_6750;
    }

    private static CallSite id_6756(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -246071705;
            var15 = Integer.rotateLeft(var15 * 1124845187, 23) ^ 70054679;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1326396665;
            if ((var16 ^ var15) != -1326396665) {
                int var10000 = (1101395296 ^ var15) - -1526222918;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_519 ^ var1.hashCode() ^ var5 + id_6753 + var8 * 1107726843) + Cls_519) ^ id_6753);
            }

            String[] var9 = id_6757(new String(var7));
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

    private static String[] id_6757(String var0) {
        int var1 = -1768173844;
        var1 = Integer.rotateLeft(var1 * -1950908025, 22) ^ 1332039371;
        int var2 = var1 ^ 775303435;
        if ((var2 ^ var1) != 775303435) {
            int var10000 = (-1196556313 ^ var1) - 1897818556;
        }

        return var0.split("\u0004\u0019", -1);
    }

    private static class_1799 Cls_232(class_1661 var0, int var1) {
        int var2 = 1014594132;
        var2 = Integer.rotateLeft(var2 * -1808948975, 11) ^ -1355600637;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        int var3 = var2 ^ 1958913717;
        if ((var3 ^ var2) != 1958913717) {
            int var10000 = (1220271329 ^ var2) - 1911375423;
        }

        return var0.method_5438(var1);
    }

    private static String[] prbjwsfjvp(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite t1cvxb4ohyl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ tkucva2 ^ var1.hashCode()) + var5 + qc6j32og + var8 ^ tkucva2, 8) + qc6j32og);
            }

            String[] var9 = prbjwsfjvp(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
