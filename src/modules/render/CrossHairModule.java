package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.util.math.MatrixStack;

@ModuleInfo(name = "CrossHair", category = ModuleCategory.Cls_213, desc = "Custom crosshair with dynamic hit animation")
public class CrossHairModule extends ModuleBase {
    private final Cls_366 id_1247 = new Cls_366(this, "Size on hit")
        .id_0154(0.0F)
        .id_0155(20.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_366 id_1248 = new Cls_366(this, "Affinity").id_0154(0.0F).id_0155(5.0F).id_0156(1.0F).id_0157(2.0F);
    private final Cls_366 id_1249 = new Cls_366(this, "Line height")
        .id_0154(2.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_366 id_1250 = new Cls_366(this, "Line thickness").id_0154(2.0F).id_0155(4.0F).id_0156(1.0F).id_0157(2.0F);
    private float id_1251 = 0.0F;
    private final Cls_255<Cls_021> id_1252 = this::Cls_031;
    private static final int id_1253 = 879144707;
    private static final int id_1254 = 1089356322;

    private void id_1257(MatrixStack var1, float var2) {
        if (!mc.options.hudHidden) {
            this.id_1251 = this.id_1258(2.0F, this.id_1251, mc.crosshairTarget instanceof EntityHitResult ? 5.0F : 1.0F);
            Color var3 = Color.WHITE;
            int var4 = this.id_1259(var3.getRGB(), this.id_1251);
            int var5 = Color.BLACK.getRGB();
            float var6 = mc.getWindow().getScaledWidth() / 2.0F;
            float var7 = mc.getWindow().getScaledHeight() / 2.0F;
            float var8 = mc.player != null ? this.id_1247.id_0175() - this.id_1247.id_0175() * mc.player.getAttackCooldownProgress(var2) : 0.0F;
            float var9 = this.id_1249.id_0175();
            float var10 = this.id_1250.id_0175();
            float var11 = var10 / 2.0F;
            float var12 = this.id_1248.id_0175() + var8;
            this.id_1260(var1, var6, var7, var9, var10, 1.0F, var12, var11, Cls_349.id_1261(var5));
            this.id_1260(var1, var6, var7, var9, var10, 0.0F, var12, var11, Cls_349.id_1261(var4));
        }
    }

    private static String[] ykbwyd8tu86tv(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void Cls_031(Cls_021 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_1257(var1.id_0821().getMatrices(), var1.Cls_077());
    }

    private int id_1259(int var1, float var2) {
        Color var3 = new Color(var1);
        int var4 = Math.min(255, id_1265(0, (int)(var3.getRed() * var2)));
        int var5 = id_1266(255, id_1267(0, (int)(var3.getGreen() / var2)));
        int var6 = Math.min(255, Math.max(0, (int)(var3.getBlue() / var2)));
        return new Color(var4, var5, var6, var3.getAlpha()).getRGB();
    }

    private void id_1260(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Cls_349 var9) {
        Cls_097.id_1268(var1, var2 - var8 - var6 / 2.0F, var3 - var4 - var7 - var6 / 2.0F, var5 + var6, var4 + var6, var9);
        Cls_097.id_1268(var1, var2 - var8 - var6 / 2.0F, var3 + var7 - var6 / 2.0F, var5 + var6, var4 + var6, var9);
        Cls_097.id_1268(var1, var2 - var4 - var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, var4 + var6, var5 + var6, var9);
        Cls_097.id_1268(var1, var2 + var7 - var6 / 2.0F, var3 - var8 - var6 / 2.0F, var4 + var6, var5 + var6, var9);
    }

    private float id_1258(float var1, float var2, float var3) {
        float var4 = 0.0F;
        float var5 = 0.0F;

        var4 = var3 - var2;
        if (Math.abs(var4) < 0.05F) {
            var5 = var3;
        } else {
            var5 = var2 + var4 * (var1 * 0.1F);
        }

        return var5;
    }

    private static String id_1269(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -841399198) + var5 ^ id_1253, 25) ^ var2 + id_1254);
        }

        return new String(var4);
    }

    private static int id_1265(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static int id_1267(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static int id_1266(int var0, int var1) {
        return Math.min(var0, var1);
    }
}
