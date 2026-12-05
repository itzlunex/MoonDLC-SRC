package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_837 {
    @SerializedName("distanceRange")
    private float range;
    private float width;
    private float height;
    private static final int wxrj79n = 354293025;
    private static final int sm1s7o0 = -1253218760;



    public float range() {
        int var1 = -948974195;
        var1 = Integer.rotateLeft(var1 * 1865594217, 3) ^ -863938387;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 402421196;
        if ((var2 ^ var1) != 402421196) {
            int var10000 = (-795625407 ^ var1) + -1558914162;
        }

        return this.range;
    }

    public float width() {
        int var1 = Cls_406.id_7009(1642335229);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 42830680;
        if ((var2 ^ var1) != 42830680) {
            int var10000 = Integer.rotateLeft(1667858597 ^ var1, 15) - 237253430;
            var10000 = (int)(-6783777182665348273L ^ var1 ^ -6899370480672117145L);
        }

        return this.width;
    }

    public float height() {
        int var1 = 1600987203;
        var1 = Integer.rotateLeft(var1 * 1116508083, 6) ^ 2093843998;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 25);
        int var2 = var1 ^ -1986590719;
        if ((var2 ^ var1) != -1986590719) {
            int var10000 = (-688248766 ^ var1) - -411380540;
        }

        return this.height;
    }

    private static String[] fc7rg58m(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite x1nmm583t03(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ wxrj79n ^ var1.hashCode() ^ var5 + sm1s7o0 ^ var8 * 136177677 ^ wxrj79n, 14) ^ sm1s7o0
                );
            }

            String[] var9 = fc7rg58m(new String(var7));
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
