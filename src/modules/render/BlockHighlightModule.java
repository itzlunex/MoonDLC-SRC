package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5944;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "BlockHighlight", category = ModuleCategory.Cls_213, desc = "Highlights the block you are looking at with custom styles")
public class BlockHighlightModule extends ModuleBase {
    public static Cls_733 id_0293 = new Cls_733(us.movy.moondlc.Moondlc.id("block_smoke"), class_290.field_1576);
    private static class_10156 id_0294 = id_0293.id_10025;
    private final Cls_575 id_0295 = new Cls_575(this, "Style");
    private final Cls_743 id_0296 = new Cls_743(this.id_0295, "Classic");
    private final Cls_743 id_0297 = new Cls_743(this.id_0295, "Smoke");
    private final Cls_575 id_0298 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_0299 = new Cls_743(this.id_0298, "Theme");
    private final Cls_743 id_0300 = new Cls_743(this.id_0298, "Custom");
    private final Cls_208 id_0301 = new Cls_208(this, "Cust".concat("om Color"), this::id_0302)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-813924244 ^ -1031765907, 30)),
                Float.intBitsToFloat(Integer.reverse(2142477467) ^ -1706635778),
                Float.intBitsToFloat(Integer.reverse(-1674069675) ^ -371004359),
                Float.intBitsToFloat(-1808648616 - 1353922136)
            )
        );
    private final Cls_214 id_0304 = new Cls_214(this, "Filled").id_0305(true);
    private final Cls_214 id_0306 = new Cls_214(this, "Entit".concat("y Hitbox")).id_0305(false);
    private final Cls_366 id_0307 = new Cls_366(this, "Outlin".concat("e Alpha"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(767644821 ^ 636834965, 3)))
        .id_0155(Float.intBitsToFloat(515865932 ^ 1572896076))
        .id_0156(Float.intBitsToFloat(-217762922 - -1301990506))
        .id_0157(Float.intBitsToFloat(511298943 ^ 1565379967));
    private final Cls_366 id_0308 = new Cls_366(this, "Fill Alpha", this::id_0309)
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.reverse(190508955) ^ -1698473264))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(285007587 ^ 13950691, 2)))
        .id_0157(Float.intBitsToFloat(-1041580092 ^ -2082029628));
    private final Cls_366 id_0310 = new Cls_366(this, "Anim Speed")
        .id_0154(Float.intBitsToFloat(Integer.reverse(1838102448) ^ 815807867))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1640787637) ^ -272301900))
        .id_0157(Float.intBitsToFloat(-1536964631 - 1707748943));
    private final Cls_366 id_0311 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(721770584 ^ 1805998168))
        .id_0156(Float.intBitsToFloat(-871806901 - -1920382901))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-504257663) ^ -1106931833));
    private final Cls_366 id_0312 = new Cls_366(this, "Smoke Alpha", this::id_0313)
        .id_0154(Float.intBitsToFloat(-1871202618 ^ -788023610))
        .id_0155(Float.intBitsToFloat(-725005635 ^ -1749660995))
        .id_0156(Float.intBitsToFloat(-1875034568 - 1335705144))
        .id_0157(Float.intBitsToFloat(120275621 - -1006878043));
    private final Cls_366 id_0314 = new Cls_366(this, "Smoke Speed", this::Cls_197)
        .id_0154(Float.intBitsToFloat(24563083 ^ 1010434374))
        .id_0155(2.0F)
        .id_0156(Float.intBitsToFloat(1095881235 + -67437894))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-987966847) ^ -1079157051));
    private final Cls_366 id_0315 = new Cls_366(this, "Smoke Scale", this::id_0316)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(328967391 ^ -547972461, 16)))
        .id_0155(Float.intBitsToFloat(-1358992748 - 1866427028))
        .id_0156(Float.intBitsToFloat(-1389211113 ^ -1870749990))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-870805841) ^ -897723138));
    private class_238 id_0317;
    private final Cls_255<Cls_657> id_0318 = this::Cls_712;
    private static final int id_0319 = -507316566;
    private static final int id_0320 = -858009334;
    private static final int id_0321 = -382031664;
    private static final int id_0322 = 2022994905;
    private static final int r39qdolb56l = -1850297475;
    private static final int xkdmwgnb = 1729333899;



    @Override
    public void nt() {
        int var1 = -1877522988;
        var1 = Integer.rotateLeft(var1 * 373902723, 9) ^ -1498874290;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 608454543;
        if ((var2 ^ var1) != 608454543) {
            int var10000 = (-1269628325 ^ var1) - 1383510771;
        }

        this.id_0317 = null;
    }

    @Override
    public void nc() {
        int var1 = 920303100;
        var1 = Integer.rotateLeft(var1 * -1911301439, 10) ^ -494674314;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -358619022;
        if ((var2 ^ var1) != -358619022) {
            int var10000 = (-599433842 ^ var1) + 1268010813;
        }

        this.id_0317 = null;
    }

    private void id_0323(class_287 var1, Matrix4f var2, double var3, double var5, double var7, double var9, double var11, double var13, Cls_349 var15) {
        int var20 = -1848279470;
        var20 = Integer.rotateLeft(var20 * -994745941, 10) ^ -173637404;
        var20 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var20, 22);
        var20 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var20;
        int var21 = var20 ^ 2068585875;
        if ((var21 ^ var20) != 2068585875) {
            int var10000 = (-359046207 ^ var20) - 363683096;
        }

        int var16 = (int)id_0324(var15);
        int var17 = (int)var15.id_0325();
        int var18 = (int)Cls_393(var15);
        int var19 = (int)var15.id_0326();
        var1.method_22918(var2, (float)var3, (float)var5, (float)var7).method_1336(var16, var17, var18, var19);
        id_0327(var1, var2, (float)var9, (float)var11, (float)var13).method_1336(var16, var17, var18, var19);
    }

    private boolean id_0302() {
        int var1 = -143891711;
        var1 = Integer.rotateLeft(var1 * -1660814995, 20) ^ 78336412;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -1317809251;
        if ((var2 ^ var1) != -1317809251) {
            int var10000 = (1176481948 ^ var1) - 1153367505;
        }

        return !this.id_0300.id_0328();
    }

    private static float id_0329(float var0, float var1, float var2) {
        int var3 = -630143661;
        var3 = Integer.rotateLeft(var3 * 2135038957, 19) ^ -1482556540;
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 15);
        int var4 = var3 ^ 1329829560;
        if ((var4 ^ var3) != 1329829560) {
            int var10000 = (-1791798293 ^ var3) - 939262692;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private void id_0330(class_4587 var1, class_238 var2, Cls_349 var3, float var4) {
        class_243 var5 = mc.field_1773.method_19418().method_19326();
        class_238 var6 = var2.method_989(-var5.field_1352, -var5.field_1351, -var5.field_1350);
        Matrix4f var7 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(var4);
        class_287 var8 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1322, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1322, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1322, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1322, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1325, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1325, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1325, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1325, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1321, var6.field_1323, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1321, var6.field_1320, var6.field_1325, var6.field_1321, var3);
        this.id_0323(var8, var7, var6.field_1323, var6.field_1322, var6.field_1324, var6.field_1323, var6.field_1325, var6.field_1324, var3);
        this.id_0323(var8, var7, var6.field_1320, var6.field_1322, var6.field_1324, var6.field_1320, var6.field_1325, var6.field_1324, var3);
        class_286.method_43433(var8.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static CallSite xziiahjxm(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ r39qdolb56l ^ var1.hashCode() ^ var5 + xkdmwgnb + var8 * 687462051) + r39qdolb56l) ^ xkdmwgnb
                );
            }

            String[] var9 = xw0n8shcuinl(new String(var7));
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

    private static CallSite Cls_261(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1534225315;
            var15 = Integer.rotateLeft(var15 * -621888983, 28) ^ 2030108572;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 15);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1497096257;
            if ((var16 ^ var15) != -1497096257) {
                int var10000 = (38374370 ^ var15) - 195610593;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0321 ^ var1.hashCode() ^ var5 + id_0322 + var8 * -226562477) + id_0321) ^ id_0322);
            }

            String[] var9 = Cls_370(new String(var7));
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

    private boolean id_0309() {
        int var1 = 54652434;
        var1 = Integer.rotateLeft(var1 * -1126055737, 3) ^ 1337259026;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1855930284;
        if ((var2 ^ var1) != 1855930284) {
            int var10000 = (1843319230 ^ var1) - 838949007;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_0304.id_0179();
        }
    }

    private boolean Cls_197() {
        int var1 = 1939115346;
        var1 = Integer.rotateLeft(var1 * -904082575, 13) ^ 629377963;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 2);
        int var2 = var1 ^ 1831035561;
        if ((var2 ^ var1) != 1831035561) {
            int var10000 = (515371003 ^ var1) + -764701831;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_0297.id_0328();
        }
    }

    private boolean id_0313() {
        int var1 = 1244102980;
        var1 = Integer.rotateLeft(var1 * 1401683573, 20) ^ -42062357;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1045511306;
        if ((var2 ^ var1) != 1045511306) {
            int var10000 = (1953938894 ^ var1) + -632764445;
        }

        return !this.id_0297.id_0328();
    }

    private boolean id_0316() {
        try {
            int var1 = 1584229304;
            var1 = Integer.rotateLeft(var1 * 1913940053, 5) ^ 1560871870;
            int var2 = var1 ^ 1130883637;
            if ((var2 ^ var1) != 1130883637) {
                int var10000 = (487227789 ^ var1) - 624910734;
            }

            if ((619 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        return !this.id_0297.id_0328();
    }

    private static String[] xw0n8shcuinl(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void Cls_712(Cls_657 var1) {
        int var16 = id_0331.id_0332(1742669013);
        var16 = Integer.rotateLeft(System.identityHashCode(this) ^ var16, 21);
        var16 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var16, 10);
        int var17 = var16 ^ -874429531;
        if ((var17 ^ var16) != -874429531) {
            int var10000 = (Integer.rotateLeft(-1405204624 ^ var16, 8) + -538425909) * -1405204623;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1687 == null) {
            this.id_0317 = null;
        } else {
            class_238 var2 = null;
            List var3 = null;
            class_265 var4 = null;
            class_2338 var5 = null;
            if (mc.field_1765 instanceof class_3965 var6 && var6.method_17783() == class_240.field_1332) {
                var5 = var6.method_17777();
                var4 = mc.field_1687.method_8320(var5).method_26218(mc.field_1687, var5);
                if (!var4.method_1110()) {
                    var2 = var4.method_1107().method_996(var5);
                    var3 = new ArrayList();

                    for (class_238 var22 : var4.method_1090()) {
                        var3.add(var22.method_996(var5));
                    }
                }
            } else if (this.id_0306.id_0179() && mc.field_1765 instanceof class_3966 var7 && var7.method_17783() == class_240.field_1331) {
                class_1297 var20 = var7.method_17782();
                if (var20 != null) {
                    double var9 = class_3532.method_16436(var1.id_0333(), var20.field_6014, var20.method_23317());
                    double var11 = class_3532.method_16436(var1.id_0333(), var20.field_6036, var20.method_23318());
                    double var13 = class_3532.method_16436(var1.id_0333(), var20.field_5969, var20.method_23321());
                    class_238 var15 = var20.method_5829().method_989(var9 - var20.method_23317(), var11 - var20.method_23318(), var13 - var20.method_23321());
                    var2 = var15;
                    var3 = Collections.singletonList(var15);
                }
            }

            if (var2 != null && var3 != null && !var3.isEmpty()) {
                Cls_349 var18 = this.id_0334();
                this.Cls_113(var1.id_0335(), var4, var5, var2, var3, var18);
            } else {
                this.id_0317 = null;
            }
        }
    }

    private void id_0336(
        class_2338 var1,
        class_238 var2,
        class_238 var3,
        double var4,
        double var6,
        double var8,
        class_287 var10,
        Matrix4f var11,
        class_243 var12,
        Cls_349 var13,
        double var14,
        double var16,
        double var18,
        double var20,
        double var22,
        double var24
    ) {
        double var26 = var14 + var1.method_10263();
        double var28 = var16 + var1.method_10264();
        double var30 = var18 + var1.method_10260();
        double var32 = var20 + var1.method_10263();
        double var34 = var22 + var1.method_10264();
        double var36 = var24 + var1.method_10260();
        double var38 = var2.field_1323 + (var26 - var3.field_1323) * var4;
        double var40 = var2.field_1322 + (var28 - var3.field_1322) * var6;
        double var42 = var2.field_1321 + (var30 - var3.field_1321) * var8;
        double var44 = var2.field_1323 + (var32 - var3.field_1323) * var4;
        double var46 = var2.field_1322 + (var34 - var3.field_1322) * var6;
        double var48 = var2.field_1321 + (var36 - var3.field_1321) * var8;
        this.id_0323(
            var10,
            var11,
            var38 - var12.field_1352,
            var40 - var12.field_1351,
            var42 - var12.field_1350,
            var44 - var12.field_1352,
            var46 - var12.field_1351,
            var48 - var12.field_1350,
            var13
        );
    }

    private Cls_349 id_0334() {
        return this.id_0299.id_0328() ? Cls_312.AutoToolModule() : this.id_0301.id_0337();
    }

    private class_238 id_0338(class_238 var1) {
        double var2 = 0.0;
        class_238 var4 = null;
        int var7 = 0;
        int var5 = 1297638250;
        var5 = Integer.rotateLeft(var5 * 58935275, 21) ^ 1484725047;
        int var6 = 1477019302 + var5 ^ -1466462687 ^ -1466462687;

        while (true) {
            var7 = var6 - var5;
            if (var7 == -580031703) {
                int var10000 = (Integer.rotateRight(-1657549678 ^ var5, 6) + 228812009) * -1657549677;

                try {
                    var7 -= 5;
                    if ((317759707514778049L ^ var5 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var6 = 1477019302 + var5 ^ -546415373 ^ -546415373;
                } catch (NoSuchElementException var8) {
                    var6 = (int)(1477019302 + var5 ^ -5592108261173450269L ^ -5592108261173450269L);
                }

                var7 += 5;
            } else if (var7 != -1320095211) {
                int var47 = (Integer.rotateRight(-1977633217 ^ var5, 4) - -1103843108) * -1977633217;
                if (var7 != -1322888893) {
                    if (var7 != -721920336) {
                        switch (var7) {
                            case -1879249837:
                                var47 = Integer.rotateRight(-370419806 ^ var5, 16) + 1475132377;
                                var6 = 92779182 + var5 ^ 332231936 ^ 332231936;
                                var47 = Integer.rotateLeft(558666309 ^ var5, 7) - 212030870;
                                var47 = (int)(-2018109096253396145L ^ var5 ^ -8826911121186723283L);

                                try {
                                    var7 -= 4;
                                    if ((-2316999298189884149L ^ var5 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var6 = 1477019302 + var5 ^ -1508280864 ^ -1508280864;
                                } catch (NoSuchElementException var9) {
                                    var6 = 1477019302 + var5 + -2135866039 - -2135866039;
                                }

                                var7 += 3;
                                break;
                            case -1492217106:
                                var47 = Integer.rotateLeft(120421569 ^ var5, 3) + -488654182;
                                var47 = (int)(-4206411546498897073L ^ var5 ^ 6379493020629739246L);
                                var6 = (int)(-1560291826 + var5 ^ 6267026649866304899L ^ 6267026649866304899L);
                                var47 = (Integer.rotateRight(2090992695 ^ var5, 18) - 469508580) * 2090992695;
                                var6 = 1477019302 + var5 ^ 1860666127 ^ 1860666127;
                                var7 += 4;
                                break;
                            case -1226201555:
                                var47 = (Integer.rotateRight(406337942 ^ var5, 6) - -215181211) * 406337943;
                                var47 = (int)(-3561415155503729249L ^ var5 ^ 7125470522381971703L);
                                var6 = Integer.reverse(Integer.reverse(1299905702 + var5));
                                var47 = (int)(-8372576987261169140L ^ var5 ^ -4729118447848474036L);
                                var6 = Integer.reverse(Integer.reverse(1477019302 + var5));
                                var7 += 5;
                                break;
                            case -1083039928:
                                return var4;
                            case -904767353:
                                var47 = Integer.rotateLeft(-1252941880 ^ var5, 9) + -113248141;
                                var2 = this.id_0310.id_0175();
                                this.id_0317 = new class_238(
                                    id_0339(var2, this.id_0317.field_1323, var1.field_1323),
                                    class_3532.method_16436(var2, this.id_0317.field_1322, var1.field_1322),
                                    id_0340(var2, this.id_0317.field_1321, var1.field_1321),
                                    class_3532.method_16436(var2, this.id_0317.field_1320, var1.field_1320),
                                    class_3532.method_16436(var2, this.id_0317.field_1325, var1.field_1325),
                                    class_3532.method_16436(var2, this.id_0317.field_1324, var1.field_1324)
                                );

                                try {
                                    var7 += 2;
                                    if ((-230205121467755519L ^ var5 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var6 = -1322888893 + var5 ^ -452968576 ^ -452968576;
                                } catch (IllegalStateException var12) {
                                    var6 = Integer.reverse(Integer.reverse(-1322888893 + var5));
                                }

                                var7 += 4;
                                break;
                            case -797739542:
                                var47 = (Integer.rotateRight(1531678802 ^ var5, 14) + 310647081) * 1531678803;

                                try {
                                    var7 += 4;
                                    if ((-4000966496538537255L ^ var5 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var6 = Integer.reverse(Integer.reverse(1477019302 + var5));
                                } catch (UnsupportedOperationException var10) {
                                    var6 = 1477019302 + var5 ^ 648519335 ^ 648519335;
                                }

                                var7 += 5;
                                break;
                            case -670597361:
                                var47 = Integer.rotateLeft(-1988425811 ^ var5, 4) - -1438413522;
                                var47 = (int)(5461082459772087119L ^ var5 ^ -5886060564513736126L);
                                var6 = 969770504 + var5 + -658599766 - -658599766;
                                var47 = (Integer.rotateLeft(-123473328 ^ var5, 18) + 540538603) * -123473327;
                                var6 = Integer.reverse(Integer.reverse(-234915875 + var5));
                                var47 = Integer.rotateRight(1270814182 ^ var5, 12) - 813778453;
                                var6 = 1477019302 + var5 + -692799463 - -692799463;
                                var7 += 5;
                                break;
                            case -475062093:
                                var47 = Integer.rotateLeft(-1415845587 ^ var5, 8) - -868295762;
                                var47 = (int)(7577665982740884303L ^ var5 ^ 8309285460958084995L);
                                var6 = -1484446997 + var5 + -1830219611 - -1830219611;
                                var47 = Integer.rotateRight(-1331812637 ^ var5, 9) + 1736725688;
                                var6 = 1477019302 + var5 + -1729001331 - -1729001331;
                                break;
                            case -333348977:
                                var47 = Integer.rotateRight(-1562300277 ^ var5, 7) + -1113423856;
                                if (!(id_0341(this.id_0317).method_1025(id_0342(var1)) > Double.longBitsToDouble(-3833953406168378838L ^ -8434661900504051158L))) {
                                    try {
                                        if ((8792437076526227125L ^ var5 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var6 = -904767353 + var5 ^ 683254175 ^ 683254175;
                                    } catch (IllegalArgumentException var13) {
                                        var6 = Integer.reverse(Integer.reverse(-904767353 + var5));
                                    }

                                    var7 += 2;
                                } else {
                                    var6 = -34330673 + var5 + 2094801594 - 2094801594;
                                    var47 = (Integer.rotateRight(-477739534 ^ var5, 15) + -1851779191) * -477739533;
                                    var7 -= 5;
                                }
                                break;
                            case -34330673:
                                var47 = (Integer.rotateLeft(-2122866512 ^ var5, 3) + -1311107957) * -2122866511;
                                this.id_0317 = var1;
                                var47 = (int)(4979293052453921796L ^ var5 ^ -271204852201216027L);
                                var6 = (int)(2007527806 + var5 ^ -5767664641242161207L ^ -5767664641242161207L);
                                var47 = (int)(402022969913053669L ^ var5 ^ 8571896957061932793L);
                                var6 = -1322888893 + var5 ^ 1788735555 ^ 1788735555;
                                var7 -= 5;
                                break;
                            case 517907576:
                                var47 = Integer.rotateRight(394048107 ^ var5, 5) + -596166096;
                                var6 = Integer.reverse(Integer.reverse(-597331592 + var5));
                                var47 = (Integer.rotateLeft(1889293776 ^ var5, 17) + -1488190613) * 1889293777;
                                var6 = Integer.reverse(Integer.reverse(1477019302 + var5));
                                break;
                            case 934162946:
                                var47 = (Integer.rotateRight(1359447635 ^ var5, 13) + -733551800) * 1359447635;
                                var6 = Integer.reverse(Integer.reverse(1196147152 + var5));
                                var47 = (Integer.rotateRight(-1193072833 ^ var5, 10) - 1742692316) * -1193072833;
                                var6 = 875546607 + var5;
                                var47 = (Integer.rotateRight(1463081682 ^ var5, 13) + -1815863639) * 1463081683;
                                var6 = 1477019302 + var5 ^ -138266919 ^ -138266919;
                                break;
                            case 1477019302:
                                var47 = Integer.rotateRight(-524082134 ^ var5, 15) + 1006567505;
                                if (this.id_0317 == null) {
                                    try {
                                        var7 += 4;
                                        var6 = -34330673 + var5 + 618640910 - 618640910;
                                    } catch (IllegalStateException var16) {
                                        var6 = -34330673 + var5 + 1796229356 - 1796229356;
                                    }

                                    var7--;
                                } else {
                                    try {
                                        var7 += 5;
                                        if ((6652818591563499409L ^ var5 | 1L) == 0L) {
                                            throw new IllegalArgumentException();
                                        }

                                        var6 = (int)(-333348977 + var5 ^ 2156933444947032422L ^ 2156933444947032422L);
                                    } catch (IllegalArgumentException var15) {
                                        var6 = -333348977 + var5 + -1092030277 - -1092030277;
                                    }

                                    var7--;
                                }
                                break;
                            case 1512888781:
                                var47 = Integer.rotateLeft(-338245532 ^ var5, 16) - -1822432425;

                                try {
                                    var6 = Integer.reverse(Integer.reverse(1477019302 + var5));
                                } catch (UnsupportedOperationException var11) {
                                    var6 = 1477019302 + var5 + -852103877 - -852103877;
                                }
                                break;
                            case 2020077107:
                                var47 = (Integer.rotateRight(-1574364705 ^ var5, 7) - -1487421124) * -1574364705;
                                var6 = 63616758 + var5;
                                var47 = (Integer.rotateRight(168514386 ^ var5, 4) + 1002223145) * 168514387;
                                var6 = 1477019302 + var5 + -848545791 - -848545791;
                                break;
                            default:
                                var47 = Integer.rotateRight(-724396053 ^ var5, 13) + -908196688;
                                var6 = 1477019302 + var5 + -641915404 - -641915404;
                        }
                    } else {
                        var47 = (Integer.rotateRight(1381888575 ^ var5, 13) - -37882660) * 1381888575;
                        var6 = Integer.reverse(Integer.reverse(1477019302 + var5));
                        var7 += 2;
                    }
                } else {
                    var47 = Integer.rotateRight(1343042478 ^ var5, 13) - -1242111667;
                    var4 = this.id_0317;

                    try {
                        var7 -= 5;
                        if ((6329251850586998203L ^ var5 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var6 = -1083039928 + var5;
                    } catch (NoSuchElementException var14) {
                        var6 = Integer.reverse(Integer.reverse(-1083039928 + var5));
                    }

                    var7 -= 4;
                }
            } else {
                int var83 = Integer.rotateRight(1915970530 ^ var5, 17) + -661211239;
                var6 = (int)(1584214311 + var5 ^ 2546222783559618562L ^ 2546222783559618562L);
                var83 = (Integer.rotateRight(-1565195237 ^ var5, 7) + -1203167616) * -1565195237;
                var6 = 1477019302 + var5;
                var7 += 3;
            }
        }
    }

    private void Cls_113(class_4587 var1, class_265 var2, class_2338 var3, class_238 var4, List<class_238> var5, Cls_349 var6) {
        class_238 var7 = this.id_0338(var4);
        double var8 = var4.field_1320 - var4.field_1323;
        double var10 = var4.field_1325 - var4.field_1322;
        double var12 = var4.field_1324 - var4.field_1321;
        double var14 = var7.field_1320 - var7.field_1323;
        double var16 = var7.field_1325 - var7.field_1322;
        double var18 = var7.field_1324 - var7.field_1321;
        double var20 = var8 > 0.0 ? var14 / var8 : 1.0;
        double var22 = var10 > 0.0 ? var16 / var10 : 1.0;
        double var24 = var12 > 0.0 ? var18 / var12 : 1.0;

        for (class_238 var27 : var5) {
            double var28 = var7.field_1323 + (var27.field_1323 - var4.field_1323) * var20;
            double var30 = var7.field_1323 + (var27.field_1320 - var4.field_1323) * var20;
            double var32 = var7.field_1322 + (var27.field_1322 - var4.field_1322) * var22;
            double var34 = var7.field_1322 + (var27.field_1325 - var4.field_1322) * var22;
            double var36 = var7.field_1321 + (var27.field_1321 - var4.field_1321) * var24;
            double var38 = var7.field_1321 + (var27.field_1324 - var4.field_1321) * var24;
            class_238 var40 = new class_238(var28, var32, var36, var30, var34, var38);
            if (this.id_0295.id_0343() == this.id_0297) {
                Cls_349 var41 = this.id_0344(var6, 0.52F).id_0249(this.id_0308.id_0175());
                if (this.id_0304.id_0179()) {
                    this.id_0345(var1, var40, var41);
                }

                this.id_0346(var1, var40.method_1014(0.001), var6, this.id_0312.id_0175() / 255.0F, this.id_0315.id_0175(), 1.0F);
                this.id_0346(var1, var40.method_1014(0.0018), this.id_0347(var6, 1.25F, 255), this.id_0312.id_0175() / 255.0F * 0.55F, this.id_0315.id_0175() * 0.72F, 0.65F);
            } else if (this.id_0304.id_0179()) {
                this.id_0345(var1, var40, var6.id_0249(this.id_0308.id_0175()));
            }
        }

        Cls_349 var42 = var6.id_0249(this.id_0307.id_0175());
        float var43 = this.id_0311.id_0175();
        if (var43 > 0.0F) {
            if (var2 != null && var3 != null) {
                this.id_0348(var1, var2, var3, var4, var7.method_1014(0.002), var20, var22, var24, var42, var43);
            } else {
                this.id_0330(var1, var7.method_1014(0.002), var42, var43);
            }
        }
    }

    private Cls_349 id_0344(Cls_349 var1, float var2) {
        int var5 = 0;
        int var3 = -406966842;
        var3 = Integer.rotateLeft(var3 * -644072999, 17) ^ 459312504;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 12);
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 26);
        int var4 = (int)(var3 ^ 2128603360 ^ 2169623261868643721L ^ 2169623261868643721L);

        while (true) {
            var5 = var4 ^ var3;
            if (var5 == -1387307493) {
                int var10000 = Integer.rotateRight(-858252401 ^ var3, 12) - -762776180;
                var4 = (int)(var3 ^ -804366883 ^ -65513498868281831L ^ -65513498868281831L);
                var10000 = Integer.rotateRight(483276655 ^ var3, 6) - -2125048404;
                var4 = (var3 ^ 812038147) + 1200281602 - 1200281602;
                var10000 = Integer.rotateRight(122178434 ^ var3, 3) + -434191367;
                var4 = (int)(var3 ^ 2128603360 ^ 980027847181381831L ^ 980027847181381831L);
                var5++;
            } else if (var5 != -1199389452) {
                int var39 = Integer.rotateLeft(5271244 ^ var3, 3) - 236653039;
                if (var5 == -1596469800) {
                    var39 = (Integer.rotateRight(-686582729 ^ var3, 13) - 264016356) * -686582729;
                    throw null;
                }

                switch (var5) {
                    case -1725221643:
                        var39 = Integer.rotateRight(-1895111537 ^ var3, 4) - 1454328972;
                        var4 = (int)(var3 ^ -741975303 ^ -4758607265265756170L ^ -4758607265265756170L);
                        var39 = (Integer.rotateLeft(175520668 ^ var3, 4) - 1219417887) * 175520669;
                        var4 = (int)(var3 ^ 2128603360 ^ 8788628695368908154L ^ 8788628695368908154L);
                        var5++;
                        break;
                    case -1122028213:
                        var39 = Integer.rotateRight(-682048917 ^ var3, 13) + 404564528;
                        var4 = var3 ^ 2128603360 ^ 1453726974 ^ 1453726974;
                        var39 = Integer.rotateRight(-1887179250 ^ var3, 4) - 1700229869;
                        var5 += 4;
                        break;
                    case -719045860:
                        var39 = Integer.rotateRight(-282205394 ^ var3, 16) - -85188147;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ -945224476));
                        var39 = (Integer.rotateRight(-732684974 ^ var3, 13) + -1165153239) * -732684973;
                        var4 = var3 ^ -297555913 ^ -1565828448 ^ -1565828448;
                        var39 = (Integer.rotateRight(1328193911 ^ var3, 12) - -1702417244) * 1328193911;
                        var4 = var3 ^ 2128603360;
                        var5 -= 3;
                        break;
                    case -575170435:
                        var39 = Integer.rotateRight(-856146006 ^ var3, 12) + -697477935;
                        var4 = var3 ^ -1344082987 ^ 80695937 ^ 80695937;
                        var39 = (Integer.rotateLeft(2090141713 ^ var3, 18) + 443128138) * 2090141713;
                        var39 = (int)(-4744640973834491057L ^ var3 ^ -5681146781468405346L);

                        try {
                            var5 -= 5;
                            if ((2824840119551554687L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = var3 ^ 2128603360;
                        } catch (NoSuchElementException var8) {
                            var4 = (int)(var3 ^ 2128603360 ^ 4739967614321824127L ^ 4739967614321824127L);
                        }

                        var5 -= 5;
                        break;
                    case -305624021:
                        var39 = (Integer.rotateLeft(184093692 ^ var3, 4) - 1485181631) * 184093693;

                        try {
                            if ((-1477191139852631117L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = var3 ^ 2128603360 ^ -1282235139 ^ -1282235139;
                        } catch (UnsupportedOperationException var7) {
                            var4 = Integer.reverse(Integer.reverse(var3 ^ 2128603360));
                        }

                        var5 += 4;
                        break;
                    case -255807044:
                        var39 = (Integer.rotateRight(-189271081 ^ var3, 17) - -1499191740) * -189271081;
                        var4 = var3 ^ -1262759654 ^ -858622928 ^ -858622928;
                        var39 = Integer.rotateLeft(1639325285 ^ var3, 15) - -647279242;
                        var39 = (int)(-6700036452948579505L ^ var3 ^ -7079514465766937640L);
                        var4 = (var3 ^ 2128603360) + -1992214263 - -1992214263;
                        var5--;
                        break;
                    case 1539108368:
                        var39 = (Integer.rotateRight(633677363 ^ var3, 7) + -1757593752) * 633677363;
                        return new Cls_349(
                            class_3532.method_15363(var1.id_0349() * var2, 0.0F, Float.intBitsToFloat(-814850328 + 1947246872)),
                            id_0350(var1.id_0325() * var2, 0.0F, Float.intBitsToFloat(-2048141020 - 1114429732)),
                            id_0351(var1.id_0352() * var2, 0.0F, id_0353(Integer.rotateLeft(1350182930 ^ 1350054890, 13))),
                            var1.id_0326()
                        );
                    case 1783910863:
                        var39 = Integer.rotateRight(-856648854 ^ var3, 12) + -713066223;
                        var4 = (int)(var3 ^ 1641701289 ^ -8077478134215144352L ^ -8077478134215144352L);
                        var39 = (Integer.rotateRight(2102371579 ^ var3, 18) + 822253984) * 2102371579;
                        var4 = var3 ^ 2128603360 ^ -1069931987 ^ -1069931987;
                        break;
                    case 1850707054:
                        var39 = Integer.rotateRight(-260043070 ^ var3, 17) + 601843897;
                        var4 = (var3 ^ -377529244) + 450842305 - 450842305;
                        var39 = (Integer.rotateLeft(280370717 ^ var3, 5) - 174802110) * 280370717;
                        var39 = (int)(-3313329773684135089L ^ var3 ^ -7120046862413329960L);

                        try {
                            var5++;
                            if ((-6287323493625806713L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (var3 ^ 2128603360) + 872862469 - 872862469;
                        } catch (IllegalStateException var6) {
                            var4 = (var3 ^ 2128603360) + 508765915 - 508765915;
                        }
                        break;
                    case 2076239223:
                        var39 = (Integer.rotateLeft(-285426695 ^ var3, 16) + -185048478) * -285426695;
                        var39 = (int)(3192513118078298959L ^ var3 ^ -2956469006909180595L);
                        var4 = var3 ^ 1404716925;
                        var39 = (Integer.rotateLeft(-781444940 ^ var3, 13) - 1618255111) * -781444939;
                        var4 = (int)(var3 ^ -632403515 ^ -3947622952937397679L ^ -3947622952937397679L);
                        var39 = Integer.rotateRight(1816911746 ^ var3, 16) + 562933753;
                        var4 = Integer.reverse(Integer.reverse(var3 ^ 2128603360));
                        var5 -= 5;
                        break;
                    case 2128603360:
                        var39 = Integer.rotateRight(1076673931 ^ var3, 11) + -909602032;
                        if (id_0354()) {
                            var4 = var3 ^ -1596469800;
                            var5 -= 3;
                        } else {
                            var4 = (var3 ^ 1529857983) + 2018221629 - 2018221629;
                            var39 = Integer.rotateRight(-12007253 ^ var3, 18) + -298980368;
                            var4 = var3 ^ 1539108368;
                        }
                        break;
                    default:
                        var39 = Integer.rotateLeft(1691006309 ^ var3, 15) - 954832502;
                        var39 = (int)(-6451376400768898225L ^ var3 ^ -3764865140022255327L);
                        var4 = (var3 ^ 2128603360) + -2005029313 - -2005029313;
                }
            } else {
                int var69 = (Integer.rotateRight(-2884901 ^ var3, 18) + -16187456) * -2884901;
                var4 = var3 ^ -1771395838 ^ 148388368 ^ 148388368;
                var69 = (Integer.rotateRight(-2066239169 ^ var3, 3) - 444339676) * -2066239169;
                var4 = var3 ^ 757575520;
                var69 = (Integer.rotateLeft(196229789 ^ var3, 4) - 1861400638) * 196229789;
                var69 = (int)(-3963004256502092977L ^ var3 ^ -3156879190327279664L);
                var4 = var3 ^ 2128603360 ^ -1558100178 ^ -1558100178;
            }
        }
    }

    private void id_0345(class_4587 var1, class_238 var2, Cls_349 var3) {
        class_243 var4 = mc.field_1773.method_19418().method_19326();
        class_238 var5 = var2.method_989(-var4.field_1352, -var4.field_1351, -var4.field_1350);
        Matrix4f var6 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1321,
            var5.field_1320,
            var5.field_1322,
            var5.field_1324,
            var5.field_1323,
            var5.field_1322,
            var5.field_1324,
            var3
        );
        this.id_0355(
            var7,
            var6,
            var5.field_1323,
            var5.field_1325,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1321,
            var5.field_1320,
            var5.field_1325,
            var5.field_1324,
            var5.field_1323,
            var5.field_1325,
            var5.field_1324,
            var3
        );
        class_286.method_43433(var7.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0356(class_5944 var1, String var2, float var3, float var4, float var5) {
        int var8 = 0;
        int var6 = -83030131;
        var6 = Integer.rotateLeft(var6 * -398772469, 19) ^ 1714489779;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var6, 26);
        int var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232;

        while (true) {
            switch (var7 - 693813232 ^ 693813232 ^ var6) {
                case -1925499321:
                    int var60 = (Integer.rotateRight(1903258074 ^ var6, 17) + -1055297375) * 1903258075;
                    var7 = Integer.reverse(Integer.reverse((var6 ^ -368612992 ^ 693813232) + 693813232));
                    var60 = Integer.rotateLeft(1890024809 ^ var6, 17) + -1465528590;
                    var60 = (int)(-5614349002048476337L ^ var6 ^ 6618183800880417274L);
                    var7 = (var6 ^ 846201399 ^ 693813232) + 693813232 + 276869687 - 276869687;
                    var60 = (Integer.rotateRight(1869246035 ^ var6, 16) + -2109670584) * 1869246035;
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 + 1474285898 - 1474285898;
                    var8 -= 4;
                    break;
                case -1661627623:
                    int var57 = (Integer.rotateLeft(1580233597 ^ var6, 14) - 1815845726) * 1580233597;
                    var57 = (int)(-7168924389204497585L ^ var6 ^ 5183787319562900692L);
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 ^ -922095570 ^ -922095570;
                    var57 = (Integer.rotateLeft(-1992097740 ^ var6, 4) - -1552243321) * -1992097739;
                    var8 += 5;
                    break;
                case -893350762:
                    int var54 = (Integer.rotateRight(1411008118 ^ var6, 13) - 864823173) * 1411008119;
                    var7 = (int)((var6 ^ -2121063968 ^ 693813232) + 693813232 ^ 171151233564793718L ^ 171151233564793718L);
                    var54 = Integer.rotateRight(-1118107345 ^ var6, 10) - -228344852;
                    var54 = (int)(-1543680569311698617L ^ var6 ^ -9217131542895625994L);
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 + 975700902 - 975700902;
                    var8--;
                    break;
                case -142259327:
                    int var52 = (Integer.rotateRight(-1300620969 ^ var6, 9) - -1591299900) * -1300620969;
                    var7 = Integer.reverse(Integer.reverse((var6 ^ 880453384 ^ 693813232) + 693813232));
                    var52 = Integer.rotateRight(1841375331 ^ var6, 16) + 1321304888;

                    try {
                        var8 += 5;
                        if ((-2667269432198415855L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 ^ -1337879159 ^ -1337879159;
                    } catch (IllegalStateException var11) {
                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 + 1203476279 - 1203476279;
                    }
                    break;
                case 331807778:
                    int var49 = (Integer.rotateLeft(964820277 ^ var6, 10) - -82098010) * 964820277;
                    var49 = (int)(-345841451884287153L ^ var6 ^ 6584406803675110327L);
                    var49 = (int)(8641615683060550833L ^ var6 ^ -6761125446856392181L);
                    var7 = (int)((var6 ^ 2056286066 ^ 693813232) + 693813232 ^ 3418181531992502496L ^ 3418181531992502496L);
                    var8 -= 4;
                    break;
                case 633611175:
                    int var47 = Integer.rotateLeft(2103873548 ^ var6, 18) - 868815023;
                    var7 = Integer.reverse(Integer.reverse((var6 ^ 238298700 ^ 693813232) + 693813232));
                    var47 = (Integer.rotateRight(1468382943 ^ var6, 13) - -1651524548) * 1468382943;
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232;
                    var8++;
                    break;
                case 791620830:
                    int var45 = Integer.rotateRight(1745462531 ^ var6, 16) + -1651991912;
                    var7 = (var6 ^ 94472186 ^ 693813232) + 693813232 + -1019169000 - -1019169000;
                    var45 = Integer.rotateRight(-659447069 ^ var6, 14) + 1105221816;

                    try {
                        var8 -= 5;
                        if ((-409103554124274225L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 ^ 1427631960 ^ 1427631960;
                    } catch (IllegalStateException var9) {
                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 ^ -1519505581 ^ -1519505581;
                    }
                    break;
                case 897169176:
                    int var44 = (Integer.rotateLeft(-1702919436 ^ var6, 6) - -1177650489) * -1702919435;
                    return;
                case 948637972:
                    int var41 = Integer.rotateLeft(-939839544 ^ var6, 11) + 1002989683;
                    id_0357(id_0358(var1, var2), var3, var4, var5);
                    var41 = (int)(6916077140507651493L ^ var6 ^ 5942661212514619940L);
                    var7 = (var6 ^ -1731242735 ^ 693813232) + 693813232 + 1830327259 - 1830327259;
                    var41 = (int)(617054472626607334L ^ var6 ^ -7855188966856999695L);
                    var7 = (var6 ^ 897169176 ^ 693813232) + 693813232;
                    var8 += 2;
                    break;
                case 1007592072:
                    int var40 = Integer.rotateRight(-143485534 ^ var6, 17) + -79839783;
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 + -1093779440 - -1093779440;
                    var8++;
                    break;
                case 1121311303:
                    int var35 = Integer.rotateLeft(-1264824851 ^ var6, 9) - -481620242;
                    var35 = (int)(8515994428565154639L ^ var6 ^ 4238031397815140748L);
                    var7 = (var6 ^ -391525067 ^ 693813232) + 693813232 + -2002548331 - -2002548331;
                    var35 = Integer.rotateLeft(-13172127 ^ var6, 18) + -335091462;
                    var35 = (int)(4433138920021355343L ^ var6 ^ -6500801913649768742L);
                    var7 = (var6 ^ 1814154337 ^ 693813232) + 693813232 + -1823921199 - -1823921199;
                    var35 = (Integer.rotateLeft(661902868 ^ var6, 7) - -882603097) * 661902869;
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232;
                    var8 -= 2;
                    break;
                case 1333745561:
                    int var31 = (Integer.rotateLeft(-528751499 ^ var6, 15) - 861817190) * -528751499;
                    var31 = (int)(2506616341374757711L ^ var6 ^ 7629241917225166915L);
                    var31 = (int)(5439963688027046944L ^ var6 ^ -5098897816535221460L);
                    var7 = (int)((var6 ^ -1488297745 ^ 693813232) + 693813232 ^ -5070527749490446355L ^ -5070527749490446355L);
                    var31 = (int)(6384993814496565805L ^ var6 ^ -2204563731965469463L);
                    var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232;
                    var8 -= 4;
                    break;
                case 1783887888:
                    int var29 = (Integer.rotateRight(-1936052681 ^ var6, 4) - 185153508) * -1936052681;
                    var7 = (var6 ^ 1941534729 ^ 693813232) + 693813232 ^ -1932710361 ^ -1932710361;
                    var29 = (Integer.rotateLeft(1295443836 ^ var6, 12) - 1577297727) * 1295443837;

                    try {
                        var8 -= 3;
                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232 ^ 782098965 ^ 782098965;
                    } catch (IllegalStateException var10) {
                        var7 = (var6 ^ 2056286066 ^ 693813232) + 693813232;
                    }

                    var8--;
                    break;
                case 2056286066:
                    int var27 = Integer.rotateLeft(1406663621 ^ var6, 13) - 730143766;
                    var27 = (int)(-7969869441253708977L ^ var6 ^ 6233126032740224795L);
                    if (var1.method_34582(var2) == null) {
                        var7 = (var6 ^ 897169176 ^ 693813232) + 693813232 + -1995593231 - -1995593231;
                        var8++;
                    } else {
                        try {
                            var8++;
                            var7 = (var6 ^ 948637972 ^ 693813232) + 693813232 + -2048890891 - -2048890891;
                        } catch (ArithmeticException var12) {
                            var7 = (var6 ^ 948637972 ^ 693813232) + 693813232 + -651527353 - -651527353;
                        }

                        var8 -= 2;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(1032187471 ^ var6, 10) - 2006285004;
                    var7 = (int)((var6 ^ 2056286066 ^ 693813232) + 693813232 ^ -3359031238292085794L ^ -3359031238292085794L);
            }
        }
    }

    private void id_0359(class_5944 var1, String var2, float var3) {
        int var6 = 0;
        int var4 = -262165866;
        var4 = Integer.rotateLeft(var4 * -201846935, 26) ^ 839336679;
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        var4 = Integer.rotateLeft(Float.floatToIntBits(var3) ^ var4, 18);
        int var5 = Integer.rotateLeft(var4 ^ -948706980, 12);

        while (true) {
            var6 = Integer.rotateRight(var5, 12) ^ var4;
            if (var6 == 938515670) {
                int var10000 = Integer.rotateRight(953904807 ^ var4, 10) - -420477580;
                var5 = Integer.rotateLeft(var4 ^ -948706980, 12) ^ -113234923 ^ -113234923;
            } else if (var6 != -2128682234) {
                if (var6 != 1432173054) {
                    switch (var6) {
                        case -2136913658:
                            int var60 = (Integer.rotateRight(672684126 ^ var4, 8) - -548384099) * 672684127;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -655908441, 12) ^ -833630190428394365L ^ -833630190428394365L);
                            var60 = Integer.rotateRight(901292295 ^ var4, 9) - -2051465452;
                            var5 = Integer.rotateLeft(var4 ^ -718603603, 12) + 368888340 - 368888340;
                            var60 = Integer.rotateLeft(64772136 ^ var4, 3) + 2081180691;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -948706980, 12) ^ -2949747580599278960L ^ -2949747580599278960L);
                            var6 += 3;
                            break;
                        case -1514916890:
                            int var57 = (Integer.rotateLeft(48628093 ^ var4, 3) - 1580715358) * 48628093;
                            var57 = (int)(-4587849430302659761L ^ var4 ^ -6633658102657307272L);
                            var5 = Integer.rotateLeft(var4 ^ -948706980, 12) ^ 963084165 ^ 963084165;
                            var57 = Integer.rotateRight(1356051055 ^ var4, 13) - -838845780;
                            break;
                        case -1197778652:
                            int var56 = Integer.rotateLeft(-1539926972 ^ var4, 7) - -419851401;
                            return;
                        case -948706980:
                            int var54 = Integer.rotateRight(-219789626 ^ var4, 17) - 1849700661;
                            if (var1.method_34582(var2) == null) {
                                try {
                                    var6 -= 5;
                                    if ((4307737116073692701L ^ var4 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var5 = Integer.rotateLeft(var4 ^ -1197778652, 12);
                                } catch (IllegalStateException var8) {
                                    var5 = (int)(Integer.rotateLeft(var4 ^ -1197778652, 12) ^ -3697682650077736696L ^ -3697682650077736696L);
                                }
                            } else {
                                var54 = (int)(-8646638395395633488L ^ var4 ^ 941576484345527760L);
                                var5 = Integer.rotateLeft(var4 ^ -45429217, 12) ^ -1821001941 ^ -1821001941;
                                var6++;
                            }
                            break;
                        case -84356160:
                            int var49 = Integer.rotateRight(931491498 ^ var4, 9) + -1115290159;
                            var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -2123654154, 12)));
                            var49 = Integer.rotateLeft(-183080735 ^ var4, 17) + -1307291014;
                            var49 = (int)(4009548217129954127L ^ var4 ^ 8126889676049597080L);
                            var5 = Integer.rotateLeft(var4 ^ -948706980, 12);
                            var49 = (Integer.rotateLeft(1675803509 ^ var4, 15) - 483545702) * 1675803509;
                            var49 = (int)(-6822930035816207537L ^ var4 ^ -2891166812312375439L);
                            break;
                        case -45429217:
                            int var47 = (Integer.rotateLeft(554667865 ^ var4, 7) + 88079106) * 554667865;
                            var47 = (int)(-2036434742452884657L ^ var4 ^ -4631808068291106133L);
                            id_0360(var1.method_34582(var2), var3);

                            try {
                                if ((-346135172746699699L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var4 ^ -1197778652, 12)));
                            } catch (UnsupportedOperationException var9) {
                                var5 = Integer.rotateLeft(var4 ^ -1197778652, 12) ^ -789663475 ^ -789663475;
                            }

                            var6 += 5;
                            break;
                        case 1152142689:
                            int var44 = Integer.rotateRight(-122764249 ^ var4, 18) - 562520052;
                            var5 = Integer.rotateLeft(var4 ^ 2079554875, 12) ^ 149196627 ^ 149196627;
                            var44 = (Integer.rotateLeft(-1965456227 ^ var4, 4) - -726356418) * -1965456227;
                            var44 = (int)(5218311460590250831L ^ var4 ^ -6327413327996044025L);

                            try {
                                if ((-8585903024732805537L ^ var4 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var5 = Integer.rotateLeft(var4 ^ -948706980, 12) + 2045558959 - 2045558959;
                            } catch (IllegalStateException var7) {
                                var5 = Integer.rotateLeft(var4 ^ -948706980, 12);
                            }

                            var6 -= 5;
                            break;
                        case 1211741297:
                            int var42 = Integer.rotateRight(1791461091 ^ var4, 16) + -226036552;
                            var42 = (int)(-5079358425787976896L ^ var4 ^ 119359381478760149L);
                            var5 = Integer.rotateLeft(var4 ^ -948706980, 12);
                            break;
                        case 1496489304:
                            int var40 = (Integer.rotateRight(-1234667557 ^ var4, 9) + 453255872) * -1234667557;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -1951206058, 12) ^ 1568333339511227075L ^ 1568333339511227075L);
                            var40 = (Integer.rotateRight(1251192735 ^ var4, 12) - 205513596) * 1251192735;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -948706980, 12) ^ 2550994240787066472L ^ 2550994240787066472L);
                            var6 += 4;
                            break;
                        case 1595685940:
                            int var36 = Integer.rotateRight(791375847 ^ var4, 8) - -1163908044;
                            var5 = Integer.rotateLeft(var4 ^ 2054472437, 12) ^ -1778958987 ^ -1778958987;
                            var36 = (Integer.rotateRight(-1579198245 ^ var4, 7) + -1637260864) * -1579198245;
                            var36 = (int)(8350305574143364389L ^ var4 ^ -9211025359306405355L);
                            var5 = Integer.rotateLeft(var4 ^ -1945407375, 12) ^ -1618844987 ^ -1618844987;
                            var36 = (int)(-3373995131117085897L ^ var4 ^ -5770497541103153269L);
                            var5 = Integer.rotateLeft(var4 ^ -948706980, 12) + -663980237 - -663980237;
                            var6 -= 3;
                            break;
                        case 1786814005:
                            int var34 = (Integer.rotateRight(-188005345 ^ var4, 17) - -1459953924) * -188005345;
                            var5 = Integer.rotateLeft(var4 ^ 239108273, 12) + -1601058742 - -1601058742;
                            var34 = (Integer.rotateRight(-1696646438 ^ var4, 6) + -983187551) * -1696646437;
                            var5 = Integer.rotateLeft(var4 ^ -948706980, 12) ^ 1380959211 ^ 1380959211;
                            var6 += 3;
                            break;
                        default:
                            int var33 = Integer.rotateRight(631829578 ^ var4, 7) + -1814875087;
                            var5 = (int)(Integer.rotateLeft(var4 ^ -948706980, 12) ^ 4926481292802371945L ^ 4926481292802371945L);
                    }
                } else {
                    int var63 = Integer.rotateLeft(-171674648 ^ var4, 17) + -953702317;
                    var5 = Integer.rotateLeft(var4 ^ 1133892382, 12) ^ -2053430804 ^ -2053430804;
                    var63 = (Integer.rotateLeft(-1288892835 ^ var4, 9) - -1227727746) * -1288892835;
                    var63 = (int)(8187438982428420943L ^ var4 ^ -4778175056180588818L);
                    var5 = Integer.rotateLeft(var4 ^ -948706980, 12) + 84867368 - 84867368;
                    var63 = Integer.rotateRight(-1967304657 ^ var4, 4) - -783657748;
                    var6 += 4;
                }
            } else {
                int var67 = (Integer.rotateLeft(-4087140 ^ var4, 18) - -53456865) * -4087139;
                var5 = (int)(Integer.rotateLeft(var4 ^ -948706980, 12) ^ -4085529219493057243L ^ -4085529219493057243L);
                var6 += 2;
            }
        }
    }

    private void id_0348(
        class_4587 var1, class_265 var2, class_2338 var3, class_238 var4, class_238 var5, double var6, double var8, double var10, Cls_349 var12, float var13
    ) {
        class_243 var14 = mc.field_1773.method_19418().method_19326();
        Matrix4f var15 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(var13);
        class_287 var16 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
        var2.method_1104((varX1, varY1, varZ1, varX2, varY2, varZ2) -> this.id_0336(var3, var4, var5, var6, var8, var10, var16, var15, var14, var12, varX1, varY1, varZ1, varX2, varY2, varZ2));
        class_286.method_43433(var16.method_60800());
        RenderSystem.lineWidth(1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0355(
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
        Cls_349 var27
    ) {
        int var32 = 179805789;
        var32 = Integer.rotateLeft(var32 * -948446979, 26) ^ -122432132;
        var32 = Integer.rotateRight((int)Double.doubleToLongBits(var3) ^ var32, 4);
        var32 = Integer.rotateRight((int)Double.doubleToLongBits(var9) ^ var32, 28);
        int var33 = var32 ^ -1249863752;
        if ((var33 ^ var32) != -1249863752) {
            int var10000 = (-1086912027 ^ var32) + -1499615823;
        }

        int var28 = (int)var27.id_0349();
        int var29 = (int)id_0361(var27);
        int var30 = (int)var27.id_0352();
        int var31 = (int)var27.id_0326();
        id_0362(var1, var2, (float)var3, (float)var5, (float)var7).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var9, (float)var11, (float)var13).method_1336(var28, var29, var30, var31);
        var1.method_22918(var2, (float)var15, (float)var17, (float)var19).method_1336(var28, var29, var30, var31);
        id_0363(var1, var2, (float)var21, (float)var23, (float)var25).method_1336(var28, var29, var30, var31);
    }

    private void id_0364(class_5944 var1, String var2, float var3, float var4) {
        try {
            int var5 = 1293229494;
            var5 = Integer.rotateLeft(var5 * -472526261, 8) ^ 975436257;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var5, 21);
            int var6 = var5 ^ 1995369748;
            if ((var6 ^ var5) != 1995369748) {
                int var10000 = (1006366882 ^ var5) - 1242102489;
            }

            if ((853 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.method_34582(var2) != null) {
            id_0365(id_0366(var1, var2), var3, var4);
        }
    }

    private Cls_349 id_0347(Cls_349 var1, float var2, int var3) {
        try {
            int var4 = 762861519;
            var4 = Integer.rotateLeft(var4 * -936347749, 9) ^ 1253704125;
            var4 = System.identityHashCode(this) ^ var4;
            var4 = var3 ^ var4;
            int var5 = var4 ^ 601550289;
            if ((var5 ^ var4) != 601550289) {
                int var10000 = (245545502 ^ var4) - 1578997153;
            }

            if ((956 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        return new Cls_349(
            class_3532.method_15363(var1.id_0349() * var2, 0.0F, Float.intBitsToFloat(Integer.reverse(-1352396089) ^ -1606998283)),
            class_3532.method_15363(var1.id_0325() * var2, 0.0F, Float.intBitsToFloat(10991076 - -1121405468)),
            id_0329(var1.id_0352() * var2, 0.0F, Float.intBitsToFloat(-335128593 - -1467525137)),
            class_3532.method_15363(var3, 0.0F, Float.intBitsToFloat(2081854816 - 949458272))
        );
    }

    private void id_0346(class_4587 var1, class_238 var2, Cls_349 var3, float var4, float var5, float var6) {
        class_243 var7 = mc.field_1773.method_19418().method_19326();
        class_238 var8 = var2.method_989(-var7.field_1352, -var7.field_1351, -var7.field_1350).method_1014(0.0015);
        Matrix4f var9 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        class_5944 var10 = RenderSystem.setShader(id_0294);
        if (var10 != null) {
            this.id_0359(var10, "Time", (float)(System.nanoTime() / 1.0E9) * this.id_0314.id_0175());
            this.id_0364(var10, "Resolution", mc.method_22683().method_4489(), mc.method_22683().method_4506());
            this.id_0356(var10, "SmokeColor", var3.id_0349() / 255.0F, var3.id_0325() / 255.0F, var3.id_0352() / 255.0F);
            this.id_0359(var10, "EffectAlpha", class_3532.method_15363(var4, 0.0F, 1.0F));
            this.id_0359(var10, "SmokeScale", Math.max(0.05F, var5));
            this.id_0359(var10, "SmokeIntensity", Math.max(0.0F, var6));
        }

        Cls_349 var11 = var3.id_0249(Math.round(var4 * 255.0F));
        class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1321,
            var8.field_1320,
            var8.field_1322,
            var8.field_1324,
            var8.field_1323,
            var8.field_1322,
            var8.field_1324,
            var11
        );
        this.id_0355(
            var12,
            var9,
            var8.field_1323,
            var8.field_1325,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1321,
            var8.field_1320,
            var8.field_1325,
            var8.field_1324,
            var8.field_1323,
            var8.field_1325,
            var8.field_1324,
            var11
        );
        class_286.method_43433(var12.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static float id_0361(Cls_349 var0) {
        int var1 = id_0331.id_0332(-719107311);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1411400492;
        if ((var2 ^ var1) != 1411400492) {
            int var10000 = (Integer.rotateLeft(-2130507715 ^ var1, 3) - -1547985250) * -2130507715;
            var10000 = (int)(4877862391017433935L ^ var1 ^ -5660880583145215310L);
        }

        return var0.id_0325();
    }

    private static class_4588 id_0362(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 966323893;
        var5 = Integer.rotateLeft(var5 * 1996760551, 16) ^ 636191940;
        var5 = Float.floatToIntBits(var2) ^ var5;
        var5 = Float.floatToIntBits(var3) ^ var5;
        int var6 = var5 ^ -1801171077;
        if ((var6 ^ var5) != -1801171077) {
            int var10000 = (-1388535346 ^ var5) + 708562801;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_4588 id_0363(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = 860836077;
        var5 = Integer.rotateLeft(var5 * -773738653, 3) ^ -107504894;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 ^ -145804424;
        if ((var6 ^ var5) != -145804424) {
            int var10000 = (-1006607467 ^ var5) + 1651761608;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static void id_0360(class_284 var0, float var1) {
        int var2 = -292242885;
        var2 = Integer.rotateLeft(var2 * -1763296059, 12) ^ -2125522483;
        int var3 = var2 ^ -385127375;
        if ((var3 ^ var2) != -385127375) {
            int var10000 = (127915530 ^ var2) + -697855118;
        }

        var0.method_1251(var1);
    }

    private static class_284 id_0366(class_5944 var0, String var1) {
        int var2 = id_0331.id_0332(921290204);
        int var3 = var2 ^ -2025922390;
        if ((var3 ^ var2) != -2025922390) {
            int var10000 = (Integer.rotateRight(-1311300234 ^ var2, 9) - -1922357115) * -1311300233;
        }

        return var0.method_34582(var1);
    }

    private static void id_0365(class_284 var0, float var1, float var2) {
        int var3 = id_0331.id_0332(1641911461);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 5);
        int var4 = var3 ^ -1123778258;
        if ((var4 ^ var3) != -1123778258) {
            int var10000 = Integer.rotateRight(-589752949 ^ var3, 14) + -1029227760;
        }

        var0.method_1255(var1, var2);
    }

    private static String id_0367(String var0, int var1, int var2, int var3) {
        int var6 = -1331248503;
        var6 = Integer.rotateLeft(var6 * 899585537, 21) ^ 732521461;
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        int var7 = var6 ^ -1681517400;
        if ((var7 ^ var6) != -1681517400) {
            int var10000 = (727766561 ^ var6) + -30806005;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 55915143) + id_0319 ^ Integer.reverse(var2 + var5 * 1182894999), 6) - id_0320);
        }

        return new String(var4);
    }

    private static class_243 id_0341(class_238 var0) {
        int var1 = id_0331.id_0332(-1929416216);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1455913444;
        if ((var2 ^ var1) != 1455913444) {
            int var10000 = Integer.rotateLeft(-633862132 ^ var1, 14) - 1898354863;
        }

        return var0.method_1005();
    }

    private static class_243 id_0342(class_238 var0) {
        int var1 = -1753541883;
        var1 = Integer.rotateLeft(var1 * 610732795, 5) ^ 2066928191;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ 150301206;
        if ((var2 ^ var1) != 150301206) {
            int var10000 = (-1618052845 ^ var1) - 148501918;
        }

        return var0.method_1005();
    }

    private static double id_0339(double var0, double var2, double var4) {
        int var6 = -136171738;
        var6 = Integer.rotateLeft(var6 * -62185613, 11) ^ -1122383875;
        var6 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var6, 18);
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var6, 10);
        int var7 = var6 ^ -1555683591;
        if ((var7 ^ var6) != -1555683591) {
            int var10000 = (1420036575 ^ var6) - 1638646945;
        }

        return class_3532.method_16436(var0, var2, var4);
    }

    private static double id_0340(double var0, double var2, double var4) {
        int var6 = id_0331.id_0332(-936848592);
        var6 = (int)Double.doubleToLongBits(var0) ^ var6;
        var6 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var6, 13);
        int var7 = var6 ^ -405762162;
        if ((var7 ^ var6) != -405762162) {
            int var10000 = (Integer.rotateRight(804805822 ^ var6, 8) - -747578819) * 804805823;
        }

        return class_3532.method_16436(var0, var2, var4);
    }

    private static float id_0324(Cls_349 var0) {
        int var1 = id_0331.id_0332(105191692);
        int var2 = var1 ^ 179758405;
        if ((var2 ^ var1) != 179758405) {
            int var10000 = Integer.rotateLeft(217316425 ^ var1, 4) + -1779880942;
            var10000 = (int)(-3584493169572254897L ^ var1 ^ 6456054214295040339L);
        }

        return var0.id_0349();
    }

    private static float Cls_393(Cls_349 var0) {
        int var1 = 1359224870;
        var1 = Integer.rotateLeft(var1 * 666450981, 6) ^ -1944838675;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 1738609641;
        if ((var2 ^ var1) != 1738609641) {
            int var10000 = (916796367 ^ var1) + 2099393598;
        }

        return var0.id_0352();
    }

    private static class_4588 id_0327(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = id_0331.id_0332(1635948271);
        var5 = Float.floatToIntBits(var3) ^ var5;
        var5 = Float.floatToIntBits(var4) ^ var5;
        int var6 = var5 ^ 104539700;
        if ((var6 ^ var5) != 104539700) {
            int var10000 = (Integer.rotateRight(1740222683 ^ var5, 15) + -1814427200) * 1740222683;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static class_284 id_0358(class_5944 var0, String var1) {
        int var2 = 1175128183;
        var2 = Integer.rotateLeft(var2 * -1838247543, 11) ^ -697588577;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -943499545;
        if ((var3 ^ var2) != -943499545) {
            int var10000 = (-2117575024 ^ var2) - -894560892;
        }

        return var0.method_34582(var1);
    }

    private static float id_0353(int var0) {
        int var1 = -1724059021;
        var1 = Integer.rotateLeft(var1 * -1221275501, 5) ^ -72912922;
        var1 = Integer.rotateLeft(var0 ^ var1, 18);
        int var2 = var1 ^ -1822269219;
        if ((var2 ^ var1) != -1822269219) {
            int var10000 = (173970094 ^ var1) - -442684057;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_0351(float var0, float var1, float var2) {
        int var3 = 828859738;
        var3 = Integer.rotateLeft(var3 * -467048211, 28) ^ -1959965341;
        var3 = Float.floatToIntBits(var0) ^ var3;
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 16);
        int var4 = var3 ^ -1078868251;
        if ((var4 ^ var3) != -1078868251) {
            int var10000 = (-1898536001 ^ var3) + 193532441;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] Cls_370(String var0) {
        int var5 = 1676830905;
        var5 = Integer.rotateLeft(var5 * 1572143915, 15) ^ 1835428487;
        int var6 = var5 ^ -938188791;
        if ((var6 ^ var5) != -938188791) {
            int var10000 = (-1410987856 ^ var5) + -950821947;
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

    private static boolean id_0354() {
        int var0 = -937271066;
        var0 = Integer.rotateLeft(var0 * 34286401, 26) ^ 352075641;
        int var1 = var0 ^ 2035696786;
        if ((var1 ^ var0) != 2035696786) {
            int var10000 = (-1317788556 ^ var0) + -1830804705;
        }

        return Cls_834.id_0025();
    }

    private static float id_0350(float var0, float var1, float var2) {
        int var3 = 283526830;
        var3 = Integer.rotateLeft(var3 * -112826665, 7) ^ 1516783168;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ -207228491;
        if ((var4 ^ var3) != -207228491) {
            int var10000 = (-482101477 ^ var3) + 1872863543;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static void id_0357(class_284 var0, float var1, float var2, float var3) {
        int var4 = -1365718126;
        var4 = Integer.rotateLeft(var4 * -1355166305, 4) ^ 1246285695;
        var4 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 9);
        var4 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var4, 10);
        int var5 = var4 ^ -2140185041;
        if ((var5 ^ var4) != -2140185041) {
            int var10000 = (787977661 ^ var4) + -1173839067;
        }

        var0.method_1249(var1, var2, var3);
    }
}
