package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_669 {
    id_2369(0),
    id_10026(1),
    id_10027(2),
    id_1345(3),
    id_10028(4),
    id_10029(5),
    id_1598(6);

    private final int id_0426;
    private static final Cls_669[] id_7167 = $values();
    private static final int lnflpvnf2y = -1315463932;
    private static final int ihflvs40 = -1616359568;

    Cls_669(int var3) {
        this.id_0426 = var3;
    }

    private static Cls_669[] $values() {
        return new Cls_669[]{id_2369, id_10026, id_10027, id_1345, id_10028, id_10029, id_1598};
    }

    public static Cls_669 fromButtonIndex(int var0) {
        for (Cls_669 var4 : values()) {
            if (var4.getButtonIndex() == var0) {
                return var4;
            }
        }

        return id_2369;
    }

    public int getButtonIndex() {
        return this.id_0426;
    }

    private static String[] iso4g1ou3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite bkb5usnn1q(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ lnflpvnf2y ^ var1.hashCode() ^ var5 + ihflvs40 + var8 * -1930792493) + lnflpvnf2y) ^ ihflvs40
                );
            }

            String[] var9 = iso4g1ou3(new String(var7));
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
