package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_332;

public class Cls_128 extends Cls_721 {
    private final int id_2665;
    private final int id_2574;
    private final float id_2666;
    private static final int wg7dwjn = -1149497883;
    private static final int c5kg6bi0pysk = -1217833304;

    protected Cls_128(class_332 var1, int var2, int var3, float var4) {
        super(var1);
        this.id_2665 = var2;
        this.id_2574 = var3;
        this.id_2666 = var4;
    }



    public static Cls_128 of(class_332 var0, int var1, int var2, float var3) {
        return new Cls_128(var0, var1, var2, var3);
    }

    public int getMouseY() {
        return this.id_2574;
    }

    public int getMouseX() {
        return this.id_2665;
    }

    private static CallSite dwy8izbovkl(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ wg7dwjn ^ var1.hashCode()) + var5 + c5kg6bi0pysk + var8 ^ wg7dwjn, 3) + c5kg6bi0pysk
                );
            }

            String[] var9 = yhkdn44yqh0a9(new String(var7));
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

    private static String[] yhkdn44yqh0a9(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float getDelta() {
        int var1 = -1910218309;
        var1 = Integer.rotateLeft(var1 * 312644049, 4) ^ -688811010;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1436302034;
        if ((var2 ^ var1) != 1436302034) {
            int var10000 = (-608674967 ^ var1) + 464705833;
        }

        return this.id_2666;
    }
}
