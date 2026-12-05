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

public final class Cls_761 {
    public final class_742 id_1776;
    public final class_1007 id_10948;
    public final class_10055 id_7470;
    public final class_243 id_8179;
    public final Cls_783 id_2952;
    public final String id_10949;
    public final long Cls_249;
    private static final int id_5010 = 1627887863;
    private static final int id_10950 = 79966124;
    private static final int bvhdzvxgv = 1584520763;
    private static final int ea3fo9duzaxd = -1892567020;

    public Cls_761(class_742 player, class_1007 renderer, class_10055 state, class_243 position, Cls_783 target, String name, long spawnTime) {
        this.id_1776 = player;
        this.id_10948 = renderer;
        this.id_7470 = state;
        this.id_8179 = position;
        this.id_2952 = target;
        this.id_10949 = name;
        this.Cls_249 = spawnTime;
    }



    public String name() {
        int var1 = 1350025094;
        var1 = Integer.rotateLeft(var1 * -532863499, 17) ^ 324841560;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ 330158255;
        if ((var2 ^ var1) != 330158255) {
            int var10000 = (1138388777 ^ var1) - -1249074929;
        }

        return this.id_10949;
    }

    @Override
    public final boolean equals(Object var1) {
        int var2 = -989997328;
        var2 = Integer.rotateLeft(var2 * -296879103, 16) ^ -549558872;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 917372495;
        if ((var3 ^ var2) != 917372495) {
            int var10000 = (-229627713 ^ var2) - -1235978474;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_761 that)) return false;
        return java.util.Objects.equals(this.id_1776, that.id_1776) && java.util.Objects.equals(this.id_10948, that.id_10948) && java.util.Objects.equals(this.id_7470, that.id_7470) && java.util.Objects.equals(this.id_8179, that.id_8179) && java.util.Objects.equals(this.id_2952, that.id_2952) && java.util.Objects.equals(this.id_10949, that.id_10949) && java.util.Objects.equals(this.Cls_249, that.Cls_249);
    }

    public Cls_783 target() {
        int var1 = 2128157253;
        var1 = Integer.rotateLeft(var1 * -1714113199, 13) ^ -846481339;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1289649110;
        if ((var2 ^ var1) != 1289649110) {
            int var10000 = (839344531 ^ var1) - 810498242;
        }

        return this.id_2952;
    }

    @Override
    public final String toString() {
        int var1 = -477169801;
        var1 = Integer.rotateLeft(var1 * -428927793, 3) ^ -1143027296;
        int var2 = var1 ^ -2112638925;
        if ((var2 ^ var1) != -2112638925) {
            int var10000 = (1637697348 ^ var1) - 1230048820;
        }

        return "Cls_761[" + "id_1776=" + this.id_1776 + ", " + "id_10948=" + this.id_10948 + ", " + "id_7470=" + this.id_7470 + ", " + "id_8179=" + this.id_8179 + ", " + "id_2952=" + this.id_2952 + ", " + "id_10949=" + this.id_10949 + ", " + "Cls_249=" + this.Cls_249 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_7682.id_2673(-999899294);
        int var2 = var1 ^ 142120286;
        if ((var2 ^ var1) != 142120286) {
            int var10000 = (Integer.rotateLeft(-870438340 ^ var1, 12) - -1140540289) * -870438339;
        }

        return java.util.Objects.hash(this.id_1776, this.id_10948, this.id_7470, this.id_8179, this.id_2952, this.id_10949, this.Cls_249);
    }

    public class_243 position() {
        int var1 = 53668572;
        var1 = Integer.rotateLeft(var1 * 1570058193, 10) ^ -599076538;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 5);
        int var2 = var1 ^ -488930741;
        if ((var2 ^ var1) != -488930741) {
            int var10000 = (-504797033 ^ var1) - 382244837;
        }

        return this.id_8179;
    }

    public class_10055 state() {
        int var1 = -2094478457;
        var1 = Integer.rotateLeft(var1 * -1306791469, 22) ^ 2080092518;
        int var2 = var1 ^ -1282251214;
        if ((var2 ^ var1) != -1282251214) {
            int var10000 = (817540533 ^ var1) + -1446868573;
        }

        return this.id_7470;
    }

    public class_742 player() {
        int var1 = id_7682.id_2673(1126144293);
        int var2 = var1 ^ 135814764;
        if ((var2 ^ var1) != 135814764) {
            int var10000 = Integer.rotateLeft(1258800969 ^ var1, 12) + 441368850;
            var10000 = (int)(-8523790772123407537L ^ var1 ^ 3429635264702103227L);
        }

        return this.id_1776;
    }

    public class_1007 renderer() {
        return this.id_10948;
    }

    public float alphaFactor(long var1, long var3, float var5) {
        int var11 = id_7682.id_2673(-991646179);
        var11 = System.identityHashCode(this) ^ var11;
        var11 = (int)var3 ^ var11;
        int var12 = var11 ^ -970608235;
        if ((var12 ^ var11) != -970608235) {
            int var10000 = Integer.rotateLeft(46210952 ^ var11, 3) + 1505783987;
        }

        float var6 = Math.max(0.0F, (float)(var1 - this.Cls_249));
        float var7 = Math.max(0.0F, (float)var3 - var6);
        float var8 = Math.max(1.0F, var5);
        float var9 = var5 <= 0.0F ? 1.0F : class_3532.method_15363(var6 / var8, 0.0F, 1.0F);
        float var10 = var5 <= 0.0F ? 1.0F : jhbduroi8ndcgh(var7 / var8, 0.0F, 1.0F);
        return ya4z8uqhg8h9opw(Math.min(var9, var10));
    }

    public long spawnTime() {
        int var1 = -1868707672;
        var1 = Integer.rotateLeft(var1 * 1571932199, 25) ^ -321197531;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 311752929;
        if ((var2 ^ var1) != 311752929) {
            int var10000 = (-2113327031 ^ var1) - -951078018;
        }

        return this.Cls_249;
    }

    private static CallSite g3sk8dwjmy4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ bvhdzvxgv ^ var1.hashCode() ^ var5 + ea3fo9duzaxd ^ var8 * 542343825 ^ bvhdzvxgv, 7) ^ ea3fo9duzaxd
                );
            }

            String[] var9 = d5p3oqcr8(new String(var7));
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

    private static CallSite jr98bfy5jmrv7v(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 369036153;
            var15 = Integer.rotateLeft(var15 * 1407155333, 23) ^ -555287592;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 21);
            int var16 = var15 ^ 2125395175;
            if ((var16 ^ var15) != 2125395175) {
                int var10000 = (1800535966 ^ var15) + 14911582;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5010 ^ var1.hashCode() ^ var5 + id_10950 ^ var8 * 1365275189 ^ id_5010, 20) ^ id_10950);
            }

            String[] var9 = d7sy9vib6dll9(new String(var7));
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

    private static float jhbduroi8ndcgh(float var0, float var1, float var2) {
        int var3 = -583763492;
        var3 = Integer.rotateLeft(var3 * 892262777, 6) ^ -96749258;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 15);
        int var4 = var3 ^ -392477098;
        if ((var4 ^ var3) != -392477098) {
            int var10000 = (900677514 ^ var3) + 532196073;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static float ya4z8uqhg8h9opw(float var0) {
        int var1 = 1059723571;
        var1 = Integer.rotateLeft(var1 * -1544471807, 5) ^ 1192724039;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1291588153;
        if ((var2 ^ var1) != -1291588153) {
            int var10000 = (-1943407372 ^ var1) - -2133064928;
        }

        return PositionRenderModule.id_10134(var0);
    }

    private static String[] d7sy9vib6dll9(String var0) {
        int var1 = 1741371052;
        var1 = Integer.rotateLeft(var1 * 1958330777, 26) ^ -578936565;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -469243886;
        if ((var2 ^ var1) != -469243886) {
            int var10000 = (-2083725634 ^ var1) - -125371279;
        }

        return var0.split("\u0001\u0017", -1);
    }

    private static String[] d5p3oqcr8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
