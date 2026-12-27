package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Hit Color", category = ModuleCategory.id_2775, desc = "Changes the hurt color overlay when entities are hit")
public class HitColorModule extends ModuleBase {
    private static HitColorModule id_7449;
    private final Cls_208 id_9657 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                255.0F,
                70.0F,
                70.0F,
                255.0F
            )
        );
    private final Cls_366 id_1131 = new Cls_366(this, "Alpha")
        .id_0154(0.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(145.0F);
    private final Cls_366 id_9290 = new Cls_366(this, "Length")
        .id_0154(1.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_366 id_9658 = new Cls_366(this, "Fade")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_366 id_9659 = new Cls_366(this, "Brightness")
        .id_0154(0.25F)
        .id_0155(2.0F)
        .id_0156(0.05F)
        .id_0157(1.0F);
    private final Cls_214 id_2777 = new Cls_214(this, "Pulse").id_0305(false);
    private final Cls_366 id_5717 = new Cls_366(this, "Pulse Speed", this.id_2777::id_0179)
        .id_0154(0.2F)
        .id_0155(4.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    private final Map id_9660 = new WeakHashMap();
    private final Map id_6836 = new HashMap();
    private static final int id_5097 = -732089331;
    private static final int id_0193 = 524747992;

    public HitColorModule() {
        id_7449 = this;
    }

    @Override
    public void nc() {
        this.id_9660.clear();
        this.id_6836.clear();
    }

    private static String id_7833(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -2111384720 ^ var2 - var5) + id_0193, 15) ^ id_5097 + var5 * -879121059);
        }

        return new String(var4);
    }

    private static int id_8789(int var0, int var1, int var2) {
        return MathHelper.clamp(var0, var1, var2);
    }

    private static float id_7685(Cls_366 var0) {
        return var0.id_0175();
    }

    private float id_9662(LivingEntityRenderState var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            Integer var2 = var1 == null ? null : (Integer)this.id_9660.get(var1);
            id_3043 var3 = var2 == null ? null : (id_3043)this.id_6836.get(var2);
            if (var3 == null) {
                return 0.0F;
            } else {
                long var4 = System.currentTimeMillis() - var3.id_1037;
                long var6 = this.id_9663();
                if (var4 >= var6) {
                    this.id_6836.remove(var2);
                    return 0.0F;
                } else {
                    return MathHelper.clamp(1.0F - (float)var4 / (float)var6, 0.0F, 1.0F);
                }
            }
        }
    }

    public int id_9664(LivingEntityRenderState var1, int var2) {
        float var3 = this.id_9662(var1);
        Cls_349 var4 = this.id_9657.id_0337();
        float var5 = 1.0F - this.id_9658.id_0175() + this.id_9658.id_0175() * var3;
        if (id_1075(this.id_2777)) {
            float var6 = (float)(
                Math.sin(
                            System.nanoTime()
                                / 1.0E9
                                * id_7685(this.id_5717)
                                * 3.141592653589793
                                * 2.0
                        )
                        * 0.5
                    + 0.5
            );
            var5 *= 0.72F + var6 * Float.intBitsToFloat(id_9665(1364280496) ^ 867030691);
        }

        int var13 = MathHelper.clamp(Math.round(this.id_1131.id_0175() * var5), 0, 255);
        float var7 = Cls_330(this.id_9659);
        int var8 = id_8789(Math.round(var4.id_0349() * var7), 0, id_9666(2139095040, 9));
        int var9 = MathHelper.clamp(Math.round(var4.id_0325() * var7), 0, 255);
        int var10 = MathHelper.clamp(Math.round(var4.id_0352() * var7), 0, 255);
        return var13 << 24 | var8 << (16) | var9 << 8 | var10;
    }

    public void id_9667(LivingEntity var1, LivingEntityRenderState var2) {
        if (var1 != null && var2 != null) {
            int var3 = var1.getId();
            this.id_9660.put(var2, var3);
            id_3043 var4 = (id_3043)this.id_6836.get(var3);
            long var5 = System.currentTimeMillis();
            if (var1.hurtTime <= 0) {
                if (var4 != null && var5 - var4.id_1037 > this.id_9663()) {
                    this.id_6836.remove(var3);
                }
            } else {
                boolean var7 = var4 == null || var1.hurtTime > var4.id_4932 || var5 - var4.id_1037 > this.id_9663();
                long var8 = var7 ? var5 : var4.id_1037;
                this.id_6836.put(var3, new id_3043(var1.hurtTime, var8, var5));
            }
        }
    }

    private long id_9663() {
        if (!id_9668()) {
            id_8359();
        }

        return Math.max(
            50L, Math.round(id_9669(this.id_9290) * 50.0F)
        );
    }

    public boolean id_9670(LivingEntityRenderState var1, int var2) {
        return id_2374(this, var1) > 0.0F;
    }

    private static float id_2374(HitColorModule var0, LivingEntityRenderState var1) {
        return var0.id_9662(var1);
    }

    private static boolean id_1075(Cls_214 var0) {
        return var0.id_0179();
    }

    private static float id_9669(Cls_366 var0) {
        return var0.id_0175();
    }

    private static boolean id_9668() {
        return Cls_834.id_0021();
    }

    private static int id_9666(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_8359() {
        Cls_834.id_0022();
    }

    private static int id_9665(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] id_9671(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float Cls_330(Cls_366 var0) {
        return var0.id_0175();
    }

    public static HitColorModule id_9672() {
        return id_7449;
    }
}
