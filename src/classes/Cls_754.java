package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_754 {
    id_0119("success", Cls_349.id_2768),
    id_0120("error", Cls_349.id_6164),
    id_3476("info", new Cls_349(234.0F, 179.0F, 8.0F));

    private final String id_6243;
    private final Cls_349 id_10880;
    private static final Cls_754[] id_8301 = $values();
    private static final int pyil2zri3rl = 957372442;
    private static final int lvqwlhlk8i1c = -1718550306;

    public String getName() {
        return this.id_6243;
    }

    Cls_754(String var3, Cls_349 var4) {
        this.id_6243 = var3;
        this.id_10880 = var4;
    }

    public static Cls_754 get(String var0) {
        for (Cls_754 var4 : values()) {
            if (var4.getName().equalsIgnoreCase(var0)) {
                return var4;
            }
        }

        return id_3476;
    }

    private static Cls_754[] $values() {
        return new Cls_754[]{id_0119, id_0120, id_3476};
    }

    private static CallSite eupimd0ch5kej(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ pyil2zri3rl ^ var1.hashCode() ^ var5 + lvqwlhlk8i1c ^ var8 * 782478753 ^ pyil2zri3rl, 21)
                        ^ lvqwlhlk8i1c
                );
            }

            String[] var9 = dly15649fpugj7(new String(var7));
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

    private static String[] dly15649fpugj7(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_349 getColor() {
        return this.id_10880;
    }
}
