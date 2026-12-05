package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public final class Cls_233 {
    public double id_1043;
    public double id_1045;
    public double id_1047;
    public double id_1044;
    public double id_1046;
    public double id_1048;
    public double id_4783;
    public double id_4784;
    public double id_4785;
    public final float id_2547;
    public final int id_1051;
    public final long id_4786;
    public final PearlParticlesModule id_4787;
    private static final int id_4788 = -2134724443;
    private static final int id_4789 = -499257765;
    private static final int a20x0ivarj6a = 718660643;
    private static final int je54hafl = 121407254;

    public Cls_233(PearlParticlesModule var1, class_243 var2, double var3, double var5, double var7, float var9, int var10) {
        this.id_4787 = var1;
        this.id_1043 = var2.field_1352;
        this.id_1045 = var2.field_1351;
        this.id_1047 = var2.field_1350;
        this.id_1044 = var2.field_1352;
        this.id_1046 = var2.field_1351;
        this.id_1048 = var2.field_1350;
        this.id_4783 = var3;
        this.id_4784 = var5;
        this.id_4785 = var7;
        this.id_2547 = var9;
        this.id_1051 = var10;
        this.id_4786 = System.currentTimeMillis();
    }



    public boolean Cls_449() {
        this.id_1043 = this.id_1044;
        this.id_1045 = this.id_1046;
        this.id_1047 = this.id_1048;
        this.id_1044 = this.id_1044 + this.id_4783;
        this.id_1046 = this.id_1046 + this.id_4784;
        this.id_1048 = this.id_1048 + this.id_4785;
        this.id_4784 = this.id_4784 - this.id_2547;
        this.id_4783 *= 0.96;
        this.id_4784 *= 0.96;
        this.id_4785 *= 0.96;
        return System.currentTimeMillis() - this.id_4786 >= Math.round(this.id_4787.id_1017.id_0175() * 1000.0F);
    }

    private static String[] id_4790(String var0) {
        int var1 = id_2721.id_2284(-1016925818);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -714564171;
        if ((var2 ^ var1) != -714564171) {
            int var10000 = (Integer.rotateRight(369781811 ^ var1, 5) + -1348421272) * 369781811;
        }

        return var0.split("\u0006\u0013", -1);
    }

    public float id_1049() {
        int var5 = -882408322;
        var5 = Integer.rotateLeft(var5 * 1821300775, 6) ^ 1141202320;
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ -304943672;
        if ((var6 ^ var5) != -304943672) {
            int var10000 = (649423286 ^ var5) - -1840526156;
        }

        long var1 = System.currentTimeMillis() - this.id_4786;
        long var3 = Math.max(1L, Math.round(this.id_4787.id_1017.id_0175() * Float.intBitsToFloat(628097772 ^ 1628046060)));
        return Math.min(1.0F, (float)var1 / (float)var3);
    }

    private static String[] txt76o77ukcpkq(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite mr8gyfwhg8r(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ a20x0ivarj6a ^ var1.hashCode() ^ var5 + je54hafl + var8 * 264273785) + a20x0ivarj6a) ^ je54hafl
                );
            }

            String[] var9 = txt76o77ukcpkq(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static CallSite id_4791(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -221762256;
            var15 = Integer.rotateLeft(var15 * 332618205, 25) ^ -84068855;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = Integer.rotateRight(var4 ^ var15, 20);
            int var16 = var15 ^ 517434187;
            if ((var16 ^ var15) != 517434187) {
                int var10000 = (-333494661 ^ var15) - 1514944001;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4788 ^ var1.hashCode()) + var5 + id_4789 + var8 ^ id_4788, 10) + id_4789);
            }

            String[] var9 = id_4790(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
