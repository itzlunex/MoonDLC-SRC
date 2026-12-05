package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

@ModuleInfo(name = "3D Cube", category = ModuleCategory.id_2775, desc = "Floating 3D cubes around you")
public class M3DCubeModule extends ModuleBase {
    private static M3DCubeModule id_7809;
    private static class_238 id_7810 = new class_238(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5);
    private final Cls_366 Cls_752 = new Cls_366(this, "Max Par".concat("ticles"))
        .id_0154(Float.intBitsToFloat(-1663764961 + -1538586143))
        .id_0155(Float.intBitsToFloat(1241108995 - 112316931))
        .id_0156(Float.intBitsToFloat(-1712075201 + -1490275903))
        .id_0157(Float.intBitsToFloat(1363370754 ^ 327901954));
    private final Cls_366 id_7811 = new Cls_366(this, "Range")
        .id_0154(Float.intBitsToFloat(-1540287238 + -1670452474))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1883536393) ^ -1377706511))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1978954808) ^ 1569599406));
    private final Cls_366 Cls_541 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(2145145189 - 1116701848))
        .id_0155(Float.intBitsToFloat(1528337328 ^ 1679332272))
        .id_0156(Float.intBitsToFloat(895010974 - -133432367))
        .id_0157(Float.intBitsToFloat(Integer.reverse(145679142) ^ 1519106525));
    private final Cls_214 id_7812 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_7813 = new Cls_208(this, "Color 1", this::id_7814)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(66538126 ^ 1082673806),
                Float.intBitsToFloat(-2018915696 + -1164036752),
                Float.intBitsToFloat(1164136287 ^ 108351327),
                Float.intBitsToFloat(Integer.reverse(993354177) ^ -1057379108)
            )
        );
    private final Cls_208 id_1288 = new Cls_208(this, "Color 2", this::id_2376)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-1759311109) ^ -1659321111),
                Float.intBitsToFloat(Integer.reverse(-525266138) ^ 668896519),
                Float.intBitsToFloat(-407638630 ^ -1530073702),
                Float.intBitsToFloat(Integer.rotateLeft(440579370 ^ -633166347, 18))
            )
        );
    private final List<Cls_065> id_7815 = new ArrayList<>(20419112 ^ 20419296);
    private final Quaternionf id_6152 = new Quaternionf();
    private static class_2960 id_3005 = class_2960.method_60655("moondlc", "textures/images/bloom.png");
    private final Cls_255<Cls_024> id_7816 = this::id_7817;
    private final Cls_255<Cls_657> id_7818 = this::id_7819;
    private static final int id_7820 = -1860835872;
    private static final int PacketLoggerModule = -1901393332;
    private static final int id_6154 = -1867564032;
    private static final int id_7821 = -973774731;
    private static final int zk93tfma = 1213610691;
    private static final int wm56f8xfo89 = 51785817;

    public M3DCubeModule() {
        id_7809 = this;
    }



    @Override
    public void nc() {
        int var1 = id_7822.id_1825(-1486291878);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 169466337;
        if ((var2 ^ var1) != 169466337) {
            int var10000 = (Integer.rotateRight(-1385093701 ^ var1, 8) + 85012704) * -1385093701;
        }

        this.id_7815.clear();
    }

    private void id_7819(Cls_657 var1) {
        try {
            int var23 = 2085237117;
            var23 = Integer.rotateLeft(var23 * -561507095, 19) ^ 212811532;
            var23 = Integer.rotateLeft(System.identityHashCode(this) ^ var23, 14);
            var23 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var23;
            int var24 = var23 ^ 1062052035;
            if ((var24 ^ var23) != 1062052035) {
                int var10000 = (1124569534 ^ var23) - 116148193;
            }

            if ((914 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var25) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            class_4587 var2 = var1.id_0335();
            class_4184 var3 = mc.field_1773.method_19418();
            class_243 var4 = var3.method_19326();
            float var5 = var1.id_0333();
            int var6 = this.id_7812.id_0179()
                ? Cls_217.id_1860(0).getRGB()
                : this.id_7813.id_0337().id_0248(this.id_1288.id_0337(), Float.intBitsToFloat(Integer.rotateLeft(-1187863564 ^ -1187863532, 19))).Cls_623();
            var2.method_22903();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderTexture(0, id_3005);
            RenderSystem.setShader(class_10142.field_53880);
            class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

            for (Cls_065 var9 : this.id_7815) {
                float var10 = Float.intBitsToFloat(Integer.rotateLeft(-1703609813 ^ -1837827537, 28)) * var9.id_1327;
                double var11 = var9.id_1318.field_1352 + (var9.id_1320.field_1352 - var9.id_1318.field_1352) * var5 - var4.field_1352;
                double var13 = var9.id_1318.field_1351 + (var9.id_1320.field_1351 - var9.id_1318.field_1351) * var5 - var4.field_1351;
                double var15 = var9.id_1318.field_1350 + (var9.id_1320.field_1350 - var9.id_1318.field_1350) * var5 - var4.field_1350;
                var2.method_22903();
                var2.method_22904(var11, var13, var15);
                var2.method_22907(var3.method_23767());
                int var17 = id_7823(var6, var9.id_1328 * Float.intBitsToFloat(-200730304 - -1254339469));
                this.id_7824(var2, var7, -var10 / 2.0F, -var10 / 2.0F, var10, var10, var17);
                var2.method_22909();
            }

            class_9801 var26 = var7.method_60794();
            if (var26 != null) {
                class_286.method_43433(var26);
            }

            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.enableCull();
            RenderSystem.disableDepthTest();
            var2.method_22909();
            RenderSystem.enableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53876);
            class_287 var27 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

            for (Cls_065 var30 : this.id_7815) {
                var30.id_1332();
                double var12 = var30.id_1318.field_1352 + (var30.id_1320.field_1352 - var30.id_1318.field_1352) * var5 - var4.field_1352;
                double var14 = var30.id_1318.field_1351 + (var30.id_1320.field_1351 - var30.id_1318.field_1351) * var5 - var4.field_1351;
                double var16 = var30.id_1318.field_1350 + (var30.id_1320.field_1350 - var30.id_1318.field_1350) * var5 - var4.field_1350;
                float var18 = (float)(var30.id_1319.field_1352 + (var30.id_1321.field_1352 - var30.id_1319.field_1352) * var5);
                float var19 = (float)(var30.id_1319.field_1351 + (var30.id_1321.field_1351 - var30.id_1319.field_1351) * var5);
                float var20 = (float)(var30.id_1319.field_1350 + (var30.id_1321.field_1350 - var30.id_1319.field_1350) * var5);
                var2.method_22903();
                var2.method_22904(var12, var14, var16);
                var2.method_22907(this.id_6152.rotationXYZ(var18, var19, var20));
                var2.method_22905(var30.id_1327, var30.id_1327, var30.id_1327);
                int var21 = id_7823(var6, var30.id_1328 * Float.intBitsToFloat(Integer.rotateLeft(-1884648700 ^ 369971869, 11)));
                int var22 = id_7823(var6, var30.id_1328 * Float.intBitsToFloat(2050646121 ^ 1165405348));
                this.id_7825(var2, var27, id_7810, var21);
                this.id_7826(var2, var27, id_7810, var22);
                var2.method_22909();
            }

            class_9801 var29 = var27.method_60794();
            if (var29 != null) {
                class_286.method_43433(var29);
            }

            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
        }
    }

    private static boolean id_7827(Cls_065 var0) {
        int var1 = -1493363177;
        var1 = Integer.rotateLeft(var1 * -1694653243, 24) ^ 987140602;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ 754323283;
        if ((var2 ^ var1) != 754323283) {
            int var10000 = (-1978984124 ^ var1) - 499108193;
        }

        return var0.id_1328 <= 0.0F && var0.id_1333() >= var0.id_1324;
    }

    private static String[] ysy87m2pl6ehwv(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_7828(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1809856853;
            var15 = Integer.rotateLeft(var15 * -984759019, 22) ^ 1279037609;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 29);
            int var16 = var15 ^ -1291854623;
            if ((var16 ^ var15) != -1291854623) {
                int var10000 = (652221002 ^ var15) - 1320997751;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6154 ^ var1.hashCode() ^ var5 + id_7821 ^ var8 * -87188471 ^ id_6154, 20) ^ id_7821);
            }

            String[] var9 = id_7829(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite ohkqnlw2h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ zk93tfma ^ var1.hashCode() ^ var5 + wm56f8xfo89 ^ var8 * -1849197069 ^ zk93tfma, 19) ^ wm56f8xfo89
                );
            }

            String[] var9 = ysy87m2pl6ehwv(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private void id_7824(class_4587 var1, class_287 var2, float var3, float var4, float var5, float var6, int var7) {
        float var8 = (var7 >> 16 & 0xFF) / 255.0F;
        float var9 = (var7 >> 8 & 0xFF) / 255.0F;
        float var10 = (var7 & 0xFF) / 255.0F;
        float var11 = (var7 >> 24 & 0xFF) / 255.0F;
        Matrix4f var12 = var1.method_23760().method_23761();
        var2.method_22918(var12, var3, var4 + var6, 0.0F).method_22913(0.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3 + var5, var4 + var6, 0.0F).method_22913(1.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3 + var5, var4, 0.0F).method_22913(1.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var2.method_22918(var12, var3, var4, 0.0F).method_22913(0.0F, 0.0F).method_22915(var8, var9, var10, var11);
    }

    private boolean id_2376() {
        int var1 = -847665318;
        var1 = Integer.rotateLeft(var1 * -1127498521, 13) ^ 432445594;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ 1694799882;
        if ((var2 ^ var1) != 1694799882) {
            int var10000 = (-1468186800 ^ var1) + -759938884;
        }

        return this.id_7812.id_0179();
    }

    private static String id_7830(String var0, int var1, int var2, int var3) {
        int var6 = 1466485391;
        var6 = Integer.rotateLeft(var6 * 1260346905, 14) ^ -922766767;
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 3);
        var6 = Integer.rotateRight(var2 ^ var6, 26);
        int var7 = var6 ^ 439204671;
        if ((var7 ^ var6) != 439204671) {
            int var10000 = (1296396720 ^ var6) - -299299917;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 2019421510) + var2 ^ var5 * 1766869021) ^ id_7820) + PacketLoggerModule);
        }

        return new String(var4);
    }

    public static M3DCubeModule id_7831() {
        int var0 = 453770557;
        var0 = Integer.rotateLeft(var0 * -1792919175, 13) ^ -533620041;
        int var1 = var0 ^ 1260323940;
        if ((var1 ^ var0) != 1260323940) {
            int var10000 = (1343551833 ^ var0) + -1256942423;
        }

        return id_7809;
    }

    private static int id_7823(int var0, float var1) {
        int var3 = 1437991598;
        var3 = Integer.rotateLeft(var3 * 1887936025, 6) ^ -648312422;
        var3 = var0 ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 26);
        int var4 = var3 ^ 1911954929;
        if ((var4 ^ var3) != 1911954929) {
            int var10000 = (608182111 ^ var3) - -1264739876;
        }

        int var2 = Math.clamp((int)(var1 * id_3849(-1948033139 + -1214537613)), 0, id_4974(-1113307580) ^ 576857410);
        return var2 << (Integer.reverse(949301547) ^ -728979196) | var0 & Integer.rotateLeft(-771699204 ^ 763408899, 9);
    }

    private void id_7817(Cls_024 var1) {
        int var4 = -914623995;
        var4 = Integer.rotateLeft(var4 * 1642509457, 8) ^ 1360233933;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ -1816045019;
        if ((var5 ^ var4) != -1816045019) {
            int var10000 = (1522182176 ^ var4) - 134587239;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_7815.removeIf(M3DCubeModule::id_7827);

            for (Cls_065 var3 : this.id_7815) {
                var3.id_1334();
            }

            int var6 = (int)this.Cls_752.id_1840();
            float var7 = this.id_7811.id_1840();

            while (this.id_7815.size() < var6) {
                this.id_7815
                    .add(
                        new Cls_065(
                            mc.field_1724
                                .method_19538()
                                .method_1031(id_7832(-var7, var7), id_7832(0.0, Double.longBitsToDouble(539301003144745173L ^ 5147609321851605205L)), id_7832(-var7, var7)),
                            class_243.field_1353,
                            new class_243(
                                id_7832(Double.longBitsToDouble(-7306764905456470253L ^ 2695729866933401363L), 1.0),
                                id_7832(0.0, Double.longBitsToDouble(5144950652679926166L ^ 533264634252538262L)),
                                id_7832(Double.longBitsToDouble(157435144453735760L ^ -4764999248262216368L), 1.0)
                            ),
                            new class_243(
                                id_7832(Double.longBitsToDouble(-7632550796865482673L ^ 3018462321865740367L), 1.0),
                                id_7832(Double.longBitsToDouble(-1861812326609423211L ^ 6474350583653364885L), 1.0),
                                id_7832(Double.longBitsToDouble(5457072533980265526L ^ -843463344711058378L), 1.0)
                            ),
                            (long)id_7832(
                                Double.longBitsToDouble(-4807705069518411274L ^ -157369018351441418L),
                                Double.longBitsToDouble(1778676852112540085L ^ 6349711726637793717L)
                            ),
                            this.Cls_541.id_1840()
                                + (float)id_7832(
                                    Double.longBitsToDouble(5817853669352069582L ^ -1219153271366139820L),
                                    Double.longBitsToDouble(-3238371397583707602L ^ -1389527857677108300L)
                                )
                        )
                    );
            }
        }
    }

    private static float id_3849(int var0) {
        int var1 = 1297015226;
        var1 = Integer.rotateLeft(var1 * -1423085847, 3) ^ 207388493;
        var1 = Integer.rotateRight(var0 ^ var1, 9);
        int var2 = var1 ^ -1982440521;
        if ((var2 ^ var1) != -1982440521) {
            int var10000 = (-996623859 ^ var1) + 16025701;
        }

        return Float.intBitsToFloat(var0);
    }

    private boolean id_7814() {
        int var1 = 233618931;
        var1 = Integer.rotateLeft(var1 * 494994691, 11) ^ -1085106252;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2132971911;
        if ((var2 ^ var1) != 2132971911) {
            int var10000 = (1926114420 ^ var1) + 1239668859;
        }

        return this.id_7812.id_0179();
    }

    private void id_7826(class_4587 var1, class_287 var2, class_238 var3, int var4) {
        float var5 = (var4 >> 16 & 0xFF) / 255.0F;
        float var6 = (var4 >> 8 & 0xFF) / 255.0F;
        float var7 = (var4 & 0xFF) / 255.0F;
        float var8 = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f var9 = var1.method_23760().method_23761();
        float var10 = (float)var3.field_1323;
        float var11 = (float)var3.field_1322;
        float var12 = (float)var3.field_1321;
        float var13 = (float)var3.field_1320;
        float var14 = (float)var3.field_1325;
        float var15 = (float)var3.field_1324;
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
    }

    private static int id_4974(int var0) {
        int var1 = -2009429333;
        var1 = Integer.rotateLeft(var1 * 1170582739, 4) ^ 1777000904;
        int var2 = var1 ^ 69651729;
        if ((var2 ^ var1) != 69651729) {
            int var10000 = (-1944303686 ^ var1) + -197675789;
        }

        return Integer.reverse(var0);
    }

    private static String[] id_7829(String var0) {
        int var5 = -878639936;
        var5 = Integer.rotateLeft(var5 * 2056781227, 17) ^ -1797592452;
        int var6 = var5 ^ 1843205243;
        if ((var6 ^ var5) != 1843205243) {
            int var10000 = (-1501818693 ^ var5) - 1556489034;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_7825(class_4587 var1, class_287 var2, class_238 var3, int var4) {
        float var5 = (var4 >> 16 & 0xFF) / 255.0F;
        float var6 = (var4 >> 8 & 0xFF) / 255.0F;
        float var7 = (var4 & 0xFF) / 255.0F;
        float var8 = (var4 >> 24 & 0xFF) / 255.0F;
        Matrix4f var9 = var1.method_23760().method_23761();
        float var10 = (float)var3.field_1323;
        float var11 = (float)var3.field_1322;
        float var12 = (float)var3.field_1321;
        float var13 = (float)var3.field_1320;
        float var14 = (float)var3.field_1325;
        float var15 = (float)var3.field_1324;
        var2.method_22918(var9, var10, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var14, var12).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var13, var11, var15).method_22915(var5, var6, var7, var8);
        var2.method_22918(var9, var10, var14, var12).method_22915(var5, var6, var7, var8);
    }

    private static double id_7832(double var0, double var2) {
        int var4 = -334149427;
        var4 = Integer.rotateLeft(var4 * -820325187, 15) ^ -1836740162;
        int var5 = var4 ^ 1081510823;
        if ((var5 ^ var4) != 1081510823) {
            int var10000 = (-1402748054 ^ var4) + -1921431050;
        }

        return ThreadLocalRandom.current().nextDouble(var0, var2);
    }
}
