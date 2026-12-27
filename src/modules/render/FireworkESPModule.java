package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_332;
import org.joml.Vector2f;

@ModuleInfo(name = "Firework ESP", category = ModuleCategory.Cls_213, desc = "Shows indicators where fireworks were launched")
public class FireworkESPModule extends ModuleBase {
    private static FireworkESPModule id_5085;
    private final Cls_366 id_1708 = new Cls_366(this, "Fade Time (ms)")
        .id_0154(500.0F)
        .id_0155(5000.0F)
        .id_0156(100.0F)
        .id_0157(1400.0F);
    private final Map<Integer, Cls_558> id_3098 = new ConcurrentHashMap<>();
    private final Cls_255<Cls_657> id_5091 = this::Cls_023;
    private final Cls_255<Cls_021> id_5092 = this::id_5093;
    private static final int id_0007 = -560385190;
    private static final int id_5094 = -348033659;

    public FireworkESPModule() {
        id_5085 = this;
    }

    @Override
    public void nt() {
        this.id_3098.clear();
    }

    @Override
    public void nc() {
        this.id_3098.clear();
    }

    private static int id_0319(Color var0) {
        return var0.getRed();
    }

    private void CrossHairModule(class_332 var1, class_1799 var2, float var3, float var4, float var5, float var6) {
        var1.method_51448().method_22903();
        var1.method_51448().method_46416(var3, var4, 0.0F);
        var1.method_51448().method_22905(var5, var5, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.max(0.0F, Math.min(1.0F, var6)));

        try {
            var1.method_51427(var2, 0, 0);
        } catch (Exception var8) {
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        var1.method_51448().method_22909();
    }

    private int Cls_246(float var1, int var2) {
        return Math.max(0, Math.min(var2, Math.round(var2 * var1)));
    }

    private static String[] gm1qf0fpedvtv(String var0) {
        return var0.split("\u0004\u001a", -1);
    }

    private void Cls_023(Cls_657 var1) {
        if (mc.field_1724 != null) {
            if (mc.field_1687 != null) {
                this.id_3871();
                return;
            }
        }
    }

    private void id_5093(Cls_021 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_5098(var1.id_0821(), var1.Cls_077());
        }
    }

    private void id_5099(class_332 var1, Cls_558 var2, float var3, float var4, float var5) {
        int var6 = this.Cls_246(var5, 255);
        float var7 = Cls_121.id_1879.id_1795("Firework", 7.1F);
        float var8 = 19.3F + var7;
        float var9 = var3 - var8 / 2.0F;
        float var10 = var4 - 12.0F - 6.0F;
        Color var11 = new Color(0, 0, 0, this.Cls_246(var5, 100));
        Color var12 = this.id_5100(Cls_217.id_1880(), var6);
        Cls_097.id_1970(var1.method_51448(), var9, var10, var8, 12.0F, Cls_691.all(1.7F), Cls_349.id_1261(var11.getRGB()));
        float var13 = var9 + 4.0F;
        float var14 = var10 + 1.5999999F;
        this.CrossHairModule(var1, this.id_5101(var2), var13, var14, 0.55F, var5);
        Cls_121.id_1879.id_1789(var1.method_51448(), "Firework", var13 + 8.8F + 2.5F, var10 + 2.1F, 7.1F, var12, 0.0F);
    }

    private static boolean id_5102(long var0, long var2, Entry<Integer, Cls_558> var4) {
        return var0 - ((Cls_558)var4.getValue()).id_0845 > var2;
    }

    private void id_5098(class_332 var1, float var2) {
        long var3 = System.currentTimeMillis();
        long var5 = (long)this.id_1708.id_1840();
        int var7 = 0;

        for (Entry<Integer, Cls_558> var9 : this.id_3098.entrySet()) {
            if (var7 >= 15) {
                break;
            }

            Cls_558 var10 = (Cls_558)var9.getValue();
            long var11 = var3 - var10.id_0845;
            if (var11 <= var5) {
                Vector2f var13 = Cls_047.id_1063(new class_243(var10.id_4507, var10.Cls_522, var10.id_5103));
                if (var13.x != 3.4028235E38F && var13.y != 3.4028235E38F) {
                    float var14 = 1.0F - (float)var11 / (float)var5;
                    this.id_5099(var1, var10, var13.x, var13.y, var14);
                    var7++;
                }
            }
        }
    }

    private void id_3871() {
        long var1 = System.currentTimeMillis();
        long var3 = (long)this.id_1708.id_1840();
        this.id_3098.entrySet().removeIf(var4 -> id_5102(var1, var3, var4));
        if (this.id_3098.size() < 15) {
            for (class_1297 var6 : mc.field_1687.method_18112()) {
                if (var6 instanceof class_1671 var7 && !this.id_3098.containsKey(var7.method_5628())) {
                    this.id_3098.put(var7.method_5628(), new Cls_558(var7.method_23317(), var7.method_23318(), var7.method_23321(), var1, var7.method_7495()));
                    if (this.id_3098.size() >= 15) {
                        break;
                    }
                }
            }
        }
    }

    private Color id_5100(Color var1, int var2) {
        Color var3 = null;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var3 = new Color(id_0319(var1), id_5104(var1), id_5105(var1), id_5106(0, id_5107(255, var2)));
        return var3;
    }

    private class_1799 id_5101(Cls_558 var1) {
        class_1799 var2 = null;

        block1: {
            if (var1.id_5108 != null) {
                if (!id_5109(var1.id_5108)) {
                    var2 = var1.id_5108;
                    break block1;
                }
            }

            var2 = new class_1799(class_1802.field_8639);
        }

        return var2;
    }

    public static FireworkESPModule id_5110() {
        return id_5085;
    }

    private static int id_5104(Color var0) {
        return var0.getGreen();
    }

    private static int id_5105(Color var0) {
        return var0.getBlue();
    }

    private static int id_5107(int var0, int var1) {
        return Math.min(var0, var1);
    }

    private static int id_5106(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static String id_5111(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 172324315 ^ var2 ^ var5 * 418186703 ^ id_0007, 26) ^ id_5094);
        }

        return new String(var4);
    }

    private static boolean id_5109(class_1799 var0) {
        return var0.method_7960();
    }
}
