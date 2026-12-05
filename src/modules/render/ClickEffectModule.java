package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Click Effect", category = ModuleCategory.Cls_213, desc = "Pop animation on left click")
public class ClickEffectModule extends ModuleBase {
    private final Cls_575 id_10835 = new Cls_575(this, "Mode");
    private final Cls_743 id_6124 = new Cls_743(this.id_10835, "Circle");
    private final Cls_743 id_2444 = new Cls_743(this.id_10835, "Ring");
    private final Cls_743 Cls_533 = new Cls_743(this.id_10835, "Bloom");
    private final Cls_366 id_1518 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(-245998695 - -1330226279))
        .id_0155(Float.intBitsToFloat(895430551 - -224972905))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(912233712 - -188771088));
    private final Cls_366 id_4642 = new Cls_366(this, "Duration")
        .id_0154(Float.intBitsToFloat(-602753552 - -1731545616))
        .id_0155(Float.intBitsToFloat(2112298994 - 959160306))
        .id_0156(Float.intBitsToFloat(-1946905759 - 1236046689))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(738493359 ^ -1140554968, 23)));
    private final Cls_366 id_10836 = new Cls_366(this, "Thickness", this::id_10837)
        .id_0154(Float.intBitsToFloat(-1255007735 - 1982994953))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-2065858184) ^ 1609677601))
        .id_0156(Float.intBitsToFloat(-633233345 + 1690197953))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(1693633574 ^ 1626393638, 4)));
    private final Cls_366 id_7774 = new Cls_366(this, "Opacity")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1491097965 ^ 1525815661, 5)))
        .id_0155(Float.intBitsToFloat(-2028461670 + -1134109082))
        .id_0156(Float.intBitsToFloat(1543013703 + -458786119))
        .id_0157(Float.intBitsToFloat(-1588025844 - 1576838668));
    private final Cls_214 id_10838 = new Cls_214(this, "On Attack").id_0305(true);
    private final Cls_214 id_10839 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_10840 = new Cls_208(this, "Color 1", this::id_3344)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(1812860952) ^ 1534554166),
                Float.intBitsToFloat(Integer.rotateLeft(968491620 ^ 2042232950, 21)),
                Float.intBitsToFloat(1994563943 + -869048679),
                Float.intBitsToFloat(-65360438 - -1197756982)
            )
        );
    private final Cls_208 id_10841 = new Cls_208(this, "Color 2", this::id_10842)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(-984974645 ^ -976295221, 7)),
                Float.intBitsToFloat(Integer.rotateLeft(-433258460 ^ 1714229473, 18)),
                Float.intBitsToFloat(Integer.rotateLeft(-618372129 ^ -321625125, 28)),
                Float.intBitsToFloat(Integer.rotateLeft(1497330105 ^ 1497056841, 12))
            )
        );
    private final CopyOnWriteArrayList<Cls_793> id_10226 = new CopyOnWriteArrayList<>();
    private boolean id_10843 = false;
    private final Cls_255<Cls_024> Cls_703 = this::id_10844;
    private final Cls_255<Cls_048> id_0926 = this::id_9193;
    private final Cls_255<Cls_021> id_3918 = this::id_2346;
    private static final int id_10845 = 1449885775;
    private static final int Cls_755 = 545901644;
    private static final int id_6125 = 520134813;
    private static final int id_7957 = -373292541;
    private static final int slyby7fbq6 = 1684026613;
    private static final int l3h3k2woxp4j = -1993843763;



    @Override
    public void nc() {
        int var1 = -348268520;
        var1 = Integer.rotateLeft(var1 * -911506103, 20) ^ 128315641;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ 1463995970;
        if ((var2 ^ var1) != 1463995970) {
            int var10000 = (-1132521894 ^ var1) + -1263823131;
        }

        this.id_10226.clear();
    }

    private boolean id_3344() {
        int var1 = 1344332824;
        var1 = Integer.rotateLeft(var1 * 1272405153, 18) ^ 820936095;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 323639330;
        if ((var2 ^ var1) != 323639330) {
            int var10000 = (1131068474 ^ var1) + -1580925753;
        }

        return this.id_10839.id_0179();
    }

    private static float id_5253(Cls_349 var0) {
        int var1 = -13950225;
        var1 = Integer.rotateLeft(var1 * 879475537, 20) ^ 2106687166;
        int var2 = var1 ^ -1073816741;
        if ((var2 ^ var1) != -1073816741) {
            int var10000 = (1087764916 ^ var1) + 1700772288;
        }

        return var0.id_0352();
    }

    private static CallSite id_10846(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1977853583;
            var15 = Integer.rotateLeft(var15 * -109031283, 18) ^ 1339157316;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 20);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 15);
            int var16 = var15 ^ 1860333043;
            if ((var16 ^ var15) != 1860333043) {
                int var10000 = (453102460 ^ var15) + 1989455881;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6125 ^ var1.hashCode() ^ var5 + id_7957 + var8 * -1305567211) + id_6125) ^ id_7957);
            }

            String[] var9 = id_5152(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private boolean id_10837() {
        int var1 = 771453007;
        var1 = Integer.rotateLeft(var1 * 368853031, 27) ^ -1536133132;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 898055051;
        if ((var2 ^ var1) != 898055051) {
            int var10000 = (410799044 ^ var1) - 181458579;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_2444.id_0328();
        }
    }

    private static Cls_349 id_10847(Cls_208 var0) {
        int var1 = 1813545418;
        var1 = Integer.rotateLeft(var1 * -828334267, 10) ^ 1452183010;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -405622988;
        if ((var2 ^ var1) != -405622988) {
            int var10000 = (-1949683970 ^ var1) + 1931815716;
        }

        return var0.id_0337();
    }

    private static String[] ghg2j4oh7m(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private int id_10848(int var1) {
        try {
            int var6 = 1832782236;
            var6 = Integer.rotateLeft(var6 * -937618287, 18) ^ 1206363562;
            int var7 = var6 ^ -464131629;
            if ((var7 ^ var6) != -464131629) {
                int var10000 = (-1989418929 ^ var6) + 1923125405;
            }

            if ((962 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        if (id_10601()) {
            throw null;
        }

        if (this.id_10839.id_0179()) {
            return Cls_312.AutoToolModule().Cls_623();
        }

        float var2 = (float)(
            (
                    Math.sin(
                            var1 * Double.longBitsToDouble(3614454148678472273L ^ 990057464173217322L)
                                + id_10849() * Double.longBitsToDouble(249890228330353781L ^ 4330118250668588425L)
                        )
                        + 1.0
                )
                / id_10850(-9182321739715320262L ^ -4570635721287932358L)
        );
        int var3 = (int)(this.id_10840.id_0337().id_0349() * (1.0F - var2) + Cls_706(this.id_10841).id_0349() * var2);
        int var4 = (int)(id_10847(this.id_10840).id_0325() * (1.0F - var2) + this.id_10841.id_0337().id_0325() * var2);
        int var5 = (int)(id_3852(this.id_10840).id_0352() * (1.0F - var2) + id_5253(this.id_10841.id_0337()) * var2);
        return new Color(var3, var4, var5).getRGB();
    }

    private void id_2346(Cls_021 var1) {
        int var23 = 2013028270;
        var23 = Integer.rotateLeft(var23 * -1472612375, 22) ^ 85598941;
        var23 = System.identityHashCode(this) ^ var23;
        var23 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var23, 20);
        int var24 = var23 ^ 1059256228;
        if ((var24 ^ var23) != 1059256228) {
            int var10000 = (1222551562 ^ var23) + 279626604;
        }

        long var2 = System.currentTimeMillis();
        int var4 = (int)this.id_4642.id_0175();
        this.id_10226.removeIf(varE -> ClickEffectModule.id_9190(var2, var4, varE));
        if (!this.id_10226.isEmpty()) {
            class_4587 var5 = var1.id_0821().method_51448();
            float var6 = this.id_1518.id_0175();

            for (Cls_793 var8 : this.id_10226) {
                float var9 = (float)(var2 - var8.id_9107) / var4;
                float var10 = var6 * (1.0F - (float)Math.pow(1.0F - var9, Double.longBitsToDouble(-6306470957637565882L ^ -1697036739023863226L)));
                float var11 = (1.0F - var9) * (this.id_7774.id_0175() / Float.intBitsToFloat(Integer.rotateLeft(1534803919 ^ -453296146, 25)));
                int var12 = this.id_10848((int)(var8.id_10851 + var8.id_3370) % (-1685776116 + 1685776476));
                int var13 = var12 >> -266735274 - -266735290 & -814784882 + 814785137;
                int var14 = var12 >> 1833638355 + -1833638347 & -897115956 + 897116211;
                int var15 = var12 & -544843244 - -544843499;
                int var16 = (int)(var11 * Float.intBitsToFloat(1087002377 - -45394167));
                Cls_349 var17 = new Cls_349(var13, var14, var15, var16);
                float var18 = var10 * 2.0F;
                if (this.id_6124.id_0328()) {
                    Cls_097.id_1970(var5, var8.id_10851 - var10, var8.id_3370 - var10, var18, var18, Cls_691.all(var10), var17);
                } else if (this.id_2444.id_0328()) {
                    float var19 = Math.max(Float.intBitsToFloat(848987555 + 207977053), this.id_10836.id_0175() * (1.0F - var9));
                    Cls_097.id_1973(var5, var8.id_10851 - var10, var8.id_3370 - var10, var18, var18, var19, Cls_691.all(var10), var17);
                } else if (this.Cls_533.id_0328()) {
                    RenderSystem.setShader(class_10142.field_53880);
                    RenderSystem.setShaderTexture(0, Moondlc.id("textures/images/particles/bloom.png"));
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    Matrix4f var25 = var5.method_23760().method_23761();
                    class_287 var20 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                    float var21 = var10;
                    int var22 = var17.Cls_623();
                    var20.method_22918(var25, var8.id_10851 - var21, var8.id_3370 + var21, 0.0F).method_22913(0.0F, 1.0F).method_39415(var22);
                    var20.method_22918(var25, var8.id_10851 + var21, var8.id_3370 + var21, 0.0F).method_22913(1.0F, 1.0F).method_39415(var22);
                    var20.method_22918(var25, var8.id_10851 + var21, var8.id_3370 - var21, 0.0F).method_22913(1.0F, 0.0F).method_39415(var22);
                    var20.method_22918(var25, var8.id_10851 - var21, var8.id_3370 - var21, 0.0F).method_22913(0.0F, 0.0F).method_39415(var22);
                    class_286.method_43433(var20.method_60800());
                }
            }
        }
    }

    private void id_10844(Cls_024 var1) {
        int var7 = 1719870007;
        var7 = Integer.rotateLeft(var7 * 1678209699, 4) ^ 824896690;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 9);
        int var8 = var7 ^ 1585687960;
        if ((var8 ^ var7) != 1585687960) {
            int var10000 = (939560879 ^ var7) - 1632030014;
        }

        boolean var2 = GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), 0) == 1;
        if (var2 && !this.id_10843) {
            float var3;
            float var4;
            if (mc.field_1755 == null) {
                var3 = mc.method_22683().method_4486() / 2.0F;
                var4 = mc.method_22683().method_4502() / 2.0F;
            } else {
                double var5 = mc.method_22683().method_4495();
                var3 = (float)(mc.field_1729.method_1603() / var5);
                var4 = (float)(mc.field_1729.method_1604() / var5);
            }

            this.id_10226.add(new Cls_793(var3, var4, System.currentTimeMillis()));
        }

        this.id_10843 = var2;
    }

    private static String id_10852(String var0, int var1, int var2, int var3) {
        int var6 = Cls_085.id_1731(1366105865);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 3);
        var6 = var1 ^ var6;
        int var7 = var6 ^ 1101994733;
        if ((var7 ^ var6) != 1101994733) {
            int var10000 = Integer.rotateLeft(281150948 ^ var6, 5) - 198989271;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1596470617 ^ var2 - var5) + Cls_755, 25) ^ id_10845 + var5 * -1997807945);
        }

        return new String(var4);
    }

    private boolean id_10842() {
        int var1 = -1573847309;
        var1 = Integer.rotateLeft(var1 * -1845979737, 22) ^ -15088148;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1304426084;
        if ((var2 ^ var1) != 1304426084) {
            int var10000 = (-275838825 ^ var1) - -86451768;
        }

        return this.id_10839.id_0179();
    }

    private void id_9193(Cls_048 var1) {
        int var5 = Cls_085.id_1731(-1503441847);
        var5 = System.identityHashCode(this) ^ var5;
        int var6 = var5 ^ -1733441914;
        if ((var6 ^ var5) != -1733441914) {
            int var10000 = Integer.rotateRight(1053723343 ^ var5, 10) - -1621070260;
        }

        if (this.id_10838.id_0179()) {
            class_1297 var2 = var1.id_0453();
            if (var2 instanceof class_1309) {
                float var3 = mc.method_22683().method_4486() / 2.0F;
                float var4 = mc.method_22683().method_4502() / 2.0F;
                this.id_10226.add(new Cls_793(var3, var4, System.currentTimeMillis()));
            }
        }
    }

    private static boolean id_9190(long var0, int var2, Cls_793 var3) {
        int var4 = Cls_085.id_1731(410336973);
        var4 = (int)var0 ^ var4;
        var4 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var4, 23);
        int var5 = var4 ^ 1663782761;
        if ((var5 ^ var4) != 1663782761) {
            int var10000 = Integer.rotateLeft(2069787044 ^ var4, 18) - -187866601;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 - var3.id_9107 > var2;
    }

    private static boolean id_10601() {
        int var0 = -146113792;
        var0 = Integer.rotateLeft(var0 * 2046360767, 5) ^ 837029288;
        int var1 = var0 ^ -1827098469;
        if ((var1 ^ var0) != -1827098469) {
            int var10000 = (1683147675 ^ var0) + -621869761;
        }

        return Cls_834.id_0025();
    }

    private static long id_10849() {
        int var0 = -1469628909;
        var0 = Integer.rotateLeft(var0 * 492835213, 20) ^ 115734596;
        int var1 = var0 ^ 1006297959;
        if ((var1 ^ var0) != 1006297959) {
            int var10000 = (-1818370700 ^ var0) + 1303489674;
        }

        return System.currentTimeMillis();
    }

    private static double id_10850(long var0) {
        int var2 = Cls_085.id_1731(-765264755);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ -1000341462;
        if ((var3 ^ var2) != -1000341462) {
            int var10000 = Integer.rotateRight(369294503 ^ var2, 5) - -1363527820;
        }

        return Double.longBitsToDouble(var0);
    }

    private static Cls_349 Cls_706(Cls_208 var0) {
        int var1 = Cls_085.id_1731(-900586011);
        int var2 = var1 ^ 1134054987;
        if ((var2 ^ var1) != 1134054987) {
            int var10000 = Integer.rotateRight(-1983222866 ^ var1, 4) - -1277122227;
        }

        return var0.id_0337();
    }

    private static Cls_349 id_3852(Cls_208 var0) {
        int var1 = 1492474727;
        var1 = Integer.rotateLeft(var1 * 1387662425, 16) ^ 1416986418;
        int var2 = var1 ^ -1441920069;
        if ((var2 ^ var1) != -1441920069) {
            int var10000 = (-218410788 ^ var1) - -976966522;
        }

        return var0.id_0337();
    }

    private static String[] id_5152(String var0) {
        int var1 = -1759517977;
        var1 = Integer.rotateLeft(var1 * -589593861, 19) ^ 273035570;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ 270132737;
        if ((var2 ^ var1) != 270132737) {
            int var10000 = (-2029648666 ^ var1) - -82180975;
        }

        return var0.split("\u0005\u000e", -1);
    }

    private static CallSite iv82fyofs0g(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ slyby7fbq6 ^ var1.hashCode()) + var5 + l3h3k2woxp4j + var8 ^ slyby7fbq6, 13) + l3h3k2woxp4j
                );
            }

            String[] var9 = ghg2j4oh7m(new String(var7));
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
}
