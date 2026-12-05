package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

@ModuleInfo(name = "NoPush", category = ModuleCategory.id_2775, desc = "Prevents player from being pushed by blocks, entities, or fluids")
public class NoPushModule extends ModuleBase {
    private final Cls_019 id_11631 = new Cls_019(this, "Types");
    private final Cls_658 id_6330 = new Cls_658(this.id_11631, "Blocks").id_0577();
    private final Cls_658 id_3462 = new Cls_658(this.id_11631, "Entities").id_0577();
    private final Cls_658 id_9218 = new Cls_658(this.id_11631, "Fluids").id_0577();
    private static NoPushModule id_5614;
    private static final int id_11632 = 959337907;
    private static final int Cls_403 = -303901723;
    private static final int Cls_310 = -169532586;
    private static final int NoSlowModule = 382700037;
    private static final int pt2mmjlq06568 = -1023603217;
    private static final int h840phu63 = -1981151108;

    public NoPushModule() {
        id_5614 = this;
        this.id_1612(false);
    }



    public Cls_658 id_9962() {
        return this.id_6330;
    }

    private static String id_10347(String var0, int var1, int var2, int var3) {
        int var6 = 1713903499;
        var6 = Integer.rotateLeft(var6 * 1936598755, 9) ^ -1608812249;
        var6 = var1 ^ var6;
        int var7 = var6 ^ 2121351461;
        if ((var7 ^ var6) != 2121351461) {
            int var10000 = (408508078 ^ var6) + 1579191723;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1239731459 ^ var2 ^ var5 * 522988521 ^ id_11632, 22) ^ Cls_403);
        }

        return new String(var4);
    }

    private static String[] id_11633(String var0) {
        int var5 = 324128096;
        var5 = Integer.rotateLeft(var5 * 941873897, 23) ^ 750127464;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 10);
        int var6 = var5 ^ -584795234;
        if ((var6 ^ var5) != -584795234) {
            int var10000 = (-831162626 ^ var5) - -865749271;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite wz4k7onrch2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ pt2mmjlq06568 ^ var1.hashCode()) + var5 + h840phu63 + var8 ^ pt2mmjlq06568, 28) + h840phu63
                );
            }

            String[] var9 = b98owwwd4np(new String(var7));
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

    private static String[] b98owwwd4np(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_1674(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1999752602;
            var15 = Integer.rotateLeft(var15 * 982477015, 18) ^ -2122126097;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 19);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1129642462;
            if ((var16 ^ var15) != -1129642462) {
                int var10000 = (-879047752 ^ var15) - -1398143732;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_310 ^ var1.hashCode() ^ var5 + NoSlowModule + var8 * -759852687) + Cls_310) ^ NoSlowModule);
            }

            String[] var9 = id_11633(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public Cls_658 id_1254() {
        int var1 = 1324678933;
        var1 = Integer.rotateLeft(var1 * 959748291, 10) ^ 1095330405;
        int var2 = var1 ^ 1616153985;
        if ((var2 ^ var1) != 1616153985) {
            int var10000 = (782267028 ^ var1) + -933673346;
        }

        return this.id_9218;
    }

    public static NoPushModule id_11634() {
        int var0 = 1536374626;
        var0 = Integer.rotateLeft(var0 * -1066647043, 16) ^ 1702773773;
        int var1 = var0 ^ 706715355;
        if ((var1 ^ var0) != 706715355) {
            int var10000 = (1905043897 ^ var0) - -775711848;
        }

        return id_5614;
    }

    public Cls_658 id_11635() {
        int var1 = -1002227161;
        var1 = Integer.rotateLeft(var1 * 551045279, 6) ^ 362403732;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -767043139;
        if ((var2 ^ var1) != -767043139) {
            int var10000 = (369419162 ^ var1) + -1834590830;
        }

        return this.id_3462;
    }
}
