package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_548 extends Cls_395 {
    private final int id_8965;
    private final int id_1172;
    private static final int xvk142mky0i = 201265234;
    private static final int ugnk1ds = -851328049;

    public Cls_548(int var1, int var2) {
        this.id_8965 = var1;
        this.id_1172 = var2;
    }



    public int id_5077() {
        int var1 = -2044113895;
        var1 = Integer.rotateLeft(var1 * 897826247, 8) ^ -10639500;
        int var2 = var1 ^ -1328160730;
        if ((var2 ^ var1) != -1328160730) {
            int var10000 = (922528831 ^ var1) + 2081393043;
        }

        return this.id_1172;
    }

    public int id_5076() {
        int var1 = 1435618013;
        var1 = Integer.rotateLeft(var1 * -1483128499, 10) ^ -1655471139;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -178824989;
        if ((var2 ^ var1) != -178824989) {
            int var10000 = (-1597599170 ^ var1) - 1236142880;
        }

        return this.id_8965;
    }

    private static CallSite hwooohkdoim9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ xvk142mky0i ^ var1.hashCode() ^ var5 + ugnk1ds + var8 * 794225305) + xvk142mky0i) ^ ugnk1ds
                );
            }

            String[] var9 = e10w384x43a9f(new String(var7));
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

    private static String[] e10w384x43a9f(String var0) {
        return var0.split("\u0003\u0010", -1);
    }
}
