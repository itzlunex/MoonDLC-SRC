package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import org.joml.Vector2f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Arrows", category = ModuleCategory.Cls_213, desc = "Arrows pointing to players")
public class ArrowsModule extends ModuleBase {
    private static ArrowsModule id_1270;
    private final Cls_366 id_1271 = new Cls_366(this, "Radius")
        .id_0154(50.0F)
        .id_0155(160.0F)
        .id_0156(1.0F)
        .id_0157(70.0F);
    private final Cls_366 Cls_693 = new Cls_366(this, "Size")
        .id_0154(10.0F)
        .id_0155(34.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_214 id_1272 = new Cls_214(this, "Dynamic").id_0305(true);
    private final Cls_214 id_1273 = new Cls_214(this, "Name").id_0305(false);
    private final Cls_214 Cls_318 = new Cls_214(this, "Distance").id_0305(false);
    private final Cls_208 NoClipModule = new Cls_208(this, "Neutral color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_1209 = new Cls_208(this, "Friend color")
        .id_0303(
            new Cls_349(
                94.0F,
                255.0F,
                69.0F,
                255.0F
            )
        );
    private final Cls_208 id_1274 = new Cls_208(this, "Target color")
        .id_0303(
            new Cls_349(
                255.0F,
                82.0F,
                82.0F,
                255.0F
            )
        );
    private float UpwardPearlModule = this.id_1271.id_0175();
    private final Map<Object, Float> id_1275 = new HashMap<>();
    private static class_2960 id_1276 = Moondlc.id("textures/images/pointers/arrow_gps.png");
    private static class_2960 id_1277 = Moondlc.id("textures/images/pointers/triangle.png");
    private final Cls_255<Cls_021> id_1278 = this::id_1279;
    private static final int id_1280 = -1402892554;
    private static final int id_1281 = 1411271707;

    public ArrowsModule() {
        id_1270 = this;
    }

    private float id_1284(UUID var1, float var2) {
        float var3 = id_1285(this.id_1275.getOrDefault(var1, var2));
        float var4 = class_3532.method_15393(var2 - var3);
        float var5 = 0.08F;
        float var6 = var3 + var4 * var5;
        this.id_1275.put(var1, id_1286(var6));
        return var6;
    }

    public static ArrowsModule id_1287() {
        return id_1270;
    }

    private void id_1292(Cls_721 var1, class_1657 var2, double var3, double var5, Cls_349 var7) {
        int var8 = mc.method_22683().method_4486();
        int var9 = mc.method_22683().method_4502();
        class_4587 var10 = var1.method_51448();
        float var11 = var8 / 2.0F;
        float var12 = var9 / 2.0F;
        float var13 = class_3532.method_15393(this.Cls_225(new Vector2f((float)var3, (float)var5)) - mc.field_1724.method_36454());
        float var14 = this.id_1284(var2.method_5667(), var13);
        var10.method_22903();
        var10.method_46416(var11, var12, 0.0F);
        var10.method_22907(class_7833.field_40718.rotationDegrees(var14));
        var10.method_46416(-var11, -var12, 0.0F);
        boolean var15 = Moondlc.getInstance().getFriendManager().id_0177(var2.method_5477().getString());
        class_1309 var16 = Cls_052.id_1118();
        boolean var17 = var16 == var2;
        Cls_349 var18 = var15 ? this.id_1209.id_0337() : (var17 ? this.id_1274.id_0337() : var7);
        this.id_1293(var1, var11, var12 - this.UpwardPearlModule, this.Cls_693.id_0175(), var18, false);
        var10.method_22909();
        String var19 = this.id_1273.id_0179() ? var2.method_5477().getString() : "";
        String var20 = this.Cls_318.id_0179() ? String.format("%.1fm", mc.field_1724.method_5739(var2)) : "";
        if (!var19.isEmpty() || !var20.isEmpty()) {
            float var21 = (float)Math.toRadians(var14);
            float var22 = var11 + (float)Math.sin(var21) * (this.UpwardPearlModule + 14.0F);
            float var23 = var12 - (float)Math.cos(var21) * (this.UpwardPearlModule + 14.0F);
            if (!var19.isEmpty() && !var20.isEmpty()) {
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var19, var22, var23 - 5.5F, var18);
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var20, var22, var23 + 1.5F, var18);
            } else {
                String var24 = !var19.isEmpty() ? var19 : var20;
                var1.drawCenteredText(Cls_295.id_1294.id_1295(5.5F), var24, var22, var23 - 2.5F, var18);
            }
        }
    }

    private float Cls_225(Vector2f var1) {
        double var2 = 0.0;
        double var4 = 0.0;
        float var6 = 0.0F;

        if (mc.field_1724 != null) {
            var2 = var1.x - id_1296(mc.field_1724);
            var4 = var1.y - mc.field_1724.method_23321();
            var6 = (float)(-(Math.atan2(var2, var4) * 57.29577951308232));
        } else {
            var6 = 0.0F;
        }

        return var6;
    }

    private void id_1279(Cls_021 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            float var2 = this.id_1271.id_0175();
            if (this.id_1272.id_0179()) {
                if (mc.field_1755 != null) {
                    var2 += 110.0F;
                } else if (mc.field_1724.method_5624()) {
                    var2 += 30.0F;
                } else if (mc.field_1724.method_18798().method_37268() > 0.001) {
                    var2 += 15.0F;
                }
            }

            int var3 = mc.method_22683().method_4486();
            int var4 = mc.method_22683().method_4502();
            float var5 = Math.min(var3, var4) / 2.0F - this.Cls_693.id_0175() / 2.0F - 10.0F;
            var2 = Math.min(var2, var5);
            this.UpwardPearlModule = this.UpwardPearlModule + (var2 - this.UpwardPearlModule) * 0.1F;

            for (class_1657 var7 : mc.field_1687.method_18456()) {
                if (!var7.equals(mc.field_1724)) {
                    this.id_1292(var1.id_0821(), var7, var7.method_23317(), var7.method_23321(), this.NoClipModule.id_0337());
                }
            }
        }
    }

    public void id_1293(Cls_721 var1, float var2, float var3, float var4, Cls_349 var5, boolean var6) {
        float var7 = var4 + 8.0F;
        class_2960 var8 = var6 ? id_1277 : id_1276;
        Cls_097.id_1298(var1.method_51448(), var8, var2 - var7 / 2.0F, var3, var7, var7, var5);
    }

    private static float id_1285(Float var0) {
        return var0;
    }

    private static double id_1296(class_746 var0) {
        return var0.method_23317();
    }

    private static String id_1299(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1959881066 ^ var2 - var5) + id_1281, 9) ^ id_1280 + var5 * -956007245);
        }

        return new String(var4);
    }

    private static String[] id_1291(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Float id_1286(float var0) {
        return var0;
    }

    private static String[] ivabyl0y3z5eq(String var0) {
        return var0.split("\u0003\u0010", -1);
    }
}
