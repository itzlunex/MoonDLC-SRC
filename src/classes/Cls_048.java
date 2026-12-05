package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1297;

public class Cls_048 extends Cls_384 {
    private final class_1297 id_1066;
    private static final int f2w7kc3q = -539375385;
    private static final int ctb0l0pnxb = -822960443;

    public Cls_048(class_1297 var1) {
        this.id_1066 = var1;
    }



    private static String[] vvqv7mv9kai(String var0) {
        return var0.split("\u0001\u001f", -1);
    }

    private static CallSite ngp69onyt(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ f2w7kc3q ^ var1.hashCode() ^ var5 + ctb0l0pnxb + var8 * -1309416055) + f2w7kc3q) ^ ctb0l0pnxb
                );
            }

            String[] var9 = vvqv7mv9kai(new String(var7));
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

    public class_1297 id_0453() {
        int var1 = 1356933064;
        var1 = Integer.rotateLeft(var1 * -251928437, 7) ^ 68221061;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = var1 ^ 823975204;
        if ((var2 ^ var1) != 823975204) {
            int var10000 = (1644034796 ^ var1) - 1240042603;
        }

        return this.id_1066;
    }
}
