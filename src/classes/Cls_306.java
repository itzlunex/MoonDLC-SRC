package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_306 {
    private float lineHeight;
    private float ascender;
    private float descender;
    private static final int rmaysc8jwki = 1869682138;
    private static final int wd5w5jje6t02s = -293927832;



    private static String[] txcsqbnt4795v(String var0) {
        return var0.split("\u0002\u0014", -1);
    }

    private static CallSite zyl32x79wie4i(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ rmaysc8jwki ^ var1.hashCode() ^ var5 + wd5w5jje6t02s ^ var8 * -1607513205 ^ rmaysc8jwki, 13)
                        ^ wd5w5jje6t02s
                );
            }

            String[] var9 = txcsqbnt4795v(new String(var7));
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

    public float descender() {
        int var1 = id_3820.id_5678(1962769254);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -881661585;
        if ((var2 ^ var1) != -881661585) {
            int var10000 = Integer.rotateLeft(-1081110007 ^ var1, 10) + 918572626;
            var10000 = (int)(9024435423024573263L ^ var1 ^ -8856184518764570709L);
        }

        return this.descender;
    }

    public float lineHeight() {
        int var1 = id_3820.id_5678(-1204872909);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 1624324525;
        if ((var2 ^ var1) != 1624324525) {
            int var10000 = (Integer.rotateRight(-654434146 ^ var1, 14) - 1260622429) * -654434145;
        }

        return this.lineHeight;
    }

    public float ascender() {
        int var1 = -848149685;
        var1 = Integer.rotateLeft(var1 * -1336841051, 14) ^ -681727124;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -257418501;
        if ((var2 ^ var1) != -257418501) {
            int var10000 = (1037719984 ^ var1) + 1320850803;
        }

        return this.ascender;
    }

    public float baselineHeight() {
        int var1 = -2103251054;
        var1 = Integer.rotateLeft(var1 * -137166215, 7) ^ 414002202;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 1095398527;
        if ((var2 ^ var1) != 1095398527) {
            int var10000 = (-1008165907 ^ var1) + 130108317;
        }

        return this.lineHeight + this.descender;
    }
}
