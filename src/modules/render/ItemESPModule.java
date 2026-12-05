package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_5251;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Vector2f;

@ModuleInfo(name = "Item ESP", category = ModuleCategory.Cls_213, desc = "Renders compact item labels and falling paths")
public final class ItemESPModule extends ModuleBase {
    private static final int id_2035 = 80;
    private static final int id_0785 = 16;
    private static final int id_1976 = 96;
    private static final float id_2036 = 12.0F;
    private static final float id_2037 = 1.5F;
    private static final float id_2038 = 6.5F;
    private static final float id_2039 = 0.5F;
    private static final float id_1221 = 8.0F;
    private static final float id_2040 = 3.0F;
    private static final float id_2041 = 2.0F;
    private static final float id_2042 = 4.0E-4F;
    private final Cls_214 id_2043 = new Cls_214(this, "Labels").id_0305(true);
    private final Cls_214 id_2044 = new Cls_214(this, "Falling Traj".concat("ectories")).id_0305(true);
    private final Cls_214 Cls_089 = new Cls_214(this, "Theme Trajectory Color").id_0305(true);
    private final Cls_366 id_2045 = new Cls_366(this, "Range")
        .id_0154(Float.intBitsToFloat(732716777 + 357802263))
        .id_0155(Float.intBitsToFloat(716456676 + 411811100))
        .id_0156(2.0F)
        .id_0157(Float.intBitsToFloat(-185747207 + 1301432071));
    private final Cls_366 id_2046 = new Cls_366(this, "Max Labels")
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(807598330) ^ 499074060))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1404761296) ^ 1228889546));
    private final Cls_366 id_2047 = new Cls_366(this, "Label Scale")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1861258466) ^ 2017313723))
        .id_0155(Float.intBitsToFloat(2046822341 ^ 1172726179))
        .id_0156(Float.intBitsToFloat(-222107311 + 1250550652))
        .id_0157(1.0F);
    private final Cls_366 id_2048 = new Cls_366(this, "Max Traje".concat("ctories"))
        .id_0154(1.0F)
        .id_0155(Float.intBitsToFloat(-819524670 - -1918432318))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1743603589) ^ -522012698));
    private final Cls_366 id_2049 = new Cls_366(this, "Trajectory Length")
        .id_0154(Float.intBitsToFloat(924316869 - -170396475))
        .id_0155(Float.intBitsToFloat(2132277634 - 1004796290))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1001985365 ^ 1816586939, 26)));
    private final Cls_366 id_2050 = new Cls_366(this, "Trajecto".concat("ry Width"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(-1983522916 ^ -1976182884, 4)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1620635127) ^ -804722951))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1643176518 ^ -1388564613, 24)))
        .id_0157(Float.intBitsToFloat(-1182501794 - 2045434564));
    private final Cls_366 id_2051 = new Cls_366(this, "Trajectory Glow")
        .id_0154(0.0F)
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-762688301 + 1791131642))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(346723202 ^ -1926074597, 14)));
    private final Cls_208 id_2052 = new Cls_208(this, "Tag Background")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(2096226234) ^ 486248254),
                Float.intBitsToFloat(Integer.rotateLeft(-1702577985 ^ -1702577482, 21)),
                Float.intBitsToFloat(-166657475 + 1264516547),
                Float.intBitsToFloat(1986869995 - 856439531)
            )
        );
    private final Cls_208 id_2053 = new Cls_208(this, "Trajectory Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-666314166 ^ -2050434494, 27)),
                Float.intBitsToFloat(-1034231429 - 2140070267),
                Float.intBitsToFloat(923256934 - -209139610),
                Float.intBitsToFloat(-1212952890 - 1949617862)
            )
        );
    private final class_1542[] id_2054 = new class_1542[1163461400 + -1163461320];
    private final double[] id_2055 = new double[Integer.rotateLeft(-1749347671 ^ -1648684375, 11)];
    private final class_1542[] id_2056 = new class_1542[-542115586 ^ -542115602];
    private final double[] id_2057 = new double[274741175 + -274741159];
    private final Cls_690[] id_2058 = new Cls_690[-1993926911 ^ -1993926895];
    private final Cls_255<Cls_021> id_2059 = this::id_2060;
    private final Cls_255<Cls_657> id_2061 = this::id_2062;
    private static final int id_2063 = -597350251;
    private static final int id_2064 = 1375803597;
    private static final int id_2065 = -1562607522;
    private static final int id_2066 = 2076646396;
    private static final int cm24fyfa4q = 1115060905;
    private static final int qqoc83urdp7m6 = -2121065918;

    public ItemESPModule() {
        for (int var1 = 0; var1 < this.id_2058.length; var1++) {
            this.id_2058[var1] = new Cls_690(Integer.rotateLeft(-1672102922 ^ -1671054346, 17));
        }
    }



    private static float id_2067(Cls_366 var0) {
        int var1 = 1800969233;
        var1 = Integer.rotateLeft(var1 * 1452899695, 27) ^ -354058475;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -623831197;
        if ((var2 ^ var1) != -623831197) {
            int var10000 = (-1316385934 ^ var1) + 1513708851;
        }

        return var0.id_0175();
    }

    private static double id_2068(double var0, double var2, double var4) {
        int var6 = id_2069.id_0450(431946703);
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        int var7 = var6 ^ -705695685;
        if ((var7 ^ var6) != -705695685) {
            int var10000 = (Integer.rotateLeft(-867103756 ^ var6, 12) - -1037168185) * -867103755;
        }

        return class_3532.method_16436(var0, var2, var4);
    }

    private static double id_2070(class_1542 var0) {
        int var1 = 1414563995;
        var1 = Integer.rotateLeft(var1 * 2051340407, 5) ^ -1320170947;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 8);
        int var2 = var1 ^ 667170602;
        if ((var2 ^ var1) != 667170602) {
            int var10000 = (1939128241 ^ var1) + 1513460505;
        }

        return var0.method_23318();
    }

    private boolean id_2071(Cls_690 var1, class_1542 var2, float var3, class_243 var4, int var5) {
        var1.id_1765();
        class_243 var6 = new class_243(
            class_3532.method_16436(var3, var2.field_6014, var2.method_23317()),
            class_3532.method_16436(var3, var2.field_6036, var2.method_23318()),
            class_3532.method_16436(var3, var2.field_5969, var2.method_23321())
        );
        class_243 var7 = var2.method_18798();
        var1.id_2072(var6.method_1020(var4));

        for (int var8 = 0; var8 < var5; var8++) {
            class_243 var9 = var6.method_1019(var7);
            class_3965 var10 = mc.field_1687.method_17742(new class_3959(var6, var9, class_3960.field_17558, class_242.field_1348, var2));
            if (var10.method_17783() != class_240.field_1333) {
                var1.id_2072(var10.method_17784().method_1020(var4));
                return var1.id_2073() > 1;
            }

            var1.id_2072(var9.method_1020(var4));
            var6 = var9;
            var7 = var7.method_1021(var2.method_5799() ? 0.8 : 0.99).method_1031(0.0, -var2.method_56989(), 0.0);
            if (var6.field_1351 < mc.field_1687.method_31607() - 2.0 || var7.method_1027() < 1.0E-6) {
                break;
            }
        }

        return var1.id_2073() > 1;
    }

    private static int BacktrackModule(int var0) {
        int var1 = 95289307;
        var1 = Integer.rotateLeft(var1 * -825371627, 3) ^ 2004722015;
        int var2 = var1 ^ 28972255;
        if ((var2 ^ var1) != 28972255) {
            int var10000 = (68676356 ^ var1) + 830902517;
        }

        return Integer.reverse(var0);
    }

    private void id_2074(class_332 var1, class_1799 var2, Cls_664 var3) {
        String var4 = var2.method_7964().getString();
        if (!var4.isBlank()) {
            String var5 = var2.method_7947() > 1 ? " x" + var2.method_7947() : "";
            float var6 = this.id_2047.id_0175();
            float var7 = Cls_121.id_1890.id_1795(var4, 6.5F);
            float var8 = Cls_121.id_1890.id_1795(var5, 6.5F);
            float var9 = 13.0F + var7 + var8 + 3.0F;
            float var10 = (var3.id_2075 + var3.id_2076 - var9 * var6) * 0.5F;
            float var11 = var3.id_2077 - 14.5F * var6;
            class_4587 var12 = var1.method_51448();
            var12.method_22903();
            var12.method_46416(var10, var11, 0.0F);
            var12.method_22905(var6, var6, 1.0F);
            Cls_097.id_1970(var12, 0.0F, 0.0F, var9, 12.0F, Cls_691.all(1.5F), Cls_349.id_1261(this.id_2052.id_0337().Cls_623()));
            var12.method_22903();
            var12.method_46416(3.0F, 2.0F, 0.0F);
            var12.method_22905(0.5F, 0.5F, 1.0F);
            var1.method_51427(var2, 0, 0);
            var12.method_22909();
            float var13 = 13.0F;
            float var14 = 2.45F;
            Cls_121.id_1890.id_1789(var12, var4, var13, var14, 6.5F, this.id_2078(var2), 0.0F);
            if (!var5.isEmpty()) {
                Cls_121.id_1890.id_1789(var12, var5, var13 + var7, var14, 6.5F, new Color(158, 162, 174), 0.0F);
            }

            var12.method_22909();
        }
    }

    private static CallSite rosje4693l2a0g(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ cm24fyfa4q ^ var1.hashCode() ^ var5 + qqoc83urdp7m6 + var8 * 1619823769) + cm24fyfa4q) ^ qqoc83urdp7m6
                );
            }

            String[] var9 = rmfgyktge(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private void id_2079(Matrix4f var1, int var2, Color var3, float var4, float var5) {
        for (int var6 = 0; var6 < var2; var6++) {
            Cls_690 var7 = this.id_2058[var6];
            int var8 = var7.id_2073();
            if (var8 >= 2) {
                class_287 var9 = class_289.method_1348().method_60827(class_5596.field_27380, class_290.field_1576);

                for (int var10 = 0; var10 < var8; var10++) {
                    float var11 = (float)var10 / (var8 - 1);
                    float var12 = (float)Math.pow(1.0F - var11, 1.350000023841858);
                    float var13 = var12 * var5;
                    int var14 = class_3532.method_15340(Math.round(var3.getAlpha() * var13), 0, 255);
                    int var15 = id_2080(var3, var14);
                    float var16 = var4 * (0.22F + var12 * 0.78F);
                    int var17 = Math.max(0, var10 - 1);
                    int var18 = Math.min(var8 - 1, var10 + 1);
                    double var19 = var7.id_2081(var18) - var7.id_2081(var17);
                    double var21 = var7.id_2082(var18) - var7.id_2082(var17);
                    double var23 = var7.id_2083(var18) - var7.id_2083(var17);
                    double var25 = -var7.id_2081(var10);
                    double var27 = -var7.id_2082(var10);
                    double var29 = -var7.id_2083(var10);
                    double var31 = var21 * var29 - var23 * var27;
                    double var33 = var23 * var25 - var19 * var29;
                    double var35 = var19 * var27 - var21 * var25;
                    double var37 = var31 * var31 + var33 * var33 + var35 * var35;
                    if (var37 < 1.0E-6) {
                        var31 = -var23;
                        var33 = 0.0;
                        var35 = var19;
                        var37 = var31 * var31 + var35 * var35;
                    }

                    double var39 = var37 > 1.0E-6 ? var16 / Math.sqrt(var37) : 0.0;
                    var31 *= var39;
                    var33 *= var39;
                    var35 *= var39;
                    double var41 = var7.id_2081(var10);
                    double var43 = var7.id_2082(var10);
                    double var45 = var7.id_2083(var10);
                    var9.method_22918(var1, (float)(var41 + var31), (float)(var43 + var33), (float)(var45 + var35)).method_39415(var15);
                    var9.method_22918(var1, (float)(var41 - var31), (float)(var43 - var33), (float)(var45 - var35)).method_39415(var15);
                }

                class_286.method_43433(var9.method_60800());
            }
        }
    }

    private static CallSite id_2084(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1171753569;
            var15 = Integer.rotateLeft(var15 * -817808967, 24) ^ 1135505265;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 7);
            int var16 = var15 ^ 1241328652;
            if ((var16 ^ var15) != 1241328652) {
                int var10000 = (204121709 ^ var15) - 763803552;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2065 ^ var1.hashCode() ^ var5 + id_2066 ^ var8 * 1308667031 ^ id_2065, 15) ^ id_2066);
            }

            String[] var9 = id_2085(new String(var7));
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

    private void id_2060(Cls_021 var1) {
        int var9 = -1127774612;
        var9 = Integer.rotateLeft(var9 * -1641560823, 23) ^ -1715932169;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 29);
        int var10 = var9 ^ -368625784;
        if ((var10 ^ var9) != -368625784) {
            int var10000 = (1455469028 ^ var9) - -463669744;
        }

        if (this.id_2043.id_0179() && mc.field_1724 != null && mc.field_1687 != null && !mc.field_1690.field_1842) {
            int var2 = this.id_2086(this.id_2054, this.id_2055, Math.round(this.id_2046.id_0175()), false);
            if (var2 != 0) {
                Cls_047.id_0648();

                try {
                    Cls_721 var3 = var1.id_0821();
                    float var4 = var1.Cls_077();

                    for (int var5 = 0; var5 < var2; var5++) {
                        class_1542 var6 = this.id_2054[var5];
                        this.id_2054[var5] = null;
                        if (var6 != null) {
                            Cls_664 var7 = this.id_2087(var6, var4);
                            if (var7 != null) {
                                this.id_2074(var3, var6.method_6983(), var7);
                            }
                        }
                    }
                } finally {
                    Cls_047.id_0657();
                }
            }
        }
    }

    private Color id_2078(class_1799 var1) {
        int var4 = id_2069.id_0450(1246168372);
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 16);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -507830594;
        if ((var5 ^ var4) != -507830594) {
            int var10000 = Integer.rotateRight(-1409541238 ^ var4, 8) + -672860943;
        }

        class_5251 var2 = var1.method_7964().method_10866().method_10973();
        if (var2 != null) {
            return new Color(var2.method_27716());
        }

        Integer var3 = var1.method_7932().method_58413().method_532();
        return var3 == null ? Color.WHITE : new Color(var3);
    }

    private boolean Cls_015(class_1542 var1) {
        int var3 = 523035420;
        var3 = Integer.rotateLeft(var3 * -1972033233, 26) ^ -1812115733;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 4);
        int var4 = var3 ^ 6039373;
        if ((var4 ^ var3) != 6039373) {
            int var10000 = (527483985 ^ var3) + -934892221;
        }

        if (!var1.method_24828() && !var1.method_5799() && !id_2088(var1)) {
            class_243 var2 = var1.method_18798();
            return var2.field_1351 < Double.longBitsToDouble(5370610323663417753L ^ -726127085773462046L)
                && id_2089(var2) >= Double.longBitsToDouble(-7067783649290155874L ^ -6714859530989139810L);
        } else {
            return false;
        }
    }

    private Cls_664 id_2087(class_1542 var1, float var2) {
        int var23 = 1754012922;
        var23 = Integer.rotateLeft(var23 * -1246360241, 26) ^ 1340393661;
        var23 = System.identityHashCode(this) ^ var23;
        var23 = Float.floatToIntBits(var2) ^ var23;
        int var24 = var23 ^ -516484020;
        if ((var24 ^ var23) != -516484020) {
            int var10000 = (-1984231242 ^ var23) + -1533463798;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        double var3 = class_3532.method_16436(var2, var1.field_6014, id_2090(var1));
        double var5 = class_3532.method_16436(var2, var1.field_6036, var1.method_23318());
        double var7 = id_2068(var2, var1.field_5969, var1.method_23321());
        class_238 var9 = id_2091(var1.method_5829(), var3 - id_2092(var1), var5 - id_2070(var1), var7 - id_2093(var1));
        float var10 = Float.intBitsToFloat(1788338463 - -350756576);
        float var11 = Float.intBitsToFloat(1514002579 + 625092460);
        float var12 = Float.intBitsToFloat(-126744366 ^ 118355757);
        float var13 = Float.intBitsToFloat(-357255476 + 348866867);
        boolean var14 = false;

        for (int var15 = 0; var15 < 3736157 + -3736149; var15++) {
            double var16 = (var15 & 1) == 0 ? var9.field_1323 : var9.field_1320;
            double var18 = (var15 & 2) == 0 ? var9.field_1322 : var9.field_1325;
            double var20 = (var15 & 4) == 0 ? var9.field_1321 : var9.field_1324;
            Vector2f var22 = id_2094(var16, var18, var20);
            if (var22.x != Float.intBitsToFloat(-2096149578 ^ -59722679) && var22.y != Float.intBitsToFloat(638607520 ^ 1500487519)) {
                var14 = true;
                var10 = Math.min(var10, var22.x);
                var11 = Math.min(var11, var22.y);
                var12 = Math.max(var12, var22.x);
                var13 = Math.max(var13, var22.y);
            }
        }

        return var14 ? new Cls_664(var10, var11, var12, var13) : null;
    }

    private void id_2062(Cls_657 var1) {
        int var9 = -1210035495;
        var9 = Integer.rotateLeft(var9 * 918413263, 19) ^ 470634110;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 5);
        int var10 = var9 ^ -821347258;
        if ((var10 ^ var9) != -821347258) {
            int var10000 = (2028695199 ^ var9) - -2034392311;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (this.id_2044.id_0179() && mc.field_1724 != null && mc.field_1687 != null) {
            int var2 = this.id_2086(this.id_2056, this.id_2057, Math.round(this.id_2048.id_0175()), true);
            if (var2 != 0) {
                class_243 var3 = var1.id_2095().method_19326();
                int var4 = 0;
                int var5 = Math.round(this.id_2049.id_0175());

                for (int var6 = 0; var6 < var2; var6++) {
                    class_1542 var7 = this.id_2056[var6];
                    this.id_2056[var6] = null;
                    if (var7 != null) {
                        Cls_690 var8 = this.id_2058[var4];
                        if (this.id_2071(var8, var7, var1.id_0333(), var3, var5)) {
                            var4++;
                        }
                    }
                }

                if (var4 > 0) {
                    this.Cls_238(var1.id_0335(), var4);
                }
            }
        }
    }

    private int id_2086(class_1542[] var1, double[] var2, int var3, boolean var4) {
        try {
            int var16 = -1372273065;
            var16 = Integer.rotateLeft(var16 * -199769531, 16) ^ 663690276;
            var16 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var16;
            var16 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var16;
            int var17 = var16 ^ 264498822;
            if ((var17 ^ var16) != 264498822) {
                int var10000 = (-1577637679 ^ var16) - -1100484153;
            }

            if ((271 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var18) {
            throw null;
        }

        if (!id_2096()) {
            Cls_834.id_0022();
        }

        int var5 = Math.min(var1.length, Math.max(1, var3));
        int var6 = 0;
        double var7 = id_2067(this.id_2045) * this.id_2045.id_0175();

        for (class_1297 var10 : mc.field_1687.method_18112()) {
            if (var10 instanceof class_1542 var11 && !var11.method_31481() && !var11.method_6983().method_7960() && (!var4 || this.Cls_015(var11))) {
                double var12 = mc.field_1724.method_5858(var11);
                if (!(var12 > var7)) {
                    if (var6 < var5) {
                        var1[var6] = var11;
                        var2[var6] = var12;
                        var6++;
                    } else {
                        int var14 = 0;

                        for (int var15 = 1; var15 < var6; var15++) {
                            if (var2[var15] > var2[var14]) {
                                var14 = var15;
                            }
                        }

                        if (var12 < var2[var14]) {
                            var1[var14] = var11;
                            var2[var14] = var12;
                        }
                    }
                }
            }
        }

        return var6;
    }

    private static boolean id_2088(class_1542 var0) {
        int var1 = 1662210913;
        var1 = Integer.rotateLeft(var1 * 799184605, 12) ^ -593289076;
        int var2 = var1 ^ -716405106;
        if ((var2 ^ var1) != -716405106) {
            int var10000 = (-1235233297 ^ var1) + -932016964;
        }

        return var0.method_5869();
    }

    private static String[] rmfgyktge(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_2093(class_1542 var0) {
        int var1 = -1925833142;
        var1 = Integer.rotateLeft(var1 * -126912605, 19) ^ 748916347;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 696389910;
        if ((var2 ^ var1) != 696389910) {
            int var10000 = (-1531703460 ^ var1) + 1226906051;
        }

        return var0.method_23321();
    }

    private static int id_2097(Color var0) {
        int var1 = 1908887474;
        var1 = Integer.rotateLeft(var1 * -1115515409, 10) ^ 2078986695;
        int var2 = var1 ^ -1650256451;
        if ((var2 ^ var1) != -1650256451) {
            int var10000 = (-328967665 ^ var1) - -1245325238;
        }

        return var0.getRGB();
    }

    private static double id_2092(class_1542 var0) {
        int var1 = -1416401234;
        var1 = Integer.rotateLeft(var1 * -978577235, 11) ^ 2049977515;
        int var2 = var1 ^ 190754278;
        if ((var2 ^ var1) != 190754278) {
            int var10000 = (-1597127864 ^ var1) - -647620688;
        }

        return var0.method_23317();
    }

    private static class_238 id_2091(class_238 var0, double var1, double var3, double var5) {
        int var7 = 348951330;
        var7 = Integer.rotateLeft(var7 * 231346693, 13) ^ 328878237;
        int var8 = var7 ^ 1405776988;
        if ((var8 ^ var7) != 1405776988) {
            int var10000 = (1191634814 ^ var7) - -1022154125;
        }

        return var0.method_989(var1, var3, var5);
    }

    private static boolean id_2096() {
        int var0 = 723677832;
        var0 = Integer.rotateLeft(var0 * -1640344675, 10) ^ -2072263836;
        int var1 = var0 ^ -1999723550;
        if ((var1 ^ var0) != -1999723550) {
            int var10000 = (-1544760982 ^ var0) + 514099497;
        }

        return Cls_834.id_0021();
    }

    private static Vector2f id_2094(double var0, double var2, double var4) {
        int var6 = 804741890;
        var6 = Integer.rotateLeft(var6 * -1158831711, 12) ^ -1724035065;
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var6, 5);
        int var7 = var6 ^ -261494652;
        if ((var7 ^ var6) != -261494652) {
            int var10000 = (-543257722 ^ var6) - 913868291;
        }

        return Cls_047.id_0701(var0, var2, var4);
    }

    private static String[] id_2085(String var0) {
        int var1 = -1939329817;
        var1 = Integer.rotateLeft(var1 * -872575867, 5) ^ 1162846900;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1758436634;
        if ((var2 ^ var1) != -1758436634) {
            int var10000 = (458771969 ^ var1) + -845292754;
        }

        return var0.split("\u0005\u0016", -1);
    }

    private static int id_2080(Color var0, int var1) {
        try {
            int var2 = 2108495159;
            var2 = Integer.rotateLeft(var2 * -341955197, 25) ^ 1881719570;
            int var3 = var2 ^ -1234231035;
            if ((var3 ^ var2) != -1234231035) {
                int var10000 = (-876465102 ^ var2) - 709500265;
            }

            if ((849 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return class_3532.method_15340(var1, 0, -1757004769 ^ -1757004576) << Integer.rotateLeft(-590526773 ^ -590002485, 16)
            | id_2097(var0) & (BacktrackModule(1735960640) ^ 48947481);
    }

    private static String id_2098(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1965175594;
            var6 = Integer.rotateLeft(var6 * -1176096991, 28) ^ 805777756;
            var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 20);
            var6 = var1 ^ var6;
            int var7 = var6 ^ 546404391;
            if ((var7 ^ var6) != 546404391) {
                int var10000 = (-1437813519 ^ var6) - 902025503;
            }

            if ((146 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -817990257) + var5 ^ id_2063, 17) ^ var2 + id_2064);
        }

        return new String(var4);
    }

    private static double id_2089(class_243 var0) {
        int var1 = 1827953909;
        var1 = Integer.rotateLeft(var1 * -870021233, 23) ^ 1334781241;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -825658680;
        if ((var2 ^ var1) != -825658680) {
            int var10000 = (-1573048771 ^ var1) - -603443145;
        }

        return var0.method_1027();
    }

    private void Cls_238(class_4587 var1, int var2) {
        Color var3 = this.Cls_089.id_0179() ? new Color(Cls_217.id_1905().getRGB(), true) : new Color(this.id_2053.id_0337().Cls_623(), true);
        float var4 = 0.06F + this.id_2050.id_0175() * 0.07F;
        float var5 = this.id_2051.id_0175();
        Matrix4f var6 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        if (var5 > 0.0F) {
            this.id_2079(var6, var2, var3, var4 * 3.3F, 0.18F * var5);
            this.id_2079(var6, var2, var3, var4 * 1.8F, 0.34F * var5);
        }

        this.id_2079(var6, var2, var3, var4, 0.86F);
        RenderSystem.depthMask(true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static double id_2090(class_1542 var0) {
        int var1 = id_2069.id_0450(1870249950);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 2004702215;
        if ((var2 ^ var1) != 2004702215) {
            int var10000 = (Integer.rotateLeft(402975705 ^ var1, 6) + -319410558) * 402975705;
            var10000 = (int)(-2686883281456796849L ^ var1 ^ 8554731640649685181L);
        }

        return var0.method_23317();
    }
}
