package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_742;

public final class Cls_567 {
    private final class_742 id_7091;
    private final class_1007 id_4792;
    private final class_10055 id_9118;
    private final class_243 id_9119;
    private final Cls_385 id_2961;
    private final String id_9120;
    private final long id_9121;
    private final int id_9122;
    private static final int id_4383 = 658927837;
    private static final int id_7235 = -1753822001;
    private static final int dnmkxt81 = -1308894365;
    private static final int ak5sp2r = 1116699997;

    public int index() {
        int var1 = id_5103.id_9123(2009788068);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -56454130;
        if ((var2 ^ var1) != -56454130) {
            int var10000 = Integer.rotateRight(-1956087126 ^ var1, 4) + -435914287;
        }

        return this.id_9122;
    }

    public Cls_567(class_742 player, class_1007 renderer, class_10055 state, class_243 position, Cls_385 target, String name, long spawnTime, int index) {
        this.id_7091 = player;
        this.id_4792 = renderer;
        this.id_9118 = state;
        this.id_9119 = position;
        this.id_2961 = target;
        this.id_9120 = name;
        this.id_9121 = spawnTime;
        this.id_9122 = index;
    }



    public String name() {
        int var1 = 1359841339;
        var1 = Integer.rotateLeft(var1 * 1565801975, 21) ^ -2095392342;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1307286656;
        if ((var2 ^ var1) != -1307286656) {
            int var10000 = (-484840517 ^ var1) - 139347870;
        }

        return this.id_9120;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -1736285691;
        var2 = Integer.rotateLeft(var2 * -560934527, 10) ^ -890132190;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 7);
        int var3 = var2 ^ 1622413043;
        if ((var3 ^ var2) != 1622413043) {
            int var10000 = (-130650890 ^ var2) + -476852079;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_567 that)) return false;
        return java.util.Objects.equals(this.id_7091, that.id_7091) && java.util.Objects.equals(this.id_4792, that.id_4792) && java.util.Objects.equals(this.id_9118, that.id_9118) && java.util.Objects.equals(this.id_9119, that.id_9119) && java.util.Objects.equals(this.id_2961, that.id_2961) && java.util.Objects.equals(this.id_9120, that.id_9120) && java.util.Objects.equals(this.id_9121, that.id_9121) && java.util.Objects.equals(this.id_9122, that.id_9122);
    }

    public Cls_385 target() {
        int var1 = -2013712504;
        var1 = Integer.rotateLeft(var1 * 1906665411, 13) ^ -1091060514;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -2133115795;
        if ((var2 ^ var1) != -2133115795) {
            int var10000 = (119673829 ^ var1) + -1169219279;
        }

        return this.id_2961;
    }

    @Override
    public final String toString() {
        int var1 = 596165305;
        var1 = Integer.rotateLeft(var1 * -2021377973, 26) ^ -1143038604;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 28);
        int var2 = var1 ^ 1582378890;
        if ((var2 ^ var1) != 1582378890) {
            int var10000 = (2111434035 ^ var1) + -1593138459;
        }

        return "Cls_567[" + "id_7091=" + this.id_7091 + ", " + "id_4792=" + this.id_4792 + ", " + "id_9118=" + this.id_9118 + ", " + "id_9119=" + this.id_9119 + ", " + "id_2961=" + this.id_2961 + ", " + "id_9120=" + this.id_9120 + ", " + "id_9121=" + this.id_9121 + ", " + "id_9122=" + this.id_9122 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = -1797300726;
        var1 = Integer.rotateLeft(var1 * -111313875, 23) ^ 2055223857;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -582925210;
        if ((var2 ^ var1) != -582925210) {
            int var10000 = (1235098220 ^ var1) + -512908811;
        }

        return java.util.Objects.hash(this.id_7091, this.id_4792, this.id_9118, this.id_9119, this.id_2961, this.id_9120, this.id_9121, this.id_9122);
    }

    public class_243 position() {
        int var1 = -1251914466;
        var1 = Integer.rotateLeft(var1 * -1614850911, 13) ^ 884691511;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ 364073240;
        if ((var2 ^ var1) != 364073240) {
            int var10000 = (-1596843002 ^ var1) + -164180971;
        }

        return this.id_9119;
    }

    public class_10055 state() {
        int var1 = id_5103.id_9123(-321238876);
        int var2 = var1 ^ -851012116;
        if ((var2 ^ var1) != -851012116) {
            int var10000 = Integer.rotateLeft(563928392 ^ var1, 7) + 375155443;
        }

        return this.id_9118;
    }

    public class_742 player() {
        int var1 = -1593238096;
        var1 = Integer.rotateLeft(var1 * 1111514389, 3) ^ -1101872329;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 604131950;
        if ((var2 ^ var1) != 604131950) {
            int var10000 = (-2062856226 ^ var1) + -994444271;
        }

        return this.id_7091;
    }

    public class_1007 renderer() {
        return this.id_4792;
    }

    public float alphaFactor(long var1, long var3, float var5) {
        int var11 = 1022120292;
        var11 = Integer.rotateLeft(var11 * -2014919673, 15) ^ 1206471823;
        var11 = Integer.rotateLeft(System.identityHashCode(this) ^ var11, 12);
        var11 = (int)var3 ^ var11;
        int var12 = var11 ^ 1996038419;
        if ((var12 ^ var11) != 1996038419) {
            int var10000 = (1242919031 ^ var11) - 1978971533;
        }

        float var6 = p1vwoipcmy93s(0.0F, (float)(var1 - this.id_9121));
        float var7 = Math.max(0.0F, (float)var3 - var6);
        float var8 = mqjwxc38i(1.0F, var5);
        float var9 = var5 <= 0.0F ? 1.0F : jp7dixvudwc(var6 / var8, 0.0F, 1.0F);
        float var10 = var5 <= 0.0F ? 1.0F : class_3532.method_15363(var7 / var8, 0.0F, 1.0F);
        return TotemAnimationModule.id_9124(Math.min(var9, var10));
    }

    public long spawnTime() {
        int var1 = 1255327058;
        var1 = Integer.rotateLeft(var1 * -793840457, 5) ^ -1302768075;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -462157738;
        if ((var2 ^ var1) != -462157738) {
            int var10000 = (-1364800252 ^ var1) + -574295003;
        }

        return this.id_9121;
    }

    private static float jp7dixvudwc(float var0, float var1, float var2) {
        int var3 = 2032858552;
        var3 = Integer.rotateLeft(var3 * -2013804269, 18) ^ 1414115382;
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 22);
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ -860430391;
        if ((var4 ^ var3) != -860430391) {
            int var10000 = (-1248056719 ^ var3) - -1769311268;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] azpi8ts333tyi5(String var0) {
        int var1 = 692840465;
        var1 = Integer.rotateLeft(var1 * 2052471563, 22) ^ 1773043684;
        int var2 = var1 ^ 554490217;
        if ((var2 ^ var1) != 554490217) {
            int var10000 = (138883448 ^ var1) + 695516516;
        }

        return var0.split("\u0002\u0012", -1);
    }

    private static CallSite nxn3xtit0az(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ dnmkxt81 ^ var1.hashCode() ^ var5 + ak5sp2r + var8 * 745158573) + dnmkxt81) ^ ak5sp2r);
            }

            String[] var9 = uaoydszds7fp(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static float p1vwoipcmy93s(float var0, float var1) {
        int var2 = 222556455;
        var2 = Integer.rotateLeft(var2 * -1875352747, 21) ^ 1287629815;
        int var3 = var2 ^ 421546755;
        if ((var3 ^ var2) != 421546755) {
            int var10000 = (342080036 ^ var2) - 1104486785;
        }

        return Math.max(var0, var1);
    }

    private static String[] uaoydszds7fp(String var0) {
        return var0.split("\u0003\u000e", -1);
    }

    private static CallSite lb55ldyakg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1063063714;
            var15 = Integer.rotateLeft(var15 * -2015636571, 5) ^ -1083663128;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 21);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 887324827;
            if ((var16 ^ var15) != 887324827) {
                int var10000 = (-197038139 ^ var15) + -1438543289;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4383 ^ var1.hashCode()) + var5 + id_7235 + var8 ^ id_4383, 28) + id_7235);
            }

            String[] var9 = azpi8ts333tyi5(new String(var7));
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

    private static float mqjwxc38i(float var0, float var1) {
        int var2 = id_5103.id_9123(1079163963);
        var2 = Float.floatToIntBits(var0) ^ var2;
        int var3 = var2 ^ -624745376;
        if ((var3 ^ var2) != -624745376) {
            int var10000 = (Integer.rotateRight(-1701734309 ^ var2, 6) + -1140911552) * -1701734309;
        }

        return Math.max(var0, var1);
    }
}
