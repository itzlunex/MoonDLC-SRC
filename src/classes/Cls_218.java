package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_218 implements Cls_715 {
    public final Cls_513 id_4528;
    private static final int jbdwkwy5eguo = -1085799515;
    private static final int kprxh197m = 238731448;

    public Cls_218(Cls_513 var1) {
        this.id_4528 = var1;
    }



    @Override
    public String name() {
        int var1 = -337932632;
        var1 = Integer.rotateLeft(var1 * 1399071765, 12) ^ -1907135115;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 23);
        int var2 = var1 ^ -1170279384;
        if ((var2 ^ var1) != -1170279384) {
            int var10000 = (1373993600 ^ var1) - -2003612419;
        }

        return this.id_4528.id_4529;
    }

    @Override
    public Class annotationType() {
        int var1 = 1235389660;
        var1 = Integer.rotateLeft(var1 * -376996455, 8) ^ -1806641831;
        int var2 = var1 ^ 619235967;
        if ((var2 ^ var1) != 619235967) {
            int var10000 = (1833584291 ^ var1) - -1356619171;
        }

        return Cls_715.class;
    }

    @Override
    public String description() {
        int var1 = 1571022294;
        var1 = Integer.rotateLeft(var1 * -297439059, 10) ^ -2089366110;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1558794310;
        if ((var2 ^ var1) != 1558794310) {
            int var10000 = (21673360 ^ var1) + 2111696900;
        }

        return this.id_4528.id_3836;
    }

    @Override
    public Cls_750 category() {
        int var1 = id_4530.id_4531(-34565364);
        int var2 = var1 ^ 900667241;
        if ((var2 ^ var1) != 900667241) {
            int var10000 = Integer.rotateLeft(-933264283 ^ var1, 12) - 1206822774;
            var10000 = (int)(787332067973458767L ^ var1 ^ -6214823337311750133L);
        }

        return this.id_4528.id_4532;
    }

    private static String[] ydrl7nrdo194v(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite dtg100s3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ jbdwkwy5eguo ^ var1.hashCode() ^ var5 + kprxh197m + var8 * -974158397) + jbdwkwy5eguo) ^ kprxh197m
                );
            }

            String[] var9 = ydrl7nrdo194v(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
