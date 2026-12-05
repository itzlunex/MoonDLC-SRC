package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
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
        .id_0303(new Cls_349(Float.intBitsToFloat(-1291655548 ^ -260184444), 0.0F, 0.0F, Float.intBitsToFloat(Integer.rotateLeft(632741939 ^ 680976434, 30))));
    private final Cls_366 id_1138 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-688916928 ^ -688920960, 18)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-144998822 ^ -144998789, 25)));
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
    private static final int id_1150 = 1358039357;
    private static final int Cls_588 = -402746418;
    private static final int ohmfks4piz = 153986870;
    private static final int efn4poqdjtf = 1769024668;



    @Override
    public void nt() {
        int var1 = -1374796148;
        var1 = Integer.rotateLeft(var1 * 2068206779, 6) ^ -1280035155;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2014398135;
        if ((var2 ^ var1) != 2014398135) {
            int var10000 = (-702611397 ^ var1) - 191689253;
        }

        this.id_1141.clear();
        this.id_1142.clear();
        this.id_1143 = 0L;
        this.id_1144 = 0;
    }

    @Override
    public void nc() {
        int var1 = Cls_286.id_1151(-290981185);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ -27389875;
        if ((var2 ^ var1) != -27389875) {
            int var10000 = (Integer.rotateRight(284814066 ^ var1, 5) + 312545929) * 284814067;
        }

        this.id_1141.clear();
        this.id_1142.clear();
    }

    private static CallSite id_1152(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -15639650;
            var15 = Integer.rotateLeft(var15 * 571639549, 11) ^ -2088969859;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft(var4 ^ var15, 27);
            int var16 = var15 ^ -1538193218;
            if ((var16 ^ var15) != -1538193218) {
                int var10000 = (1530942240 ^ var15) + -1772989176;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_1150 ^ var1.hashCode() ^ var5 + Cls_588 + var8 * -378210989) + id_1150) ^ Cls_588);
            }

            String[] var9 = id_1153(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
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
        int var31 = 1300801064;
        var31 = Integer.rotateLeft(var31 * 7698793, 3) ^ 1992802132;
        var31 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var31;
        var31 = Integer.rotateLeft((int)Double.doubleToLongBits(var5) ^ var31, 14);
        int var32 = var31 ^ -1642107868;
        if ((var32 ^ var31) != -1642107868) {
            int var10000 = (-745027060 ^ var31) - -1543804308;
        }

        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_22915(var27, var28, var29, var30);
        id_1155(var1, var2, (float)var9, (float)var11, (float)var13).method_22915(var27, var28, var29, var30);
        id_1156(var1, var2, (float)var15, (float)var17, (float)var19).method_22915(var27, var28, var29, var30);
        id_1157(var1, var2, (float)var21, (float)var23, (float)var25).method_22915(var27, var28, var29, var30);
    }

    private void id_1158(class_2338 var1, Set var2, Map var3) {
        int var16 = 540456379;
        var16 = Integer.rotateLeft(var16 * 1776933813, 15) ^ 1289797197;
        var16 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var16;
        int var17 = var16 ^ -813113430;
        if ((var17 ^ var16) != -813113430) {
            int var10000 = (-272733679 ^ var16) + -1701762994;
        }

        for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -1; var5 <= 1; var5++) {
                int var6 = (var1.method_10263() >> 4) + var4;
                int var7 = (id_1159(var1) >> 4) + var5;
                if (mc.field_1687.method_8393(var6, var7)) {
                    class_2818 var8 = id_1160(mc.field_1687.method_2935(), var6, var7, false);
                    if (var8 != null) {
                        int var9 = var8.method_12004().field_9181 << 4;
                        int var10 = id_1161(var8).field_9180 << 4;

                        for (int var11 = 0; var11 < -1141641425 + 1141641441; var11++) {
                            for (int var12 = 0; var12 < 2071111934 + -2071111918; var12++) {
                                int var13 = Math.max(mc.field_1687.method_31607(), var1.method_10264() - (-2022517190 + 2022517214));
                                int var14 = Math.min(
                                    mc.field_1687.method_8624(class_2903.field_13202, var9 + var11, var10 + var12),
                                    var1.method_10264() + (721383113 - 721383089)
                                );

                                for (int var15 = var13; var15 <= var14; var15++) {
                                    this.AutoRespawnModule(
                                        new class_2338(var9 + var11, var15, var10 + var12),
                                        Double.longBitsToDouble(-4904807926263119266L ^ -315639905972583842L),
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
        int var20 = -816033275;
        var20 = Integer.rotateLeft(var20 * -1944416873, 20) ^ -580115109;
        var20 = System.identityHashCode(this) ^ var20;
        var20 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var20;
        int var21 = var20 ^ -1609600142;
        if ((var21 ^ var20) != -1609600142) {
            int var10000 = (1867719031 ^ var20) - -1987826832;
        }

        byte var4 = 2;
        int var5 = -1202601650 - -1202601698;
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

                        for (int var15 = 0; var15 < (Integer.reverse(-53003744) ^ 73198383); var15++) {
                            for (int var16 = 0; var16 < (Integer.reverse(1322603356) ^ 986360674); var16++) {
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
        int var13 = Cls_286.id_1151(883924976);
        var13 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var13;
        int var14 = var13 ^ 164680126;
        if ((var14 ^ var13) != 164680126) {
            int var10000 = Integer.rotateRight(1031753294 ^ var13, 10) - 1992825517;
        }

        if (mc.field_1687 != null && mc.field_1724 != null) {
            String var2 = this.id_1140.id_1111();
            if (var2 != null && !var2.trim().isEmpty()) {
                HashSet var3 = new HashSet();

                for (String var7 : var2.split(",")) {
                    var3.add(var7.trim().toLowerCase());
                }

                class_2338 var15 = mc.field_1724.method_24515();
                long var16 = System.currentTimeMillis();
                if (var16 - this.id_1143 >= (-8955158680621621978L ^ -8955158680621622538L) && !this.id_1145) {
                    this.id_1145 = true;
                    this.id_1143 = var16;
                    this.id_1144 = 0;
                    CompletableFuture.runAsync(() -> this.id_1171(var15, var3));
                }

                if (this.id_1144 % 5 == 0 && !this.id_1145) {
                    CompletableFuture.runAsync(() -> this.id_1172(var15, var3));
                }

                if (this.id_1144 % (1248825699 - 1248825639) == 0) {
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
                    this.id_1154(var9, var12, var17.id_0249(Float.intBitsToFloat(1549910884 + -435274596)));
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
        int var19 = -441159479;
        var19 = Integer.rotateLeft(var19 * -234063055, 19) ^ 1133853390;
        var19 = Integer.rotateRight(System.identityHashCode(this) ^ var19, 26);
        var19 = (int)Double.doubleToLongBits(var3) ^ var19;
        int var20 = var19 ^ 1801507386;
        if ((var20 ^ var19) != 1801507386) {
            int var10000 = (-1898667277 ^ var19) - -762143007;
        }

        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_22915(var15, var16, var17, var18);
        id_1174(var1, var2, (float)var9, (float)var11, (float)var13).method_22915(var15, var16, var17, var18);
    }

    private static double id_1175(long var0) {
        int var2 = -911322566;
        var2 = Integer.rotateLeft(var2 * 351260431, 5) ^ 1945449088;
        int var3 = var2 ^ -600883527;
        if ((var3 ^ var2) != -600883527) {
            int var10000 = (360803459 ^ var2) + 627808749;
        }

        return Double.longBitsToDouble(var0);
    }

    private static String id_1176(String var0) {
        int var1 = Cls_286.id_1151(194537973);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 998734683;
        if ((var2 ^ var1) != 998734683) {
            int var10000 = Integer.rotateRight(807342766 ^ var1, 9) - -668933555;
        }

        return var0.toLowerCase();
    }

    private static void id_1177(String var0, class_2338 var1) {
        int var2 = 1819502667;
        var2 = Integer.rotateLeft(var2 * -1637454927, 22) ^ -1132619510;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 787127980;
        if ((var3 ^ var2) != 787127980) {
            int var10000 = (1117386471 ^ var2) - -118580689;
        }

        mc.field_1724
            .method_7353(
                class_2561.method_43470("Â§8[Â§bBlockESPÂ§8] Â§f" + var0 + " at " + var1.method_10263() + ", " + var1.method_10264() + ", " + var1.method_10260()),
                false
            );
    }

    private void id_1171(class_2338 var1, Set var2) {
        try {
            try {
                int var4 = -134818377;
                var4 = Integer.rotateLeft(var4 * 2027298441, 12) ^ 89425847;
                var4 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var4;
                int var5 = var4 ^ 809629974;
                if ((var5 ^ var4) != 809629974) {
                    int var10000 = (-944296799 ^ var4) + -1972657570;
                }

                if ((468 & 0) != 0) {
                    throw new RuntimeException();
                }
            } catch (RuntimeException var6) {
                throw null;
            }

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
        int var4 = 1454229070;
        var4 = Integer.rotateLeft(var4 * 1712190195, 12) ^ -788249923;
        var4 = Integer.rotateRight(var1 ^ var4, 5);
        var4 = Integer.rotateLeft(var2 ^ var4, 25);
        int var5 = var4 ^ 827081120;
        if ((var5 ^ var4) != 827081120) {
            int var10000 = (1742833646 ^ var4) - 1727935273;
        }

        return var0.method_12126(var1, var2, var3);
    }

    private static class_2248 id_1179(class_2680 var0) {
        int var1 = 2057001059;
        var1 = Integer.rotateLeft(var1 * -176708951, 9) ^ -2086818701;
        int var2 = var1 ^ 1412148815;
        if ((var2 ^ var1) != 1412148815) {
            int var10000 = (783349292 ^ var1) - -1515896389;
        }

        return var0.method_26204();
    }

    private static int id_1168(int var0, int var1) {
        int var2 = -1076724030;
        var2 = Integer.rotateLeft(var2 * -915329855, 24) ^ 1746500829;
        int var3 = var2 ^ -114076326;
        if ((var3 ^ var2) != -114076326) {
            int var10000 = (1189161880 ^ var2) + 1010754781;
        }

        return Math.max(var0, var1);
    }

    private static boolean id_1180(Cls_214 var0) {
        int var1 = -2050859739;
        var1 = Integer.rotateLeft(var1 * -600722689, 26) ^ -1543459456;
        int var2 = var1 ^ -618890716;
        if ((var2 ^ var1) != -618890716) {
            int var10000 = (1591617281 ^ var1) - -362722972;
        }

        return var0.id_0179();
    }

    private void id_1178(Map var1) {
        try {
            int var2 = 269508455;
            var2 = Integer.rotateLeft(var2 * -709905845, 21) ^ -1303411834;
            var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 21);
            int var3 = var2 ^ 89997722;
            if ((var3 ^ var2) != 89997722) {
                int var10000 = (357375741 ^ var2) - -1814061335;
            }

            if ((167 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        this.id_1141.clear();
        this.id_1141.putAll(var1);
        this.id_1145 = false;
    }

    private static class_4588 id_1155(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = -2138142605;
        var5 = Integer.rotateLeft(var5 * -10322223, 21) ^ 1437431342;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ 1774164847;
        if ((var6 ^ var5) != 1774164847) {
            int var10000 = (-382659812 ^ var5) + -1802753083;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static String id_1181(String var0, int var1, int var2, int var3) {
        int var6 = 1152847739;
        var6 = Integer.rotateLeft(var6 * 634410251, 23) ^ -1919530263;
        var6 = Integer.rotateLeft(var3 ^ var6, 29);
        int var7 = var6 ^ 176998787;
        if ((var7 ^ var6) != 176998787) {
            int var10000 = (1312540408 ^ var6) + 159368009;
        }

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
        int var1 = 1763760239;
        var1 = Integer.rotateLeft(var1 * 307366351, 26) ^ -1143307736;
        int var2 = var1 ^ 979766269;
        if ((var2 ^ var1) != 979766269) {
            int var10000 = (1397150610 ^ var1) + 114487635;
        }

        return var0.method_12004();
    }

    private static int id_1169(class_638 var0) {
        int var1 = 1409093208;
        var1 = Integer.rotateLeft(var1 * -2005952443, 10) ^ -971160484;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1360712563;
        if ((var2 ^ var1) != 1360712563) {
            int var10000 = (48749867 ^ var1) + -1539620706;
        }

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
        int var1 = Cls_286.id_1151(2016350038);
        int var2 = var1 ^ 52927510;
        if ((var2 ^ var1) != 52927510) {
            int var10000 = Integer.rotateLeft(2064159552 ^ var1, 18) + -362318853;
        }

        return var0.method_12004();
    }

    private boolean id_1173(Set var1, Entry var2) {
        int var6 = -463138531;
        var6 = Integer.rotateLeft(var6 * 764721369, 15) ^ 1306582273;
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 2);
        var6 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 9);
        int var7 = var6 ^ 867773016;
        if ((var7 ^ var6) != 867773016) {
            int var10000 = (-673432763 ^ var6) + -598365357;
        }

        class_2338 var3 = (class_2338)var2.getKey();
        String var4 = class_7923.field_41175.method_10221(mc.field_1687.method_8320(var3).method_26204()).toString();
        boolean var5 = !var1.contains(var4);
        if (var5) {
            this.id_1142.remove(var3);
        }

        return var5;
    }

    private static class_1923 id_1166(class_2818 var0) {
        int var1 = -1867339438;
        var1 = Integer.rotateLeft(var1 * 1794678265, 4) ^ -1156000861;
        int var2 = var1 ^ 700857554;
        if ((var2 ^ var1) != 700857554) {
            int var10000 = (-1183541888 ^ var1) - -1947552338;
        }

        return var0.method_12004();
    }

    private void id_1172(class_2338 var1, Set var2) {
        int var6 = 0;
        int var4 = -736313071;
        var4 = Integer.rotateLeft(var4 * 745444785, 25) ^ -86035106;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(-46908976 + var4));

        while (true) {
            var6 = var5 - var4;
            switch (var6 & 7) {
                case 0:
                    if (var6 == -46908976) {
                        int var57 = Integer.rotateRight(174564770 ^ var4, 4) + 1189785049;
                        if (Cls_834.id_0021()) {
                            try {
                                var6 -= 2;
                                var5 = -944554540 + var4;
                            } catch (IllegalStateException var12) {
                                var5 = -944554540 + var4;
                            }

                            var6 += 3;
                        } else {
                            var5 = (int)(-2146495363 + var4 ^ -3639428496749473966L ^ -3639428496749473966L);
                            var57 = (Integer.rotateLeft(1590893913 ^ var4, 14) + 2146315522) * 1590893913;
                            var57 = (int)(-7178259088305493169L ^ var4 ^ -7225881453656500974L);
                            var5 = (int)(895305051 + var4 ^ -8337988528348429042L ^ -8337988528348429042L);
                            var6++;
                        }
                        continue;
                    }

                    if (var6 == 931108032) {
                        int var56 = (Integer.rotateRight(-1391741314 ^ var4, 8) - -121063299) * -1391741313;

                        try {
                            var6 += 5;
                            var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        } catch (NoSuchElementException var7) {
                            var5 = (int)(-46908976 + var4 ^ 4649010525190164860L ^ 4649010525190164860L);
                        }

                        var6 -= 4;
                        continue;
                    }

                    int var54 = Integer.rotateLeft(-877161816 ^ var4, 12) + -1348968045;
                    break;
                case 1:
                    if (var6 == -1906105599) {
                        int var52 = (Integer.rotateRight(-1108586286 ^ var4, 10) + 66807977) * -1108586285;
                        var5 = 620088687 + var4 ^ 752191226 ^ 752191226;
                        var52 = Integer.rotateRight(-942050718 ^ var4, 11) + 934443289;

                        try {
                            if ((-4849574739896803649L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)(-46908976 + var4 ^ -7935997796669764888L ^ -7935997796669764888L);
                        } catch (IllegalStateException var11) {
                            var5 = (int)(-46908976 + var4 ^ -8083102903269023854L ^ -8083102903269023854L);
                        }
                        continue;
                    }
                case 2:
                case 6:
                default:
                    break;
                case 3:
                    if (var6 == -966329925) {
                        int var49 = Integer.rotateRight(-1677229073 ^ var4, 6) - -381249236;
                        var5 = -1802072245 + var4;
                        var49 = Integer.rotateRight(2029158850 ^ var4, 18) + -1447340615;
                        var5 = Integer.reverse(Integer.reverse(-1069572097 + var4));
                        var49 = Integer.rotateRight(-242410237 ^ var4, 17) + 1148461720;
                        var5 = -46908976 + var4 ^ 981607201 ^ 981607201;
                        var6 -= 2;
                        continue;
                    }

                    if (var6 == 895305051) {
                        int var48 = (Integer.rotateRight(-576107937 ^ var4, 14) - -606232388) * -576107937;
                        Cls_834.id_0022();
                        throw null;
                    }

                    int var43 = (Integer.rotateLeft(-1171299979 ^ var4, 10) - -1877316506) * -1171299979;
                    var43 = (int)(8691330764707785551L ^ var4 ^ 7196896352997563626L);
                    if (var6 == 1990091283) {
                        var43 = Integer.rotateLeft(1414949892 ^ var4, 13) - 987018167;
                        var43 = (int)(1874187154347496306L ^ var4 ^ 2009236849259944405L);
                        var5 = 1594163460 + var4 ^ 1285473438 ^ 1285473438;
                        var43 = (int)(6486435163354147064L ^ var4 ^ 1847874514778003929L);
                        var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -944554540) {
                        int var42 = (Integer.rotateLeft(39523696 ^ var4, 3) + 1298479051) * 39523697;
                        HashMap var3 = new HashMap();
                        this.id_1158(var1, var2, var3);
                        mc.execute(() -> this.id_1182(var3));
                        return;
                    }
                    break;
                case 5:
                    if (var6 == -1258193763) {
                        int var41 = (Integer.rotateLeft(841750128 ^ var4, 9) + 397694667) * 841750129;

                        try {
                            var6 += 3;
                            var5 = -46908976 + var4 + -677327479 - -677327479;
                        } catch (IllegalArgumentException var10) {
                            var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        }

                        var6++;
                        continue;
                    }

                    if (var6 == -260225979) {
                        int var39 = Integer.rotateLeft(-870943836 ^ var4, 12) - -1156210665;
                        var5 = -1314889216 + var4 ^ -1820278108 ^ -1820278108;
                        var39 = Integer.rotateRight(-2126773906 ^ var4, 3) - -1432237171;

                        try {
                            var6 += 5;
                            if ((-2614945342152675881L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = -46908976 + var4;
                        } catch (ArithmeticException var9) {
                            var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        }

                        var6 += 2;
                        continue;
                    }

                    int var32 = Integer.rotateRight(1140634222 ^ var4, 11) - 1073166989;
                    if (var6 == -1977110883) {
                        var32 = (Integer.rotateLeft(-1053735472 ^ var4, 11) + 1767183211) * -1053735471;
                        var5 = -46908976 + var4 ^ 52662022 ^ 52662022;
                        continue;
                    }

                    if (var6 == -710799659) {
                        var32 = Integer.rotateLeft(311964620 ^ var4, 5) - 1154213103;
                        var5 = -97615424 + var4;
                        var32 = (Integer.rotateRight(-1072557454 ^ var4, 11) + 1183701769) * -1072557453;
                        var32 = (int)(8603134513458771878L ^ var4 ^ 1149728016376218393L);
                        var5 = -540308172 + var4 + -1246207606 - -1246207606;
                        var32 = (int)(4502570127843467186L ^ var4 ^ 5920298892511138089L);
                        var5 = (int)(-46908976 + var4 ^ 2229534849772421917L ^ 2229534849772421917L);
                        continue;
                    }

                    if (var6 == 1375216717) {
                        var32 = (Integer.rotateLeft(-2054383180 ^ var4, 3) - 811875335) * -2054383179;

                        try {
                            var6 -= 2;
                            var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        } catch (UnsupportedOperationException var8) {
                            var5 = -46908976 + var4;
                        }

                        var6 -= 2;
                        continue;
                    }
                    break;
                case 7:
                    if (var6 == -1524418873) {
                        int var10000 = Integer.rotateRight(719821379 ^ var4, 8) + 912870744;
                        var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
                        var10000 = Integer.rotateLeft(677738688 ^ var4, 8) + -391692677;
                        continue;
                    }
            }

            int var55 = Integer.rotateRight(-997411737 ^ var4, 11) - -781748300;
            var5 = Integer.reverse(Integer.reverse(-46908976 + var4));
        }
    }

    private void AutoRespawnModule(class_2338 var1, double var2, Set var4, Map var5) {
        int var11 = 128981856;
        var11 = Integer.rotateLeft(var11 * 1297319149, 11) ^ 140225526;
        var11 = System.identityHashCode(this) ^ var11;
        var11 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var11;
        int var12 = var11 ^ 642759453;
        if ((var12 ^ var11) != 642759453) {
            int var10000 = (570400893 ^ var11) - -62058502;
        }

        if (!(
            mc.field_1724
                    .method_5649(
                        var1.method_10263() + Double.longBitsToDouble(3756738850574304940L ^ 847413491292964524L),
                        var1.method_10264() + id_1175(6796228025909494931L ^ 7039422405787501715L),
                        var1.method_10260() + Double.longBitsToDouble(-3499116624015845503L ^ -1112208821509482623L)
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
        int var2 = -1848089409;
        var2 = Integer.rotateLeft(var2 * 2011201625, 26) ^ 1389082140;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 17);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 26);
        int var3 = var2 ^ 2070793200;
        if ((var3 ^ var2) != 2070793200) {
            int var10000 = (-357191857 ^ var2) - 244921739;
        }

        this.id_1141.putAll(var1);
    }

    private static class_4588 id_1157(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 1050077924;
        var5 = Integer.rotateLeft(var5 * 1085009969, 8) ^ 428518389;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 25);
        var5 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 5);
        int var6 = var5 ^ -197550865;
        if ((var6 ^ var5) != -197550865) {
            int var10000 = (-894470645 ^ var5) + 1130851442;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_4588 id_1174(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 543257042;
        var5 = Integer.rotateLeft(var5 * 969195337, 18) ^ 1882660770;
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ -1228760920;
        if ((var6 ^ var5) != -1228760920) {
            int var10000 = (-1767642758 ^ var5) - 1985957367;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static int id_1165(class_2338 var0) {
        int var1 = 445028524;
        var1 = Integer.rotateLeft(var1 * -2135018223, 9) ^ 1327490030;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -674517413;
        if ((var2 ^ var1) != -674517413) {
            int var10000 = (-850577673 ^ var1) - 523343577;
        }

        return var0.method_10260();
    }

    private static int id_1159(class_2338 var0) {
        int var1 = -1193239608;
        var1 = Integer.rotateLeft(var1 * -1365616221, 25) ^ -932626480;
        int var2 = var1 ^ -1367144110;
        if ((var2 ^ var1) != -1367144110) {
            int var10000 = (375624346 ^ var1) - -565779116;
        }

        return var0.method_10260();
    }

    private static class_4588 id_1156(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 912479444;
        var5 = Integer.rotateLeft(var5 * -1945424141, 17) ^ -1953741496;
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ 1335587362;
        if ((var6 ^ var5) != 1335587362) {
            int var10000 = (2046306038 ^ var5) - 275795998;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static CallSite bh9rbiubxr68(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ohmfks4piz ^ var1.hashCode() ^ var5 + efn4poqdjtf + var8 * 1879121251) + ohmfks4piz) ^ efn4poqdjtf
                );
            }

            String[] var9 = wlimnyok(new String(var7));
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

    private static String[] id_1153(String var0) {
        int var1 = Cls_286.id_1151(-1488400571);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 993730630;
        if ((var2 ^ var1) != 993730630) {
            int var10000 = Integer.rotateRight(-1670123773 ^ var1, 6) + -160984936;
        }

        return var0.split("\b\u0017", -1);
    }

    private static int id_1170(class_2338 var0) {
        int var1 = Cls_286.id_1151(1998351376);
        int var2 = var1 ^ -508908494;
        if ((var2 ^ var1) != -508908494) {
            int var10000 = Integer.rotateRight(-1766408158 ^ var1, 5) + 1149166425;
        }

        return var0.method_10264();
    }
}
