package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_217 {
    private static final int vs5ffq9ca = -568834174;
    private static final int t2hfrslvy6je = 469298656;



    public static Color id_1905() {
        return id_1787(255);
    }

    public static Color id_1872() {
        return id_4504(255);
    }

    public static Color id_0886() {
        return id_2128(255);
    }

    private static CallSite xgvzeg3i4b6rt(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ vs5ffq9ca ^ var1.hashCode() ^ var5 + t2hfrslvy6je ^ var8 * 890040729 ^ vs5ffq9ca, 15) ^ t2hfrslvy6je
                );
            }

            String[] var9 = x7ljdsew(new String(var7));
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

    public static Color id_4505() {
        return id_4506(255);
    }

    public static Color id_4506(int var0) {
        return Cls_415(id_4507().id_4508(), var0);
    }

    public static Color id_4509(int var0) {
        return Cls_415(id_4507().id_4510(), var0);
    }

    public static Color id_4511() {
        return id_0181(255);
    }

    public static Color id_4512(int var0) {
        return Cls_415(id_4507().id_4513(), var0);
    }

    public static Color id_4514() {
        return id_1892(255);
    }

    public static Color id_4515() {
        return id_4509(255);
    }

    public static Color id_4504(int var0) {
        return Cls_415(id_4507().id_4071(), var0);
    }

    private static Color Cls_415(Color var0, int var1) {
        int var2 = (int)(var0.getAlpha() / 255.0F * var1);
        return Cls_117.id_2408(var0, var2);
    }

    private static String[] x7ljdsew(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static Color id_4516(int var0) {
        return Cls_415(id_4507().id_4517(), var0);
    }

    public static Color id_4518() {
        return id_4516(255);
    }

    public static Color id_2128(int var0) {
        return Cls_415(id_4507().id_4519(), var0);
    }

    public static Color id_0181(int var0) {
        return id_1787(var0);
    }

    public static Color id_4520() {
        return id_4521(255);
    }

    public static Color id_4522(int var0, int var1) {
        return Cls_415(Cls_117.id_1861(15, var0, id_1787(var1), id_1892(var1)), var1);
    }

    public static Color id_4523(int var0) {
        return Cls_415(id_4507().id_4524(), var0);
    }

    public static Color id_0608() {
        return id_4512(255);
    }

    public static Color id_1860(int var0) {
        return id_4522(var0, 255);
    }

    public static Cls_736 id_4507() {
        return Cls_411.id_1619().id_1638();
    }

    public static Color id_1880() {
        return id_1891(255);
    }

    public static Color id_1892(int var0) {
        Cls_349 var1 = Cls_305.id_3012().id_4525();
        return var1 != null ? new Color((int)var1.id_0349(), (int)var1.id_0325(), (int)var1.id_0352(), Math.min(255, Math.max(0, var0))) : Cls_415(id_4507().id_1628(), var0);
    }

    public static Color id_1891(int var0) {
        return Cls_415(id_4507().id_4526(), var0);
    }

    public static Color id_4527() {
        return id_4523(255);
    }

    public static Color id_4521(int var0) {
        return Cls_415(id_4507().Cls_333(), var0);
    }

    public static Color id_1787(int var0) {
        Cls_349 var1 = Cls_305.id_3012().Cls_757();
        return var1 != null ? new Color((int)var1.id_0349(), (int)var1.id_0325(), (int)var1.id_0352(), Math.min(255, Math.max(0, var0))) : Cls_415(id_4507().id_1627(), var0);
    }
}
