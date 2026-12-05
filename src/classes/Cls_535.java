package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_279;
import net.minecraft.class_283;
import net.minecraft.class_284;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_5944;
import net.minecraft.class_757;
import net.minecraft.class_9922;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.PostEffectProcessorAccessor;
import us.movy.moondlc.mixin.accessors.ShaderProgramAccessor;

public final class Cls_535 implements Cls_412 {
    private static Cls_535 INSTANCE = new Cls_535();
    private static class_2960 id_8648;
    private static final int Cls_306 = 4;
    private static final int id_4608 = 96;
    private static final float id_1360 = 1.5F;
    private static final long Cls_506 = 10000000000L;
    private static Set<String> id_8649 = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Matrix4f id_0183 = new Matrix4f();
    private final Matrix4f id_8650 = new Matrix4f();
    private final Vector3f id_8251 = new Vector3f();
    private final Matrix4f id_8651 = new Matrix4f();
    private final Matrix4f id_3958 = new Matrix4f();
    private final Vector3f id_8652 = new Vector3f();
    private class_279 Cls_275;
    private Map id_3825 = Map.of();
    private class_9922 id_5369;
    private long id_4378;
    private long id_8653 = -9223372036854775808L;
    private float Cls_586;
    private boolean id_4322;
    private static final int h0zgsusct3l4 = 1819856803;
    private static final int lny48xu4yyux5 = 1429162467;

    private Cls_535() {
    }



    private void id_2100(String var1, float var2) {
        class_284 var3 = (class_284)this.id_3825.get(var1);
        if (var3 != null) {
            var3.method_1251(var2);
        }
    }

    private class_279 id_8654(class_310 var1) {
        if (this.Cls_275 != null) {
            return this.Cls_275;
        }

        try {
            class_279 var2 = var1.method_62887().method_62941(id_8648, class_9960.field_53902);
            if (var2 == null) {
                this.id_8655("load", null);
                return null;
            } else {
                Map var3 = this.id_8656(var2);
                if (!var3.keySet().containsAll(id_8649)) {
                    Moondlc.id_0872.error("Motion Blur post effect loaded without all required uniforms: {}", id_8649);
                    return null;
                } else {
                    this.Cls_275 = var2;
                    this.id_3825 = Map.copyOf(var3);
                    return this.Cls_275;
                }
            }
        } catch (Exception var4) {
            this.id_8655("load", var4);
            return null;
        }
    }

    public void id_7692(class_9922 var1, Matrix4f var2, Matrix4f var3, class_4184 var4, class_757 var5) {
        MotionBlurModule var6 = MotionBlurModule.id_5303();
        if (var6 != null && var6.id_0007()) {
            this.id_5369 = var1;
            this.id_8651.set(var2);
            this.id_3958.set(var3);
            id_2956(this.id_8652, var4);
        } else {
            this.id_8657();
        }
    }

    private void id_8371() {
        long var1 = System.nanoTime();
        if (this.id_4378 != 0L) {
            float var3 = (float)(var1 - this.id_4378) / 1.0E9F;
            this.Cls_586 = var3 > 0.0F && var3 < 1.0F ? 1.0F / var3 : 0.0F;
        }

        this.id_4378 = var1;
    }

    private void id_0541(String var1, int var2) {
        class_284 var3 = (class_284)this.id_3825.get(var1);
        if (var3 != null) {
            var3.method_35649(var2);
        }
    }

    private static void id_2956(Vector3f var0, class_4184 var1) {
        if (var1 != null && var1.method_19326() != null) {
            var0.set(
                (float)(var1.method_19326().field_1352 % 30000.0),
                (float)(var1.method_19326().field_1351 % 30000.0),
                (float)(var1.method_19326().field_1350 % 30000.0)
            );
        } else {
            var0.zero();
        }
    }

    private void id_7534(String var1, float var2, float var3) {
        class_284 var4 = (class_284)this.id_3825.get(var1);
        if (var4 != null) {
            var4.method_1255(var2, var3);
        }
    }

    private static CallSite dohtwptbkisj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ h0zgsusct3l4 ^ var1.hashCode() ^ var5 + lny48xu4yyux5 + var8 * 855192519) + h0zgsusct3l4)
                        ^ lny48xu4yyux5
                );
            }

            String[] var9 = zrtgdd0gzb(new String(var7));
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

    private void ClickEffectModule(MotionBlurModule var1) {
        class_310 var2 = class_310.method_1551();
        if (var2 != null && var2.field_1687 != null && var2.field_1724 != null && this.id_5369 != null) {
            if (var2.field_1690.method_31044().method_31034() || var1.id_5302().id_0179()) {
                float var3 = var1.id_5305().id_0175();
                if (!(var3 <= 0.0F)) {
                    int var4 = var2.method_22683().method_4489();
                    int var5 = var2.method_22683().method_4506();
                    if (var4 > 0 && var5 > 0) {
                        class_279 var6 = this.id_8654(var2);
                        if (var6 != null) {
                            this.id_8371();
                            float var7 = this.id_8658(var1, var3);
                            int var8 = Math.clamp((int)var1.id_0311().id_0175(), 4, 96);
                            Matrix4f var9 = new Matrix4f(this.id_3958).invert();
                            Matrix4f var10 = new Matrix4f(this.id_8651).invert();
                            this.id_8659("mvInverse", var10);
                            this.id_8659("projInverse", var9);
                            this.id_8659("prevModelView", this.id_0183);
                            this.id_8659("prevProjection", this.id_8650);
                            this.id_7534("view_res", var4, var5);
                            this.id_8660("cameraPos", this.id_8652.x, this.id_8652.y, this.id_8652.z);
                            this.id_8660("prevCameraPos", this.id_8251.x, this.id_8251.y, this.id_8251.z);
                            this.id_2100("BlendFactor", var7);
                            this.id_0541("motionBlurSamples", var8);
                            this.id_0541("blurAlgorithm", var1.id_5314());
                            this.id_0541("useDepth", var1.id_5307().id_0179() ? 1 : 0);

                            try {
                                var6.method_1258(var2.method_1522(), this.id_5369);
                            } catch (RuntimeException var12) {
                                this.id_5301();
                                this.id_8655("render", var12);
                            }
                        }
                    }
                }
            }
        }
    }

    public void id_5301() {
        this.Cls_275 = null;
        this.id_3825 = Map.of();
        this.id_8657();
    }

    public static Cls_535 id_5300() {
        return INSTANCE;
    }

    public void id_8661(class_9922 var1, Matrix4f var2, Matrix4f var3, class_4184 var4, class_757 var5) {
        MotionBlurModule var6 = MotionBlurModule.id_5303();
        if (var6 != null && var6.id_0007()) {
            this.id_5369 = var1;
            if (!this.id_4322) {
                this.id_8662(var2, var3, var4);
                this.id_4322 = true;
            } else {
                this.ClickEffectModule(var6);
                this.id_8662(var2, var3, var4);
            }
        } else {
            this.id_8657();
        }
    }

    private float id_8658(MotionBlurModule var1, float var2) {
        if (!var1.id_5306().id_0179()) {
            return var2;
        }

        id_5868.id_7991();
        int var3 = Math.max(1, id_5868.id_8663());
        float var4 = Math.clamp(this.Cls_586 / var3, 1.0F, 1.5F);
        return var2 * var4;
    }

    private void id_8657() {
        this.id_4322 = false;
        this.id_4378 = 0L;
        this.Cls_586 = 0.0F;
    }

    private void id_8660(String var1, float var2, float var3, float var4) {
        class_284 var5 = (class_284)this.id_3825.get(var1);
        if (var5 != null) {
            var5.method_1249(var2, var3, var4);
        }
    }

    private static String[] zrtgdd0gzb(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private Map id_8656(class_279 var1) {
        HashMap var2 = new HashMap(id_8649.size());

        for (class_283 var4 : ((PostEffectProcessorAccessor)var1).getPasses()) {
            class_5944 var5 = var4.method_62922();
            Map var6 = ((ShaderProgramAccessor)var5).getUniformsByName();

            for (String var8 : id_8649) {
                class_284 var9 = (class_284)var6.get(var8);
                if (var9 != null) {
                    var2.putIfAbsent(var8, var9);
                }
            }
        }

        return var2;
    }

    private void id_8655(String var1, Exception var2) {
        long var3 = System.nanoTime();
        if (var3 - this.id_8653 >= 10000000000L) {
            this.id_8653 = var3;
            if (var2 == null) {
                Moondlc.id_0872.error("Motion Blur post effect could not {} because the shader pipeline returned no processor.", var1);
            } else {
                Moondlc.id_0872.error("Motion Blur post effect failed to {}. It will retry safely.", var1, var2);
            }
        }
    }

    private void id_8662(Matrix4f var1, Matrix4f var2, class_4184 var3) {
        this.id_0183.set(var1);
        this.id_8650.set(var2);
        id_2956(this.id_8251, var3);
    }

    private void id_8659(String var1, Matrix4f var2) {
        class_284 var3 = (class_284)this.id_3825.get(var1);
        if (var3 != null) {
            var3.method_1250(var2);
        }
    }
}
