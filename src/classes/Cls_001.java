package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_5944;
import net.minecraft.class_4668.class_5942;

public class Cls_001 extends class_5942 {
    private final Cls_733 id_0001;
    private final float id_0002;
    private static final int nuzao5e4 = -2129605817;
    private static final int lj6etnb9ec6 = -1961064380;

    public Cls_001(Cls_733 var1, float var2) {
        super(var1.id_0003());
        this.id_0001 = var1;
        this.id_0002 = var2;
    }



    public boolean equals(Object var1) {
        return !(var1 instanceof Cls_001 var2) ? false : this.id_0001.equals(var2.id_0001) && this.id_0002 == var2.id_0002;
    }

    public int hashCode() {
        return this.id_0001.hashCode() ^ Float.hashCode(this.id_0002);
    }

    private static String[] iqiw3eu6ijw(String var0) {
        return var0.split("\u0005\u0018", -1);
    }

    public void method_23516() {
        super.method_23516();
        class_5944 var1 = RenderSystem.getShader();
        if (var1 != null) {
            this.id_0001.Cls_756(var1);
            if (var1.method_34582("OutlineStrength") != null) {
                var1.method_34582("OutlineStrength").method_1251(this.id_0002);
            }
        }
    }

    private static CallSite ny494aek(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ nuzao5e4 ^ var1.hashCode() ^ var5 + lj6etnb9ec6 + var8 * 910548555) + nuzao5e4) ^ lj6etnb9ec6
                );
            }

            String[] var9 = iqiw3eu6ijw(new String(var7));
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
}
