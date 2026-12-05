package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_084 {
    Cls_685(5),
    id_1720(4),
    id_1721(3),
    id_1722(2),
    id_0640(1),
    id_1723(0),
    id_0594(-1),
    id_1724(-2);

    private final int id_1725;
    private static final Cls_084[] id_1726 = $values();
    private static final int aku14rpo7jo = -1035245371;
    private static final int xam6bs81sd0 = 862966100;

    Cls_084(int var3) {
        this.id_1725 = var3;
    }

    public int getPriority() {
        int var1 = -1603048728;
        var1 = Integer.rotateLeft(var1 * -1287994101, 28) ^ -195413214;
        int var2 = var1 ^ 1399471782;
        if ((var2 ^ var1) != 1399471782) {
            int var10000 = (-216443826 ^ var1) + 107315532;
        }

        return this.id_1725;
    }

    private static Cls_084[] $values() {
        int var0 = -1721802108;
        var0 = Integer.rotateLeft(var0 * -1118077385, 17) ^ 479135666;
        int var1 = var0 ^ -1371238544;
        if ((var1 ^ var0) != -1371238544) {
            int var10000 = (924577268 ^ var0) + 1711705029;
        }

        Cls_084[] var3 = new Cls_084[-1007447561 + 1007447569];
        var3[0] = Cls_685;
        var3[1] = id_1720;
        var3[2] = id_1721;
        var3[3] = id_1722;
        var3[4] = id_0640;
        var3[5] = id_1723;
        var3[-2104091756 - -2104091762] = id_0594;
        var3[672560847 - 672560840] = id_1724;
        return var3;
    }

    private static CallSite w7s9e9it7u3i(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ aku14rpo7jo ^ var1.hashCode()) + var5 + xam6bs81sd0 + var8 ^ aku14rpo7jo, 6) + xam6bs81sd0
                );
            }

            String[] var9 = v0d9m98okf3geh(new String(var7));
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

    private static Enum v7loh0zzjapmb(Class var0, String var1) {
        int var2 = 1396991815;
        var2 = Integer.rotateLeft(var2 * -840139331, 24) ^ -1047366257;
        int var3 = var2 ^ 1437928921;
        if ((var3 ^ var2) != 1437928921) {
            int var10000 = (116484766 ^ var2) - -1837365068;
        }

        return Enum.valueOf(var0, var1);
    }

    private static String[] v0d9m98okf3geh(String var0) {
        return var0.split("\b\u0018", -1);
    }
}
