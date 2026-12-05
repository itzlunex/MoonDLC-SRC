package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_225 {
    id_4545(Cls_043.id_1001),
    id_4546(Cls_043.id_1001),
    id_4547(Cls_043.id_1001),
    Cls_455(Cls_043.id_1001),
    id_4548(Cls_043.id_1001),
    id_4549(Cls_043.id_1002),
    id_4550(Cls_043.id_1002),
    id_4551(Cls_043.id_1002),
    id_4552(Cls_043.id_1002),
    id_4553(Cls_043.id_1002),
    id_4554(Cls_043.id_1001);

    private final Cls_043 Cls_430;
    public final float id_1160;
    private static final Cls_225[] id_4372 = $values();
    private static final int zj51zj8p583 = -956993604;
    private static final int earacm2ym = -1053539652;

    Cls_225(Cls_043 var3) {
        this.Cls_430 = var3;
        this.id_1160 = var3.id_1006;
        var3.id_1006 = var3.id_1006 + var3.getStep();
    }

    private static Cls_225[] $values() {
        return new Cls_225[]{id_4545, id_4546, id_4547, Cls_455, id_4548, id_4549, id_4550, id_4551, id_4552, id_4553, id_4554};
    }

    public Cls_043 getTexture() {
        return this.Cls_430;
    }

    public float getX() {
        return this.id_1160;
    }

    private static CallSite tq4ip9mc5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ zj51zj8p583 ^ var1.hashCode() ^ var5 + earacm2ym + var8 * 2138375333) + zj51zj8p583) ^ earacm2ym
                );
            }

            String[] var9 = r9k90mqz(new String(var7));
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

    private static String[] r9k90mqz(String var0) {
        return var0.split("\u0003\u001f", -1);
    }
}
