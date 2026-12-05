package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_3532;

public final class Cls_179 {
    public float id_3522;
    public float id_3523;
    public float id_0057;
    public float id_2699;
    public final float id_3524;
    public final float id_3525;
    public final boolean id_3526;
    public float id_3527;
    private static final int zo3emliaegd3g = -333963285;
    private static final int smo757tb9ao = -1327031521;

    public Cls_179(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        this.id_3522 = var1;
        this.id_3523 = var2;
        this.id_0057 = var3;
        this.id_2699 = var4;
        this.id_3524 = var5;
        this.id_3525 = var6;
        this.id_3526 = var7;
    }



    private static CallSite qd84vrf5unoc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ zo3emliaegd3g ^ var1.hashCode() ^ var5 + smo757tb9ao ^ var8 * -1086793065 ^ zo3emliaegd3g, 26)
                        ^ smo757tb9ao
                );
            }

            String[] var9 = ez1i00tjqvh(new String(var7));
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

    private static String[] ez1i00tjqvh(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_3528() {
        return this.id_3527 >= this.id_3525;
    }

    public float id_3529() {
        return class_3532.method_15363(this.id_3527 / this.id_3525, 0.0F, 1.0F);
    }

    public void id_3530(float var1) {
        this.id_3527 += var1;
        this.id_3522 = this.id_3522 + this.id_0057 * var1;
        this.id_3523 = this.id_3523 + this.id_2699 * var1;
        this.id_0057 = this.id_0057 * Math.max(0.0F, 1.0F - 3.2F * var1);
        this.id_2699 = this.id_2699 * Math.max(0.0F, 1.0F - 3.2F * var1);
        this.id_2699 += 8.0F * var1;
    }

    public void id_3531(float var1, float var2) {
        this.id_3522 += var1;
        this.id_3523 += var2;
    }
}
