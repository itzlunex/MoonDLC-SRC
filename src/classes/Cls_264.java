package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_276;

public class Cls_264 extends class_276 implements Cls_172 {
    private boolean id_5240;
    private static final int xbmbc9n9 = -1857407078;
    private static final int s59lqu294bz = -1838270309;

    public Cls_264(boolean var1) {
        super(var1);
    }

    public Cls_264(int var1, int var2, boolean var3) {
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
        super.method_58226(this.id_5240 ? 9729 : var1);
    }

    private static CallSite bazzlmlsi4aamb(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ xbmbc9n9 ^ var1.hashCode() ^ var5 + s59lqu294bz ^ var8 * 297839305 ^ xbmbc9n9, 17) ^ s59lqu294bz
                );
            }

            String[] var9 = e6q65mprp1e(new String(var7));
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

    private static String[] e6q65mprp1e(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private boolean needsNewFramebuffer() {
        return this.field_1482 != id_3124.method_4480() || this.field_1481 != id_3124.method_4507();
    }

    public Cls_264 setLinear() {
        this.id_5240 = true;
        RenderSystem.recordRenderCall(this::deobf_lambda_setLinear_0);
        return this;
    }

    private void deobf_lambda_setLinear_0() {
        this.method_58226(9729);
    }

    private void resizeFramebuffer() {
        if (this.needsNewFramebuffer()) {
            this.method_1231(Math.max(id_3124.method_4480(), 1), Math.max(id_3124.method_4507(), 1));
        }
    }
}
