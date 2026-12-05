package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1657;
import net.minecraft.class_310;

public class Cls_689 implements Cls_255<Cls_024> {
    public final AutoTrapModule id_4490;
    private static final int yp22lmtw = 154847279;
    private static final int zlt4zkts = -1304934696;

    public Cls_689(AutoTrapModule var1) {
        this.id_4490 = var1;
    }



    @Override
    public int getPriority() {
        int var1 = -261375395;
        var1 = Integer.rotateLeft(var1 * 2086011443, 3) ^ 611217906;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ 1004583338;
        if ((var2 ^ var1) != 1004583338) {
            int var10000 = (-880081929 ^ var1) + 1690513298;
        }

        return id_10294(-1174169122 ^ -1711040035, 5);
    }

    public void onEvent(Cls_024 var1) {
        class_310 var2 = class_310.method_1551();
        this.id_4490.id_4616 = false;
        if (var2.field_1724 != null && var2.field_1687 != null) {
            long var3 = var2.field_1687.method_8510();
            if (var3 < this.id_4490.id_3452) {
                this.id_4490.id_3452 = 0L;
            }

            if (!((float)(var3 - this.id_4490.id_3452) < this.id_4490.id_0914.id_0175())) {
                if (!AutoWebModule.id_9825()) {
                    class_1657 var5 = this.id_4490.id_4672();
                    if (var5 != null) {
                        this.id_4490.id_4616 = this.id_4490.id_10038(var5);
                    }
                }
            }
        }
    }

    private static int id_10294(int var0, int var1) {
        int var2 = -51371524;
        var2 = Integer.rotateLeft(var2 * -2145417467, 18) ^ -783670982;
        int var3 = var2 ^ 1273823887;
        if ((var3 ^ var2) != 1273823887) {
            int var10000 = (-1222827149 ^ var2) - 598607019;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static String[] o2kqawcbyo(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite r81nldu8vluov4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yp22lmtw ^ var1.hashCode() ^ var5 + zlt4zkts + var8 * -2063350247) + yp22lmtw) ^ zlt4zkts
                );
            }

            String[] var9 = o2kqawcbyo(new String(var7));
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
}
