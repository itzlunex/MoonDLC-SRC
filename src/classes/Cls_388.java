package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_388 {
    id_4819("Online"),
    id_5676("Near"),
    id_6713("Gm3"),
    id_6714("Vanish"),
    id_6715("Offline");

    private final String id_6716;
    private static final Cls_388[] id_6717 = $values();
    private static final int qdfjccbt9yqeq = -522840022;
    private static final int n33f3vsfeek9 = 1541181224;

    Cls_388(String var3) {
        this.id_6716 = var3;
    }

    private static Cls_388[] $values() {
        return new Cls_388[]{id_4819, id_5676, id_6713, id_6714, id_6715};
    }

    public String getLabel() {
        return this.id_6716;
    }

    private static CallSite pfu750hjj5ow(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qdfjccbt9yqeq ^ var1.hashCode()) + var5 + n33f3vsfeek9 + var8 ^ qdfjccbt9yqeq, 11) + n33f3vsfeek9
                );
            }

            String[] var9 = f486dg1navrh(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] f486dg1navrh(String var0) {
        return var0.split("\u0002\u0016", -1);
    }
}
