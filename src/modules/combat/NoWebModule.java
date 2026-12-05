package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "NoWeb", category = ModuleCategory.id_2772, desc = "Tweaks or bypasses cobweb slowdown")
public class NoWebModule extends ModuleBase {
    private final Cls_575 id_4989 = new Cls_575(this, "Mode");
    private final Cls_743 id_2222 = new Cls_743(this.id_4989, "Grim");
    private final Cls_743 id_4990 = new Cls_743(this.id_4989, "Ignore Web");
    private final Cls_366 id_4991 = new Cls_366(this, "Web Speed", this::id_3037)
        .id_0154(Float.intBitsToFloat(Integer.reverse(-947287948) ^ 333274414))
        .id_0155(Float.intBitsToFloat(-295074590 + 1362105528))
        .id_0156(Float.intBitsToFloat(Integer.reverse(737125229) ^ -1964629794))
        .id_0157(Float.intBitsToFloat(1971397004 + -926176447));
    private final Cls_214 id_4992 = new Cls_214(this, "SpeedModule Break").id_0305(false);
    private static NoWebModule id_4993;
    private final Cls_255<Cls_024> id_4994 = this::id_4995;
    private static final int id_0019 = -2117551641;
    private static final int id_3307 = 23763665;
    private static final int id_4996 = -1837433745;
    private static final int id_4997 = -972029675;
    private static final int wqusv4a = 612791434;
    private static final int kevfpy8uf = -366306794;

    public NoWebModule() {
        id_4993 = this;
    }



    private static String id_4998(String var0, int var1, int var2, int var3) {
        int var6 = -267948102;
        var6 = Integer.rotateLeft(var6 * -153911721, 8) ^ 1133793682;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 924937558;
        if ((var7 ^ var6) != 924937558) {
            int var10000 = (-953810196 ^ var6) + -370440258;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1768375719) + var5 ^ id_0019, 19) ^ var2 + id_3307);
        }

        return new String(var4);
    }

    private void id_4995(Cls_024 var1) {
        try {
            int var13 = -998295412;
            var13 = Integer.rotateLeft(var13 * -739013669, 23) ^ -26664962;
            int var14 = var13 ^ 1586125714;
            if ((var14 ^ var13) != 1586125714) {
                int var10000 = (-1695194338 ^ var13) - -1866810986;
            }

            if ((847 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var15) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && id_2373.id_4439() && !this.id_4999()) {
            double var2 = this.id_4991.id_0175();
            double var4 = Math.max(
                Double.longBitsToDouble(-4854780181860949955L ^ -8978118168531585225L),
                Math.min(
                    Double.longBitsToDouble(-4463144079817520319L ^ -144717182311289561L),
                    var2 * Double.longBitsToDouble(4354914563487674882L ^ 8962627109461546084L)
                )
            );
            double var6 = 0.0;
            double var8 = 0.0;
            double var10 = 0.0;
            if (id_0508.id_4702()) {
                double[] var12 = id_0508.Cls_528(var2);
                var6 = var12[0];
                var8 = var12[1];
            }

            if (mc.field_1690.field_1903.method_1434()) {
                var10 = var4;
            } else if (mc.field_1690.field_1832.method_1434()) {
                var10 = -var4;
            }

            mc.field_1724.method_18800(var6, var10, var8);
        }
    }

    private static boolean id_5000(Cls_743 var0) {
        int var1 = 1902469905;
        var1 = Integer.rotateLeft(var1 * 219823311, 6) ^ -560237040;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 23);
        int var2 = var1 ^ 2048347587;
        if ((var2 ^ var1) != 2048347587) {
            int var10000 = (192032466 ^ var1) - 1719003963;
        }

        return var0.id_0328();
    }

    private static CallSite id_5001(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1595176332;
            var15 = Integer.rotateLeft(var15 * 1015915365, 11) ^ -1132363530;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1502953323;
            if ((var16 ^ var15) != -1502953323) {
                int var10000 = (-109136615 ^ var15) - -893804743;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_4996 ^ var1.hashCode() ^ var5 + id_4997 ^ var8 * -2014710281 ^ id_4996, 10) ^ id_4997);
            }

            String[] var9 = id_5002(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_5002(String var0) {
        int var1 = -790013924;
        var1 = Integer.rotateLeft(var1 * -125686415, 18) ^ 1306914034;
        int var2 = var1 ^ 627034524;
        if ((var2 ^ var1) != 627034524) {
            int var10000 = (-172584576 ^ var1) - 1351255168;
        }

        return var0.split("\u0006\u000e", -1);
    }

    private static String[] ih2o647fk(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean id_3037() {
        int var1 = id_3328.id_5003(1604467101);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1860887840;
        if ((var2 ^ var1) != -1860887840) {
            int var10000 = (Integer.rotateLeft(-826858627 ^ var1, 12) - 210430814) * -826858627;
            var10000 = (int)(866253810024377167L ^ var1 ^ -1733741708078107174L);
        }

        int var5 = !this.id_2222.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 56581;
        }

        return var5 != 0;
    }

    private static CallSite onl5wzxyxmrnn0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wqusv4a ^ var1.hashCode() ^ var5 + kevfpy8uf + var8 * 1425176185) + wqusv4a) ^ kevfpy8uf
                );
            }

            String[] var9 = ih2o647fk(new String(var7));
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

    public static NoWebModule id_5004() {
        int var0 = -1439725296;
        var0 = Integer.rotateLeft(var0 * -950219073, 28) ^ 935717867;
        int var1 = var0 ^ 52901787;
        if ((var1 ^ var0) != 52901787) {
            int var10000 = (-1459044725 ^ var0) + 2143563212;
        }

        return id_4993;
    }

    public boolean id_4999() {
        int var1 = 1624614561;
        var1 = Integer.rotateLeft(var1 * 605460303, 20) ^ -813876819;
        int var2 = var1 ^ 455421480;
        if ((var2 ^ var1) != 455421480) {
            int var10000 = (2079361161 ^ var1) - 703991150;
        }

        return id_5000(this.id_4990);
    }

    public boolean id_5005() {
        int var1 = id_3328.id_5003(1448516479);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -1262451144;
        if ((var2 ^ var1) != -1262451144) {
            int var10000 = Integer.rotateRight(-493478585 ^ var1, 15) - 1955277524;
        }

        return this.id_4992.id_0179();
    }
}
