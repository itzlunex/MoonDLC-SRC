package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10185;

public class Cls_270 {
    private final class_10185 id_5284;
    private boolean id_5285;
    private boolean id_3756;
    private Cls_297 id_5286;
    private static final int mbavrn8 = -999404456;
    private static final int az2j4jr7582 = -661419018;

    public Cls_270(class_10185 var1, boolean var2, boolean var3, Cls_297 var4) {
        this.id_5284 = var1;
        this.id_5285 = var2;
        this.id_3756 = var3;
        this.id_5286 = var4;
    }



    public boolean id_5287() {
        int var1 = -218843258;
        var1 = Integer.rotateLeft(var1 * -139908847, 8) ^ -1284705326;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 747416155;
        if ((var2 ^ var1) != 747416155) {
            int var10000 = (-562553379 ^ var1) - 1784400216;
        }

        return this.id_3756;
    }

    public void id_1468(boolean var1) {
        int var2 = 1188682339;
        var2 = Integer.rotateLeft(var2 * 1145173777, 23) ^ 1350497278;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 9);
        int var3 = var2 ^ 1849761944;
        if ((var3 ^ var2) != 1849761944) {
            int var10000 = (681114363 ^ var2) - 1558547409;
        }

        this.id_3756 = var1;
    }

    public Cls_297 id_5288() {
        return this.id_5286;
    }

    public void id_5289(boolean var1) {
        int var2 = -174982739;
        var2 = Integer.rotateLeft(var2 * -793288863, 23) ^ -913099042;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 481454178;
        if ((var3 ^ var2) != 481454178) {
            int var10000 = (-383544881 ^ var2) + -2011093461;
        }

        this.id_5285 = var1;
    }

    public boolean id_5290() {
        int var1 = 62736085;
        var1 = Integer.rotateLeft(var1 * -76000445, 15) ^ 1877143909;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -2028594972;
        if ((var2 ^ var1) != -2028594972) {
            int var10000 = (-2069144015 ^ var1) + -515184974;
        }

        return this.id_5285;
    }

    public class_10185 id_5291() {
        int var1 = 1706845447;
        var1 = Integer.rotateLeft(var1 * 418607767, 18) ^ 311189516;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1670785071;
        if ((var2 ^ var1) != 1670785071) {
            int var10000 = (103435560 ^ var1) - 161166523;
        }

        return this.id_5284;
    }

    private static String[] t8lcieltx(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite dz6um1b6xc3y8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ mbavrn8 ^ var1.hashCode()) + var5 + az2j4jr7582 + var8 ^ mbavrn8, 21) + az2j4jr7582
                );
            }

            String[] var9 = t8lcieltx(new String(var7));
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
}
