package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2561;

public class Cls_099 {
    private Cls_701 id_2005;
    private float id_2006;
    private static final int ac5ns5rtyuuk = 248730649;
    private static final int p72nldg = -745711412;

    public Cls_099(Cls_701 var1, float var2) {
        this.id_2005 = var1;
        this.id_2006 = var2;
    }



    public Cls_701 id_2007() {
        return this.id_2005;
    }

    public float id_0013(String var1) {
        return this.id_2005.id_2008(var1, this.id_2006);
    }

    public float Cls_025(class_2561 var1) {
        return this.id_2005.id_2009(var1, this.id_2006);
    }

    private static CallSite vu5vcloe43j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ac5ns5rtyuuk ^ var1.hashCode() ^ var5 + p72nldg + var8 * -723646081) + ac5ns5rtyuuk) ^ p72nldg
                );
            }

            String[] var9 = alucgzwn(new String(var7));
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

    public float id_2010() {
        return this.id_2006 * 0.7F;
    }

    public float id_2011() {
        return this.id_2006;
    }

    private static String[] alucgzwn(String var0) {
        return var0.split("\u0001\u0018", -1);
    }
}
