package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Objects;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4597.class_4598;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_108 extends class_332 implements Cls_466 {
    private final class_332 id_2225;
    private static final int yuhb7v97u = 244914406;
    private static final int vtv6fd3ifc = -1665125644;

    public Cls_108(class_4598 var1) {
        super(mc, var1);
        this.id_2225 = this;
    }

    public Cls_108(class_332 var1) {
        super(mc, ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_2225 = var1;
    }

    public static Cls_108 of(class_332 var0) {
        return new Cls_108(var0);
    }

    public void method_44379(int var1, int var2, int var3, int var4) {
        if (this.id_2225 != this && this.id_2225 != null) {
            this.id_2225.method_44379(var1, var2, var3, var4);
        } else {
            super.method_44379(var1, var2, var3, var4);
        }
    }

    public void method_44380() {
        if (this.id_2225 != this && this.id_2225 != null) {
            this.id_2225.method_44380();
        } else {
            super.method_44380();
        }
    }

    public void drawText(id_2226 var1, String var2, float var3, float var4, Cls_259 var5) {
        id_2227.id_2228(var1.id_2229(), var2, var1.id_2230(), var5.id_2231(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, String var2, float var3, float var4, Cls_168 var5) {
        id_2227.id_2232(var1.id_2229(), var2, var1.id_2230(), var5, this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, class_2561 var2, float var3, float var4) {
        id_2227.id_2233(var1.id_2229(), var2, var1.id_2230(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void drawText(id_2226 var1, class_2561 var2, float var3, float var4, float var5) {
        id_2227.id_2234(var1.id_2229(), var2, var1.id_2230(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F, (int)var5);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        Cls_358.id_2235(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_549 var5, Cls_259 var6) {
        Cls_358.id_2236(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_549 var5, Cls_168 var6) {
        Cls_358.id_2237(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_259 var5) {
        Cls_358.id_2238(this.method_51448(), var1, var2, var3, var4, var5);
    }

    public int drawTextWithBackground(class_327 var1, class_2561 var2, int var3, int var4, int var5, Cls_549 var6, Cls_259 var7, Cls_259 var8) {
        int var9 = var3 - 3;
        int var10 = var4 - 2;
        int var11 = var5 + 6;
        Objects.requireNonNull(var1);
        this.drawRoundedRect(var9, var10, var11, 13.0F, var6, var8);
        return this.method_51439(var1, var2, var3, var4, var7.id_2231(), true);
    }

    public void drawSprite(Cls_565 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        Cls_358.id_2239(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedCorner(float var1, float var2, float var3, float var4, float var5, float var6, Cls_259 var7, Cls_549 var8) {
        var3 = Math.round(var3);
        var4 = Math.round(var4);
        this.method_44379((int)Math.ceil(var1 - 10.0F), (int)(var2 - 10.0F), (int)(var1 + var6), (int)(var2 + var6));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.method_44380();
        this.method_44379((int)(var1 + var3 - var6), (int)(var2 - 10.0F), (int)(var1 + var3 + 10.0F), (int)(var2 + var6));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.method_44380();
        this.method_44379((int)(var1 - 10.0F), (int)(var2 + var4 - var6), (int)(var1 + var6), (int)(var2 + var4 + 10.0F));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.method_44380();
        this.method_44379((int)(var1 + var3 - var6), (int)(var2 + var4 - var6), (int)(var1 + var3 + 10.0F), (int)(var2 + var4 + 10.0F));
        this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
        this.method_44380();
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_549 var6, Cls_259 var7) {
        Cls_358.id_2240(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_259 var6) {
        Cls_358.id_2241(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void pushMatrix() {
        this.method_51448().method_22903();
    }

    public void popMatrix() {
        this.method_51448().method_22909();
    }

    private static String[] ube7tkxcp(String var0) {
        return var0.split("\u0005\u0014", -1);
    }

    private static CallSite x537znpdon6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ yuhb7v97u ^ var1.hashCode() ^ var5 + vtv6fd3ifc ^ var8 * 1062844937 ^ yuhb7v97u, 11) ^ vtv6fd3ifc
                );
            }

            String[] var9 = ube7tkxcp(new String(var7));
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
