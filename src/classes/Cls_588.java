package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_437;

public class Cls_588 extends Cls_395 {
    private final class_437 id_3232;
    private static final int k78bues7 = -1858837360;
    private static final int m1t04nbmt5mfn = 1518383393;

    public Cls_588(class_437 var1) {
        this.id_3232 = var1;
    }



    private static CallSite b4ns5eyo14d(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ k78bues7 ^ var1.hashCode() ^ var5 + m1t04nbmt5mfn ^ var8 * 713533355 ^ k78bues7, 11) ^ m1t04nbmt5mfn
                );
            }

            String[] var9 = whcqxhw68khau(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] whcqxhw68khau(String var0) {
        return var0.split("\u0005\u0019", -1);
    }

    public class_437 Cls_735() {
        int var1 = 1835357090;
        var1 = Integer.rotateLeft(var1 * 1561840567, 18) ^ 689357927;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 57585347;
        if ((var2 ^ var1) != 57585347) {
            int var10000 = (1846279521 ^ var1) - -1929783728;
        }

        return this.id_3232;
    }
}
