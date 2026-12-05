package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;
import net.minecraft.class_2338;

public class Cls_408 {
    public final class_2338 id_7013;
    public final class_1297 id_0505;
    public final int id_7014;
    public final double id_0285;
    private static final int i9i0f13dk = 912825622;
    private static final int x80uhtw45 = -376492198;

    public Cls_408(class_2338 var1, int var2, double var3) {
        this.id_7013 = var1;
        this.id_0505 = null;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }

    public Cls_408(class_1297 var1, int var2, double var3) {
        this.id_7013 = null;
        this.id_0505 = var1;
        this.id_7014 = var2;
        this.id_0285 = var3;
    }



    private static CallSite mfcckyw4p(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ i9i0f13dk ^ var1.hashCode() ^ var5 + x80uhtw45 + var8 * 443339043) + i9i0f13dk) ^ x80uhtw45
                );
            }

            String[] var9 = u08nyh4xovblv(new String(var7));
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

    public boolean id_7015() {
        try {
            int var1 = -1763731655;
            var1 = Integer.rotateLeft(var1 * 779011065, 7) ^ 485149531;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 25);
            int var2 = var1 ^ 573834076;
            if ((var2 ^ var1) != 573834076) {
                int var10000 = (-1259629467 ^ var1) + 48278777;
            }

            if ((592 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return this.id_7013 != null;
    }

    private static String[] u08nyh4xovblv(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
