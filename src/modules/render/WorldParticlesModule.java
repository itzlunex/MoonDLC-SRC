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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "World Particles", category = ModuleCategory.Cls_213, desc = "Animated ambient particles with block collisions")
public final class WorldParticlesModule extends ModuleBase {
    private static final int id_7197 = 12;
    private static final int id_7198 = 8;
    private static final int id_7199 = 18;
    private static final double id_3598 = 0.012;
    private static Cls_137[] id_7200 = new Cls_137[0];
    private final Cls_575 id_7201 = new Cls_575(this, "Part".concat("icle Type"));
    private final Cls_743 id_6461 = new Cls_743(this.id_7201, "Star");
    private final Cls_743 ViewModelModule = new Cls_743(this.id_7201, "Heart");
    private final Cls_743 id_7202 = new Cls_743(this.id_7201, "Bloom");
    private final Cls_743 id_6258 = new Cls_743(this.id_7201, "Snowflake");
    private final Cls_743 id_1062 = new Cls_743(this.id_7201, "Spark");
    private final Cls_743 id_7203 = new Cls_743(this.id_7201, "Rhombus");
    private final Cls_743 id_7204 = new Cls_743(this.id_7201, "Random");
    private final Cls_366 id_7205 = new Cls_366(this, "Amount")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-8465568) ^ 1206615807))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(598341354 ^ 735786730, 3)))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1719028884 + -599936148));
    private final Cls_366 id_7206 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-586775346) ^ 1315810422))
        .id_0155(Float.intBitsToFloat(Integer.reverse(963396007) ^ -624806244))
        .id_0156(Float.intBitsToFloat(Integer.reverse(-1593809968) ^ 937809807))
        .id_0157(Float.intBitsToFloat(640767088 - -405795646));
    private final Cls_366 id_1087 = new Cls_366(this, "Speed")
        .id_0154(Float.intBitsToFloat(744692751 - -255900411))
        .id_0155(Float.intBitsToFloat(-1146592024 ^ -2040682905))
        .id_0156(Float.intBitsToFloat(Integer.reverse(1549302975) ^ -962736848))
        .id_0157(Float.intBitsToFloat(-1356254755 - 1915973454));
    private final Cls_366 id_1974 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-2035888008 ^ -683422016, 5)))
        .id_0156(Float.intBitsToFloat(1467521949 - 485853486))
        .id_0157(0.0F);
    private final Cls_366 id_7207 = new Cls_366(this, "Lifetime")
        .id_0154(Float.intBitsToFloat(-635842286 + 1713778414))
        .id_0155(Float.intBitsToFloat(306299781 + 799947899))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(620311144 - -476499352))
        .id_4266("s");
    private final Cls_366 id_5897 = new Cls_366(this, "Spawn D".concat("istance"))
        .id_0154(Float.intBitsToFloat(-439873960 ^ -1522004392))
        .id_0155(Float.intBitsToFloat(-580640126 - -1687936382))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(1356567361 + -260805441));
    private final Cls_366 id_4009 = new Cls_366(this, "Maximum Distance")
        .id_0154(Float.intBitsToFloat(39073418 ^ 1125398154))
        .id_0155(Float.intBitsToFloat(743094749 + 376784419))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(-999581350 - -2108450470));
    private final Cls_366 id_7044 = new Cls_366(this, "Vertic".concat("al Range"))
        .id_0154(2.0F)
        .id_0155(Float.intBitsToFloat(1819072752 + -715970800))
        .id_0156(1.0F)
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1250318346) ^ 786800301));
    private final Cls_366 id_7208 = new Cls_366(this, "Air Resis".concat("tance"))
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1746355050 ^ 1529115281, 21)))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1557571322 - 1736802812))
        .id_0157(Float.intBitsToFloat(1166964882 - 101863324));
    private final Cls_366 Cls_831 = new Cls_366(this, "Rotati".concat("on Speed"))
        .id_0154(0.0F)
        .id_0155(Float.intBitsToFloat(-1699389043 ^ -604675699))
        .id_0156(Float.intBitsToFloat(393079272 - -663885336))
        .id_0157(Float.intBitsToFloat(174549136 ^ 1241999504));
    private final Cls_214 id_7209 = new Cls_214(this, "Block Collision").id_0305(true);
    private final Cls_366 id_7210 = new Cls_366(this, "Bounciness", this::id_7211)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1563001532 ^ -997311707, 11)))
        .id_0155(Float.intBitsToFloat(Integer.reverse(617652284) ^ 58079255))
        .id_0156(Float.intBitsToFloat(Integer.rotateLeft(1652525269 ^ -975826612, 3)))
        .id_0157(Float.intBitsToFloat(Integer.reverse(-1319174172) ^ 417448671));
    private final Cls_366 id_7212 = new Cls_366(this, "Surface Friction", this::id_6142)
        .id_0154(Float.intBitsToFloat(-1231578716 + -2009779415))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(-1514311912 - 1752212043))
        .id_0157(Float.intBitsToFloat(Integer.rotateLeft(-2004983296 ^ -945153823, 2)));
    private final Cls_214 id_7213 = new Cls_214(this, "Glow").id_0305(true);
    private final Cls_366 id_7214 = new Cls_366(this, "Glow Strength", this::id_7215)
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(898076385 ^ -740169601, 25)))
        .id_0155(1.0F)
        .id_0156(Float.intBitsToFloat(70232951 - -958210390))
        .id_0157(Float.intBitsToFloat(-92223837 + 1147510723));
    private final Cls_575 Cls_108 = new Cls_575(this, "Color Mode");
    private final Cls_743 id_7216 = new Cls_743(this.Cls_108, "Theme");
    private final Cls_743 id_0666 = new Cls_743(this.Cls_108, "Custom");
    private final Cls_743 id_7217 = new Cls_743(this.Cls_108, "Rainbow");
    private final Cls_208 id_7218 = new Cls_208(this, "Color", this::id_7219)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(38908257) ^ -976778688),
                Float.intBitsToFloat(Integer.rotateLeft(156477332 ^ 156734948, 12)),
                Float.intBitsToFloat(1647183783 + -514787239),
                Float.intBitsToFloat(Integer.rotateLeft(1191554177 ^ -1190810617, 23))
            )
        );
    private final ArrayList<Cls_629> id_7220 = new ArrayList<>(Integer.rotateLeft(-1024881002 ^ 48860804, 4));
    private final Cls_255<Cls_024> id_7221 = this::id_7222;
    private final Cls_255<Cls_657> id_7223 = this::id_6626;
    private static final int id_7224 = 326353009;
    private static final int id_7225 = -1685967009;
    private static final int id_3686 = -1285078125;
    private static final int id_7226 = 984790294;
    private static final int chyp1nm4hnzeg = -512573891;
    private static final int r7b2etrep2 = -101391379;



    @Override
    public void nt() {
        int var1 = Cls_098.id_2004(268930047);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -1218729916;
        if ((var2 ^ var1) != -1218729916) {
            int var10000 = (Integer.rotateRight(-1487133765 ^ var1, 7) + 1216738016) * -1487133765;
        }

        this.id_7220.clear();
    }

    @Override
    public void nc() {
        int var1 = -2068019128;
        var1 = Integer.rotateLeft(var1 * 1461637141, 17) ^ -1191051949;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ -1173819413;
        if ((var2 ^ var1) != -1173819413) {
            int var10000 = (1052010403 ^ var1) - 1441587119;
        }

        id_7227(this.id_7220);
    }

    private static int id_5254(float var0) {
        int var1 = -374139166;
        var1 = Integer.rotateLeft(var1 * 389688075, 27) ^ 1746070907;
        var1 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var1, 16);
        int var2 = var1 ^ 1098711353;
        if ((var2 ^ var1) != 1098711353) {
            int var10000 = (-1462888485 ^ var1) + 574953205;
        }

        return Math.round(var0);
    }

    private static float id_7228(int var0) {
        int var1 = -855892698;
        var1 = Integer.rotateLeft(var1 * 253366689, 23) ^ 933984332;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -965479299;
        if ((var2 ^ var1) != -965479299) {
            int var10000 = (177203547 ^ var1) + -1521786559;
        }

        return Float.intBitsToFloat(var0);
    }

    private int Cls_231() {
        int var1 = 0;
        int var4 = 0;
        int var2 = -1322576298;
        var2 = Integer.rotateLeft(var2 * 1363069639, 10) ^ 191964730;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 23);
        int var3 = (var2 ^ 71082668) + -1613143318 - -1613143318;

        while (true) {
            var4 = var3 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 767122392) {
                        int var64 = Integer.rotateRight(-1499243581 ^ var2, 7) + 841333720;
                        var1 = Cls_312.AutoToolModule().Cls_623();
                        var64 = (int)(2694594826070096786L ^ var2 ^ -4458643117854955749L);
                        var3 = (var2 ^ 689875576) + 555499053 - 555499053;
                        var4 -= 2;
                        continue;
                    }

                    if (var4 == 689875576) {
                        return var1;
                    }
                    break;
                case 1:
                    if (var4 == -1076641911) {
                        int var62 = Integer.rotateLeft(-421165652 ^ var2, 15) - -97988849;

                        try {
                            var4 += 3;
                            var3 = var2 ^ 71082668;
                        } catch (ArithmeticException var7) {
                            var3 = var2 ^ 71082668 ^ 427963023 ^ 427963023;
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == 868164937) {
                        int var60 = (Integer.rotateLeft(1273515828 ^ var2, 12) - 897529479) * 1273515829;
                        var60 = (int)(-4936522147791113453L ^ var2 ^ 2014545734841457450L);
                        var3 = (int)(var2 ^ 71082668 ^ -485650632886168746L ^ -485650632886168746L);
                        var4 += 3;
                        continue;
                    }

                    int var57 = (Integer.rotateRight(-1077503726 ^ var2, 10) + 1030367337) * -1077503725;
                    if (var4 == 1608375657) {
                        var57 = (Integer.rotateLeft(38167132 ^ var2, 3) - 1256425567) * 38167133;
                        var3 = var2 ^ -1157369418 ^ 1955734626 ^ 1955734626;
                        var57 = (Integer.rotateRight(661871415 ^ var2, 7) - -883578140) * 661871415;
                        var3 = var2 ^ 71082668 ^ 1778620098 ^ 1778620098;
                        var4--;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == -1626364246) {
                        int var55 = Integer.rotateLeft(559776077 ^ var2, 7) - 246433678;
                        var55 = (int)(-2022345548914955441L ^ var2 ^ -6660679700421514737L);
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 71082668));
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1743233587) {
                        int var52 = Integer.rotateRight(-1973413017 ^ var2, 4) - -973016908;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 1331837333));
                        var52 = Integer.rotateRight(2141679075 ^ var2, 18) + 2040786360;
                        var52 = (int)(683577957349292221L ^ var2 ^ -2270002653710926040L);
                        var3 = (var2 ^ 71082668) + -30571496 - -30571496;
                        var4 -= 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 71082668) {
                        int var49 = Integer.rotateRight(-13731773 ^ var2, 18) + -352440488;
                        if (this.id_7216.id_0328()) {
                            var49 = (int)(-6928890080426791352L ^ var2 ^ -4959232374761680258L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 2064165107));
                            var49 = (int)(4142147592077616746L ^ var2 ^ 5180052985257123622L);
                            var3 = (var2 ^ 767122392) + 2147025708 - 2147025708;
                            var4 -= 4;
                        } else {
                            try {
                                if ((1780306764942864909L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = (var2 ^ -332170988) + 625079442 - 625079442;
                            } catch (IllegalStateException var9) {
                                var3 = (int)(var2 ^ -332170988 ^ 4506459925428466972L ^ 4506459925428466972L);
                            }

                            var4 -= 2;
                        }
                        continue;
                    }

                    if (var4 == -332170988) {
                        int var47 = (Integer.rotateRight(1541059986 ^ var2, 14) + 601463785) * 1541059987;
                        var1 = id_7229(this.id_7218).Cls_623();
                        var3 = var2 ^ 689875576 ^ 1522037316 ^ 1522037316;
                        var47 = (Integer.rotateLeft(1883754680 ^ var2, 17) + -1659902589) * 1883754681;
                        continue;
                    }

                    int var43 = Integer.rotateRight(554761606 ^ var2, 7) - 90985077;
                    if (var4 == 24450684) {
                        var43 = (Integer.rotateLeft(1704159640 ^ var2, 15) + 1362585763) * 1704159641;

                        try {
                            var4--;
                            var3 = (var2 ^ 71082668) + 1355702620 - 1355702620;
                        } catch (UnsupportedOperationException var6) {
                            var3 = var2 ^ 71082668 ^ -323127105 ^ -323127105;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == 255899748) {
                        var43 = Integer.rotateLeft(-149455028 ^ var2, 17) - -264894097;
                        var3 = var2 ^ 165859669;
                        var43 = Integer.rotateRight(1981312747 ^ var2, 17) + 1364397488;
                        var3 = (var2 ^ 71082668) + 1251018267 - 1251018267;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 1141295374) {
                        int var40 = (Integer.rotateRight(285649074 ^ var2, 5) + 338431177) * 285649075;
                        var3 = var2 ^ 1400429522 ^ -160896360 ^ -160896360;
                        var40 = (Integer.rotateRight(-661092393 ^ var2, 14) - 1054216772) * -661092393;
                        var3 = var2 ^ 71082668 ^ -1863011070 ^ -1863011070;
                        var40 = Integer.rotateRight(-1519610 ^ var2, 18) - 26136565;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -1896438010) {
                        int var37 = (Integer.rotateRight(-1832632838 ^ var2, 5) + -903798655) * -1832632837;
                        var3 = var2 ^ 826230519 ^ -932782509 ^ -932782509;
                        var37 = Integer.rotateRight(-843561270 ^ var2, 12) + -307351119;
                        var37 = (int)(1339260430952108329L ^ var2 ^ -434423684800345859L);
                        var3 = var2 ^ 71082668 ^ -1353068996 ^ -1353068996;
                        var4++;
                        continue;
                    }

                    int var34 = Integer.rotateLeft(423675917 ^ var2, 6) - 322296014;
                    var34 = (int)(-2597901678026626225L ^ var2 ^ 3535469855945267765L);
                    if (var4 == -893723106) {
                        var34 = (Integer.rotateRight(-1448830797 ^ var2, 8) + -1890837272) * -1448830797;

                        try {
                            var4 -= 4;
                            var3 = var2 ^ 71082668 ^ 675670865 ^ 675670865;
                        } catch (ArithmeticException var8) {
                            var3 = (var2 ^ 71082668) + 2035911248 - 2035911248;
                        }

                        var4 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 513979847) {
                        int var10000 = (Integer.rotateLeft(-1152382448 ^ var2, 10) + -1290873045) * -1152382447;
                        var3 = var2 ^ -1687386634;
                        var10000 = (Integer.rotateLeft(-767084836 ^ var2, 13) - 2063418335) * -767084835;

                        try {
                            var4 += 3;
                            var3 = var2 ^ 71082668;
                        } catch (NoSuchElementException var5) {
                            var3 = var2 ^ 71082668;
                        }

                        var4 -= 5;
                        continue;
                    }
            }

            int var63 = Integer.rotateRight(873831587 ^ var2, 9) + 1392219896;
            var3 = var2 ^ 71082668 ^ -1684295468 ^ -1684295468;
        }
    }

    private static void id_7027() {
        int var0 = -49579198;
        var0 = Integer.rotateLeft(var0 * -391435765, 23) ^ -1593676650;
        int var1 = var0 ^ -1436289480;
        if ((var1 ^ var0) != -1436289480) {
            int var10000 = (1466469754 ^ var0) - -1830497799;
        }

        Cls_834.id_0022();
    }

    private void id_6626(Cls_657 var1) {
        if (!this.id_7220.isEmpty()) {
            class_4184 var2 = var1.id_2095();
            if (var2 != null) {
                class_243 var3 = var2.method_19326();
                float var4 = (float)Math.toRadians(-var2.method_19330());
                float var5 = (float)Math.toRadians(var2.method_19329());
                Matrix4f var6 = var1.id_0335().method_23760().method_23761();
                float var7 = class_3532.method_15374(var4);
                float var8 = class_3532.method_15362(var4);
                float var9 = class_3532.method_15374(var5);
                float var10 = class_3532.method_15362(var5);
                int var11 = this.Cls_231();
                long var12 = System.currentTimeMillis();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.disableCull();

                try {
                    for (Cls_137 var17 : id_7200) {
                        this.id_7230(var17.id_2757, var1.id_0333(), var3, var6, var7, var8, var9, var10, var11, var12, var17, 1.0F);
                    }

                    if (this.id_7213.id_0179()) {
                        this.id_7230(Cls_137.id_0737.id_2757, var1.id_0333(), var3, var6, var7, var8, var9, var10, var11, var12, null, this.id_7214.id_0175());
                    }
                } catch (RuntimeException var21) {
                    Moondlc.id_0872.error("Unable to render World Particles.", var21);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    private static void id_7231(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        int var14
    ) {
        int var21 = -1825655729;
        var21 = Integer.rotateLeft(var21 * 354915067, 17) ^ 865676698;
        var21 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var21, 14);
        var21 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var21;
        int var22 = var21 ^ 1246323375;
        if ((var22 ^ var21) != 1246323375) {
            int var10000 = (-647506208 ^ var21) + 496232705;
        }

        float var15 = (var14 >>> Integer.rotateLeft(810178330 ^ 810177818, 27) & 563198390 - 563198135) / Float.intBitsToFloat(-127435415 + 1259831959);
        float var16 = (var14 >>> -1762256221 + 1762256229 & -332374196 + 332374451) / Float.intBitsToFloat(-1278032724 - 1884538028);
        float var17 = (var14 & -668215012 - -668215267) / id_7232(Integer.reverse(-148244225) ^ -1134521105);
        float var18 = (var14 >>> (Integer.reverse(-1983228010) ^ 1776964489) & 1884437949 + -1884437694)
            / Float.intBitsToFloat(Integer.rotateLeft(-2045720490 ^ 1980812385, 20));
        float var19 = class_3532.method_15374(var13);
        float var20 = id_7233(var13);
        id_7234(var0, var1, var2, var4, var6, -var12, var12, var8, var9, var10, var11, var19, var20, 0.0F, 1.0F, var15, var16, var17, var18);
        id_7235(var0, var1, var2, var4, var6, var12, var12, var8, var9, var10, var11, var19, var20, 1.0F, 1.0F, var15, var16, var17, var18);
        id_7234(var0, var1, var2, var4, var6, var12, -var12, var8, var9, var10, var11, var19, var20, 1.0F, 0.0F, var15, var16, var17, var18);
        id_7236(var0, var1, var2, var4, var6, -var12, -var12, var8, var9, var10, var11, var19, var20, 0.0F, 0.0F, var15, var16, var17, var18);
    }

    private boolean id_7211() {
        int var1 = Cls_098.id_2004(936556925);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ -397530848;
        if ((var2 ^ var1) != -397530848) {
            int var10000 = (Integer.rotateLeft(-543387555 ^ var1, 14) - 408099454) * -543387555;
            var10000 = (int)(2102686658734648143L ^ var1 ^ -9101630698456246387L);
        }

        return !this.id_7209.id_0179();
    }

    private void id_7222(Cls_024 var1) {
        int var2 = -1532993845;
        var2 = Integer.rotateLeft(var2 * -575064033, 14) ^ -1361233120;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 19);
        int var3 = var2 ^ -1543722571;
        if ((var3 ^ var2) != -1543722571) {
            int var10000 = (123533182 ^ var2) - -1280445159;
        }

        this.id_7237();
    }

    private void id_3171(int var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = -1158128756;
        var3 = Integer.rotateLeft(var3 * 1912712135, 21) ^ -1084279219;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft(var1 ^ var3, 8);
        int var4 = (565592401 * 125949485 + 863113197 ^ var3) + 1467146707 - 1467146707;

        while (true) {
            var5 = ((var4 ^ var3) - 863113197) * -2111116891;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 1609998056) {
                        int var80 = Integer.rotateLeft(-1273599324 ^ var3, 9) - -753628905;

                        try {
                            var5 -= 2;
                            if ((7294222006730544623L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (565592401 * 125949485 + 863113197 ^ var3) + 343499772 - 343499772;
                        } catch (ArithmeticException var13) {
                            var4 = (int)(565592401 * 125949485 + 863113197 ^ var3 ^ -2920968716840464760L ^ -2920968716840464760L);
                        }

                        var5 -= 3;
                        continue;
                    }
                    break;
                case 1:
                    if (var5 == 565592401) {
                        int var76 = (Integer.rotateLeft(1599215805 ^ var3, 14) - -1890673122) * 1599215805;
                        var76 = (int)(-7070450753431344305L ^ var3 ^ -8038781186396875248L);
                        var2 = this.id_7220.size() - 1;

                        try {
                            var5 += 4;
                            var4 = -429366937 * 125949485 + 863113197 ^ var3;
                        } catch (IllegalArgumentException var14) {
                            var4 = (int)(-429366937 * 125949485 + 863113197 ^ var3 ^ 7825324693403913534L ^ 7825324693403913534L);
                        }

                        var5 += 2;
                        continue;
                    }

                    if (var5 == -875309439) {
                        int var74 = (Integer.rotateRight(-2054288002 ^ var3, 3) - 814825853) * -2054288001;
                        this.id_7220.remove(var2);
                        var2--;
                        var4 = -429366937 * 125949485 + 863113197 ^ var3;
                        var74 = (Integer.rotateLeft(239113724 ^ var3, 4) - -1104164673) * 239113725;
                        continue;
                    }

                    if (var5 == 615887857) {
                        int var70 = Integer.rotateLeft(1689373125 ^ var3, 15) - 904203798;
                        var70 = (int)(-6484224722965566641L ^ var3 ^ 3639052647374840279L);
                        var4 = Integer.reverse(Integer.reverse(1723912306 * 125949485 + 863113197 ^ var3));
                        var70 = (Integer.rotateLeft(715685369 ^ var3, 8) + 784654434) * 715685369;
                        var70 = (int)(-1721831068080477361L ^ var3 ^ 6555133406097210852L);

                        try {
                            if ((9103978448088738773L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(565592401 * 125949485 + 863113197 ^ var3));
                        } catch (NoSuchElementException var6) {
                            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ -668893563 ^ -668893563;
                        }

                        var5--;
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -936437358) {
                        int var69 = Integer.rotateRight(1129882083 ^ var3, 11) + 739850680;

                        try {
                            var5 += 4;
                            if ((-1455572321440814051L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(565592401 * 125949485 + 863113197 ^ var3));
                        } catch (ArithmeticException var7) {
                            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ 2040866897 ^ 2040866897;
                        }
                        continue;
                    }

                    if (var5 == -864063390) {
                        int var67 = Integer.rotateRight(324285838 ^ var3, 5) - 1536170861;
                        var4 = (-765958613 * 125949485 + 863113197 ^ var3) + 1018832612 - 1018832612;
                        var67 = (Integer.rotateRight(822047738 ^ var3, 9) + -213079423) * 822047739;

                        try {
                            if ((8040468552784238737L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = 565592401 * 125949485 + 863113197 ^ var3;
                        } catch (NoSuchElementException var12) {
                            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ 2066296416 ^ 2066296416;
                        }
                        continue;
                    }

                    int var66 = Integer.rotateRight(963912515 ^ var3, 10) + -110238632;
                    break;
                case 3:
                    if (var5 == 835430219) {
                        int var64 = (Integer.rotateRight(312491575 ^ var3, 5) - 1170548708) * 312491575;
                        var4 = -1476637173 * 125949485 + 863113197 ^ var3 ^ -911911689 ^ -911911689;
                        var64 = (Integer.rotateLeft(-1052264140 ^ var3, 11) - 1812794503) * -1052264139;

                        try {
                            var5 -= 2;
                            var4 = Integer.reverse(Integer.reverse(565592401 * 125949485 + 863113197 ^ var3));
                        } catch (NoSuchElementException var10) {
                            var4 = (int)(565592401 * 125949485 + 863113197 ^ var3 ^ 2193498065856257545L ^ 2193498065856257545L);
                        }

                        var5 -= 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == -257666795) {
                        int var60 = Integer.rotateLeft(-1432693079 ^ var3, 8) + -1390568014;
                        var60 = (int)(7505381356731689807L ^ var3 ^ 889605074865192321L);
                        var4 = (-2049998206 * 125949485 + 863113197 ^ var3) + -1480502372 - -1480502372;
                        var60 = (Integer.rotateLeft(-424861287 ^ var3, 15) + -212553534) * -424861287;
                        var60 = (int)(2602957044849109839L ^ var3 ^ -2145821073982495250L);

                        try {
                            if ((710701550483001131L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(565592401 * 125949485 + 863113197 ^ var3));
                        } catch (NoSuchElementException var8) {
                            var4 = (565592401 * 125949485 + 863113197 ^ var3) + 1117077090 - 1117077090;
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == -1036848123) {
                        int var56 = (Integer.rotateLeft(513858708 ^ var3, 6) - -1177004761) * 513858709;
                        var4 = 1397853324 * 125949485 + 863113197 ^ var3;
                        var56 = Integer.rotateLeft(284115113 ^ var3, 5) + 290878386;
                        var56 = (int)(-3288209832819758257L ^ var3 ^ 2330756955623655786L);
                        var4 = (int)(1321627315 * 125949485 + 863113197 ^ var3 ^ -7236386360945315080L ^ -7236386360945315080L);
                        var56 = (Integer.rotateRight(-817914126 ^ var3, 12) + 487710345) * -817914125;
                        var4 = 565592401 * 125949485 + 863113197 ^ var3;
                        var5--;
                        continue;
                    }

                    int var55 = (Integer.rotateRight(549152595 ^ var3, 7) + -82894264) * 549152595;
                    break;
                case 6:
                    if (var5 == -129567074) {
                        int var53 = (Integer.rotateRight(836152922 ^ var3, 9) + 224181281) * 836152923;
                        var4 = Integer.reverse(Integer.reverse(-1363135106 * 125949485 + 863113197 ^ var3));
                        var53 = Integer.rotateRight(1239884678 ^ var3, 12) - -145036171;

                        try {
                            var5 += 4;
                            if ((-237365458163719675L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = Integer.reverse(Integer.reverse(565592401 * 125949485 + 863113197 ^ var3));
                        } catch (IllegalStateException var11) {
                            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ 1389036945 ^ 1389036945;
                        }

                        var5 += 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == -800369945) {
                        int var52 = (Integer.rotateRight(1187605562 ^ var3, 11) + -1765688767) * 1187605563;

                        try {
                            var5++;
                            if ((4140429919692040009L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = 565592401 * 125949485 + 863113197 ^ var3;
                        } catch (IllegalStateException var9) {
                            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ 2026337471 ^ 2026337471;
                        }

                        var5--;
                        continue;
                    }

                    if (var5 == -429366937) {
                        int var47 = Integer.rotateRight(311507875 ^ var3, 5) + 1140054008;
                        if (var2 >= var1) {
                            var47 = (int)(-6491392098764903528L ^ var3 ^ 2305299977910806018L);
                            var4 = 701088297 * 125949485 + 863113197 ^ var3 ^ -995741892 ^ -995741892;
                            var47 = (int)(-1771899322644930584L ^ var3 ^ 1772346014225031936L);
                            var4 = (int)(-875309439 * 125949485 + 863113197 ^ var3 ^ 6771667508543463764L ^ 6771667508543463764L);
                            var5 += 3;
                        } else {
                            var47 = (int)(3796356206166023431L ^ var3 ^ 5099981828507944079L);
                            var4 = (int)(-341044098 * 125949485 + 863113197 ^ var3 ^ 4194917989470589597L ^ 4194917989470589597L);
                            var47 = (int)(-4322557654583790716L ^ var3 ^ -7197079353871686185L);
                            var4 = Integer.reverse(Integer.reverse(66452735 * 125949485 + 863113197 ^ var3));
                            var5 += 5;
                        }
                        continue;
                    }

                    int var10000 = (Integer.rotateRight(1889267606 ^ var3, 17) - -1489001883) * 1889267607;
                    if (var5 == -1650307193) {
                        var10000 = Integer.rotateLeft(999750189 ^ var3, 10) - 1000729262;
                        var10000 = (int)(-494177630739436721L ^ var3 ^ 6147557639820173209L);
                        var4 = -598120565 * 125949485 + 863113197 ^ var3;
                        var10000 = (Integer.rotateLeft(-2126529416 ^ var3, 3) + -1424657981) * -2126529415;
                        var4 = (565592401 * 125949485 + 863113197 ^ var3) + 1579840257 - 1579840257;
                        var10000 = Integer.rotateLeft(-661579003 ^ var3, 14) - 1039131862;
                        var10000 = (int)(1883548321962060623L ^ var3 ^ -7565903225522906730L);
                        var5 += 4;
                        continue;
                    }

                    if (var5 == 66452735) {
                        var10000 = Integer.rotateRight(228576931 ^ var3, 4) + -1430805256;
                        return;
                    }
            }

            int var78 = Integer.rotateLeft(-1412895899 ^ var3, 8) - -776855434;
            var78 = (int)(7600463566068837199L ^ var3 ^ 8629041034501390117L);
            var4 = 565592401 * 125949485 + 863113197 ^ var3 ^ -174430931 ^ -174430931;
        }
    }

    private static CallSite s5r2cm4nzs5e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ chyp1nm4hnzeg ^ var1.hashCode() ^ var5 + r7b2etrep2 + var8 * 333529309) + chyp1nm4hnzeg) ^ r7b2etrep2
                );
            }

            String[] var9 = crhtccl018da(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] crhtccl018da(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite id_7238(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2072740866;
            var15 = Integer.rotateLeft(var15 * -1323064941, 25) ^ 562032755;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 4);
            int var16 = var15 ^ 1475134373;
            if ((var16 ^ var15) != 1475134373) {
                int var10000 = (-744966053 ^ var15) - -277122299;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3686 ^ var1.hashCode() ^ var5 + id_7226 ^ var8 * -1294831311 ^ id_3686, 22) ^ id_7226);
            }

            String[] var9 = id_7239(new String(var7));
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

    private boolean id_6142() {
        int var1 = 1305995274;
        var1 = Integer.rotateLeft(var1 * 1189817299, 6) ^ 840009737;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1543164707;
        if ((var2 ^ var1) != 1543164707) {
            int var10000 = (372063017 ^ var1) - 1939433743;
        }

        return !this.id_7209.id_0179();
    }

    private boolean id_7215() {
        int var1 = -1921218870;
        var1 = Integer.rotateLeft(var1 * -1278829279, 21) ^ -336491388;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 19);
        int var2 = var1 ^ 673389809;
        if ((var2 ^ var1) != 673389809) {
            int var10000 = (-1520461253 ^ var1) - 1018179289;
        }

        return !this.id_7213.id_0179();
    }

    private void id_7237() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            try {
                int var1 = Math.round(this.id_7205.id_0175());
                this.id_3171(var1);
                double var2 = Math.max(this.id_4009.id_0175(), this.id_5897.id_0175() + 2.0);
                double var4 = var2 * var2;
                double var6 = this.id_1087.id_0175();
                double var8 = Math.max(0.035, var6 * 2.6);
                double var10 = this.id_1974.id_0175();
                double var12 = this.id_7208.id_0175();
                double var14 = this.Cls_831.id_0175();
                int var16 = Math.max(20, Math.round(this.id_7207.id_0175() * 20.0F));
                class_243 var17 = mc.field_1724.method_19538();
                Iterator var18 = this.id_7220.iterator();

                while (var18.hasNext()) {
                    Cls_629 var19 = (Cls_629)var18.next();
                    if (var19.id_7240(
                        mc.field_1687,
                        mc.field_1724,
                        var17.field_1352,
                        var17.field_1351,
                        var17.field_1350,
                        var4,
                        var6,
                        var8,
                        var10,
                        var12,
                        var14,
                        this.id_7209.id_0179(),
                        this.id_7210.id_0175(),
                        this.id_7212.id_0175()
                    )) {
                        var18.remove();
                    }
                }

                int var22 = var1 - this.id_7220.size();

                for (int var20 = 0; var20 < Math.min(var22, 12); var20++) {
                    this.id_7241(var17, var16);
                }
            } catch (RuntimeException var21) {
                this.id_7220.clear();
                Moondlc.id_0872.error("Unable to update World Particles; the particle cache was cleared.", var21);
            }
        } else {
            this.id_7220.clear();
        }
    }

    private boolean id_7219() {
        int var1 = Cls_098.id_2004(-94373360);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -1857060627;
        if ((var2 ^ var1) != -1857060627) {
            int var10000 = (Integer.rotateLeft(1796242173 ^ var1, 16) - -77823010) * 1796242173;
            var10000 = (int)(-6223177813305529521L ^ var1 ^ 6120536042055990932L);
        }

        return !this.id_0666.id_0328();
    }

    private void id_7241(class_243 var1, int var2) {
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        double var24 = 0.0;
        int var28 = 0;
        int var26 = 2009778620;
        var26 = Integer.rotateLeft(var26 * -865285705, 4) ^ 528222398;
        var26 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var26;
        var26 = Integer.rotateRight(var2 ^ var26, 26);
        int var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) ^ 46604025 ^ 46604025;

        while (true) {
            var28 = Integer.reverse(var27) ^ var26 ^ 1423916574;
            switch (var28 & 7) {
                case 0:
                    if (var28 == -1180330648) {
                        int var102 = Integer.rotateLeft(-2132076019 ^ var26, 3) - -1596602674;
                        var102 = (int)(4781050598350187343L ^ var26 ^ -7705514813971420830L);
                        var27 = Integer.reverse(var26 ^ 389541428 ^ 1423916574) + -693169003 - -693169003;
                        var102 = (Integer.rotateLeft(-1226068803 ^ var26, 9) - 719817246) * -1226068803;
                        var102 = (int)(8383734930774223695L ^ var26 ^ -544791406452325021L);
                        var102 = (int)(434723336700887061L ^ var26 ^ 1753127249811186113L);
                        var27 = Integer.reverse(Integer.reverse(Integer.reverse(var26 ^ 154261803 ^ 1423916574)));
                        var28--;
                        continue;
                    }

                    if (var28 == -1331598232) {
                        int var100 = Integer.rotateRight(-1460137597 ^ var26, 8) + 2053619224;
                        var27 = Integer.reverse(var26 ^ 1283063967 ^ 1423916574) ^ -72327712 ^ -72327712;
                        var100 = (Integer.rotateLeft(1926893244 ^ var26, 17) - -322607105) * 1926893245;
                        var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574);
                        var28--;
                        continue;
                    }

                    int var98 = (Integer.rotateRight(569340178 ^ var26, 7) + 542920809) * 569340179;
                    break;
                case 1:
                    if (var28 == 1081866945) {
                        int var96 = Integer.rotateRight(33569670 ^ var26, 3) - 1113904245;
                        var27 = Integer.reverse(var26 ^ -399130113 ^ 1423916574) + 550849307 - 550849307;
                        var96 = Integer.rotateRight(-1350362 ^ var26, 18) - 31383253;
                        var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) ^ -1621608007 ^ -1621608007;
                        var28 += 3;
                        continue;
                    }

                    if (var28 == 20024745) {
                        int var91 = (Integer.rotateLeft(-407108899 ^ var26, 15) - 337770494) * -407108899;
                        var91 = (int)(2670261707818199887L ^ var26 ^ -6579614907128748084L);
                        var27 = Integer.reverse(var26 ^ 349594364 ^ 1423916574);
                        var91 = Integer.rotateLeft(-933033275 ^ var26, 12) - 1213984022;
                        var91 = (int)(779585596238916431L ^ var26 ^ -5440204201404024718L);
                        var27 = Integer.reverse(var26 ^ 165304625 ^ 1423916574) ^ 1415051651 ^ 1415051651;
                        var91 = Integer.rotateLeft(-885199584 ^ var26, 12) + -1598138853;
                        var27 = Integer.reverse(Integer.reverse(Integer.reverse(var26 ^ 154261803 ^ 1423916574)));
                        continue;
                    }

                    int var84 = (Integer.rotateRight(-438507778 ^ var26, 15) - -635594755) * -438507777;
                    if (var28 == 1337371497) {
                        var84 = (Integer.rotateRight(1957827454 ^ var26, 17) - 636353405) * 1957827455;
                        var27 = Integer.reverse(var26 ^ -554593336 ^ 1423916574) ^ 1865241885 ^ 1865241885;
                        var84 = (Integer.rotateLeft(-707264451 ^ var26, 13) - -377117026) * -707264451;
                        var84 = (int)(1687352326095170383L ^ var26 ^ -6813802087752039676L);

                        try {
                            var28 += 2;
                            if ((-7515521269228935811L ^ var26 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) + -1122222665 - -1122222665;
                        } catch (IllegalStateException var29) {
                            var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574);
                        }

                        var28 += 4;
                        continue;
                    }

                    if (var28 == 1996286265) {
                        var84 = Integer.rotateRight(729363247 ^ var26, 8) - 1208668652;
                        var84 = (int)(8089758707411576444L ^ var26 ^ -3734188378889958056L);
                        var27 = Integer.reverse(var26 ^ 1418265240 ^ 1423916574) ^ -1155884336 ^ -1155884336;
                        var84 = (int)(6357523415463831016L ^ var26 ^ 1641974749078166949L);
                        var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) + -435173856 - -435173856;
                        continue;
                    }
                    break;
                case 2:
                    if (var28 == -654459030) {
                        int var80 = Integer.rotateRight(455450831 ^ var26, 6) - 1307318348;
                        var27 = Integer.reverse(var26 ^ -1953247517 ^ 1423916574) ^ 14089169 ^ 14089169;
                        var80 = Integer.rotateLeft(1372253928 ^ var26, 13) + -336556717;
                        var80 = (int)(-8031679989125709950L ^ var26 ^ -8771382962888209214L);
                        var27 = (int)(Integer.reverse(var26 ^ -114002898 ^ 1423916574) ^ -1286610622818236485L ^ -1286610622818236485L);
                        var80 = (int)(-3885432810508067557L ^ var26 ^ -6083383731273319943L);
                        var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) ^ -160869549 ^ -160869549;
                        var28 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var28 == 154261803) {
                        int var78 = (Integer.rotateRight(-814831074 ^ var26, 12) - 583284957) * -814831073;
                        if (Cls_834.id_0021()) {
                            try {
                                if ((-3281130663340217859L ^ var26 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var27 = Integer.reverse(var26 ^ 145697463 ^ 1423916574) ^ -684869360 ^ -684869360;
                            } catch (UnsupportedOperationException var32) {
                                var27 = Integer.reverse(var26 ^ 145697463 ^ 1423916574) + -583219785 - -583219785;
                            }

                            var28 -= 2;
                        } else {
                            var27 = Integer.reverse(var26 ^ -225348682 ^ 1423916574) + 2017207936 - 2017207936;
                            var78 = Integer.rotateRight(1451180327 ^ var26, 13) - 2110161652;
                            var28++;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var28 == 130748621) {
                        int var77 = (Integer.rotateRight(-1822898118 ^ var26, 5) + -602022335) * -1822898117;

                        try {
                            var28 += 3;
                            var27 = Integer.reverse(Integer.reverse(Integer.reverse(var26 ^ 154261803 ^ 1423916574)));
                        } catch (UnsupportedOperationException var30) {
                            var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) + -381105615 - -381105615;
                        }

                        var28 += 2;
                        continue;
                    }

                    if (var28 == -721455347) {
                        int var76 = Integer.rotateLeft(-1606720472 ^ var26, 7) + 1804517395;

                        try {
                            if ((5501563939893306291L ^ var26 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var27 = Integer.reverse(Integer.reverse(Integer.reverse(var26 ^ 154261803 ^ 1423916574)));
                        } catch (ArithmeticException var31) {
                            var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) ^ -1494857739 ^ -1494857739;
                        }

                        var28 -= 4;
                        continue;
                    }

                    int var75 = (Integer.rotateRight(1901758939 ^ var26, 17) + -1101770560) * 1901758939;
                    break;
                case 6:
                    if (var28 == -225348682) {
                        int var74 = (Integer.rotateLeft(-799816556 ^ var26, 13) - 1048735015) * -799816555;
                        id_7027();
                        throw null;
                    }

                    if (var28 == 160893206) {
                        int var69 = (Integer.rotateLeft(1467070749 ^ var26, 13) - -1692202562) * 1467070749;
                        var69 = (int)(-7655249514725053617L ^ var26 ^ -3228936784365189545L);
                        var27 = Integer.reverse(var26 ^ 807917128 ^ 1423916574);
                        var69 = (Integer.rotateRight(644628730 ^ var26, 7) + -1418101375) * 644628731;
                        var27 = Integer.reverse(Integer.reverse(Integer.reverse(var26 ^ 154261803 ^ 1423916574)));
                        var69 = (Integer.rotateLeft(-28216519 ^ var26, 18) + -801467614) * -28216519;
                        var69 = (int)(4387593471906868047L ^ var26 ^ 5150010322357703702L);
                        var28++;
                        continue;
                    }

                    int var68 = Integer.rotateRight(145763074 ^ var26, 4) + 296932473;
                    break;
                case 7:
                    if (var28 == 145697463) {
                        int var10000 = Integer.rotateRight(-1391788254 ^ var26, 8) + -122518439;
                        ThreadLocalRandom var3 = id_7242();
                        var4 = this.id_5897.id_0175();
                        var6 = var3.nextDouble(var4 * id_7243(-2260107540733792660L ^ -2342240252742229343L), var4);
                        var8 = var3.nextDouble(0.0, Double.longBitsToDouble(2830430351453846L ^ 4617086517820310414L));
                        var10 = this.id_1087.id_0175();
                        var12 = var3.nextDouble(0.0, Double.longBitsToDouble(-2376634935816179593L ^ -6981319507606200977L));
                        var14 = var1.field_1352 + Math.cos(var8) * var6;
                        var16 = var1.field_1351
                            + var3.nextDouble(
                                Double.longBitsToDouble(-6770247745919301223L ^ -2158561727491913319L),
                                this.id_7044.id_0175() + Double.longBitsToDouble(4532691155534777859L ^ 9144377173962165763L)
                            );
                        var18 = var1.field_1350 + Math.sin(var8) * var6;
                        var20 = Math.cos(var12) * var10;
                        var22 = var3.nextDouble(
                            -var10 * Double.longBitsToDouble(268813771357651049L ^ 4353578633382690921L),
                            var10 * id_6983(7869169597491064558L ^ 5968801778770884468L)
                        );
                        var24 = id_7244(var12) * var10;
                        this.id_7220
                            .add(
                                new Cls_629(
                                    id_7245(this, var3),
                                    var14,
                                    var16,
                                    var18,
                                    var20,
                                    var22,
                                    var24,
                                    id_7246(
                                        var3,
                                        Float.intBitsToFloat(1340359229 - 279200317),
                                        Float.intBitsToFloat(Integer.rotateLeft(1339219963 ^ 1210507259, 3))
                                    ),
                                    var3.nextFloat(0.0F, id_7228(44127111 - -1091742841)),
                                    id_7247(var3, Float.intBitsToFloat(-1331839801 - -249709369), 1.0F),
                                    var3.nextFloat(0.0F, Float.intBitsToFloat(Integer.reverse(619007265) ^ -998528769)),
                                    var2
                                )
                            );
                        return;
                    }
            }

            int var99 = (Integer.rotateLeft(618278992 ^ var26, 7) + 2060024043) * 618278993;
            var27 = Integer.reverse(var26 ^ 154261803 ^ 1423916574) ^ -761837111 ^ -761837111;
        }
    }

    private Cls_137 id_7248(ThreadLocalRandom var1) {
        Cls_137 var2 = null;
        int var5 = 0;
        int var3 = -1728527881;
        var3 = Integer.rotateLeft(var3 * 1539789603, 10) ^ -355077029;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));

        while (true) {
            var5 = ((var4 ^ var3) - 897402156) * -570291499;
            if (var5 == 382147654) {
                int var10000 = (Integer.rotateRight(1128551127 ^ var3, 11) - 698591044) * 1128551127;
                var4 = -1768222133 * -1691558275 + 897402156 ^ var3 ^ 1972467537 ^ 1972467537;
                var10000 = (Integer.rotateLeft(-1062297671 ^ var3, 11) + 1501755042) * -1062297671;
                var10000 = (int)(152050931097463631L ^ var3 ^ -7027723070052128279L);

                try {
                    var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));
                } catch (IllegalStateException var14) {
                    var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                }

                var5 -= 4;
            } else if (var5 != -1642601541) {
                switch (var5) {
                    case -1442303949:
                        int var140 = (Integer.rotateLeft(-1911128200 ^ var3, 4) + 957812419) * -1911128199;
                        if (!this.id_7202.id_0328()) {
                            var4 = Integer.reverse(Integer.reverse(-1214920915 * -1691558275 + 897402156 ^ var3));
                            var5 += 3;
                        } else {
                            var4 = Integer.reverse(Integer.reverse(-1801874826 * -1691558275 + 897402156 ^ var3));
                            var140 = Integer.rotateLeft(1626457696 ^ var3, 15) + -1046174501;
                            var4 = Integer.reverse(Integer.reverse(1498354713 * -1691558275 + 897402156 ^ var3));
                            var5 += 2;
                        }
                        break;
                    case -1378311742:
                        return var2;
                    case -1214920915:
                        int var138 = (Integer.rotateLeft(1237658901 ^ var3, 12) - -214035258) * 1237658901;
                        var138 = (int)(-8397098771718804657L ^ var3 ^ -351136622475429058L);
                        if (!this.id_6258.id_0328()) {
                            try {
                                var4 = 1408707723 * -1691558275 + 897402156 ^ var3 ^ 592917343 ^ 592917343;
                            } catch (IllegalStateException var18) {
                                var4 = Integer.reverse(Integer.reverse(1408707723 * -1691558275 + 897402156 ^ var3));
                            }

                            var5 -= 4;
                        } else {
                            try {
                                var5 += 3;
                                if ((2450654095545476051L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = 315238838 * -1691558275 + 897402156 ^ var3;
                            } catch (ArithmeticException var17) {
                                var4 = (int)(315238838 * -1691558275 + 897402156 ^ var3 ^ -1691002598095576031L ^ -1691002598095576031L);
                            }

                            var5 += 3;
                        }
                        break;
                    case -1206778338:
                        int var136 = Integer.rotateRight(1927111498 ^ var3, 17) + -315841231;
                        var4 = -1513788036 * -1691558275 + 897402156 ^ var3 ^ 14147638 ^ 14147638;
                        var136 = (Integer.rotateRight(8206719 ^ var3, 3) - 327652764) * 8206719;

                        try {
                            var5 += 5;
                            var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + 1583889158 - 1583889158;
                        } catch (IllegalStateException var13) {
                            var4 = (int)(1217274662 * -1691558275 + 897402156 ^ var3 ^ 6798779150253982390L ^ 6798779150253982390L);
                        }

                        var5 -= 2;
                        break;
                    case -1098019518:
                        int var133 = (Integer.rotateRight(1273910299 ^ var3, 12) + 909758080) * 1273910299;
                        var4 = Integer.reverse(Integer.reverse(700179929 * -1691558275 + 897402156 ^ var3));
                        var133 = (Integer.rotateRight(1965358551 ^ var3, 17) - 869817412) * 1965358551;
                        var4 = (int)(1628993203 * -1691558275 + 897402156 ^ var3 ^ 7140778132451447521L ^ 7140778132451447521L);
                        var133 = (Integer.rotateRight(-1348484233 ^ var3, 8) - 1219906212) * -1348484233;
                        var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));
                        var5++;
                        break;
                    case -957600353:
                        int var131 = (Integer.rotateRight(496621274 ^ var3, 6) + -1711365215) * 496621275;
                        var2 = Cls_137.id_2754;
                        var131 = (int)(-7373761601746941109L ^ var3 ^ -5136084511063236985L);
                        var4 = -1378311742 * -1691558275 + 897402156 ^ var3;
                        var5++;
                        break;
                    case -853363119:
                        int var130 = (Integer.rotateRight(-1860566478 ^ var3, 5) + -1769741495) * -1860566477;
                        var2 = Cls_137.id_2756;

                        try {
                            var5--;
                            if ((-6057971336279559463L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = -1378311742 * -1691558275 + 897402156 ^ var3;
                        } catch (IllegalArgumentException var16) {
                            var4 = (int)(-1378311742 * -1691558275 + 897402156 ^ var3 ^ 6647294535904412722L ^ 6647294535904412722L);
                        }

                        var5--;
                        break;
                    case -750633896:
                        int var125 = (Integer.rotateLeft(-1301141035 ^ var3, 9) - -1607421946) * -1301141035;
                        var125 = (int)(8124643158946802511L ^ var3 ^ -963626171797779376L);
                        if (this.id_7203.id_0328()) {
                            var4 = -853363119 * -1691558275 + 897402156 ^ var3;
                            var125 = Integer.rotateLeft(-489438807 ^ var3, 15) + 2080510642;
                            var125 = (int)(2333268764068735823L ^ var3 ^ 2474872143699635475L);
                        } else {
                            var4 = 1812821178 * -1691558275 + 897402156 ^ var3;
                            var125 = Integer.rotateLeft(94387244 ^ var3, 3) - -1295718257;
                            var4 = 23471903 * -1691558275 + 897402156 ^ var3 ^ -6256554 ^ -6256554;
                            var5--;
                        }
                        break;
                    case -716368776:
                        int var124 = Integer.rotateLeft(-96071348 ^ var3, 18) - 1389999983;
                        if (this.ViewModelModule.id_0328()) {
                            var4 = Integer.reverse(Integer.reverse(288472586 * -1691558275 + 897402156 ^ var3));
                            var5--;
                        } else {
                            try {
                                var5 -= 5;
                                if ((-5611803577125674631L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.reverse(Integer.reverse(-1442303949 * -1691558275 + 897402156 ^ var3));
                            } catch (ArithmeticException var20) {
                                var4 = Integer.reverse(Integer.reverse(-1442303949 * -1691558275 + 897402156 ^ var3));
                            }

                            var5 -= 3;
                        }
                        break;
                    case -565313523:
                        int var122 = Integer.rotateRight(776146439 ^ var3, 8) - -1636019692;
                        var4 = -1242981613 * -1691558275 + 897402156 ^ var3;
                        var122 = (Integer.rotateLeft(-2000143620 ^ var3, 4) - -1801665601) * -2000143619;

                        try {
                            var5++;
                            if ((2051061451518613939L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        } catch (UnsupportedOperationException var10) {
                            var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + -902242231 - -902242231;
                        }

                        var5++;
                        break;
                    case -323419210:
                        int var118 = (Integer.rotateRight(1976200414 ^ var3, 17) - 1205915165) * 1976200415;
                        var4 = (int)(-1446072192 * -1691558275 + 897402156 ^ var3 ^ 6934922849406639344L ^ 6934922849406639344L);
                        var118 = (Integer.rotateLeft(589107125 ^ var3, 7) - 1155696166) * 589107125;
                        var118 = (int)(-2184349688095511729L ^ var3 ^ -4728635460279570802L);
                        var4 = (int)(291504471 * -1691558275 + 897402156 ^ var3 ^ 6184185117912229414L ^ 6184185117912229414L);
                        var118 = Integer.rotateRight(-141235345 ^ var3, 17) - -10083924;
                        var4 = 1217274662 * -1691558275 + 897402156 ^ var3 ^ -1436533393 ^ -1436533393;
                        break;
                    case -182838992:
                        int var116 = (Integer.rotateRight(-506592742 ^ var3, 15) + 1548738657) * -506592741;
                        var116 = (int)(-5485997532208580520L ^ var3 ^ 6480170379927538282L);
                        var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + -1846794173 - -1846794173;
                        break;
                    case 23471903:
                        int var115 = (Integer.rotateRight(34171066 ^ var3, 3) + 1132547521) * 34171067;
                        var2 = Cls_137.id_2752;

                        try {
                            var5 -= 3;
                            if ((4380822078605553443L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (-1378311742 * -1691558275 + 897402156 ^ var3) + 795259236 - 795259236;
                        } catch (NoSuchElementException var19) {
                            var4 = (-1378311742 * -1691558275 + 897402156 ^ var3) + 1881490569 - 1881490569;
                        }

                        var5++;
                        break;
                    case 240572337:
                        int var114 = (Integer.rotateRight(-1357003726 ^ var3, 8) + 955801929) * -1357003725;

                        try {
                            if ((2799881429044548741L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + -654927857 - -654927857;
                        } catch (IllegalArgumentException var9) {
                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        }

                        var5--;
                        break;
                    case 282944899:
                        int var113 = Integer.rotateRight(-573247793 ^ var3, 14) - -517567924;

                        try {
                            var5 -= 3;
                            if ((-5785909221627001549L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (int)(1217274662 * -1691558275 + 897402156 ^ var3 ^ 5253661389772831622L ^ 5253661389772831622L);
                        } catch (NoSuchElementException var15) {
                            var4 = (int)(1217274662 * -1691558275 + 897402156 ^ var3 ^ -6551743925098078774L ^ -6551743925098078774L);
                        }

                        var5 += 5;
                        break;
                    case 288472586:
                        int var111 = Integer.rotateLeft(1238737856 ^ var3, 12) + -180587653;
                        var2 = Cls_137.Cls_739;
                        var4 = 1763703772 * -1691558275 + 897402156 ^ var3 ^ 1423055826 ^ 1423055826;
                        var111 = (Integer.rotateRight(916570523 ^ var3, 9) + -1577840384) * 916570523;
                        var4 = Integer.reverse(Integer.reverse(-1378311742 * -1691558275 + 897402156 ^ var3));
                        break;
                    case 315238838:
                        int var108 = Integer.rotateLeft(-1255333587 ^ var3, 9) - -187391058;
                        var108 = (int)(8619765511360932687L ^ var3 ^ -2067008080503553298L);
                        var2 = Cls_137.id_2754;
                        var4 = (int)(-1378311742 * -1691558275 + 897402156 ^ var3 ^ 2282551026313948952L ^ 2282551026313948952L);
                        var108 = (Integer.rotateRight(-2113327493 ^ var3, 3) + -1015398368) * -2113327493;
                        break;
                    case 566450578:
                        int var104 = Integer.rotateLeft(1283708005 ^ var3, 12) - 1213486966;
                        var104 = (int)(-8200638927420986545L ^ var3 ^ 702705690329264563L);
                        var2 = id_7200[var1.nextInt(id_7200.length)];
                        var4 = -2033029926 * -1691558275 + 897402156 ^ var3;
                        var104 = (Integer.rotateLeft(-462758027 ^ var3, 15) - -1387352474) * -462758027;
                        var104 = (int)(2799111723130612559L ^ var3 ^ 2296979958418497633L);
                        var4 = (-1378311742 * -1691558275 + 897402156 ^ var3) + 901033539 - 901033539;
                        break;
                    case 824475419:
                        int var102 = (Integer.rotateRight(230027326 ^ var3, 4) - -1385843011) * 230027327;
                        var4 = (int)(-798080536 * -1691558275 + 897402156 ^ var3 ^ 1507481045877033777L ^ 1507481045877033777L);
                        var102 = Integer.rotateRight(-1148289725 ^ var3, 10) + -1163998632;
                        var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + -54442679 - -54442679;
                        var5 += 4;
                        break;
                    case 870199905:
                        int var101 = (Integer.rotateRight(-944873222 ^ var3, 11) + 846945665) * -944873221;

                        try {
                            var5 -= 4;
                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        } catch (UnsupportedOperationException var8) {
                            var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));
                        }

                        var5--;
                        break;
                    case 1101833579:
                        int var99 = (Integer.rotateLeft(-849405955 ^ var3, 12) - -488536354) * -849405955;
                        var99 = (int)(1147777715002469199L ^ var3 ^ -8146867577453694454L);

                        try {
                            var5 += 3;
                            var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + 1969612612 - 1969612612;
                        } catch (NoSuchElementException var12) {
                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3 ^ -1672187724 ^ -1672187724;
                        }

                        var5 += 2;
                        break;
                    case 1217274662:
                        int var96 = (Integer.rotateRight(-1162599210 ^ var3, 10) - -1607592667) * -1162599209;
                        if (this.id_7204.id_0328()) {
                            var4 = 566450578 * -1691558275 + 897402156 ^ var3 ^ -2117876330 ^ -2117876330;
                            var96 = (Integer.rotateLeft(-2115278320 ^ var3, 3) + -1075874005) * -2115278319;
                            var5 -= 3;
                        } else {
                            var4 = (int)(-88514808 * -1691558275 + 897402156 ^ var3 ^ -7931125390774962114L ^ -7931125390774962114L);
                            var96 = Integer.rotateRight(1139964779 ^ var3, 11) + 1052414256;
                            var4 = -716368776 * -1691558275 + 897402156 ^ var3 ^ -1317311636 ^ -1317311636;
                            var5 -= 4;
                        }
                        break;
                    case 1344386773:
                        int var93 = (Integer.rotateLeft(-1897059247 ^ var3, 4) + 1393949962) * -1897059247;
                        var93 = (int)(5503260670706379599L ^ var3 ^ -456971213718604434L);
                        var4 = -1784481279 * -1691558275 + 897402156 ^ var3 ^ 976875262 ^ 976875262;
                        var93 = (Integer.rotateRight(526972631 ^ var3, 6) - -770473148) * 526972631;
                        var4 = (1217274662 * -1691558275 + 897402156 ^ var3) + -944139085 - -944139085;
                        break;
                    case 1375030270:
                        int var90 = (Integer.rotateRight(-1425387753 ^ var3, 8) - -1164102908) * -1425387753;
                        var4 = -746970409 * -1691558275 + 897402156 ^ var3;
                        var90 = (Integer.rotateLeft(1185928573 ^ var3, 11) - -1817675426) * 1185928573;
                        var90 = (int)(-8926843370902066353L ^ var3 ^ 860331677287228907L);
                        var4 = (int)(1217274662 * -1691558275 + 897402156 ^ var3 ^ 3063081007883590209L ^ 3063081007883590209L);
                        var5 += 3;
                        break;
                    case 1408707723:
                        int var88 = (Integer.rotateRight(858129503 ^ var3, 9) - 905455292) * 858129503;
                        if (!this.id_1062.id_0328()) {
                            var88 = (int)(1422992091979665574L ^ var3 ^ 790854478875822767L);
                            var4 = (-750633896 * -1691558275 + 897402156 ^ var3) + -1350523863 - -1350523863;
                            var5 += 3;
                        } else {
                            try {
                                var5 += 4;
                                if ((-1336663468798898047L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = 1552606703 * -1691558275 + 897402156 ^ var3;
                            } catch (NoSuchElementException var21) {
                                var4 = 1552606703 * -1691558275 + 897402156 ^ var3 ^ 1046429165 ^ 1046429165;
                            }

                            var5 -= 5;
                        }
                        break;
                    case 1498354713:
                        int var86 = (Integer.rotateRight(487088855 ^ var3, 6) - -2006870204) * 487088855;
                        var2 = Cls_137.id_2753;
                        var4 = Integer.reverse(Integer.reverse(-367037521 * -1691558275 + 897402156 ^ var3));
                        var86 = Integer.rotateRight(-1905096338 ^ var3, 4) - 1144800141;
                        var4 = -1378311742 * -1691558275 + 897402156 ^ var3;
                        var5 -= 4;
                        break;
                    case 1552606703:
                        int var84 = (Integer.rotateRight(-626068706 ^ var3, 14) - 2139951069) * -626068705;
                        var2 = Cls_137.id_2755;
                        var4 = Integer.reverse(Integer.reverse(-347471801 * -1691558275 + 897402156 ^ var3));
                        var84 = (Integer.rotateLeft(-1294886152 ^ var3, 9) + -1413520573) * -1294886151;
                        var4 = Integer.reverse(Integer.reverse(-1378311742 * -1691558275 + 897402156 ^ var3));
                        var5 -= 2;
                        break;
                    case 1805189657:
                        int var83 = (Integer.rotateRight(1194723547 ^ var3, 11) + -1545031232) * 1194723547;

                        try {
                            var5 += 3;
                            if ((-5455838323082836211L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3 ^ 1942123524 ^ 1942123524;
                        } catch (IllegalStateException var11) {
                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3 ^ 874834247 ^ 874834247;
                        }

                        var5 -= 5;
                        break;
                    case 2001007892:
                        int var82 = Integer.rotateRight(-694291858 ^ var3, 13) - 25033357;

                        try {
                            if ((-6013594946116452247L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        } catch (ArithmeticException var6) {
                            var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        }

                        var5 += 5;
                        break;
                    case 2087524686:
                        int var76 = (Integer.rotateLeft(-859050063 ^ var3, 12) + -787503702) * -859050063;
                        var76 = (int)(1042936858932472655L ^ var3 ^ 9108674394816360739L);
                        var4 = (722587812 * -1691558275 + 897402156 ^ var3) + -213805322 - -213805322;
                        var76 = (Integer.rotateLeft(86759153 ^ var3, 3) + -1532189078) * 86759153;
                        var76 = (int)(-4064084370488235185L ^ var3 ^ 930137471511438051L);
                        var76 = (int)(-7545980291354488828L ^ var3 ^ 7547834912438387551L);
                        var4 = Integer.reverse(Integer.reverse(-614801590 * -1691558275 + 897402156 ^ var3));
                        var76 = (int)(-344907813410600791L ^ var3 ^ -5393246934243451972L);
                        var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                        break;
                    default:
                        int var75 = (Integer.rotateRight(640928279 ^ var3, 7) - -1532815356) * 640928279;
                        var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));
                }
            } else {
                int var142 = (Integer.rotateLeft(2081712977 ^ var3, 18) + 181837322) * 2081712977;
                var142 = (int)(-4708859292053869745L ^ var3 ^ 8622285635060289692L);

                try {
                    var5 -= 2;
                    if ((2965681174620741989L ^ var3 | 1L) == 0L) {
                        throw new NoSuchElementException();
                    }

                    var4 = Integer.reverse(Integer.reverse(1217274662 * -1691558275 + 897402156 ^ var3));
                } catch (NoSuchElementException var7) {
                    var4 = 1217274662 * -1691558275 + 897402156 ^ var3;
                }

                var5 -= 3;
            }
        }
    }

    private void id_7230(
        class_2960 var1,
        float var2,
        class_243 var3,
        Matrix4f var4,
        float var5,
        float var6,
        float var7,
        float var8,
        int var9,
        long var10,
        Cls_137 var12,
        float var13
    ) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, var1);
        class_287 var14 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

        for (Cls_629 var16 : this.id_7220) {
            if (var12 == null || var16.id_7249 == var12) {
                float var17 = var16.id_7250() * var13;
                if (!(var17 <= 0.01F)) {
                    double var18 = id_7251(var16.id_4410, var16.id_5695, var2) - var3.field_1352;
                    double var20 = id_7251(var16.id_1885, var16.id_4241, var2) - var3.field_1351;
                    double var22 = id_7251(var16.Cls_277, var16.Cls_750, var2) - var3.field_1350;
                    float var24 = 0.92F + 0.08F * class_3532.method_15374(var16.id_7252 * 0.22F + var16.Cls_358);
                    float var25 = this.id_7206.id_0175() * var16.id_7253 * var24 * 0.5F;
                    int var26 = this.id_0478(var9, var16, var10, var17);
                    id_7231(var14, var4, var18, var20, var22, var5, var6, var7, var8, var25, var16.id_7254, var26);
                }
            }
        }

        class_9801 var27 = var14.method_60794();
        if (var27 != null) {
            class_286.method_43433(var27);
        }
    }

    private int id_0478(int var1, Cls_629 var2, long var3, float var5) {
        int var9 = 318695118;
        var9 = Integer.rotateLeft(var9 * 1919808869, 13) ^ -1944717700;
        var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 15);
        var9 = Integer.rotateLeft(var1 ^ var9, 14);
        int var10 = var9 ^ -1922060100;
        if ((var10 ^ var9) != -1922060100) {
            int var10000 = (-1617865102 ^ var9) + -1328366477;
        }

        int var6 = var1;
        if (this.id_7217.id_0328()) {
            float var7 = (var2.Cls_819 + (float)var3 * Float.intBitsToFloat(1174580630 + -224061418)) % 1.0F;
            var6 = Color.HSBtoRGB(var7, Float.intBitsToFloat(Integer.rotateLeft(1375889794 ^ -580677568, 13)), 1.0F);
        }

        int var11 = var6 >>> Integer.rotateLeft(-1702219266 ^ -1702216194, 25) & (-594157992 ^ -594157913);
        int var8 = class_3532.method_15340(id_5254(var11 * var5), 0, Integer.reverse(-1343648808) ^ 466720522);
        int var15 = var8 << Integer.rotateLeft(-899278374 ^ -897705510, 16) | var6 & (-1039621381 ^ -1023976188);
        if (Cls_834.id_0661() == 0) {
            var15 ^= 65244;
        }

        return var15;
    }

    private static double id_7243(long var0) {
        int var2 = 916530200;
        var2 = Integer.rotateLeft(var2 * 132512729, 23) ^ -1172957588;
        int var3 = var2 ^ -1742104026;
        if ((var3 ^ var2) != -1742104026) {
            int var10000 = (-1366770114 ^ var2) - 1482947850;
        }

        return Double.longBitsToDouble(var0);
    }

    private static void id_7227(ArrayList var0) {
        int var1 = -947861985;
        var1 = Integer.rotateLeft(var1 * 576220057, 11) ^ -250367506;
        int var2 = var1 ^ 323006432;
        if ((var2 ^ var1) != 323006432) {
            int var10000 = (-725587457 ^ var1) + -1299540880;
        }

        var0.clear();
    }

    private static float id_7233(float var0) {
        int var1 = -1307159476;
        var1 = Integer.rotateLeft(var1 * -911336061, 27) ^ -1577497449;
        var1 = Float.floatToIntBits(var0) ^ var1;
        int var2 = var1 ^ -1898393708;
        if ((var2 ^ var1) != -1898393708) {
            int var10000 = (1020173272 ^ var1) + -1490635165;
        }

        return class_3532.method_15362(var0);
    }

    private static Cls_137 id_7245(WorldParticlesModule var0, ThreadLocalRandom var1) {
        int var2 = 1109098140;
        var2 = Integer.rotateLeft(var2 * -1662105431, 24) ^ 1678425634;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 29);
        int var3 = var2 ^ 1246047241;
        if ((var3 ^ var2) != 1246047241) {
            int var10000 = (140399253 ^ var2) + -738981738;
        }

        return var0.id_7248(var1);
    }

    private static String[] id_7239(String var0) {
        int var1 = Cls_098.id_2004(-2003530980);
        int var2 = var1 ^ -2104151095;
        if ((var2 ^ var1) != -2104151095) {
            int var10000 = (Integer.rotateLeft(167885013 ^ var1, 4) - 982712582) * 167885013;
            var10000 = (int)(-3984816058936267953L ^ var1 ^ -3413584369087398729L);
        }

        return var0.split("\u0005\u000f", -1);
    }

    private static String id_7255(String var0, int var1, int var2, int var3) {
        int var6 = Cls_098.id_2004(-519873975);
        var6 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 15);
        var6 = var1 ^ var6;
        int var7 = var6 ^ 326448895;
        if ((var7 ^ var6) != 326448895) {
            int var10000 = (Integer.rotateRight(-227119946 ^ var6, 17) - 1622460741) * -227119945;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1200044261 ^ var2 - var5) + id_7225, 16) ^ id_7224 + var5 * -1631244775);
        }

        return new String(var4);
    }

    private static float id_7247(ThreadLocalRandom var0, float var1, float var2) {
        int var3 = -1464854727;
        var3 = Integer.rotateLeft(var3 * -136371329, 23) ^ 103018407;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 795815525;
        if ((var4 ^ var3) != 795815525) {
            int var10000 = (-2015413924 ^ var3) + -1522795732;
        }

        return var0.nextFloat(var1, var2);
    }

    private static float id_7232(int var0) {
        int var1 = -2080772966;
        var1 = Integer.rotateLeft(var1 * 1973396627, 22) ^ 1031750427;
        var1 = Integer.rotateLeft(var0 ^ var1, 4);
        int var2 = var1 ^ 1064521423;
        if ((var2 ^ var1) != 1064521423) {
            int var10000 = (-1131765163 ^ var1) - 1545778328;
        }

        return Float.intBitsToFloat(var0);
    }

    private static double id_7251(double var0, double var2, float var4) {
        int var5 = 660974478;
        var5 = Integer.rotateLeft(var5 * -2074967947, 6) ^ 1341647860;
        int var6 = var5 ^ -161073846;
        if ((var6 ^ var5) != -161073846) {
            int var10000 = (-788291900 ^ var5) - 2112462726;
        }

        return var0 + (var2 - var0) * var4;
    }

    private static void id_7234(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        int var28 = Cls_098.id_2004(1009823498);
        var28 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var28, 12);
        var28 = (int)Double.doubleToLongBits(var4) ^ var28;
        int var29 = var28 ^ -1476661848;
        if ((var29 ^ var28) != -1476661848) {
            int var10000 = Integer.rotateRight(-1681177950 ^ var28, 6) + -503664423;
        }

        float var22 = var8 * var15 - var9 * var14;
        float var23 = var8 * var14 + var9 * var15;
        float var24 = var23 * var13;
        float var25 = var23 * var12;
        float var26 = var22 * var11 + var25 * var10;
        float var27 = -var22 * var10 + var25 * var11;
        var0.method_22918(var1, (float)var2 + var26, (float)var4 + var24, (float)var6 + var27)
            .method_22913(var16, var17)
            .method_22915(var18, var19, var20, var21);
    }

    private static float id_7246(ThreadLocalRandom var0, float var1, float var2) {
        int var3 = Cls_098.id_2004(782416892);
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 23);
        int var4 = var3 ^ -277576335;
        if ((var4 ^ var3) != -277576335) {
            int var10000 = Integer.rotateLeft(-1042923891 ^ var3, 11) - 2102342222;
            var10000 = (int)(244479366041758543L ^ var3 ^ -2589425637278504168L);
        }

        return var0.nextFloat(var1, var2);
    }

    private static double id_6983(long var0) {
        int var2 = Cls_098.id_2004(34129967);
        var2 = Integer.rotateRight((int)var0 ^ var2, 28);
        int var3 = var2 ^ -508372868;
        if ((var3 ^ var2) != -508372868) {
            int var10000 = (Integer.rotateRight(-474345389 ^ var2, 15) + -1746560696) * -474345389;
        }

        return Double.longBitsToDouble(var0);
    }

    private static double id_7244(double var0) {
        int var2 = Cls_098.id_2004(144241952);
        int var3 = var2 ^ -342636137;
        if ((var3 ^ var2) != -342636137) {
            int var10000 = (Integer.rotateRight(-485802825 ^ var2, 15) - -2101741212) * -485802825;
        }

        return Math.sin(var0);
    }

    private static Cls_349 id_7229(Cls_208 var0) {
        int var1 = 11992221;
        var1 = Integer.rotateLeft(var1 * 981433767, 17) ^ 1236613579;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 88507475;
        if ((var2 ^ var1) != 88507475) {
            int var10000 = (99645646 ^ var1) - 463376954;
        }

        return var0.id_0337();
    }

    private static void id_7235(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        int var22 = 5839066;
        var22 = Integer.rotateLeft(var22 * -1636031265, 10) ^ -1273924729;
        var22 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var22, 16);
        var22 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var22, 27);
        int var23 = var22 ^ 1161504427;
        if ((var23 ^ var22) != 1161504427) {
            int var10000 = (1164066417 ^ var22) - 451774790;
        }

        id_7234(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
    }

    private static ThreadLocalRandom id_7242() {
        int var0 = -1470614192;
        var0 = Integer.rotateLeft(var0 * 1983697375, 3) ^ 2046337023;
        int var1 = var0 ^ 1375469669;
        if ((var1 ^ var0) != 1375469669) {
            int var10000 = (-106678987 ^ var0) - 507251819;
        }

        return ThreadLocalRandom.current();
    }

    private static void id_7236(
        class_287 var0,
        Matrix4f var1,
        double var2,
        double var4,
        double var6,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        float var17,
        float var18,
        float var19,
        float var20,
        float var21
    ) {
        int var22 = Cls_098.id_2004(1774223300);
        var22 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var22, 19);
        var22 = Integer.rotateRight((int)Double.doubleToLongBits(var2) ^ var22, 18);
        int var23 = var22 ^ -724984981;
        if ((var23 ^ var22) != -724984981) {
            int var10000 = Integer.rotateRight(-1123425105 ^ var22, 10) - -393195412;
        }

        id_7234(var0, var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
    }
}
