package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_10142;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "Block ESP", category = ModuleCategory.Cls_213, desc = "Highlights selected blocks in the world")
public class BlockESPModule extends ModuleBase {
    private final Cls_208 id_1137 = new Cls_208(this, "Color")
        .id_0303(new Cls_349(255.0F, 0.0F, 0.0F, 200.0F));
    private final Cls_366 id_1138 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(128.0F)
        .id_0156(1.0F)
        .id_0157(32.0F);
    private final Cls_214 id_1139 = new Cls_214(this, "Notify").id_0305(false);
    private final Cls_682 id_1140 = new Cls_682(this, "Blocks").id_1085("minecraft:diamond_ore,minecraft:ancient_debris");
    private final Map<class_2338, Object> id_1141 = new ConcurrentHashMap<>();
    private final Set id_1142 = new HashSet();
    private long id_1143;
    private int id_1144;
    private boolean id_1145 = false;
    private final Cls_255<Cls_657> id_1146 = this::id_1147;
    private static final int id_1148 = -854362124;
    private static final int id_1149 = 2057144918;

    @Override
    public void nt() {
        this.id_1141.clear();
        this.id_1142.clear();
        this.id_1143 = 0L;
        this.id_1144 = 0;
    }

    @Override
    public void nc() {
        this.id_1141.clear();
        this.id_1142.clear();
    }

    private void id_1154(class_4587 var1, class_238 var2, Cls_349 var3) {
        Matrix4f var4 = var1.method_23760().method_23761();
        float var5 = var3.id_0349() / 255.0F;
        float var6 = var3.id_0325() / 255.0F;
        float var7 = var3.id_0352() / 255.0F;
        float var8 = var3.id_0326() / 255.0F;
        class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        this.Cls_529(
            var9,
            var4,
            var2.field_1323,
            var2.field_1322,
            var2.field_1321,
            var2.field_1320,
            var2.field_1322,
            var2.field_1321,
            var2.field_1320,
            var2.field_1325,
            var2.field_1321,
            var2.field_1323,
            var2.field_1325,
            var2.field_1321,
            var5,
            var6,
            var7,
            var8
        );
        this.Cls_529(
            var9,
            var4,
            var2.field_1323,
            var2.field_1322,
            var2.field_1324,
            var2.field_1320,
            var2.field_1322,
            var2.field_1324,
            var2.field_1320,
            var2.field_1325,
            var2.field_1324,
            var2.field_1323,
            var2.field_1325,
            var2.field_1324,
            var5,
            var6,
            var7,
            var8
        );
        this.Cls_529(
            var9,
            var4,
            var2.field_1323,
            var2.field_1322,
            var2.field_1321,
            var2.field_1323,
            var2.field_1322,
            var2.field_1324,
            var2.field_1323,
            var2.field_1325,
            var2.field_1324,
            var2.field_1323,
            var2.field_1325,
            var2.field_1321,
            var5,
            var6,
            var7,
            var8
        );
        this.Cls_529(
            var9,
            var4,
            var2.field_1320,
            var2.field_1322,
            var2.field_1321,
            var2.field_1320,
            var2.field_1322,
            var2.field_1324,
            var2.field_1320,
            var2.field_1325,
            var2.field_1324,
            var2.field_1320,
            var2.field_1325,
            var2.field_1321,
            var5,
            var6,
            var7,
            var8
        );
        this.Cls_529(
            var9,
            var4,
            var2.field_1323,
            var2.field_1322,
            var2.field_1321,
            var2.field_1320,
            var2.field_1322,
            var2.field_1321,
            var2.field_1320,
            var2.field_1322,
            var2.field_1324,
            var2.field_1323,
            var2.field_1322,
            var2.field_1324,
            var5,
            var6,
            var7,
            var8
        );
        this.Cls_529(
            var9,
            var4,
            var2.field_1323,
            var2.field_1325,
            var2.field_1321,
            var2.field_1320,
            var2.field_1325,
            var2.field_1321,
            var2.field_1320,
            var2.field_1325,
            var2.field_1324,
            var2.field_1323,
            var2.field_1325,
            var2.field_1324,
            var5,
            var6,
            var7,
            var8
        );
        class_286.method_43433(var9.method_60800());
    }

    private void Cls_529(
        class_287 var1,
        Matrix4f var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        double var19,
        double var21,
        double var23,
        double var25,
        float var27,
        float var28,
        float var29,
        float var30
    ) {
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_22915(var27, var28, var29, var30);
        id_1155(var1, var2, (float)var9, (float)var11, (float)var13).method_22915(var27, var28, var29, var30);
        id_1156(var1, var2, (float)var15, (float)var17, (float)var19).method_22915(var27, var28, var29, var30);
        id_1157(var1, var2, (float)var21, (float)var23, (float)var25).method_22915(var27, var28, var29, var30);
    }

    private void id_1158(class_2338 var1, Set var2, Map var3) {
        for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -1; var5 <= 1; var5++) {
                int var6 = (var1.method_10263() >> 4) + var4;
                int var7 = (id_1159(var1) >> 4) + var5;
                if (mc.field_1687.method_8393(var6, var7)) {
                    class_2818 var8 = id_1160(mc.field_1687.method_2935(), var6, var7, false);
                    if (var8 != null) {
                        int var9 = var8.method_12004().field_9181 << 4;
                        int var10 = id_1161(var8).field_9180 << 4;

                        for (int var11 = 0; var11 < 16; var11++) {
                            for (int var12 = 0; var12 < 16; var12++) {
                                int var13 = Math.max(mc.field_1687.method_31607(), var1.method_10264() - (24));
                                int var14 = Math.min(
                                    mc.field_1687.method_8624(class_2903.field_13202, var9 + var11, var10 + var12),
                                    var1.method_10264() + (24)
                                );

                                for (int var15 = var13; var15 <= var14; var15++) {
                                    this.AutoRespawnModule(
                                        new class_2338(var9 + var11, var15, var10 + var12),
                                        256.0,
                                        var2,
                                        var3
                                    );
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void id_1162(class_4587 var1, class_238 var2, Cls_349 var3) {
        Matrix4f var4 = var1.method_23760().method_23761();
        float var5 = var3.id_0349() / 255.0F;
        float var6 = var3.id_0325() / 255.0F;
        float var7 = var3.id_0352() / 255.0F;
        float var8 = var3.id_0326() / 255.0F;
        RenderSystem.lineWidth(1.5F);
        class_287 var9 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1322, var2.field_1321, var2.field_1320, var2.field_1322, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1322, var2.field_1321, var2.field_1320, var2.field_1322, var2.field_1324, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1322, var2.field_1324, var2.field_1323, var2.field_1322, var2.field_1324, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1322, var2.field_1324, var2.field_1323, var2.field_1322, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1325, var2.field_1321, var2.field_1320, var2.field_1325, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1325, var2.field_1321, var2.field_1320, var2.field_1325, var2.field_1324, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1325, var2.field_1324, var2.field_1323, var2.field_1325, var2.field_1324, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1325, var2.field_1324, var2.field_1323, var2.field_1325, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1322, var2.field_1321, var2.field_1323, var2.field_1325, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1322, var2.field_1321, var2.field_1320, var2.field_1325, var2.field_1321, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1323, var2.field_1322, var2.field_1324, var2.field_1323, var2.field_1325, var2.field_1324, var5, var6, var7, var8);
        this.id_1163(var9, var4, var2.field_1320, var2.field_1322, var2.field_1324, var2.field_1320, var2.field_1325, var2.field_1324, var5, var6, var7, var8);
        class_286.method_43433(var9.method_60800());
        RenderSystem.lineWidth(1.0F);
    }

    private void id_1164(class_2338 var1, Set var2, Map var3) {
        byte var4 = 2;
        int var5 = 48;
        double var6 = this.id_1138.id_0175() * this.id_1138.id_0175();

        for (int var8 = -var4; var8 <= var4; var8++) {
            for (int var9 = -var4; var9 <= var4; var9++) {
                int var10 = (var1.method_10263() >> 4) + var8;
                int var11 = (id_1165(var1) >> 4) + var9;
                if (mc.field_1687.method_8393(var10, var11)) {
                    class_2818 var12 = mc.field_1687.method_2935().method_12126(var10, var11, false);
                    if (var12 != null) {
                        int var13 = id_1166(var12).field_9181 << 4;
                        int var14 = id_1167(var12).field_9180 << 4;

                        for (int var15 = 0; var15 < (16); var15++) {
                            for (int var16 = 0; var16 < (16); var16++) {
                                int var17 = id_1168(id_1169(mc.field_1687), id_1170(var1) - var5);
                                int var18 = Math.min(
                                    mc.field_1687.method_8624(class_2903.field_13202, var13 + var15, var14 + var16), var1.method_10264() + var5
                                );

                                for (int var19 = var17; var19 <= var18; var19++) {
                                    this.AutoRespawnModule(new class_2338(var13 + var15, var19, var14 + var16), var6, var2, var3);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void id_1147(Cls_657 var1) {
        if (mc.field_1687 != null && mc.field_1724 != null) {
            String var2 = this.id_1140.id_1111();
            if (var2 != null && !var2.trim().isEmpty()) {
                HashSet var3 = new HashSet();

                for (String var7 : var2.split(",")) {
                    var3.add(var7.trim().toLowerCase());
                }

                class_2338 var15 = mc.field_1724.method_24515();
                long var16 = System.currentTimeMillis();
                if (var16 - this.id_1143 >= (2000L) && !this.id_1145) {
                    this.id_1145 = true;
                    this.id_1143 = var16;
                    this.id_1144 = 0;
                    CompletableFuture.runAsync(() -> this.id_1171(var15, var3));
                }

                if (this.id_1144 % 5 == 0 && !this.id_1145) {
                    CompletableFuture.runAsync(() -> this.id_1172(var15, var3));
                }

                if (this.id_1144 % (60) == 0) {
                    this.id_1141.entrySet().removeIf(varE -> this.id_1173(var3, varE));
                }

                this.id_1144++;
                Cls_349 var17 = this.id_1137.id_0337();
                class_243 var8 = mc.field_1773.method_19418().method_19326();
                class_4587 var9 = var1.id_0335();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.setShader(class_10142.field_53876);

                for (class_2338 var11 : this.id_1141.keySet()) {
                    class_238 var12 = new class_238(var11).method_989(-var8.field_1352, -var8.field_1351, -var8.field_1350);
                    this.id_1162(var9, var12, var17);
                    this.id_1154(var9, var12, var17.id_0249(60.0F));
                }

                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            } else {
                this.id_1141.clear();
            }
        } else {
            this.id_1141.clear();
        }
    }

    private void id_1163(
        class_287 var1,
        Matrix4f var2,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        float var15,
        float var16,
        float var17,
        float var18
    ) {
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_22915(var15, var16, var17, var18);
        id_1174(var1, var2, (float)var9, (float)var11, (float)var13).method_22915(var15, var16, var17, var18);
    }

    private static String id_1176(String var0) {
        return var0.toLowerCase();
    }

    private static void id_1177(String var0, class_2338 var1) {
        mc.field_1724
            .method_7353(
                class_2561.method_43470("§8[§bBlockESP§8] §f" + var0 + " at " + var1.method_10263() + ", " + var1.method_10264() + ", " + var1.method_10260()),
                false
            );
    }

    private void id_1171(class_2338 var1, Set var2) {
        try {
            if (!Cls_834.id_0021()) {
                Cls_834.id_0022();
            }

            HashMap var3 = new HashMap();
            this.id_1164(var1, var2, var3);
            mc.execute(() -> this.id_1178(var3));
        } catch (Exception var7) {
            this.id_1145 = false;
        }
    }

    private static class_2818 id_1160(class_631 var0, int var1, int var2, boolean var3) {
        return var0.method_12126(var1, var2, var3);
    }

    private static class_2248 id_1179(class_2680 var0) {
        return var0.method_26204();
    }

    private static int id_1168(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static boolean id_1180(Cls_214 var0) {
        return var0.id_0179();
    }

    private void id_1178(Map var1) {
        this.id_1141.clear();
        this.id_1141.putAll(var1);
        this.id_1145 = false;
    }

    private static class_4588 id_1155(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static String id_1181(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1429551723 ^ var2 ^ var5 * 146096731 ^ id_1148, 9) ^ id_1149);
        }

        return new String(var4);
    }

    private static class_1923 id_1167(class_2818 var0) {
        return var0.method_12004();
    }

    private static int id_1169(class_638 var0) {
        return var0.method_31607();
    }

    private static String[] wlimnyok(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_1923 id_1161(class_2818 var0) {
        return var0.method_12004();
    }

    private boolean id_1173(Set var1, Entry var2) {
        class_2338 var3 = (class_2338)var2.getKey();
        String var4 = class_7923.field_41175.method_10221(mc.field_1687.method_8320(var3).method_26204()).toString();
        boolean var5 = !var1.contains(var4);
        if (var5) {
            this.id_1142.remove(var3);
        }

        return var5;
    }

    private static class_1923 id_1166(class_2818 var0) {
        return var0.method_12004();
    }

    private void id_1172(class_2338 var1, Set var2) {
        if (Cls_834.id_0021()) {
            HashMap var3 = new HashMap();
            this.id_1158(var1, var2, var3);
            mc.execute(() -> this.id_1182(var3));
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private void AutoRespawnModule(class_2338 var1, double var2, Set var4, Map var5) {
        if (!(
            mc.field_1724
                    .method_5649(
                        var1.method_10263() + 0.5,
                        var1.method_10264() + 0.5,
                        var1.method_10260() + 0.5
                    )
                > var2
        )) {
            class_2680 var6 = mc.field_1687.method_8320(var1);
            class_2248 var7 = id_1179(var6);
            String var8 = class_7923.field_41175.method_10221(var7).toString().toLowerCase();
            String var9 = id_1176(class_7923.field_41175.method_10221(var7).method_12832());
            if (var4.contains(var8) || var4.contains(var9)) {
                class_2338 var10 = var1.method_10062();
                var5.put(var10, var6);
                if (id_1180(this.id_1139) && this.id_1142.add(var10) && mc.field_1724 != null) {
                    mc.execute(() -> BlockESPModule.id_1177(var9, var10));
                }
            }
        }
    }

    private void id_1182(Map var1) {
        this.id_1141.putAll(var1);
    }

    private static class_4588 id_1157(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_4588 id_1174(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static int id_1165(class_2338 var0) {
        return var0.method_10260();
    }

    private static int id_1159(class_2338 var0) {
        return var0.method_10260();
    }

    private static class_4588 id_1156(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private static String[] id_1153(String var0) {
        return var0.split("\b\u0017", -1);
    }

    private static int id_1170(class_2338 var0) {
        return var0.method_10264();
    }
}
