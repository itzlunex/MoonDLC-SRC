package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.text.Text;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public final class Cls_701 {
    private final String id_3220;
    private final AbstractTexture id_8256;
    private final Cls_626 id_0995;
    private final Cls_271 id_0255;
    private final Map id_10383;
    private final Map id_10384;
    private final ConcurrentHashMap id_2953 = new ConcurrentHashMap();

    public String getName() {
        return this.id_3220;
    }

    public static Cls_701 fallback(String name) {
        return new Cls_701(name, null, new Cls_626(), null, new java.util.HashMap<>(), new java.util.HashMap<>());
    }

    public Cls_701(String var1, AbstractTexture var2, Cls_626 var3, Cls_271 var4, Map var5, Map var6) {
        this.id_3220 = var1;
        this.id_8256 = var2;
        this.id_0995 = var3;
        this.id_0255 = var4;
        this.id_10383 = var5;
        this.id_10384 = var6;
    }

    public float id_2008(String var1, float var2) {
        var1 = var1.replace("і", "i").replace("І", "I");
        boolean var3 = false;
        long var4 = id_2333(var1, var2, var3);
        Float var6 = (Float)this.id_2953.get(var4);
        if (var6 != null) {
            return var6;
        }

        float var7 = this.id_10385(var1, var2);
        this.id_2953.put(var4, var7);
        return var7;
    }

    public Cls_271 id_7096() {
        return this.id_0255;
    }

    public int id_6618() {
        return this.id_8256 != null ? this.id_8256.getGlId() : 0;
    }

    public void id_7583(Matrix4f var1, VertexConsumer var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
        if (this.id_8256 == null) {
            return;
        }
        int var11 = -1;
        boolean var12 = false;

        for (int var13 = 0; var13 < var3.length(); var13++) {
            char var14 = var3.charAt(var13);
            if (var12) {
                var12 = false;
            } else if (var14 == 167) {
                var12 = true;
            } else {
                Cls_585 var15 = (Cls_585)this.id_10383.get(Integer.valueOf(var14));
                if (var15 != null) {
                    Map<Integer, Float> var16 = (Map<Integer, Float>)this.id_10384.get(var11);
                    if (var16 != null) {
                        var7 += var16.getOrDefault(Integer.valueOf(var14), 0.0F) * var4;
                    }

                    var7 += var15.id_9303(var1, var2, var4, var7, var8, var9, var10) + var5 + var6;
                    var11 = var14;
                }
            }
        }
    }

    public Cls_099 id_9859(float var1) {
        return new Cls_099(this, var1);
    }

    public static Cls_319 id_5753() {
        return new Cls_319();
    }

    public float id_10385(String var1, float var2) {
        if (this.id_8256 == null) {
            return us.movy.moondlc.RenderFallback.textWidth(var1, var2);
        }
        var1 = var1.replace("і", "i").replace("І", "I");
        int var3 = -1;
        float var4 = 0.0F;
        boolean var5 = false;

        for (int var6 = 0; var6 < var1.length(); var6++) {
            char var7 = var1.charAt(var6);
            if (var5) {
                var5 = false;
            } else if (var7 == 167) {
                var5 = true;
            } else {
                Cls_585 var8 = (Cls_585)this.id_10383.get(Integer.valueOf(var7));
                if (var8 != null) {
                    Map<Integer, Float> var9 = (Map<Integer, Float>)this.id_10384.get(var3);
                    if (var9 != null) {
                        var4 += var9.getOrDefault(Integer.valueOf(var7), 0.0F) * var2;
                    }

                    var4 += var8.id_9302(var2) + 0.25F;
                    var3 = var7;
                }
            }
        }

        return var4;
    }

    private static long id_2333(String var0, float var1, boolean var2) {
        int var3 = var0.hashCode();
        return var3 & 4294967295L ^ (long)Float.floatToIntBits(var1) << 32 ^ (var2 ? -7046029254386353131L : 0L);
    }

    public void id_10386() {
        this.id_2953.clear();
    }

    public float id_2009(Text var1, float var2) {
        return this.id_2008(var1.getString(), var2);
    }

    public Cls_626 id_9342() {
        return this.id_0995;
    }
}
