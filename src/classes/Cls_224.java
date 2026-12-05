package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import org.lwjgl.glfw.GLFW;

public enum Cls_224 {
    id_4540(GLFW.glfwCreateStandardCursor(221185)),
    id_1101(GLFW.glfwCreateStandardCursor(221188)),
    id_2377(GLFW.glfwCreateStandardCursor(221189)),
    id_2374(GLFW.glfwCreateStandardCursor(221190)),
    id_0242(GLFW.glfwCreateStandardCursor(221186)),
    id_2376(GLFW.glfwCreateStandardCursor(221187)),
    id_4541(GLFW.glfwCreateStandardCursor(221194)),
    id_4542(GLFW.glfwCreateStandardCursor(221193));

    private final long id_4543;
    private static final Cls_224[] Cls_070 = $values();
    private static final int Cls_393 = 460322074;
    private static final int id_4544 = 1144709523;
    private static final int a90h8003 = -1402737105;
    private static final int yxyt423090 = 126656449;

    Cls_224(long var3) {
        this.id_4543 = var3;
    }

    private static Cls_224[] $values() {
        int var0 = -418385056;
        var0 = Integer.rotateLeft(var0 * 524765975, 10) ^ -337426815;
        int var1 = var0 ^ -1856131100;
        if ((var1 ^ var0) != -1856131100) {
            int var10000 = (1985109124 ^ var0) - 2090240536;
        }

        Cls_224[] var3 = new Cls_224[-1778188103 - -1778188111];
        var3[0] = id_4540;
        var3[1] = id_1101;
        var3[2] = id_2377;
        var3[3] = id_2374;
        var3[4] = id_0242;
        var3[5] = id_2376;
        var3[474751063 ^ 474751057] = id_4541;
        var3[-1618955149 - -1618955156] = id_4542;
        return var3;
    }

    public long getCode() {
        int var1 = 1468809970;
        var1 = Integer.rotateLeft(var1 * 1729275333, 17) ^ 33843498;
        int var2 = var1 ^ -297336976;
        if ((var2 ^ var1) != -297336976) {
            int var10000 = (-1177895550 ^ var1) - 799019679;
        }

        return this.id_4543;
    }

    private static String[] oa8b0wxoqugr2(String var0) {
        int var5 = -1996203549;
        var5 = Integer.rotateLeft(var5 * -58854161, 18) ^ 2110243585;
        int var6 = var5 ^ 787010453;
        if ((var6 ^ var5) != 787010453) {
            int var10000 = (-1477670282 ^ var5) + -1046449690;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite j2f553f984ok(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ a90h8003 ^ var1.hashCode() ^ var5 + yxyt423090 + var8 * 1897318297) + a90h8003) ^ yxyt423090
                );
            }

            String[] var9 = hs9w63he(new String(var7));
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

    private static CallSite hb7y684voe5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 2014319502;
            var15 = Integer.rotateLeft(var15 * 365147791, 14) ^ -140979292;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            int var16 = var15 ^ -1556283948;
            if ((var16 ^ var15) != -1556283948) {
                int var10000 = (-617812390 ^ var15) + 878892602;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ Cls_393 ^ var1.hashCode() ^ var5 + id_4544 ^ var8 * -498818957 ^ Cls_393, 15) ^ id_4544);
            }

            String[] var9 = oa8b0wxoqugr2(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] hs9w63he(String var0) {
        return var0.split("\u0005\u001c", -1);
    }
}
