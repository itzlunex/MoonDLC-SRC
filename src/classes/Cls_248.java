package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Locale;
import net.minecraft.class_408;

public abstract class Cls_248 extends Cls_541 {
    private long id_4982;
    private float Cls_810;
    private static final int iuhb2mtg3d = 1149368615;
    private static final int ejrkmeqlva53p = 1621575632;

    protected Cls_248(float var1, float var2) {
        super(var1, var2);
    }



    protected String Cls_684(double var1) {
        return String.format(Locale.US, "%.1f", var1);
    }

    protected Cls_148 id_4983() {
        return Cls_121.id_2593;
    }

    protected boolean Cls_412() {
        return mc.field_1755 instanceof class_408;
    }

    protected float id_1775(boolean var1, float var2) {
        this.Cls_810 = this.id_1776(this.Cls_810, var1 ? 1.0F : 0.0F, var2, 8.0F);
        return this.Cls_810;
    }

    protected Cls_148 Cls_574() {
        return Cls_121.id_2586;
    }

    @Override
    public String id_4984() {
        String var1 = this.getName();
        return var1.startsWith("Moondlc ") ? var1.substring("Moondlc ".length()) : var1;
    }

    @Override
    public boolean id_4985() {
        return true;
    }

    protected Color id_4986(Color var1, float var2) {
        return Cls_117.id_2408(var1, Math.max(0, Math.min(255, Math.round(var1.getAlpha() * var2))));
    }

    protected float id_1773() {
        long var1 = System.nanoTime();
        if (this.id_4982 == 0L) {
            this.id_4982 = var1;
            return 0.016666668F;
        } else {
            long var3 = var1 - this.id_4982;
            this.id_4982 = var1;
            return Math.min(Math.max((float)var3 / 1.0E9F, 0.0F), 0.1F);
        }
    }

    protected float id_1778(float var1) {
        return Math.round(var1 * 2.0F) / 2.0F;
    }

    protected String id_1785(Cls_148 var1, String var2, float var3, float var4) {
        if (var1.id_1795(var2, var3) <= var4) {
            return var2;
        }

        String var5 = "...";
        float var6 = var1.id_1795(var5, var3);
        StringBuilder var7 = new StringBuilder();

        for (int var8 = 0; var8 < var2.length(); var8++) {
            String var9 = "" + var7 + var2.charAt(var8);
            if (var1.id_1795(var9, var3) + var6 > var4) {
                break;
            }

            var7.append(var2.charAt(var8));
        }

        return var7 + var5;
    }

    protected Cls_148 id_1786() {
        return Cls_121.id_2587;
    }

    protected String id_4987(int var1) {
        if (var1 < 0) {
            return "**:**";
        }

        int var2 = var1 / 20;
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format(Locale.US, "%d:%02d", var3, var4);
    }

    private static String[] lbelqtpdr(String var0) {
        return var0.split("\u0006\u000f", -1);
    }

    protected String id_4988(float var1) {
        int var2 = Math.max(0, (int)var1);
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format(Locale.US, "%02d:%02d", var3, var4);
    }

    protected boolean id_0232() {
        return this.Cls_810 > 0.01F;
    }

    private static CallSite ea7mud3yjwv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ iuhb2mtg3d ^ var1.hashCode() ^ var5 + ejrkmeqlva53p ^ var8 * -498893803 ^ iuhb2mtg3d, 4)
                        ^ ejrkmeqlva53p
                );
            }

            String[] var9 = lbelqtpdr(new String(var7));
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

    protected float id_1776(float var1, float var2, float var3, float var4) {
        if (Float.isFinite(var3) && !(var3 <= 0.0F)) {
            float var5 = 1.0F - (float)Math.exp(-var4 * var3);
            return var1 + (var2 - var1) * var5;
        } else {
            return var2;
        }
    }
}
