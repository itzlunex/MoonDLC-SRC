package us.m0vy.moondlc.m0vyguard;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
    private static final int g5au5onpoylm = 232263524;
    private static final int ofsx1h9ily5w = 136072592;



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
                byte var6 = 3;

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

    private static CallSite ctozbwzoev(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ g5au5onpoylm ^ var1.hashCode()) + var5 + ofsx1h9ily5w + var8 ^ g5au5onpoylm, 16) + ofsx1h9ily5w
                );
            }

            String[] var9 = h7ib7xjrci(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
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
