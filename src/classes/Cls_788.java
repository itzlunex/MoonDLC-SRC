package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_276;

public class Cls_788 extends class_276 implements Cls_412, Cls_079 {
    private boolean id_6108;
    private float id_10829 = 1.0F;
    private int id_8248 = -1;
    private int id_11262 = -1;
    private static final int hsj14j38c = -1609708633;
    private static final int wbpej53pl = -232627643;

    public Cls_788(boolean var1) {
        super(var1);
    }

    public Cls_788(int var1, int var2, boolean var3) {
        super(var3);
        this.method_1234(var1, var2);
    }



    public void setup() {
        this.setup(true);
    }

    public void setup(boolean var1) {
        this.resizeFramebuffer();
        if (var1) {
            this.method_1230();
        }

        this.method_1235(false);
    }

    public void stop() {
        this.method_1240();
        mc.method_1522().method_1235(true);
    }

    public void method_58226(int var1) {
        super.method_58226(this.id_6108 ? 9729 : var1);
    }

    private boolean needsNewFramebuffer() {
        return this.field_1482 != this.targetWidth() || this.field_1481 != this.targetHeight();
    }

    public Cls_788 setLinear() {
        this.id_6108 = true;
        RenderSystem.recordRenderCall(this::deobf_lambda_setLinear_0);
        return this;
    }

    private static CallSite xx0b26ckh0(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ hsj14j38c ^ var1.hashCode() ^ var5 + wbpej53pl + var8 * 1809981899) + hsj14j38c) ^ wbpej53pl
                );
            }

            String[] var9 = up0vtjn52i(new String(var7));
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

    private static String[] up0vtjn52i(String var0) {
        return var0.split("\u0001\u0010", -1);
    }

    private int targetHeight() {
        int var1 = this.id_11262 > 0 ? this.id_11262 : Cls_182.method_4502();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void deobf_lambda_setLinear_0() {
        if (this.method_30277() > 0) {
            this.method_58226(9729);
        }
    }

    public Cls_788 setDownscale(float var1) {
        this.id_10829 = Math.max(0.1F, Math.min(1.0F, var1));
        return this;
    }

    private int targetWidth() {
        int var1 = this.id_8248 > 0 ? this.id_8248 : Cls_182.method_4486();
        return Math.max((int)Math.floor(var1 * this.id_10829), 1);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            int var1 = this.targetWidth();
            int var2 = this.targetHeight();
            this.method_1231(var1, var2);
        }
    }

    public Cls_788 setFixedSize(int var1, int var2) {
        this.id_8248 = Math.max(var1, 1);
        this.id_11262 = Math.max(var2, 1);
        return this;
    }
}
