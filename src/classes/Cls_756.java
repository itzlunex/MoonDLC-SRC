package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_2960;

public class Cls_756 {
    public final class_2960 Cls_428;
    public final Cls_828 id_6089;
    public final int id_1596;
    public final int id_5563;
    public class_2960 id_5562;
    public List id_5564;
    private static final int qnbfb9bi7 = 1087382292;
    private static final int s5mvq8mtc6 = -1622527779;

    public Cls_756(class_2960 var1, Cls_828 var2, int var3, int var4, class_2960 var5) {
        this.Cls_428 = var1;
        this.id_6089 = var2;
        this.id_1596 = var3;
        this.id_5563 = var4;
        this.id_5562 = var5;
    }



    private static String[] wxomuoew4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite thacv552e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ qnbfb9bi7 ^ var1.hashCode() ^ var5 + s5mvq8mtc6 ^ var8 * 1709365797 ^ qnbfb9bi7, 24) ^ s5mvq8mtc6
                );
            }

            String[] var9 = wxomuoew4(new String(var7));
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

    public Cls_397 id_0576(int var1) {
        return this.id_5564 != null && var1 >= 0 && var1 < this.id_5564.size() ? (Cls_397)this.id_5564.get(var1) : null;
    }
}
