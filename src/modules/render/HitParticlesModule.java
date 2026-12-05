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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Particles", category = ModuleCategory.Cls_213, desc = "Creates particles when you hit or get hit")
public class HitParticlesModule extends ModuleBase {
    private final Cls_575 id_2905 = new Cls_575(this, "Mode");
    private final Cls_743 id_2145 = new Cls_743(this.id_2905, "Orbiz");
    private final Cls_743 id_1729 = new Cls_743(this.id_2905, "Stars");
    private final Cls_743 id_2906 = new Cls_743(this.id_2905, "Hearts");
    private final Cls_743 id_2907 = new Cls_743(this.id_2905, "Bloom");
    public final Cls_208 id_2908 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(1858419697 ^ 767179761),
                Float.intBitsToFloat(1141043029 + -20639573),
                Float.intBitsToFloat(Integer.reverse(1154177725) ^ -7154910),
                Float.intBitsToFloat(-1443279381 ^ -360296981)
            )
        );
    private final Cls_366 id_2909 = new Cls_366(this, "Count")
        .id_0154(Float.intBitsToFloat(130450947 - -947485181))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-1810504873 ^ -1814699178, 30)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(1850849349) ^ -479360394));
    private final Cls_366 id_2910 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(-1813319294 - 1453204661))
        .id_0155(Float.intBitsToFloat(-972047221 - -2029011829))
        .id_0156(Float.intBitsToFloat(-1557752331 + -1728233195))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-1758046116 ^ -1758046212, 18)));
    public final Cls_366 id_2911 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(-446938735 ^ -631488111))
        .id_0155(Float.intBitsToFloat(2011861710 - 933925582))
        .id_0156(Float.intBitsToFloat(-481221745 ^ -560074942))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-674260685 ^ -674339021, 13)));
    private final Cls_366 id_2912 = new Cls_366(this, "Spread")
        .id_0154(Float.intBitsToFloat(-1785561329 ^ -1456363515))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1153270960) ^ 885513031))
        .id_0156(Float.intBitsToFloat(-338684050 ^ -671891356))
        .id_0157(Float.intBitsToFloat(561272637 - -472874957));
    public final Cls_366 id_2913 = new Cls_366(this, "Gravity")
        .id_0154(Float.intBitsToFloat(1733677575 + -733084413))
        .id_0155(Float.intBitsToFloat(614729188 - -408009899))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-2078845850) ^ 1554643534))
        .id_0157(Float.intBitsToFloat(Integer.reverse(327100559) ^ -849265593));
    public final Cls_366 id_2914 = new Cls_366(this, "Fade Speed")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(846496058 ^ 1973924361, 3)))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(726081018 ^ 1294038036, 21)))
        .id_0157(1.0F);
    public final Cls_214 id_2915 = new Cls_214(this, "Color Animation").id_0305(false);
    private final CopyOnWriteArrayList<Cls_632> id_0750 = new CopyOnWriteArrayList<>();
    private int id_2694 = -1;
    private final Cls_255<Cls_048> id_2916 = this::id_2917;
    private final Cls_255<Cls_832> id_2918 = this::id_2919;
    private final Cls_255<Cls_657> id_1512 = this::id_2920;
    private static final int id_1035 = -1663413067;
    private static final int id_2921 = 577110463;
    private static final int id_2922 = -842821824;
    private static final int id_2923 = -866250355;
    private static final int kokhmjbj73ai = 159298266;
    private static final int rvtbgro0tg96m = 1116394278;



    @Override
    public void nc() {
        int var1 = -2018033093;
        var1 = Integer.rotateLeft(var1 * 738938519, 3) ^ 649597861;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -282179021;
        if ((var2 ^ var1) != -282179021) {
            int var10000 = (1754859528 ^ var1) - -27653957;
        }

        this.id_0750.clear();
        this.id_2694 = -1;
    }

    private void id_2924() {
        for (Cls_632 var2 : this.id_0750) {
            if (var2.id_2925()) {
                this.id_0750.remove(var2);
            }
        }
    }

    private static CallSite Cls_469(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1264393554;
            var15 = Integer.rotateLeft(var15 * -105015769, 14) ^ 1410737833;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 18);
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -1529016992;
            if ((var16 ^ var15) != -1529016992) {
                int var10000 = (-276819918 ^ var15) + 544821175;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2922 ^ var1.hashCode() ^ var5 + id_2923 ^ var8 * 1788108923 ^ id_2922, 22) ^ id_2923);
            }

            String[] var9 = id_2926(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_2927(class_4587 var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.field_1773.method_19418().method_19326().field_1352;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.field_1773.method_19418().method_19326().field_1351 + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.field_1773.method_19418().method_19326().field_1350;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10 * 0.4F);
            var1.method_22903();
            var1.method_22904(var4, var6, var8);
            var1.method_22905(this.id_2910.id_0175(), this.id_2910.id_0175(), this.id_2910.id_0175());
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(class_10142.field_53876);
            Matrix4f var12 = var1.method_23760().method_23761();

            for (double var16 : new double[]{0.3, 0.5, 0.7}) {
                class_287 var18 = class_289.method_1348().method_60827(class_5596.field_27381, class_290.field_1576);

                for (int var19 = 0; var19 <= 20; var19++) {
                    float var20 = (float)(Math.sin(var19 * 56.548656F / 180.0F) * var16);
                    float var21 = (float)(Math.cos(var19 * 56.548656F / 180.0F) * var16);
                    var18.method_22918(var12, var20, var21, 0.0F)
                        .method_22915(var11.getRed() / 255.0F, var11.getGreen() / 255.0F, var11.getBlue() / 255.0F, var11.getAlpha() / 255.0F);
                }

                class_286.method_43433(var18.method_60800());
            }

            RenderSystem.disableBlend();
            var1.method_22909();
        }
    }

    private void id_2934(class_4587 var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.field_1773.method_19418().method_19326().field_1352;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.field_1773.method_19418().method_19326().field_1351 + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.field_1773.method_19418().method_19326().field_1350;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10);
            float var12 = this.id_2910.id_0175() / 2.0F;
            var1.method_22903();
            var1.method_22904(var4, var6, var8);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            var1.method_22907(class_7833.field_40718.rotationDegrees(var2.id_2935));
            Matrix4f var13 = var1.method_23760().method_23761();
            class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
            var14.method_22918(var13, -var12, var12, 0.0F)
                .method_22913(0.0F, 1.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, var12, var12, 0.0F)
                .method_22913(1.0F, 1.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, var12, -var12, 0.0F)
                .method_22913(1.0F, 0.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.method_22918(var13, -var12, -var12, 0.0F)
                .method_22913(0.0F, 0.0F)
                .method_1336(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            class_286.method_43433(var14.method_60800());
            var1.method_22909();
        }
    }

    private void id_2917(Cls_048 var1) {
        int var4 = 517029503;
        var4 = Integer.rotateLeft(var4 * 1575360575, 25) ^ -307023757;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ -662502022;
        if ((var5 ^ var4) != -662502022) {
            int var10000 = (-967689467 ^ var4) - 1247380776;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_0453() instanceof class_1309 var2 && var2.method_5805()) {
            this.id_2936(var2.method_19538().method_1031(0.0, var2.method_17682() / Double.longBitsToDouble(4034380477956703238L ^ 8646066496384091142L), 0.0));
        }
    }

    private void id_2936(class_243 var1) {
        int var6 = 1982107751;
        var6 = Integer.rotateLeft(var6 * -834681399, 11) ^ 1138675834;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        int var7 = var6 ^ 389908901;
        if ((var7 ^ var6) != 389908901) {
            int var10000 = (1629034946 ^ var6) - 1593919425;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        int var3 = Math.round(this.id_2909.id_0175());
        float var4 = this.id_2912.id_0175();

        for (int var5 = 0; var5 < var3; var5++) {
            this.id_0750
                .add(
                    new Cls_632(
                        this,
                        var1.field_1352,
                        var1.field_1351,
                        var1.field_1350,
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextFloat(0.0F, Float.intBitsToFloat(-1915995246 - 1243102098)),
                        id_2937(var2, id_2938(-2100515165 ^ -1016287581), Float.intBitsToFloat(-1433323541 + -1743861739)),
                        this.id_0750.size()
                    )
                );
        }
    }

    private void id_2920(Cls_657 var1) {
        int var2 = 1772379377;
        var2 = Integer.rotateLeft(var2 * 2100776155, 10) ^ 877403454;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 13);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 861211737;
        if ((var3 ^ var2) != 861211737) {
            int var10000 = (1525764264 ^ var2) + 1014002429;
        }

        this.id_2939(var1);
    }

    private void id_2939(Cls_657 var1) {
        if (!this.id_0750.isEmpty() && mc.field_1773 != null && mc.field_1773.method_19418() != null) {
            if (this.id_2145.id_0328()) {
                for (Cls_632 var6 : this.id_0750) {
                    this.id_2927(var1.id_0335(), var6, var1.id_0333());
                }
            } else {
                class_2960 var2;
                if (this.id_2906.id_0328()) {
                    var2 = Moondlc.id("images/particles/heart.png");
                } else if (this.id_2907.id_0328()) {
                    var2 = Moondlc.id("images/particles/bloom.png");
                } else {
                    var2 = Moondlc.id("images/particles/star.png");
                }

                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(class_10142.field_53880);
                RenderSystem.setShaderTexture(0, var2);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                for (Cls_632 var4 : this.id_0750) {
                    this.id_2934(var1.id_0335(), var4, var1.id_0333());
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    private double id_2928(double var1, double var3, float var5) {
        int var6 = Cls_601.id_2940(1545996470);
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 4);
        var6 = (int)Double.doubleToLongBits(var1) ^ var6;
        int var7 = var6 ^ -751057018;
        if ((var7 ^ var6) != -751057018) {
            int var10000 = (Integer.rotateLeft(-1893871824 ^ var6, 4) + 1492760075) * -1893871823;
        }

        return var1 + (var3 - var1) * var5;
    }

    private void id_2919(Cls_832 var1) {
        try {
            int var2 = -163178344;
            var2 = Integer.rotateLeft(var2 * 1536433665, 7) ^ -720742910;
            var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
            int var3 = var2 ^ -1526138379;
            if ((var3 ^ var2) != -1526138379) {
                int var10000 = (1397678445 ^ var2) + 923111862;
            }

            if ((781 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_2924();
        if (mc.field_1724 != null && mc.field_1724.field_6235 == Integer.rotateLeft(1491519949 ^ 1491518413, 24) && mc.field_1724.field_6012 != this.id_2694) {
            this.id_2694 = mc.field_1724.field_6012;
            this.id_2936(
                mc.field_1724
                    .method_19538()
                    .method_1031(0.0, mc.field_1724.method_17682() / Double.longBitsToDouble(-907806830584047730L ^ -5519492849011435634L), 0.0)
            );
        }
    }

    private static float id_2937(ThreadLocalRandom var0, float var1, float var2) {
        int var3 = 1214242969;
        var3 = Integer.rotateLeft(var3 * 271135359, 6) ^ 1163268700;
        int var4 = var3 ^ 848910666;
        if ((var4 ^ var3) != 848910666) {
            int var10000 = (2059844051 ^ var3) + -832338118;
        }

        return var0.nextFloat(var1, var2);
    }

    private static String id_2941(String var0, int var1, int var2, int var3) {
        int var6 = Cls_601.id_2940(-646754572);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var1 ^ var6, 9);
        int var7 = var6 ^ 107755900;
        if ((var7 ^ var6) != 107755900) {
            int var10000 = Integer.rotateLeft(-551585912 ^ var6, 14) + 153950387;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1049216966) + id_1035 ^ Integer.reverse(var2 + var5 * -1775601981), 4) - id_2921);
        }

        return new String(var4);
    }

    private static float id_2938(int var0) {
        int var1 = -1040839895;
        var1 = Integer.rotateLeft(var1 * -1664988153, 22) ^ 786368293;
        int var2 = var1 ^ 89179520;
        if ((var2 ^ var1) != 89179520) {
            int var10000 = (-995701079 ^ var1) - -1655632107;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] y6vhdqzp(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private static CallSite bdajxyv4ltxj3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ kokhmjbj73ai ^ var1.hashCode() ^ var5 + rvtbgro0tg96m ^ var8 * -333855777 ^ kokhmjbj73ai, 13)
                        ^ rvtbgro0tg96m
                );
            }

            String[] var9 = y6vhdqzp(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    private static String[] id_2926(String var0) {
        int var5 = Cls_601.id_2940(879931211);
        int var6 = var5 ^ -942664155;
        if ((var6 ^ var5) != -942664155) {
            int var10000 = Integer.rotateRight(-207439506 ^ var5, 17) - -2062412915;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
