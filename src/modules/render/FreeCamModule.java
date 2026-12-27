package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_7172;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

@ModuleInfo(name = "FreeCam", category = ModuleCategory.Cls_213, desc = "Detaches the camera from your player")
public class FreeCamModule extends ModuleBase {
    private static FreeCamModule id_2099;
    public final Cls_366 id_2100 = new Cls_366(this, "Speed")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    public final Cls_366 id_2101 = new Cls_366(this, "Motion Y")
        .id_0154(0.1F)
        .id_0155(5.0F)
        .id_0156(0.05F)
        .id_0157(0.3F);
    public final Cls_214 id_2102 = new Cls_214(this, "SpeedModule Chunk Cull").id_0305(false);
    public final Cls_575 id_2103 = new Cls_575(this, "Render Position");
    public final Cls_743 id_0642 = new Cls_743(this.id_2103, "Hitbox").id_1416();
    public final Cls_743 id_2104 = new Cls_743(this.id_2103, "Player");
    public final Cls_208 Cls_756 = new Cls_208(this, "Hitbox Fill", this::id_2105)
        .id_0303(
            new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                100.0F
            )
        );
    public final Cls_208 id_2106 = new Cls_208(this, "Hitbox Outline", this::id_2107)
        .id_0303(
            new Cls_349(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private boolean id_2108;
    private boolean id_2109;
    private boolean id_2110;
    private float id_2111;
    private float id_1387;
    private float id_2112;
    private float id_2113;
    private double id_2114;
    private double Cls_288;
    private double Cls_820;
    private double id_2115;
    private double id_2116;
    private double id_2117;
    private float id_2118;
    private float id_2119;
    private final Cls_255<Cls_517> id_2120 = FreeCamModule::id_2121;
    private final Cls_255<Cls_451> id_2122 = this::id_2123;
    private final Cls_255<Cls_657> id_2124 = this::id_2125;
    private final Cls_255<Cls_024> id_2126 = this::id_2127;
    private static final int id_2128 = -160290377;
    private static final int id_2129 = 1038713110;

    public FreeCamModule() {
        id_2099 = this;
    }

    @Override
    public void nt() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_2108 = id_2132(mc.field_1724);
            mc.field_1724.method_5875(true);
            this.id_2109 = (Boolean)mc.field_1690.method_42448().method_41753();
            Cls_601(mc.field_1690).method_41748(false);
            if (this.id_2102.id_0179()) {
                mc.field_1730 = false;
            }

            this.id_2111 = mc.field_1724.method_36454();
            this.id_1387 = mc.field_1724.method_36455();
            this.id_2112 = this.id_2111;
            this.id_2113 = this.id_1387;
            this.id_2114 = id_2133(mc.field_1724);
            this.Cls_288 = mc.field_1724.method_23320();
            this.Cls_820 = mc.field_1724.method_23321();
            this.id_2115 = this.id_2114;
            this.id_2116 = this.Cls_288;
            this.id_2117 = this.Cls_820;
            this.id_2110 = id_2134(mc.field_1724);
            this.id_2118 = mc.field_1724.method_36454();
            this.id_2119 = id_2135(mc.field_1724);
            mc.field_1724.method_18799(class_243.field_1353);
        } else {
            this.Cls_368(false);
        }
    }

    @Override
    public void nc() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null) {
            mc.field_1724.method_5875(this.id_2108);
            mc.field_1724.method_18799(class_243.field_1353);
        }

        id_2136(mc.field_1690).method_41748(this.id_2109);
        mc.field_1730 = true;
    }

    private double id_2137(double var1, double var3, float var5) {
        double var6 = 0.0;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var6 = var1 + (var3 - var1) * var5;
        return var6;
    }

    public float id_2138() {
        return (float)this.id_2137(this.id_2112, this.id_2111, mc.method_61966().method_60637(true));
    }

    public float id_2139() {
        return (float)id_2140(this, this.id_2113, this.id_1387, id_2141(mc).method_60637(true));
    }

    public float id_2142() {
        return this.id_2119;
    }

    private static class_7172 Cls_601(class_315 var0) {
        return var0.method_42448();
    }

    private static boolean id_2134(class_746 var0) {
        return var0.method_24828();
    }

    public class_243 id_2144() {
        return this.id_2145();
    }

    public float id_2146() {
        return this.id_2118;
    }

    public boolean id_2147() {
        return mc.field_1724 != null;
    }

    public boolean id_2148() {
        return this.id_0007() && this.id_2103.id_0343() == this.id_2104;
    }

    private static String IModule(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 1371633211 ^ var2 ^ var5 * -629506809 ^ id_2128, 22) ^ id_2129);
        }

        return new String(var4);
    }

    private static boolean id_2132(class_746 var0) {
        return var0.method_5740();
    }

    private static double id_2133(class_746 var0) {
        return var0.method_23317();
    }

    private static float id_2135(class_746 var0) {
        return var0.method_36455();
    }

    private static class_7172 id_2136(class_315 var0) {
        return var0.method_42448();
    }

    private static double id_2149(class_243 var0, class_243 var1) {
        return var0.method_1025(var1);
    }

    private static String[] rgu7ozp397(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_2150(float var0) {
        return class_3532.method_15362(var0);
    }

    private static double id_2151(class_243 var0, class_243 var1) {
        return var0.method_1025(var1);
    }

    private static float id_2152(float var0) {
        return class_3532.method_15374(var0);
    }

    private static double id_2153(double var0) {
        return Math.cos(var0);
    }

    private static class_240 id_2154(class_239 var0) {
        return var0.method_17783();
    }

    private static double id_1572(double var0) {
        return Math.toRadians(var0);
    }

    private static int id_2155(class_2338 var0) {
        return var0.method_10260();
    }

    private static int id_2156(class_2338 var0) {
        return var0.method_10264();
    }

    private static float[] id_2157(class_243 var0, class_243 var1) {
        return Cls_187.id_1224(var0, var1);
    }

    private static int id_2158(class_2338 var0) {
        return var0.method_10264();
    }

    private static double id_2159(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static class_9779 id_2141(class_310 var0) {
        return var0.method_61966();
    }

    private static double id_2160(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static boolean id_2161(class_304 var0) {
        return var0.method_1434();
    }

    private static float Cls_012(Cls_366 var0) {
        return var0.id_1840();
    }

    private static int id_2162(class_2338 var0) {
        return var0.method_10263();
    }

    private static String[] id_2163(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_2338 id_2164(class_3965 var0) {
        return var0.method_17777();
    }

    private static double id_2140(FreeCamModule var0, double var1, double var3, float var5) {
        return var0.id_2137(var1, var3, var5);
    }

    private static double Cls_295(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static double id_2165(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static boolean id_2166() {
        return Cls_834.id_0025();
    }

    private static class_9779 id_2167(class_310 var0) {
        return var0.method_61966();
    }

    private static class_240 id_2168(class_3965 var0) {
        return var0.method_17783();
    }

    private static boolean id_2169(class_304 var0) {
        return var0.method_1434();
    }

    public boolean id_2170() {
        return this.id_2110;
    }

    public static FreeCamModule id_1990() {
        return id_2099;
    }

    public double id_2171() {
        return this.id_2137(this.id_2115, this.id_2114, id_2167(mc).method_60637(true));
    }

    public double Cls_323() {
        return id_2160(this, this.id_2117, this.Cls_820, mc.method_61966().method_60637(true));
    }

    public boolean id_0542() {
        if (mc.field_1724 == null) {
            return false;
        }

        class_243 var1 = Cls_187.id_2172(mc.field_1724);
        class_243 var2 = new class_243(this.id_2114, this.Cls_288, this.Cls_820);
        return var1.method_1025(var2) > 1.0;
    }

    public double id_2173() {
        return id_2159(this, this.id_2116, this.Cls_288, mc.method_61966().method_60637(true));
    }

    private void id_2125(Cls_657 var1) {
        if (mc.field_1724 != null && this.id_2103.id_0343() == this.id_0642) {
            class_238 var2 = mc.field_1724.method_5829();
            Cls_653.id_2174(false);
            RenderSystem.setShader(class_10142.field_53876);
            class_4587 var3 = var1.id_0335();
            var3.method_22903();
            Cls_653.Cls_510(var3);
            class_289 var4 = class_289.method_1348();
            Cls_349 var5 = this.Cls_756.id_0337();
            Cls_349 var6 = this.id_2106.id_0337();
            if (var5.id_0326() > 0.0F) {
                class_287 var7 = var4.method_60827(class_5596.field_27382, class_290.field_1576);
                id_1594.id_2175(var3, var7, var2, var5);
                Cls_653.id_2176(var7);
            }

            if (var6.id_0326() > 0.0F) {
                RenderSystem.lineWidth(2.0F);
                class_287 var11 = var4.method_60827(class_5596.field_29344, class_290.field_1576);
                id_1594.id_2177(var3, var11, var2, var6);
                Cls_653.id_2176(var11);
            }

            var3.method_22909();
            Cls_653.id_2178();
            RenderSystem.lineWidth(1.0F);
        }
    }

    private void id_2179(class_243 var1) {
        if (!id_2166()) {
            float[] var2 = id_2157(Cls_187.id_2172(mc.field_1724), var1);
            this.id_2118 = var2[0];
            this.id_2119 = var2[1];
            return;
        }

        throw null;
    }

    private void id_2127(Cls_024 var1) {
        if (Cls_834.id_0021()) {
            if (mc.field_1724 != null) {
                block1: {
                    if (mc.field_1690.field_1904.method_1434()) {
                        if (!mc.field_1724.method_6047().method_31574(class_1802.field_8634)) {
                            if (!mc.field_1724.method_6079().method_31574(class_1802.field_8634)) {
                                break block1;
                            }
                        }

                        this.Cls_368(false);
                        return;
                    }
                }

                mc.field_1724.method_5875(true);
                if (mc.field_1724.method_18798().method_1027() < 0.001) {
                    mc.field_1724.method_18799(class_243.field_1353);
                }

                if (mc.field_1724.method_24828() != this.id_2110) {
                    this.id_2110 = mc.field_1724.method_24828();
                }

                this.id_2112 = this.id_2111;
                this.id_2113 = this.id_1387;
                this.id_2111 = mc.field_1724.method_36454();
                this.id_1387 = mc.field_1724.method_36455();
                this.id_2115 = this.id_2114;
                this.id_2116 = this.Cls_288;
                this.id_2117 = this.Cls_820;
                this.id_2180();
                if (!this.id_0542()) {
                    this.id_2118 = this.id_2111;
                    this.id_2119 = this.id_1387;
                    return;
                }

                block2: {
                    if (mc.field_1765 != null) {
                        if (mc.field_1765.method_17783() != class_240.field_1333) {
                            this.id_2179(mc.field_1765.method_17784());
                            break block2;
                        }
                    }

                    this.id_2118 = this.id_2111;
                    this.id_2119 = this.id_1387;
                }

                return;
            }

            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    public class_3965 id_2181(class_3965 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && var1 != null) {
            class_2338 var2 = var1.method_17777();
            class_243 var3 = Cls_187.id_2172(mc.field_1724);
            double var4 = mc.field_1724.method_55754();
            double var6 = var4 * var4;
            class_243 var8 = id_2182(var2, var3);
            if (id_2149(var3, var8) > var6) {
                return null;
            }

            class_3965 var9 = mc.field_1687
                .method_17742(new class_3959(var3, var1.method_17784(), class_3960.field_17559, class_242.field_1348, mc.field_1724));
            if (id_2168(var9) == class_240.field_1332 && id_2164(var9).equals(var2)) {
                return var9;
            }

            var9 = mc.field_1687.method_17742(new class_3959(var3, class_243.method_24953(var2), class_3960.field_17559, class_242.field_1348, mc.field_1724));
            if (var9.method_17783() == class_240.field_1332 && var9.method_17777().equals(var2)) {
                return var9;
            }

            class_243 var10 = id_2183(var2, var1.method_17780());
            return id_2151(var3, var10) > var6 ? null : new class_3965(var10, var1.method_17780(), var2, false);
        } else {
            return null;
        }
    }

    public float id_2184() {
        return class_3532.method_15363(
            this.id_2119, -90.0F, 90.0F
        );
    }

    public float id_2185() {
        return class_3532.method_15393(this.id_2118);
    }

    private static class_243 id_2182(class_2338 var0, class_243 var1) {
        double var2 = id_2165(var1.field_1352, var0.method_10263(), var0.method_10263() + 1.0);
        double var4 = id_2129(var1.field_1351, id_2156(var0), var0.method_10264() + 1.0);
        double var6 = Cls_295(var1.field_1350, var0.method_10260(), var0.method_10260() + 1.0);
        return new class_243(var2, var4, var6);
    }

    // $VF: Unable to simplify switch on enum
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private static class_243 id_2183(class_2338 var0, class_2350 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        double var2 = var0.method_10263() + 0.5;
        double var4 = var0.method_10264() + 0.5;
        double var6 = var0.method_10260() + 0.5;

        return switch (var1.ordinal()) {
            case 1 -> new class_243(var2, var0.method_10264() + 1.0, var6);
            case 2 -> new class_243(var2, id_2158(var0), var6);
            case 3 -> new class_243(var2, var4, id_2155(var0));
            case 4 -> new class_243(var2, var4, var0.method_10260() + 1.0);
            case 5 -> new class_243(var0.method_10263(), var4, var6);
            case 6 -> new class_243(id_2162(var0) + 1.0, var4, var6);
            default -> throw new MatchException(null, null);
        };
    }

    private class_243 id_2145() {
        class_243 var3 = null;

        block1: {
            if (mc.field_1765 != null) {
                if (id_2154(mc.field_1765) != class_240.field_1333) {
                    var3 = mc.field_1765.method_17784();
                    break block1;
                }
            }

            class_243 var1 = new class_243(this.id_2114, this.Cls_288, this.Cls_820);
            class_243 var2 = id_2187(this.id_2111, this.id_1387);
            var3 = var1.method_1019(var2.method_1021(60.0));
        }

        return var3;
    }

    private static class_243 id_2187(float var0, float var1) {
        float var2 = (float)Math.toRadians(var0);
        float var3 = (float)Math.toRadians(var1);
        float var4 = id_2150(-var3);
        return new class_243(-class_3532.method_15374(var2) * var4, -id_2152(-var3), class_3532.method_15362(var2) * var4);
    }

    private void id_2180() {
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;

        var1 = 0.0;
        var3 = 0.0;
        if (mc.field_1690.field_1894.method_1434()) {
            var1++;
        }

        if (id_2169(mc.field_1690.field_1881)) {
            var1--;
        }

        if (mc.field_1690.field_1913.method_1434()) {
            var3++;
        }

        if (mc.field_1690.field_1849.method_1434()) {
            var3--;
        }

        block1: {
            var5 = id_1572(this.id_2111);
            if (var1 == 0.0) {
                if (var3 == 0.0) {
                    break block1;
                }
            }

            var7 = Math.sqrt(var1 * var1 + var3 * var3);
            var1 /= var7;
            var3 /= var7;
            this.id_2114 = this.id_2114 + (-Math.sin(var5) * var1 + id_2153(var5) * var3) * this.id_2100.id_1840();
            this.Cls_820 = this.Cls_820 + (Math.cos(var5) * var1 + Math.sin(var5) * var3) * this.id_2100.id_1840();
        }

        if (id_2161(mc.field_1690.field_1903)) {
            this.Cls_288 = this.Cls_288 + this.id_2101.id_1840();
        }

        if (mc.field_1690.field_1832.method_1434()) {
            this.Cls_288 = this.Cls_288 - Cls_012(this.id_2101);
        }
    }

    private static double id_2129(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private boolean id_2105() {
        return this.id_2103.id_0343() != this.id_0642;
    }

    private boolean id_2107() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_2103.id_0343() != this.id_0642;
        }
    }

    private void id_2123(Cls_451 var1) {
        if (this.id_0007()) {
            this.Cls_368(false);
        }
    }

    private static void id_2121(Cls_517 var0) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        var0.id_0511(0.0F);
        var0.id_0512(0.0F);
        var0.id_2188(false);
        var0.id_1547(false);
        var0.id_0494(false);
    }
}
