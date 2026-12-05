package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_111 {
    id_2273(id_2274.id_2275),
    id_2276(id_2274.id_2275),
    id_2277(id_2274.id_2275),
    id_2278(id_2274.id_2275),
    id_0422(id_2274.id_2275),
    id_2279(id_2274.id_2280),
    id_2281(id_2274.id_2280),
    id_2282(id_2274.id_2280),
    id_2283(id_2274.id_2280),
    id_2284(id_2274.id_2280),
    id_2285(id_2274.id_2275);

    private final id_2274 id_2286;
    public final float Cls_661;
    private static final Cls_111[] id_2287 = $values();
    private static final int itjw1ow4mg3 = 1821672389;
    private static final int xuwn8l97 = 1295741841;

    Cls_111(id_2274 var3) {
        this.id_2286 = var3;
        this.Cls_661 = var3.id_2288;
        var3.id_2288 = var3.id_2288 + var3.getStep();
    }

    private static Cls_111[] $values() {
        return new Cls_111[]{id_2273, id_2276, id_2277, id_2278, id_0422, id_2279, id_2281, id_2282, id_2283, id_2284, id_2285};
    }

    public id_2274 getTexture() {
        return this.id_2286;
    }

    public float getX() {
        return this.Cls_661;
    }

    private static String[] dpel3sjqwlt(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite ymvzpeizfp8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ itjw1ow4mg3 ^ var1.hashCode()) + var5 + xuwn8l97 + var8 ^ itjw1ow4mg3, 11) + xuwn8l97
                );
            }

            String[] var9 = dpel3sjqwlt(new String(var7));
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
}
