package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2960;

public class Cls_565 {
    private final class_2960 id_7975;
    private static final int vr6dsqekvd = -1297814327;
    private static final int xpwhcvy0s9 = 789403485;

    public Cls_565(String var1) {
        if (var1.contains(":")) {
            this.id_7975 = class_2960.method_60654(var1);
        } else if (var1.contains("/")) {
            this.id_7975 = Cls_126.id(var1);
        } else {
            this.id_7975 = Cls_126.id("icons/category/" + var1);
        }
    }



    public class_2960 id_6290() {
        return this.id_7975;
    }

    private static CallSite yoz8spw05t(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vr6dsqekvd ^ var1.hashCode()) + var5 + xpwhcvy0s9 + var8 ^ vr6dsqekvd, 15) + xpwhcvy0s9
                );
            }

            String[] var9 = lp7du6dpko(new String(var7));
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

    private static String[] lp7du6dpko(String var0) {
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
