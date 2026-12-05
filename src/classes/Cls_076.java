package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_076 {
    public final boolean id_0273;
    public int id_0274;
    public int id_0275;
    private static final int zd3v1wbf82mxk = -51099710;
    private static final int ykm19zb = -1706421072;

    public Cls_076(boolean var1, int var2, int var3) {
        this.id_0273 = var1;
        this.id_0274 = var2;
        this.id_0275 = var3;
    }



    public int id_0222() {
        return Math.max(this.id_0275, this.id_0274);
    }

    private static CallSite u35me2d5y0rn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zd3v1wbf82mxk ^ var1.hashCode()) + var5 + ykm19zb + var8 ^ zd3v1wbf82mxk, 7) + ykm19zb
                );
            }

            String[] var9 = ncfml4aw1y(new String(var7));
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

    public int id_0221() {
        return Math.min(this.id_0275, this.id_0274);
    }

    private static String[] ncfml4aw1y(String var0) {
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
