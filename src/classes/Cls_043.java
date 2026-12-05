package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_043 {
    id_1001("icons/batched/menu.png", 96.0F, 16.0F, 16.0F),
    id_1002("icons/batched/bigmenu.png", 120.0F, 20.0F, 20.0F);

    private final String Cls_356;
    private final float id_1003;
    private final float id_1004;
    private final float id_1005;
    public float id_1006;
    private static final Cls_043[] id_0696 = $values();
    private static final int qelwnv840 = -1905797933;
    private static final int nje5vci8zrzv0 = 1877391336;

    Cls_043(String var3, float var4, float var5, float var6) {
        this.Cls_356 = var3;
        this.id_1003 = var4;
        this.id_1004 = var5;
        this.id_1005 = var6;
    }

    private static Cls_043[] $values() {
        return new Cls_043[]{id_1001, id_1002};
    }

    public float getStep() {
        return this.id_1005;
    }

    public String getTexture() {
        return this.Cls_356;
    }

    public float getX() {
        return this.id_1006;
    }

    public float getWidth() {
        return this.id_1003;
    }

    public float getHeight() {
        return this.id_1004;
    }

    private static String[] zweuhe7qsk5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite g1zj78079w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ qelwnv840 ^ var1.hashCode() ^ var5 + nje5vci8zrzv0 + var8 * -68673123) + qelwnv840) ^ nje5vci8zrzv0
                );
            }

            String[] var9 = zweuhe7qsk5(new String(var7));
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
