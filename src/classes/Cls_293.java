package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_293.class_5596;

public class Cls_293 implements Cls_595, Cls_144 {
    public static Supplier id_5504;
    public static Supplier id_5505;
    private long id_5506 = 0L;
    private static Cls_826 id_5507;
    private static Cls_826 id_5508;
    private float id_4395 = 1.0F;
    private float id_5509 = 0.5F;

    public void id_5511() {
        id_5507 = new Cls_826(class_2960.method_60655("moondlc", "kawase_down/data"));
        id_5508 = new Cls_826(class_2960.method_60655("moondlc", "kawase_up/data"));
    }

    public void id_5512(float var1) {
        this.id_4395 = var1;
    }

    private static Cls_788 Cls_190() {
        return new Cls_788(false).setLinear();
    }

    public void id_2619(float var1) {
        this.id_5509 = var1;
    }

    private void id_5513(float var1, float var2, float var3, float var4) {
        byte var5 = -1;
        class_287 var6 = RenderSystem.renderThreadTesselator().method_60827(class_5596.field_27382, class_290.field_1575);
        var6.method_22912(var1, var2, 0.0F).method_22913(0.0F, 1.0F).method_39415(var5);
        var6.method_22912(var1, var2 + var4, 0.0F).method_22913(0.0F, 0.0F).method_39415(var5);
        var6.method_22912(var1 + var3, var2 + var4, 0.0F).method_22913(1.0F, 0.0F).method_39415(var5);
        var6.method_22912(var1 + var3, var2, 0.0F).method_22913(1.0F, 1.0F).method_39415(var5);
        class_286.method_43433(var6.method_60800());
    }

    public static int id_5514() {
        return ((Cls_788)id_5505.get()).method_30277();
    }

    private static Cls_788 id_5510() {
        return new Cls_788(false).setLinear();
    }

    private static String[] h7ib7xjrci(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5515() {
        if (id_5507 == null || id_5508 == null || id_5504 == null || id_5505 == null || id_5507.id_2891("Offset") == null) {
            return;
        }
        if (id_5507 != null && id_5508 != null) {
            long var1 = System.currentTimeMillis();
            if (var1 - this.id_5506 > 25L) {
                this.id_5506 = var1;
                this.id_4395 = 1.0F;
                Cls_788 var3 = (Cls_788)id_5504.get();
                Cls_788 var4 = (Cls_788)id_5505.get();
                var3.setDownscale(this.id_5509).setLinear();
                var4.setDownscale(this.id_5509).setLinear();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                id_5507.id_2890();
                id_5507.id_5516(this.id_4395, mc.method_1522().field_1482, mc.method_1522().field_1481);
                var3.setup();
                mc.method_1522().method_35610();
                RenderSystem.setShaderTexture(0, mc.method_1522().method_30277());
                this.id_5513(0.0F, 0.0F, id_2837.method_4486(), id_2837.method_4502());
                var3.stop();
                Cls_788[] var5 = new Cls_788[]{var3, var4};

                for (int var7 = 1; var7 < 3; var7++) {
                    int var8 = var7 % 2;
                    var5[var8].setup();
                    var5[(var8 + 1) % 2].method_35610();
                    RenderSystem.setShaderTexture(0, var5[(var8 + 1) % 2].method_30277());
                    id_5507.id_5516(this.id_4395, var5[(var8 + 1) % 2].field_1482, var5[(var8 + 1) % 2].field_1481);
                    this.id_5513(0.0F, 0.0F, id_2837.method_4486(), id_2837.method_4502());
                    var5[(var8 + 1) % 2].method_1242();
                    var5[var8].stop();
                }

                id_5508.id_2890();

                for (int var9 = 0; var9 < 3; var9++) {
                    int var10 = var9 % 2;
                    var5[(var10 + 1) % 2].setup();
                    var5[var10].method_35610();
                    RenderSystem.setShaderTexture(0, var5[var10].method_30277());
                    id_5508.id_5516(this.id_4395, var5[var10].field_1482, var5[var10].field_1481);
                    this.id_5513(0.0F, 0.0F, id_2837.method_4486(), id_2837.method_4502());
                    var5[var10].method_1242();
                    var5[var10].stop();
                }

                mc.method_1522().method_1242();
                mc.method_1522().method_1235(true);
                RenderSystem.setShaderTexture(0, 0);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
            }
        }
    }
}
