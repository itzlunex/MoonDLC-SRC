package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class Cls_030 {
    private final int id_0886;
    private final float id_0887;
    private final float id_0888;
    private final float id_0889;
    private final float id_0890;
    private final float id_0891;
    private final float id_0892;
    private final float id_0893;
    private final float id_0894;
    private static final int v1bd6jnb2rvo = -203469111;
    private static final int tfm38c3 = -67203993;

    public Cls_030(Cls_491 var1, float var2, float var3) {
        this.id_0886 = var1.unicode();
        this.id_0891 = var1.advance();
        Cls_308 var4 = var1.atlasBounds();
        if (var4 != null) {
            this.id_0887 = var4.left() / var2;
            this.id_0888 = var4.right() / var2;
            this.id_0889 = 1.0F - var4.top() / var3;
            this.id_0890 = 1.0F - var4.bottom() / var3;
        } else {
            this.id_0887 = this.id_0888 = this.id_0889 = this.id_0890 = 0.0F;
        }

        Cls_308 var5 = var1.planeBounds();
        if (var5 != null) {
            this.id_0893 = var5.right() - var5.left();
            this.id_0894 = var5.top() - var5.bottom();
            this.id_0892 = var5.top();
        } else {
            this.id_0893 = this.id_0894 = this.id_0892 = 0.0F;
        }
    }



    private static CallSite lonmw6pn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ v1bd6jnb2rvo ^ var1.hashCode() ^ var5 + tfm38c3 ^ var8 * -1771273227 ^ v1bd6jnb2rvo, 15) ^ tfm38c3
                );
            }

            String[] var9 = nwm200lllquznh(new String(var7));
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

    public int id_0895() {
        int var1 = Cls_230.id_0896(-322238228);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 1910751555;
        if ((var2 ^ var1) != 1910751555) {
            int var10000 = Integer.rotateRight(-1658271313 ^ var1, 6) - 206441324;
        }

        return this.id_0886;
    }

    private static String[] nwm200lllquznh(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_0897(float var1) {
        int var2 = Cls_230.id_0896(-1128242185);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 23);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 4);
        int var3 = var2 ^ -943040669;
        if ((var3 ^ var2) != -943040669) {
            int var10000 = (Integer.rotateLeft(2064266388 ^ var2, 18) - -359006937) * 2064266389;
        }

        return this.id_0891 * var1;
    }

    public float id_0898(Matrix4f var1, class_4588 var2, float var3, float var4, float var5, float var6, int var7) {
        int var10 = 2029897898;
        var10 = Integer.rotateLeft(var10 * -845887669, 10) ^ -1138890743;
        var10 = System.identityHashCode(this) ^ var10;
        var10 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var10, 6);
        int var11 = var10 ^ 1586579986;
        if ((var11 ^ var10) != 1586579986) {
            int var10000 = (644645560 ^ var10) + 612623601;
        }

        var5 -= this.id_0892 * var3;
        float var8 = this.id_0893 * var3;
        float var9 = this.id_0894 * var3;
        var2.method_22918(var1, var4, var5, var6).method_22913(this.id_0887, this.id_0889).method_39415(var7);
        var2.method_22918(var1, var4, var5 + var9, var6).method_22913(this.id_0887, this.id_0890).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5 + var9, var6).method_22913(this.id_0888, this.id_0890).method_39415(var7);
        var2.method_22918(var1, var4 + var8, var5, var6).method_22913(this.id_0888, this.id_0889).method_39415(var7);
        return this.id_0891 * var3;
    }
}
