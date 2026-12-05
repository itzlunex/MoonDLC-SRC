package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_745 {
    private final Object id_8320;
    private final Object id_10764;
    private static final int qh6lm6q7 = 615967400;
    private static final int d1anvsy1iha7 = -411475825;

    public Object index() {
        int var1 = -1541792427;
        var1 = Integer.rotateLeft(var1 * 707606423, 16) ^ 276378010;
        int var2 = var1 ^ 800655394;
        if ((var2 ^ var1) != 800655394) {
            int var10000 = (-1952246409 ^ var1) + 1565937375;
        }

        return this.id_10764;
    }

    public Cls_745(Object command, Object index) {
        this.id_8320 = command;
        this.id_10764 = index;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = id_5288.id_6790(959305269);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 587420909;
        if ((var3 ^ var2) != 587420909) {
            int var10000 = (Integer.rotateLeft(439255768 ^ var2, 6) + 805271395) * 439255769;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_745 that)) return false;
        return java.util.Objects.equals(this.id_8320, that.id_8320) && java.util.Objects.equals(this.id_10764, that.id_10764);
    }

    @Override
    public final String toString() {
        int var1 = -1105225478;
        var1 = Integer.rotateLeft(var1 * -870974869, 15) ^ -1601465782;
        int var2 = var1 ^ -356547118;
        if ((var2 ^ var1) != -356547118) {
            int var10000 = (1419779368 ^ var1) + 829743360;
        }

        return "Cls_745[" + "id_8320=" + this.id_8320 + ", " + "id_10764=" + this.id_10764 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = 553726353;
        var1 = Integer.rotateLeft(var1 * 1994296567, 6) ^ -1601777681;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 366646299;
        if ((var2 ^ var1) != 366646299) {
            int var10000 = (886809994 ^ var1) - 1720825016;
        }

        return java.util.Objects.hash(this.id_8320, this.id_10764);
    }

    public Object command() {
        int var1 = id_5288.id_6790(697325482);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1348771793;
        if ((var2 ^ var1) != -1348771793) {
            int var10000 = Integer.rotateLeft(-2046085243 ^ var1, 3) - 1069111382;
            var10000 = (int)(4952158281491868495L ^ var1 ^ -3602735553436900190L);
        }

        return this.id_8320;
    }

    private static String[] t80vnwn1z(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite a7t28szoryaw1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ qh6lm6q7 ^ var1.hashCode()) + var5 + d1anvsy1iha7 + var8 ^ qh6lm6q7, 22) + d1anvsy1iha7
                );
            }

            String[] var9 = t80vnwn1z(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
