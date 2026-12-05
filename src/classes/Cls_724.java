package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2596;

public final class Cls_724 {
    private final class_2596 id_4704;
    private final Cls_184 id_10648;
    private static final int vmd8zmje87q = -1543648198;
    private static final int ssylxrwy6dll = -456184755;

    public Cls_724(class_2596 packet, Cls_184 packetType) {
        this.id_4704 = packet;
        this.id_10648 = packetType;
    }



    @Override
    public final boolean equals(Object var1) {
        int var2 = 455990659;
        var2 = Integer.rotateLeft(var2 * 202954423, 19) ^ 1765116189;
        int var3 = var2 ^ 606464666;
        if ((var3 ^ var2) != 606464666) {
            int var10000 = (1057503001 ^ var2) - 252745676;
        }

        if (this == var1) return true;
        if (!(var1 instanceof Cls_724 that)) return false;
        return java.util.Objects.equals(this.id_4704, that.id_4704) && java.util.Objects.equals(this.id_10648, that.id_10648);
    }

    @Override
    public final String toString() {
        int var1 = id_2785.id_10649(-2056540464);
        int var2 = var1 ^ -181403323;
        if ((var2 ^ var1) != -181403323) {
            int var10000 = (Integer.rotateLeft(1885056917 ^ var1, 17) - -1619533242) * 1885056917;
            var10000 = (int)(-5554906843650397361L ^ var1 ^ -134963840361641981L);
        }

        return "Cls_724[" + "id_4704=" + this.id_4704 + ", " + "id_10648=" + this.id_10648 + "]";
    }

    @Override
    public final int hashCode() {
        int var1 = id_2785.id_10649(2043701403);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1777923565;
        if ((var2 ^ var1) != -1777923565) {
            int var10000 = Integer.rotateLeft(-271097208 ^ var1, 16) + 259165619;
        }

        return java.util.Objects.hash(this.id_4704, this.id_10648);
    }

    public class_2596 packet() {
        int var1 = -1462431371;
        var1 = Integer.rotateLeft(var1 * -1587812287, 27) ^ -1223801221;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -446098971;
        if ((var2 ^ var1) != -446098971) {
            int var10000 = (1304166544 ^ var1) + 226873785;
        }

        return this.id_4704;
    }

    public boolean isSend() {
        int var1 = 1929392231;
        var1 = Integer.rotateLeft(var1 * -1031452317, 17) ^ -1910481682;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 22);
        int var2 = var1 ^ -1916570101;
        if ((var2 ^ var1) != -1916570101) {
            int var10000 = (-20756884 ^ var1) + -1133261619;
        }

        int var5 = this.id_10648 == Cls_184.id_3562 ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var5 ^= 15230;
        }

        return var5 != 0;
    }

    public boolean isReceive() {
        try {
            int var1 = -1692206909;
            var1 = Integer.rotateLeft(var1 * -361538631, 4) ^ 2011731913;
            var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
            int var2 = var1 ^ 394379042;
            if ((var2 ^ var1) != 394379042) {
                int var10000 = (-1935456287 ^ var1) - -817024003;
            }

            if ((502 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!ssc1ydg5zsxfwqt()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return this.id_10648 == Cls_184.id_2661;
        }
    }

    private static String[] dhdd5ph3(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_184 packetType() {
        int var1 = id_2785.id_10649(79150133);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -1210742742;
        if ((var2 ^ var1) != -1210742742) {
            int var10000 = (Integer.rotateRight(-1285409761 ^ var1, 9) - -1119752452) * -1285409761;
        }

        return this.id_10648;
    }

    private static boolean ssc1ydg5zsxfwqt() {
        int var0 = id_2785.id_10649(-1484976994);
        int var1 = var0 ^ 220309035;
        if ((var1 ^ var0) != 220309035) {
            int var10000 = (Integer.rotateLeft(-1436767563 ^ var0, 8) - -1516877018) * -1436767563;
            var10000 = (int)(7560985807231970127L ^ var0 ^ -837525382231393267L);
        }

        return Cls_834.id_0021();
    }

    private static CallSite dg1q4eu27ep(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ vmd8zmje87q ^ var1.hashCode() ^ var5 + ssylxrwy6dll + var8 * -2032403835) + vmd8zmje87q)
                        ^ ssylxrwy6dll
                );
            }

            String[] var9 = dhdd5ph3(new String(var7));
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
}
