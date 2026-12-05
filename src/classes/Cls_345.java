package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public final class Cls_345 {
    public final class_243 id_6127;
    public final float id_1471;
    public final float id_6128;
    public final float id_2195;
    public final float Cls_521;
    public final float id_1933;
    public final boolean Cls_429;
    public final Cls_206[] id_6129;
    public final float id_6130;
    public final long id_6131;
    public final List<Cls_346> id_6132 = new ArrayList<>();
    public long id_1957;
    private static final int bq6bjhgobst1z = -2087079312;
    private static final int q26t40xhwn7z = -977283000;

    public Cls_345(class_243 var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Cls_206[] var8, float var9, long var10) {
        this.id_6127 = var1;
        this.id_1471 = var2;
        this.id_6128 = var3;
        this.id_2195 = var4;
        this.Cls_521 = var5;
        this.id_1933 = var6;
        this.Cls_429 = var7;
        this.id_6129 = var8;
        this.id_6130 = var9;
        this.id_6131 = var10;
        this.id_1957 = var10;
    }



    public float Cls_329(long var1) {
        int var3 = 605025437;
        var3 = Integer.rotateLeft(var3 * -1969696005, 23) ^ -405509119;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((int)var1 ^ var3, 22);
        int var4 = var3 ^ -509085541;
        if ((var4 ^ var3) != -509085541) {
            int var10000 = (-978842618 ^ var3) - -1988290060;
        }

        return (float)(var1 - this.id_6131);
    }

    public float id_1601() {
        int var1 = 624066551;
        var1 = Integer.rotateLeft(var1 * 1621253149, 20) ^ -1440643394;
        int var2 = var1 ^ 1747443820;
        if ((var2 ^ var1) != 1747443820) {
            int var10000 = (1293262747 ^ var1) + -918246620;
        }

        return this.id_1471 - this.id_2195;
    }

    private static String[] qfxvbj2mtjw(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite gddqsv4q3j(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ bq6bjhgobst1z ^ var1.hashCode()) + var5 + q26t40xhwn7z + var8 ^ bq6bjhgobst1z, 12) + q26t40xhwn7z
                );
            }

            String[] var9 = qfxvbj2mtjw(new String(var7));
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
