package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "Stream Spoof", category = ModuleCategory.id_2774, desc = "Hides the Minecraft window from supported capture APIs")
public class StreamSpoofModule extends ModuleBase {
    private final Cls_575 id_6341 = new Cls_575(this, "Capture Mode");
    private final Cls_743 id_6342 = new Cls_743(this.id_6341, "Blackout").id_1416();
    private final Cls_743 id_0897 = new Cls_743(this.id_6341, "Exclude");
    private final Cls_743 id_0070 = new Cls_743(this.id_6341, "Clean Game");
    private boolean id_6343;
    private String id_4625 = "";
    private final Cls_255<Cls_024> id_6344 = this::id_6345;
    private static final int id_6346 = 1072857178;
    private static final int id_6347 = 2037826474;
    private static final int id_6348 = 16370857;
    private static final int id_6349 = 1436792337;
    private static final int l47hvdhn4t5 = 1552740722;
    private static final int ebbia4zqwed = -1952529005;



    @Override
    public void nt() {
        int var1 = -285088762;
        var1 = Integer.rotateLeft(var1 * -373620465, 8) ^ 1617209191;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2054397313;
        if ((var2 ^ var1) != -2054397313) {
            int var10000 = (1787659897 ^ var1) - 58219559;
        }

        id_4454(this);
    }

    @Override
    public void nc() {
        try {
            int var1 = 1995346921;
            var1 = Integer.rotateLeft(var1 * 1761032957, 7) ^ -1649406074;
            int var2 = var1 ^ -2131648872;
            if ((var2 ^ var1) != -2131648872) {
                int var10000 = (-165737103 ^ var1) + 1294791038;
            }

            if ((644 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        id_6350.id_6351();
        Cls_028.id_0881();
        this.id_6343 = false;
        this.id_4625 = "";
    }

    private static void id_4454(StreamSpoofModule var0) {
        int var1 = id_0183.id_5588(375563641);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1809485561;
        if ((var2 ^ var1) != -1809485561) {
            int var10000 = (Integer.rotateRight(-2109221762 ^ var1, 3) - -888120707) * -2109221761;
        }

        var0.id_1805();
    }

    private static CallSite id_5112(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1241766550;
            var15 = Integer.rotateLeft(var15 * -1332629391, 19) ^ 1116463333;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 8);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 26);
            int var16 = var15 ^ -1042974893;
            if ((var16 ^ var15) != -1042974893) {
                int var10000 = (-1948865083 ^ var15) + -2078164157;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6348 ^ var1.hashCode()) + var5 + id_6349 + var8 ^ id_6348, 15) + id_6349);
            }

            String[] var9 = id_6352(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static CallSite seeommdr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ l47hvdhn4t5 ^ var1.hashCode()) + var5 + ebbia4zqwed + var8 ^ l47hvdhn4t5, 26) + ebbia4zqwed
                );
            }

            String[] var9 = rnojy61l(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] id_6352(String var0) {
        int var1 = -378950433;
        var1 = Integer.rotateLeft(var1 * -1072014333, 12) ^ 147636351;
        int var2 = var1 ^ 1540799101;
        if ((var2 ^ var1) != 1540799101) {
            int var10000 = (-1296099678 ^ var1) + -1478954584;
        }

        return var0.split("\u0007\u0014", -1);
    }

    public boolean id_6353() {
        try {
            int var1 = -284896733;
            var1 = Integer.rotateLeft(var1 * -976295011, 15) ^ 151243431;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 922039668;
            if ((var2 ^ var1) != 922039668) {
                int var10000 = (-638458025 ^ var1) + 1595211902;
            }

            if ((290 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_0007() && this.id_6341.id_0172(this.id_0070);
        }
    }

    private void id_1805() {
        int var1 = 1365510136;
        var1 = Integer.rotateLeft(var1 * -1283798657, 19) ^ 201897277;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -425816470;
        if ((var2 ^ var1) != -425816470) {
            int var10000 = (-1208317550 ^ var1) + 1803243404;
        }

        if (this.id_6341.id_0172(this.id_0070)) {
            Cls_028.id_0881();
            this.id_6343 = Cls_038();
            this.id_4625 = this.id_6341.id_0343().getName();
        } else {
            this.id_6343 = this.id_6341.id_0172(this.id_6342) ? id_6350.id_6354() : id_6350.id_6355();
            this.id_4625 = this.id_6341.id_0343().getName();
        }
    }

    private static String id_6356(String var0, int var1, int var2, int var3) {
        int var6 = -1030329374;
        var6 = Integer.rotateLeft(var6 * -1186180257, 3) ^ 698931684;
        var6 = var1 ^ var6;
        var6 = Integer.rotateRight(var2 ^ var6, 15);
        int var7 = var6 ^ -1901901050;
        if ((var7 ^ var6) != -1901901050) {
            int var10000 = (1278550244 ^ var6) + -286291311;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -2010798199) + id_6346 ^ Integer.reverse(var2 + var5 * 1846842539), 15) - id_6347);
        }

        return new String(var4);
    }

    private static boolean Cls_038() {
        int var0 = -344159329;
        var0 = Integer.rotateLeft(var0 * 1845816307, 7) ^ -1481640217;
        int var1 = var0 ^ -1720628412;
        if ((var1 ^ var0) != -1720628412) {
            int var10000 = (1913503963 ^ var0) + 230689897;
        }

        return id_6350.id_6355();
    }

    private static String[] rnojy61l(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_6345(Cls_024 var1) {
        try {
            int var3 = -1886392732;
            var3 = Integer.rotateLeft(var3 * 1984403175, 11) ^ -1654633879;
            var3 = System.identityHashCode(this) ^ var3;
            var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 13);
            int var4 = var3 ^ -1114313323;
            if ((var4 ^ var3) != -1114313323) {
                int var10000 = (840631281 ^ var3) + -936313652;
            }

            if ((404 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        String var2 = this.id_6341.id_0343().getName();
        if (!this.id_6343 || !this.id_4625.equals(var2)) {
            this.id_1805();
        }
    }
}
