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
import java.util.NoSuchElementException;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Wings", category = ModuleCategory.Cls_213, desc = "Translucent wings behind your back")
public class WingsModule extends ModuleBase {
    private static WingsModule id_3727;
    private static final float id_3728 = 8.0F;
    private static final int id_3729 = 220;
    private static Cls_607[] id_3730 = new Cls_607[] {
        new Cls_607(0.08F, 0.10F, 0.88F),
        new Cls_607(0.28F, 0.34F, 0.78F),
        new Cls_607(0.56F, 0.82F, 0.62F),
        new Cls_607(0.86F, 0.30F, 0.52F),
        new Cls_607(1.14F, 0.46F, 0.40F),
        new Cls_607(1.24F, 0.04F, 0.30F),
        new Cls_607(1.02F, -0.18F, 0.28F),
        new Cls_607(1.18F, -0.64F, 0.22F),
        new Cls_607(0.86F, -0.46F, 0.20F),
        new Cls_607(0.80F, -0.98F, 0.14F),
        new Cls_607(0.54F, -0.74F, 0.16F),
        new Cls_607(0.30F, -1.16F, 0.12F),
        new Cls_607(0.10F, -0.54F, 0.18F),
    };
    public final Cls_019 id_3731 = new Cls_019(this, "Show To");
    public final Cls_658 id_3732 = new Cls_658(this.id_3731, "Self").id_0577();
    public final Cls_658 id_3733 = new Cls_658(this.id_3731, "Friends").id_0577();
    public final Cls_658 id_1486 = new Cls_658(this.id_3731, "Others");
    private final Cls_366 id_3734 = new Cls_366(this, "Size")
        .id_0154(Float.intBitsToFloat(Integer.rotateLeft(1217181329 ^ 1217185809, 15)))
        .id_0155(Float.intBitsToFloat(Integer.rotateLeft(-764358733 ^ 1971672618, 3)))
        .id_0156(Float.intBitsToFloat(1281908899 - 253465558))
        .id_0157(1.0F);
    private final Cls_214 id_3735 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_3736 = new Cls_208(this, "Color 1", this::id_3737)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.rotateLeft(1393433740 ^ 1393175420, 12)),
                Float.intBitsToFloat(102582754 - -1009432094),
                Float.intBitsToFloat(Integer.rotateLeft(-1066243800 ^ -503748312, 1)),
                Float.intBitsToFloat(-517845017 + 1650241561)
            )
        );
    private final Cls_208 id_3738 = new Cls_208(this, "Color 2", this::id_3739)
        .id_0303(
            new Cls_349(
                Float.intBitsToFloat(Integer.reverse(-258358929) ^ -1261725425),
                Float.intBitsToFloat(Integer.reverse(830364438) ^ 734822028),
                Float.intBitsToFloat(1481143981 + -348747437),
                Float.intBitsToFloat(824251095 ^ 1918767831)
            )
        );
    private float id_3740;
    private boolean Cls_215;
    private final Cls_255<Cls_657> id_1979 = this::Cls_157;
    private static final int id_3741 = -2119119841;
    private static final int id_3742 = 293139449;
    private static final int id_3743 = -522717554;
    private static final int id_3744 = -1960931351;
    private static final int u5aolzb526 = -188864139;
    private static final int sfi6l8te6wcf = 2054956950;

    public WingsModule() {
        id_3727 = this;
    }



    @Override
    public void nc() {
        int var3 = 0;
        int var1 = 1019857120;
        var1 = Integer.rotateLeft(var1 * 2057276539, 4) ^ 1722938166;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = (int)((var1 ^ -772063554 ^ 1034672722) + 1034672722 ^ -3363113324081747492L ^ -3363113324081747492L);

        while (true) {
            var3 = var2 - 1034672722 ^ 1034672722 ^ var1;
            switch (var3 & 7) {
                case 2:
                    if (var3 == -879890958) {
                        int var64 = (Integer.rotateRight(1075913339 ^ var1, 11) + -933180384) * 1075913339;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -772063554 ^ 1034672722) + 1034672722));
                        var64 = Integer.rotateLeft(-1359566112 ^ var1, 8) + 876367963;
                        var3 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == 937099675) {
                        int var61 = Integer.rotateRight(1849635503 ^ var1, 16) - 1577370220;
                        var2 = (var1 ^ 1003750812 ^ 1034672722) + 1034672722 ^ 1357332733 ^ 1357332733;
                        var61 = Integer.rotateLeft(1172082916 ^ var1, 11) - 2048076503;

                        try {
                            var3--;
                            if ((3042997319527858313L ^ var1 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -1235739228 - -1235739228;
                        } catch (IllegalArgumentException var4) {
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + 1735103645 - 1735103645;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var3 == 1579224644) {
                        int var58 = Integer.rotateRight(600610375 ^ var1, 7) - 1512296916;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 46927524 ^ 1034672722) + 1034672722));
                        var58 = Integer.rotateLeft(1634707789 ^ var1, 15) - -790421618;
                        var58 = (int)(-6639142097388246193L ^ var1 ^ -896072177387246997L);

                        try {
                            var3 += 3;
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 ^ 1791778500 ^ 1791778500;
                        } catch (IllegalArgumentException var6) {
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722;
                        }
                        continue;
                    }

                    if (var3 == 971288652) {
                        int var56 = Integer.rotateRight(-2098287954 ^ var1, 3) - -549172659;
                        var56 = (int)(1763140996998161926L ^ var1 ^ 2574531431123098942L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -772063554 ^ 1034672722) + 1034672722));
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -662139468) {
                        int var52 = (Integer.rotateLeft(-1847316299 ^ var1, 5) - -1358985946) * -1847316299;
                        var52 = (int)(6005161460766141263L ^ var1 ^ -4584520272203674756L);
                        var2 = (var1 ^ -987986988 ^ 1034672722) + 1034672722 + -898249636 - -898249636;
                        var52 = (Integer.rotateLeft(-114246247 ^ var1, 18) + 826578114) * -114246247;
                        var52 = (int)(4288011390973963087L ^ var1 ^ -2722281826285921579L);
                        var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -1555275071 - -1555275071;
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -47218652) {
                        int var51 = (Integer.rotateRight(-43513414 ^ var1, 18) + -1275671359) * -43513413;

                        try {
                            var3 += 2;
                            var2 = (int)((var1 ^ -772063554 ^ 1034672722) + 1034672722 ^ -2080025289143935585L ^ -2080025289143935585L);
                        } catch (ArithmeticException var5) {
                            var2 = (int)((var1 ^ -772063554 ^ 1034672722) + 1034672722 ^ 8484088488282395611L ^ 8484088488282395611L);
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == -1341995675) {
                        int var50 = Integer.rotateRight(-2033990609 ^ var1, 3) - 1444045036;

                        try {
                            if ((9187851701771902379L ^ var1 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -202840655 - -202840655;
                        } catch (ArithmeticException var7) {
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -330546496 - -330546496;
                        }
                        continue;
                    }

                    if (var3 == -23465003) {
                        int var48 = Integer.rotateLeft(271516457 ^ var1, 5) + -99679950;
                        var48 = (int)(-3270267452321895601L ^ var1 ^ -6388211922965624598L);

                        try {
                            var3 += 2;
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722;
                        } catch (IllegalArgumentException var8) {
                            var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 ^ -546663916 ^ -546663916;
                        }

                        var3 -= 4;
                        continue;
                    }

                    if (var3 == 1846797765) {
                        int var45 = (Integer.rotateLeft(-1326172143 ^ var1, 9) + 1911581002) * -1326172143;
                        var45 = (int)(8234434085084523343L ^ var1 ^ -3375303772254680740L);
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -772063554 ^ 1034672722) + 1034672722));
                        var45 = Integer.rotateLeft(1242497440 ^ var1, 12) + -64040549;
                        var3--;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 1698722142) {
                        int var42 = Integer.rotateRight(146614923 ^ var1, 4) + 323339792;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ -205564684 ^ 1034672722) + 1034672722));
                        var42 = (Integer.rotateRight(-192494189 ^ var1, 17) + -1599108088) * -192494189;
                        var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -46069319 - -46069319;
                        var42 = Integer.rotateRight(-1875040061 ^ var1, 5) + 2076544728;
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == -772063554) {
                        int var39 = (Integer.rotateLeft(-1625573539 ^ var1, 6) - 1220072318) * -1625573539;
                        var39 = (int)(6748953417367219023L ^ var1 ^ -3481138363497900413L);
                        if (!Cls_834.id_0021()) {
                            var39 = (int)(3456615419442366664L ^ var1 ^ 5161475590401290785L);
                            var2 = (var1 ^ 411229703 ^ 1034672722) + 1034672722 + -61836795 - -61836795;
                        } else {
                            var2 = (var1 ^ 393234951 ^ 1034672722) + 1034672722 ^ -129073091 ^ -129073091;
                            var3++;
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 393234951) {
                        int var38 = Integer.rotateRight(-189193854 ^ var1, 17) + -1496797703;
                        this.Cls_215 = false;
                        super.nc();
                        return;
                    }

                    if (var3 == 411229703) {
                        int var34 = (Integer.rotateLeft(362163865 ^ var1, 5) + -1584577598) * 362163865;
                        var34 = (int)(-2944086813862204593L ^ var1 ^ -272323628996492392L);
                        id_3745();
                        var34 = (int)(-5868554141299632756L ^ var1 ^ -7547151356927217460L);
                        var2 = (var1 ^ 834592658 ^ 1034672722) + 1034672722 + 460647826 - 460647826;
                        var34 = (int)(6173733611675337881L ^ var1 ^ -471234004392802678L);
                        var2 = (var1 ^ 393234951 ^ 1034672722) + 1034672722 ^ 719721600 ^ 719721600;
                        var3--;
                        continue;
                    }

                    if (var3 == -1716699329) {
                        int var10000 = Integer.rotateRight(673442178 ^ var1, 8) + -524884487;
                        var2 = (int)((var1 ^ 15818935 ^ 1034672722) + 1034672722 ^ -2541900997122725064L ^ -2541900997122725064L);
                        var10000 = Integer.rotateLeft(1466784329 ^ var1, 13) + -1701081582;
                        var10000 = (int)(-7647124862530163889L ^ var1 ^ 1556137819715962478L);
                        var2 = (var1 ^ 965060208 ^ 1034672722) + 1034672722;
                        var10000 = Integer.rotateRight(-1727119574 ^ var1, 6) + -1927854767;
                        var2 = (var1 ^ -772063554 ^ 1034672722) + 1034672722 + -339741362 - -339741362;
                        var3++;
                        continue;
                    }
            }

            int var63 = Integer.rotateLeft(182767688 ^ var1, 4) + 1444075507;
            var2 = Integer.reverse(Integer.reverse((var1 ^ -772063554 ^ 1034672722) + 1034672722));
        }
    }

    private static int ElytraMotionModule(int var0) {
        int var1 = -773907402;
        var1 = Integer.rotateLeft(var1 * -1970220751, 7) ^ -1525723820;
        var1 = Integer.rotateLeft(var0 ^ var1, 13);
        int var2 = var1 ^ 445388404;
        if ((var2 ^ var1) != 445388404) {
            int var10000 = (-883750334 ^ var1) + -712516942;
        }

        return var0 >> -678523067 - -678523075 & 230226473 + -230226218;
    }

    private float id_3072(class_1657 var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        int var7 = 0;
        int var5 = 1349330174;
        var5 = Integer.rotateLeft(var5 * -406467891, 20) ^ 1976581542;
        var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 6);
        var5 = Float.floatToIntBits(var2) ^ var5;
        int var6 = var5 - 1350837886 ^ 1859473833 ^ 1859473833;

        while (true) {
            var7 = var5 - var6;
            switch (var7 & 15) {
                case 0:
                    if (var7 == -457343952) {
                        int var114 = (Integer.rotateRight(772282302 ^ var5, 8) - -1755807939) * 772282303;

                        try {
                            var7 -= 2;
                            var6 = var5 - 1350837886 + 514037929 - 514037929;
                        } catch (UnsupportedOperationException var13) {
                            var6 = var5 - 1350837886 + 890962416 - 890962416;
                        }
                        continue;
                    }

                    if (var7 == 609982848) {
                        return var4;
                    }

                    if (var7 == -1537069696) {
                        int var112 = (Integer.rotateRight(2128503967 ^ var5, 18) - 1632358012) * 2128503967;
                        this.id_3740 = var3;
                        this.Cls_215 = true;
                        var4 = this.id_3740;
                        var6 = (int)(var5 - -1691884811 ^ 6283936488205300934L ^ 6283936488205300934L);
                        var112 = (Integer.rotateRight(1331164182 ^ var5, 12) - -1610338843) * 1331164183;
                        var6 = (int)(var5 - 609982848 ^ 7209113133269373970L ^ 7209113133269373970L);
                        var7 -= 3;
                        continue;
                    }
                    break;
                case 1:
                    if (var7 == -245513695) {
                        int var108 = Integer.rotateRight(811644674 ^ var5, 9) + -535574407;
                        var6 = (int)(var5 - -613170766 ^ 3509220658748307747L ^ 3509220658748307747L);
                        var108 = (Integer.rotateLeft(2110061436 ^ var5, 18) - 1060639551) * 2110061437;
                        var6 = (int)(var5 - 1350837886 ^ -9218927889188951024L ^ -9218927889188951024L);
                        var108 = Integer.rotateLeft(-89708116 ^ var5, 18) - 1587260175;
                        continue;
                    }

                    if (var7 == -665085599) {
                        int var106 = Integer.rotateLeft(-845338880 ^ var5, 12) + -362457029;
                        var3 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
                        if (var1 != mc.field_1724) {
                            var6 = Integer.reverse(Integer.reverse(var5 - -1126712033));
                            var106 = (Integer.rotateRight(-2073788262 ^ var5, 3) + 210317793) * -2073788261;
                            var6 = Integer.reverse(Integer.reverse(var5 - -1836451077));
                            var7 += 5;
                        } else {
                            var6 = var5 - 2111940005;
                            var7 -= 5;
                        }
                        continue;
                    }

                    int var105 = (Integer.rotateLeft(522024980 ^ var5, 6) - -923850329) * 522024981;
                    break;
                case 2:
                    if (var7 == 610111154) {
                        int var101 = (Integer.rotateLeft(-579823684 ^ var5, 14) - -721420545) * -579823683;
                        var6 = var5 - 439069782 + 470911936 - 470911936;
                        var101 = (Integer.rotateLeft(-1601576675 ^ var5, 7) - 1963975102) * -1601576675;
                        var101 = (int)(7078338238868679503L ^ var5 ^ 7147356757096491431L);
                        var6 = var5 - -142566409 ^ 713582008 ^ 713582008;
                        var101 = (Integer.rotateRight(1743813683 ^ var5, 15) + -1703106200) * 1743813683;
                        var6 = var5 - 1350837886;
                        var7 -= 5;
                        continue;
                    }

                    if (var7 == 1307916962) {
                        int var99 = (Integer.rotateRight(-839196938 ^ var5, 12) - -172056827) * -839196937;
                        var6 = var5 - -172141163 + 1437418056 - 1437418056;
                        var99 = Integer.rotateLeft(1316635268 ^ var5, 12) - -2060735177;
                        var6 = var5 - 1350837886 ^ 2057636577 ^ 2057636577;
                        var7 -= 2;
                        continue;
                    }

                    int var98 = (Integer.rotateLeft(-822665292 ^ var5, 12) - 340424199) * -822665291;
                    break;
                case 4:
                    if (var7 == -1236080572) {
                        int var94 = (Integer.rotateLeft(-482354951 ^ var5, 15) + -1994857118) * -482354951;
                        var94 = (int)(2417719159821757263L ^ var5 ^ 1222871447290638027L);
                        var6 = var5 - -1523161144;
                        var94 = (Integer.rotateLeft(-1614288455 ^ var5, 6) + 1569909922) * -1614288455;
                        var94 = (int)(6734367450731965263L ^ var5 ^ 8248486865988556603L);

                        try {
                            if ((-7121019718793644455L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = var5 - 1350837886 + 2011257705 - 2011257705;
                        } catch (ArithmeticException var11) {
                            var6 = var5 - 1350837886 + -1427466695 - -1427466695;
                        }

                        var7 += 2;
                        continue;
                    }

                    if (var7 == 1359688420) {
                        int var93 = (Integer.rotateRight(-1973797154 ^ var5, 4) - -984925155) * -1973797153;

                        try {
                            var6 = var5 - 1350837886;
                        } catch (IllegalStateException var8) {
                            var6 = Integer.reverse(Integer.reverse(var5 - 1350837886));
                        }
                        continue;
                    }

                    int var91 = Integer.rotateLeft(1753181857 ^ var5, 16) + -1412692806;
                    var91 = (int)(-6139038940120421553L ^ var5 ^ 8955552007485716554L);
                    break;
                case 5:
                    if (var7 == 2111940005) {
                        int var90 = (Integer.rotateRight(-834716902 ^ var5, 12) + -33175711) * -834716901;
                        if (!this.Cls_215) {
                            try {
                                var7 += 2;
                                if ((-3116791554687167891L ^ var5 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var6 = var5 - -1537069696 ^ -257931838 ^ -257931838;
                            } catch (NoSuchElementException var18) {
                                var6 = (int)(var5 - -1537069696 ^ 4424100272417216721L ^ 4424100272417216721L);
                            }

                            var7 -= 4;
                        } else {
                            try {
                                var7--;
                                var6 = var5 - 670391480 + 1652929505 - 1652929505;
                            } catch (IllegalArgumentException var17) {
                                var6 = var5 - 670391480 + 1946047618 - 1946047618;
                            }

                            var7--;
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var7 == -750523210) {
                        int var86 = Integer.rotateLeft(-812264091 ^ var5, 12) - 662861430;
                        var86 = (int)(947861865140382543L ^ var5 ^ 846820878405187487L);
                        var6 = var5 - 795289524 ^ -2117442386 ^ -2117442386;
                        var86 = Integer.rotateLeft(1233117516 ^ var5, 12) - -354818193;
                        var86 = (int)(7432940683701456443L ^ var5 ^ -4240264849175518305L);
                        var6 = Integer.reverse(Integer.reverse(var5 - 1350837886));
                        var7 += 4;
                        continue;
                    }
                    break;
                case 8:
                    if (var7 == -309775080) {
                        int var81 = Integer.rotateLeft(868702053 ^ var5, 9) - 1233204342;
                        var81 = (int)(-1047657181273068721L ^ var5 ^ 1135051254556806970L);
                        var6 = Integer.reverse(Integer.reverse(var5 - -1102986334));
                        var81 = Integer.rotateLeft(1112485293 ^ var5, 11) - 200550190;
                        var81 = (int)(-9152014212580185265L ^ var5 ^ -409683417631249366L);
                        var6 = Integer.reverse(Integer.reverse(var5 - 1350837886));
                        var81 = (Integer.rotateRight(-278757705 ^ var5, 16) - 21690212) * -278757705;
                        var7 -= 3;
                        continue;
                    }

                    if (var7 == 670391480) {
                        int var80 = (Integer.rotateRight(-158676494 ^ var5, 17) + -550759543) * -158676493;
                        if (var1.field_6012 < 2) {
                            try {
                                var7 -= 5;
                                if ((-5850901598430642173L ^ var5 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var6 = var5 - -1537069696 ^ 34640278 ^ 34640278;
                            } catch (NoSuchElementException var16) {
                                var6 = var5 - -1537069696;
                            }
                        } else {
                            try {
                                if ((5708805008551681437L ^ var5 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var6 = var5 - 376356765 + -1467740199 - -1467740199;
                            } catch (UnsupportedOperationException var15) {
                                var6 = var5 - 376356765 + 955869775 - 955869775;
                            }
                        }
                        continue;
                    }

                    int var79 = (Integer.rotateRight(-902360161 ^ var5, 12) - -2130116740) * -902360161;
                    break;
                case 11:
                    if (var7 == -1836451077) {
                        int var77 = Integer.rotateLeft(-197083703 ^ var5, 17) + -1741383022;
                        var77 = (int)(3959248961773300559L ^ var5 ^ -2695260228521705419L);
                        var4 = var3;

                        try {
                            var7--;
                            var6 = var5 - 609982848 + -2057305139 - -2057305139;
                        } catch (IllegalArgumentException var19) {
                            var6 = var5 - 609982848 + 1691878815 - 1691878815;
                        }

                        var7 -= 4;
                        continue;
                    }

                    if (var7 == -1867584709) {
                        int var74 = (Integer.rotateLeft(1598603069 ^ var5, 14) - -1909667938) * 1598603069;
                        var74 = (int)(-7063314373211264177L ^ var5 ^ -2346231257400568283L);
                        var6 = var5 - -53228356 ^ 916021099 ^ 916021099;
                        var74 = (Integer.rotateRight(1365140126 ^ var5, 13) - -557084579) * 1365140127;

                        try {
                            var7--;
                            if ((5432150538833508909L ^ var5 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var6 = (int)(var5 - 1350837886 ^ -9159446651644126577L ^ -9159446651644126577L);
                        } catch (NoSuchElementException var12) {
                            var6 = var5 - 1350837886 ^ 1532640466 ^ 1532640466;
                        }
                        continue;
                    }

                    int var67 = Integer.rotateLeft(-1485473951 ^ var5, 7) + 1268192250;
                    var67 = (int)(7334069508024625999L ^ var5 ^ 5748989072797951582L);
                    if (var7 == 1381082379) {
                        var67 = Integer.rotateLeft(897056397 ^ var5, 9) - 2112189006;
                        var67 = (int)(-592979058416620721L ^ var5 ^ 6633946399576179291L);
                        var6 = Integer.reverse(Integer.reverse(var5 - 1725168767));
                        var67 = Integer.rotateRight(-860617622 ^ var5, 12) + -836098031;
                        var6 = (int)(var5 - 1350837886 ^ -4518199006869524334L ^ -4518199006869524334L);
                        var67 = Integer.rotateLeft(-851909527 ^ var5, 12) + -566147086;
                        var67 = (int)(1119789182660963151L ^ var5 ^ 7626990117411467973L);
                        continue;
                    }
                    break;
                case 13:
                    if (var7 == -368615283) {
                        int var65 = Integer.rotateLeft(-17583292 ^ var5, 18) - -471837577;
                        var6 = (int)(var5 - -1605552428 ^ 7722406928474506638L ^ 7722406928474506638L);
                        var65 = (Integer.rotateRight(906427702 ^ var5, 9) - -1892267835) * 906427703;

                        try {
                            if ((7930227642462939935L ^ var5 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var6 = var5 - 1350837886 + -32174085 - -32174085;
                        } catch (UnsupportedOperationException var10) {
                            var6 = var5 - 1350837886;
                        }
                        continue;
                    }

                    if (var7 == 376356765) {
                        int var63 = Integer.rotateLeft(1405767501 ^ var5, 13) - 702364046;
                        var63 = (int)(-7964368069183870129L ^ var5 ^ 4580304969495252768L);
                        this.id_3740 = id_3746(this.id_3740, var3, Float.intBitsToFloat(-1029954847 + 2126765343));
                        var4 = this.id_3740;

                        try {
                            var7++;
                            if ((-5516317625597953497L ^ var5 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var6 = var5 - 609982848 + 699910851 - 699910851;
                        } catch (IllegalStateException var14) {
                            var6 = var5 - 609982848 + 841290628 - 841290628;
                        }

                        var7 -= 2;
                        continue;
                    }

                    int var62 = (Integer.rotateRight(-1519984937 ^ var5, 7) - 198351684) * -1519984937;
                    break;
                case 14:
                    if (var7 == -137112386) {
                        int var60 = (Integer.rotateRight(980501522 ^ var5, 10) + 404020585) * 980501523;
                        var6 = var5 - 16811161 + -1473420327 - -1473420327;
                        var60 = Integer.rotateRight(1749003563 ^ var5, 16) + -1542219920;

                        try {
                            if ((973325784129234543L ^ var5 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var6 = (int)(var5 - 1350837886 ^ -4986367051701268587L ^ -4986367051701268587L);
                        } catch (ArithmeticException var9) {
                            var6 = var5 - 1350837886 ^ -999230050 ^ -999230050;
                        }
                        continue;
                    }

                    if (var7 == 1350837886) {
                        int var58 = Integer.rotateRight(1893797679 ^ var5, 17) - -1348569620;
                        var3 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
                        if (var1 == mc.field_1724) {
                            var6 = var5 - -1859782808;
                            var58 = (Integer.rotateLeft(-727513196 ^ var5, 13) - -1004828121) * -727513195;
                            var6 = Integer.reverse(Integer.reverse(var5 - 2111940005));
                            var7++;
                        } else {
                            var6 = var5 - -1836451077 ^ 59189257 ^ 59189257;
                        }
                        continue;
                    }
                    break;
                case 15:
                    if (var7 == 51676239) {
                        int var10000 = (Integer.rotateRight(-114427173 ^ var5, 18) + 820969408) * -114427173;
                        var6 = (int)(var5 - 844314785 ^ -1757609994437241229L ^ -1757609994437241229L);
                        var10000 = (Integer.rotateLeft(-57963080 ^ var5, 18) + -1723611005) * -57963079;
                        var6 = Integer.reverse(Integer.reverse(var5 - 1466043373));
                        var10000 = Integer.rotateRight(1811457926 ^ var5, 16) - 393865333;
                        var6 = var5 - 1350837886 + -1592847529 - -1592847529;
                        continue;
                    }
            }

            int var111 = Integer.rotateLeft(784218916 ^ var5, 8) - -1385772905;
            var6 = var5 - 1350837886;
        }
    }

    private static int M3DCubeModule(int var0, int var1, int var2) {
        int var3 = id_3747.id_3748(1356091376);
        var3 = Integer.rotateRight(var2 ^ var3, 19);
        int var4 = var3 ^ -1981571562;
        if ((var4 ^ var3) != -1981571562) {
            int var10000 = Integer.rotateRight(-650653210 ^ var3, 14) - 1377831445;
        }

        return class_3532.method_15340(var0, var1, var2);
    }

    private int id_3749(int var1) {
        int var2 = -347371376;
        var2 = Integer.rotateLeft(var2 * -541555071, 7) ^ 319650824;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = var1 ^ var2;
        int var3 = var2 ^ -876491568;
        if ((var3 ^ var2) != -876491568) {
            int var10000 = (545932352 ^ var2) - 1408958926;
        }

        return id_3750(
            id_0549(
                Cls_349.id_1261(var1),
                new Cls_349(
                    Float.intBitsToFloat(157453764 ^ 1243450820),
                    Float.intBitsToFloat(Integer.reverse(-563010076) ^ 1692110459),
                    id_3751(496138359 + 636258185),
                    Float.intBitsToFloat(Integer.reverse(1863201518) ^ 875786486)
                ),
                Float.intBitsToFloat(-891220378 + 1949023847)
            )
        );
    }

    private static Cls_349 KillEffectsModule(Cls_349 var0, Cls_349 var1, float var2) {
        int var3 = -849634198;
        var3 = Integer.rotateLeft(var3 * -624446511, 7) ^ -308685109;
        int var4 = var3 ^ -748247525;
        if ((var4 ^ var3) != -748247525) {
            int var10000 = (507329137 ^ var3) + 1276944387;
        }

        return var0.id_0248(var1, var2);
    }

    private static int id_3752(int var0, int var1) {
        int var2 = -142953508;
        var2 = Integer.rotateLeft(var2 * 1798636811, 4) ^ -12909053;
        var2 = Integer.rotateLeft(var1 ^ var2, 16);
        int var3 = var2 ^ 838713535;
        if ((var3 ^ var2) != 838713535) {
            int var10000 = (-964201629 ^ var2) - 1241966944;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private boolean id_3753(class_1657 var1) {
        int var2 = id_3747.id_3748(682094516);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ 1463080019;
        if ((var3 ^ var2) != 1463080019) {
            int var10000 = Integer.rotateRight(2140355559 ^ var2, 18) - 1999757364;
        }

        return var1.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
    }

    private static int id_1430(int var0) {
        int var1 = -1762978939;
        var1 = Integer.rotateLeft(var1 * -1606872469, 15) ^ -63952583;
        int var2 = var1 ^ -453522969;
        if ((var2 ^ var1) != -453522969) {
            int var10000 = (1914493538 ^ var1) + -1078287957;
        }

        return Integer.reverse(var0);
    }

    private static String id_2118(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -568323074;
            var6 = Integer.rotateLeft(var6 * 1139281175, 12) ^ 296045454;
            var6 = var2 ^ var6;
            int var7 = var6 ^ 1122201526;
            if ((var7 ^ var6) != 1122201526) {
                int var10000 = (-1664910264 ^ var6) + -961800507;
            }

            if ((343 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1163658776) + var2 ^ var5 * -1210864513) ^ id_3741) + id_3742);
        }

        return new String(var4);
    }

    private void id_2112(class_4587 var1, float var2, float var3, int var4, int var5) {
        Matrix4f var6 = var1.method_23760().method_23761();
        class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27379, class_290.field_1576);

        for (int var8 = 0; var8 < id_3730.length; var8++) {
            Cls_607 var9 = id_3730[var8];
            Cls_607 var10 = id_3730[(var8 + 1) % id_3730.length];
            this.HatModule(var7, var6, 0.0F, 0.0F, 0.0F, var4);
            this.HatModule(var7, var6, var2 * var9.id_3754 * var3, var9.id_3755 * var3, 0.0F, this.id_3756(var5, var9.Cls_035));
            this.HatModule(var7, var6, var2 * var10.id_3754 * var3, var10.id_3755 * var3, 0.0F, this.id_3756(var5, var10.Cls_035));
        }

        class_9801 var11 = var7.method_60794();
        if (var11 != null) {
            class_286.method_43433(var11);
        }
    }

    private boolean id_3739() {
        int var1 = -330665817;
        var1 = Integer.rotateLeft(var1 * -1360922139, 25) ^ -559035322;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 344841340;
        if ((var2 ^ var1) != 344841340) {
            int var10000 = (-121131813 ^ var1) + -295352290;
        }

        return this.id_3735.id_0179();
    }

    private void id_3757(class_4587 var1, class_1657 var2, float var3, class_243 var4) {
        double var5 = class_3532.method_16436(var3, var2.field_6014, var2.method_23317()) - var4.field_1352;
        double var7 = class_3532.method_16436(var3, var2.field_6036, var2.method_23318()) - var4.field_1351;
        double var9 = class_3532.method_16436(var3, var2.field_5969, var2.method_23321()) - var4.field_1350;
        float var11 = this.id_3072(var2, var3);
        float var12 = class_3532.method_15363(var2.field_42108.method_48570(var3), 0.0F, 1.0F);
        Cls_738 var13 = this.id_3758(var2, var3);
        if (var13 != null) {
            float var14 = (float)Math.sin((var2.field_6012 + var3) * var13.id_3759) * var13.id_3760;
            float var15 = (8.0F + var14 + var12 * var13.id_0262) * var13.id_3761;
            float var16 = this.id_3734.id_1840() * var13.id_3762;
            int var17 = this.id_3763();
            int var18 = this.id_3764(var17);
            int var19 = this.id_3749(var17);
            int var20 = var17;
            var1.method_22903();
            var1.method_22904(var5, var7, var9);
            var1.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var11));
            if (var13.id_1580 != 0.0F || var13.id_3765 != 0.0F) {
                var1.method_46416(0.0F, var13.id_1580, var13.id_3765);
            }

            if (var13.id_3766 != 0.0F) {
                var1.method_22907(class_7833.field_40714.rotationDegrees(var13.id_3766));
            }

            if (var13.id_3767 != 0.0F) {
                var1.method_22907(class_7833.field_40718.rotationDegrees(var13.id_3767));
            }

            var1.method_46416(0.0F, var13.id_3768, var13.id_1975);
            var1.method_22905(var16, var16, var16);
            this.id_3769(var1, -1.0F, var15, var17, var18, var19, var20, var13);
            this.id_3769(var1, 1.0F, var15, var17, var18, var19, var20, var13);
            var1.method_22909();
        }
    }

    private static float id_3770(int var0) {
        int var1 = 990826697;
        var1 = Integer.rotateLeft(var1 * 681964165, 28) ^ 456450179;
        var1 = Integer.rotateLeft(var0 ^ var1, 21);
        int var2 = var1 ^ -240601801;
        if ((var2 ^ var1) != -240601801) {
            int var10000 = (-895064578 ^ var1) + 601710337;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_1669(class_1657 var0) {
        int var1 = 367063031;
        var1 = Integer.rotateLeft(var1 * -838421317, 18) ^ 141510428;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 449891124;
        if ((var2 ^ var1) != 449891124) {
            int var10000 = (254813379 ^ var1) + 910918504;
        }

        return var0.method_6128();
    }

    private void HatModule(class_287 var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
        int var7 = -815214271;
        var7 = Integer.rotateLeft(var7 * -605876855, 24) ^ -704826267;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 27);
        var7 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var7;
        int var8 = var7 ^ 1448634780;
        if ((var8 ^ var7) != 1448634780) {
            int var10000 = (-1724860195 ^ var7) - -768343321;
        }

        id_3771(var1, var2, var3, var4, var5)
            .method_22915(
                NoServerPackModule(var6) / Float.intBitsToFloat(Integer.reverse(585891652) ^ 1635833668),
                ElytraMotionModule(var6) / Float.intBitsToFloat(1358747662 + -226351118),
                id_3667(var6) / Float.intBitsToFloat(2109522328 + -977125784),
                id_3772(var6) / Float.intBitsToFloat(-1030627956 - 2131942796)
            );
    }

    private static int id_3750(Cls_349 var0) {
        int var1 = 1851010973;
        var1 = Integer.rotateLeft(var1 * 2010307343, 19) ^ 377892569;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 18);
        int var2 = var1 ^ 904194686;
        if ((var2 ^ var1) != 904194686) {
            int var10000 = (1538311651 ^ var1) - -729449105;
        }

        return var0.Cls_623();
    }

    private static float Cls_724(int var0) {
        int var1 = 2006828410;
        var1 = Integer.rotateLeft(var1 * 415703887, 18) ^ 1985629013;
        var1 = Integer.rotateLeft(var0 ^ var1, 19);
        int var2 = var1 ^ -537391005;
        if ((var2 ^ var1) != -537391005) {
            int var10000 = (-1469721319 ^ var1) - -208373389;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] id_1025(String var0) {
        int var1 = 1038890044;
        var1 = Integer.rotateLeft(var1 * 1035437111, 18) ^ 1167468703;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 6638436;
        if ((var2 ^ var1) != 6638436) {
            int var10000 = (1032421208 ^ var1) - -1842796866;
        }

        return var0.split("\u0006\u001a", -1);
    }

    private static Cls_349 id_0549(Cls_349 var0, Cls_349 var1, float var2) {
        int var3 = -1497959294;
        var3 = Integer.rotateLeft(var3 * -708110967, 7) ^ 622279500;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -1507761981;
        if ((var4 ^ var3) != -1507761981) {
            int var10000 = (9933889 ^ var3) + -1362060537;
        }

        return var0.id_0248(var1, var2);
    }

    private static float id_3773(int var0) {
        int var1 = -1647114639;
        var1 = Integer.rotateLeft(var1 * 586760143, 15) ^ -989602509;
        var1 = Integer.rotateLeft(var0 ^ var1, 23);
        int var2 = var1 ^ 937924151;
        if ((var2 ^ var1) != 937924151) {
            int var10000 = (-1439395770 ^ var1) - -2005149467;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] rhh995xt3hdsv(String var0) {
        return var0.split("\u0007\u001e", -1);
    }

    private static float id_3774(int var0) {
        int var1 = -1044916332;
        var1 = Integer.rotateLeft(var1 * 248331779, 21) ^ -1439193407;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 847090489;
        if ((var2 ^ var1) != 847090489) {
            int var10000 = (-204847955 ^ var1) + 1919188732;
        }

        return Float.intBitsToFloat(var0);
    }

    private void Cls_157(Cls_657 var1) {
        int var10 = -768473513;
        var10 = Integer.rotateLeft(var10 * -475271459, 18) ^ -766587420;
        var10 = System.identityHashCode(this) ^ var10;
        int var11 = var10 ^ -138949479;
        if ((var11 ^ var10) != -138949479) {
            int var10000 = (629525198 ^ var10) + 1905646801;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1773 != null) {
            class_4587 var2 = var1.id_0335();
            float var3 = var1.id_0333();
            class_243 var4 = mc.field_1773.method_19418().method_19326();
            var2.method_22903();
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53876);
            if (this.id_3731.id_0524("Self") && !mc.field_1690.method_31044().method_31034() && mc.field_1724.method_5805() && !this.id_3753(mc.field_1724)) {
                try {
                    this.id_3757(var2, mc.field_1724, var3, var4);
                } catch (Exception var13) {
                }
            }

            for (class_1297 var6 : mc.field_1687.method_18112()) {
                if (var6 instanceof class_1657 && var6 != mc.field_1724) {
                    class_1657 var7 = (class_1657)var6;
                    if (var7.method_5805() && !this.id_3753(var7)) {
                        boolean var8 = Moondlc.getInstance().getFriendManager().id_0177(var7.method_5477().getString());
                        if ((!var8 || this.id_3731.id_0524("Friends")) && (var8 || this.id_3731.id_0524("Others"))) {
                            try {
                                this.id_3757(var2, var7, var3, var4);
                            } catch (Exception var12) {
                            }
                        }
                    }
                }
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ZERO);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var2.method_22909();
        }
    }

    private int id_3775(int var1) {
        float var2 = 0.0F;
        int var3 = 0;
        int var6 = 0;
        int var4 = 504300402;
        var4 = Integer.rotateLeft(var4 * 1094319385, 13) ^ 537994739;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 25);
        int var5 = var4 ^ -1319223138 ^ -104747137 ^ -104747137;

        while (true) {
            var6 = var5 ^ var4;
            switch (var6 & 7) {
                case 1:
                    if (var6 == 894567625) {
                        int var73 = Integer.rotateLeft(683351304 ^ var4, 8) + -217701581;

                        try {
                            var6 += 3;
                            if ((-4701282447961936281L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        } catch (NoSuchElementException var12) {
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        }
                        continue;
                    }

                    if (var6 == 777782169) {
                        int var68 = (Integer.rotateLeft(-1343235651 ^ var4, 8) - 1382612254) * -1343235651;
                        var68 = (int)(7880586315276020559L ^ var4 ^ 1328706038533814123L);
                        var5 = (var4 ^ -22155752) + -904394706 - -904394706;
                        var68 = (Integer.rotateLeft(-749621803 ^ var4, 13) - -1690194938) * -749621803;
                        var68 = (int)(1288878213993655119L ^ var4 ^ -387165419494339049L);
                        var5 = var4 ^ -1319223138 ^ 1245554304 ^ 1245554304;
                        var68 = Integer.rotateRight(-2114177205 ^ var4, 3) + -1041739440;
                        var6 += 3;
                        continue;
                    }

                    if (var6 == 15348505) {
                        int var65 = Integer.rotateLeft(-510219420 ^ var4, 15) - 1436311639;
                        var5 = var4 ^ -176362441;
                        var65 = Integer.rotateRight(-938304850 ^ var4, 12) - 1050565197;
                        var5 = var4 ^ -1319223138;
                        var65 = (Integer.rotateRight(1689161175 ^ var4, 15) - 897633348) * 1689161175;
                        var6 -= 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var6 == 49860619) {
                        int var62 = Integer.rotateRight(-294564313 ^ var4, 16) - -468314636;

                        try {
                            var6 -= 3;
                            if ((-8426804311071758953L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        } catch (IllegalStateException var8) {
                            var5 = var4 ^ -1319223138 ^ 2090065689 ^ 2090065689;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -1267406548) {
                        int var60 = (Integer.rotateRight(1363212795 ^ var4, 13) + -616831840) * 1363212795;
                        var5 = var4 ^ 381335662 ^ -1365440143 ^ -1365440143;
                        var60 = Integer.rotateRight(-1023117022 ^ var4, 11) + -1578612135;

                        try {
                            if ((4686179150598148209L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = var4 ^ -1319223138 ^ -2058213 ^ -2058213;
                        } catch (IllegalStateException var9) {
                            var5 = (int)(var4 ^ -1319223138 ^ 5624329558028918572L ^ 5624329558028918572L);
                        }

                        var6 -= 2;
                        continue;
                    }
                    break;
                case 5:
                    if (var6 == -1668539931) {
                        int var58 = (Integer.rotateRight(2073395547 ^ var4, 18) + -76003008) * 2073395547;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1718181223));
                        var58 = Integer.rotateRight(809476303 ^ var4, 9) - -602793908;

                        try {
                            var6 += 4;
                            if ((4349999618696782045L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        } catch (IllegalArgumentException var11) {
                            var5 = (int)(var4 ^ -1319223138 ^ 7217624928526441355L ^ 7217624928526441355L);
                        }

                        var6 -= 5;
                        continue;
                    }

                    if (var6 == 697334885) {
                        int var55 = (Integer.rotateRight(-35252686 ^ var4, 18) + -1019588791) * -35252685;
                        var2 = (float)(
                            (
                                    Math.sin(
                                            var1 * Double.longBitsToDouble(-6434920028522099898L ^ -7410980282866933955L)
                                                + System.currentTimeMillis() * Double.longBitsToDouble(-1650922029149801885L ^ -2992961478520661089L)
                                        )
                                        + 1.0
                                )
                                / Double.longBitsToDouble(-8400535377419651082L ^ -3788849358992263178L)
                        );
                        var3 = KillEffectsModule(this.id_3736.id_0337(), id_3776(this.id_3738), var2).Cls_623();
                        var55 = (int)(-8097286962647856885L ^ var4 ^ -5935311917719440752L);
                        var5 = (int)(var4 ^ 325375943 ^ 8333391126164284579L ^ 8333391126164284579L);
                        var55 = (int)(2248319085823185946L ^ var4 ^ -5051063224408763466L);
                        var5 = var4 ^ 1487807007 ^ 1725425680 ^ 1725425680;
                        continue;
                    }

                    int var48 = Integer.rotateLeft(-2145684031 ^ var4, 3) + -2018451046;
                    var48 = (int)(4803612353613851471L ^ var4 ^ 5370686704098814082L);
                    if (var6 == 1415789029) {
                        var48 = Integer.rotateLeft(1794630176 ^ var4, 16) + -127794917;

                        try {
                            if ((3361223618016482331L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = var4 ^ -1319223138;
                        } catch (IllegalStateException var7) {
                            var5 = var4 ^ -1319223138 ^ 488752028 ^ 488752028;
                        }
                        continue;
                    }

                    if (var6 == -173365883) {
                        var48 = Integer.rotateLeft(-1945804148 ^ var4, 4) - -117141969;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ 1760665006));
                        var48 = (Integer.rotateRight(-1857056425 ^ var4, 5) - -1660929852) * -1857056425;
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        var48 = (Integer.rotateLeft(320366453 ^ var4, 5) - 1414669926) * 320366453;
                        var48 = (int)(-3338634861998707889L ^ var4 ^ 8061587481452613252L);
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == -1319223138) {
                        int var46 = (Integer.rotateLeft(-1003918892 ^ var4, 11) - -983470105) * -1003918891;
                        if (!this.id_3735.id_0179()) {
                            var5 = (int)(var4 ^ 697334885 ^ 6479910516414961939L ^ 6479910516414961939L);
                            var46 = (Integer.rotateRight(-1205514990 ^ var4, 10) + 1356985449) * -1205514989;
                        } else {
                            var5 = (int)(var4 ^ -1994370754 ^ 7247353758217727660L ^ 7247353758217727660L);
                        }
                        continue;
                    }

                    if (var6 == -1994370754) {
                        int var44 = (Integer.rotateLeft(734858680 ^ var4, 8) + 1379027075) * 734858681;
                        var3 = id_3777(Cls_217.id_1860(var1));
                        var5 = var4 ^ -458001858;
                        var44 = Integer.rotateLeft(1433364772 ^ var4, 13) - 1557879447;
                        var5 = var4 ^ 1487807007 ^ 531046086 ^ 531046086;
                        var6 += 2;
                        continue;
                    }

                    if (var6 == -786549770) {
                        int var41 = (Integer.rotateLeft(180921649 ^ var4, 4) + 1386848298) * 180921649;
                        var41 = (int)(-4000873172129486001L ^ var4 ^ -1483791928759141083L);
                        var5 = var4 ^ 1823668033;
                        var41 = (Integer.rotateRight(-1617551142 ^ var4, 6) + 1468766625) * -1617551141;
                        var5 = (int)(var4 ^ -1319223138 ^ -8858583216914528480L ^ -8858583216914528480L);
                        continue;
                    }

                    if (var6 == 789559406) {
                        int var39 = Integer.rotateLeft(966425740 ^ var4, 10) - -32328657;
                        var5 = (int)(var4 ^ -1797315077 ^ -8789842065987302190L ^ -8789842065987302190L);
                        var39 = (Integer.rotateRight(-909623461 ^ var4, 12) + 1939688256) * -909623461;
                        var5 = var4 ^ -1319223138 ^ -433222573 ^ -433222573;
                        var6 -= 2;
                        continue;
                    }

                    if (var6 == -1848472698) {
                        int var37 = (Integer.rotateRight(-1794388238 ^ var4, 5) + 281783945) * -1794388237;
                        var5 = var4 ^ 1855620620 ^ 115946359 ^ 115946359;
                        var37 = (Integer.rotateRight(-1824391501 ^ var4, 5) + -648317208) * -1824391501;

                        try {
                            var6 += 3;
                            var5 = (var4 ^ -1319223138) + -205667834 - -205667834;
                        } catch (IllegalStateException var10) {
                            var5 = Integer.reverse(Integer.reverse(var4 ^ -1319223138));
                        }

                        var6 += 4;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(75949209 ^ var4, 3) + -1867297342) * 75949209;
                    var10000 = (int)(-4164621686507508913L ^ var4 ^ 7509896527099732409L);
                    break;
                case 7:
                    if (var6 == 1487807007) {
                        return var3;
                    }
            }

            int var63 = (Integer.rotateLeft(93022549 ^ var4, 3) - -1338023802) * 93022549;
            var63 = (int)(-4091019536330593457L ^ var4 ^ 8331803459094848418L);
            var5 = (int)(var4 ^ -1319223138 ^ 4980381190882837920L ^ 4980381190882837920L);
        }
    }

    private Cls_738 id_3758(class_1657 var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        Cls_738 var7 = null;
        int var10 = 0;
        int var8 = id_3747.id_3748(-728127923);
        var8 = Integer.rotateRight(System.identityHashCode(this) ^ var8, 13);
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = Integer.reverse(Integer.reverse(var8 - -640664623));

        while (true) {
            var10 = var8 - var9;
            switch (var10 & 15) {
                case 0:
                    if (var10 == -1827599184) {
                        int var123 = (Integer.rotateRight(-929488865 ^ var8, 12) - 1323860732) * -929488865;
                        var9 = var8 - -1120113786 + -1669820106 - -1669820106;
                        var123 = Integer.rotateLeft(1433092617 ^ var8, 13) + 1549442642;
                        var123 = (int)(-7504707595285501105L ^ var8 ^ 2673030527303844450L);
                        var9 = var8 - -640664623 + 269383462 - 269383462;
                        continue;
                    }
                    break;
                case 1:
                    if (var10 == 1135855105) {
                        int var121 = (Integer.rotateRight(-218343565 ^ var8, 17) + 1894528552) * -218343565;

                        try {
                            var10 += 5;
                            if ((-7753019917870713783L ^ var8 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var9 = (int)(var8 - -640664623 ^ 6155900922366943215L ^ 6155900922366943215L);
                        } catch (UnsupportedOperationException var11) {
                            var9 = var8 - -640664623;
                        }
                        continue;
                    }

                    if (var10 == -640664623) {
                        int var117 = Integer.rotateLeft(-802110392 ^ var8, 13) + 977626099;
                        if (Cls_834.id_0021()) {
                            var9 = (int)(var8 - -1390210553 ^ 8841638298432805667L ^ 8841638298432805667L);
                            var117 = (Integer.rotateLeft(-1187219752 ^ var8, 10) + 1924137827) * -1187219751;
                            var9 = (int)(var8 - -141275678 ^ 6680414468505669419L ^ 6680414468505669419L);
                            var10 += 2;
                        } else {
                            var117 = (int)(4457718615374962091L ^ var8 ^ 260127510714504808L);
                            var9 = Integer.reverse(Integer.reverse(var8 - 975224661));
                            var117 = (int)(-5872998028276752788L ^ var8 ^ 3143802049825534252L);
                            var9 = Integer.reverse(Integer.reverse(var8 - 1016356313));
                            var10 += 2;
                        }
                        continue;
                    }

                    if (var10 == 67254849) {
                        int var114 = (Integer.rotateLeft(1500472661 ^ var8, 14) - -656743290) * 1500472661;
                        var114 = (int)(-7215387379772363953L ^ var8 ^ 7755342706791455338L);
                        var9 = Integer.reverse(Integer.reverse(var8 - 1634833166));
                        var114 = Integer.rotateLeft(1237434628 ^ var8, 12) - -220987721;
                        var9 = Integer.reverse(Integer.reverse(var8 - -640664623));
                        var10 += 2;
                        continue;
                    }
                    break;
                case 2:
                    if (var10 == -141275678) {
                        int var113 = (Integer.rotateRight(-1870297066 ^ var8, 5) - -2071389723) * -1870297065;
                        var3 = id_3778(var2, var1.field_6004, var1.method_36455());
                        if (!id_1669(var1)) {
                            var9 = var8 - 123857997 + 1370444558 - 1370444558;
                        } else {
                            try {
                                if ((-5014653565235214057L ^ var8 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var9 = var8 - 583635789 + 1962048228 - 1962048228;
                            } catch (UnsupportedOperationException var16) {
                                var9 = var8 - 583635789;
                            }

                            var10 += 3;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var10 == -985994636) {
                        int var109 = (Integer.rotateLeft(1835588629 ^ var8, 16) - 1141917126) * 1835588629;
                        var109 = (int)(-5775178055356716209L ^ var8 ^ 1810591198662423141L);
                        var9 = var8 - -1791924074 + -1045787149 - -1045787149;
                        var109 = Integer.rotateRight(431632966 ^ var8, 6) - 568964533;
                        var9 = (int)(var8 - 1939975058 ^ -8010139272650283651L ^ -8010139272650283651L);
                        var109 = (Integer.rotateLeft(764667132 ^ var8, 8) - -1991878209) * 764667133;
                        var9 = (int)(var8 - -640664623 ^ -5686639750203944598L ^ -5686639750203944598L);
                        continue;
                    }

                    if (var10 == 359138772) {
                        int var108 = Integer.rotateRight(70783278 ^ var8, 3) - -2027441203;
                        var7 = new Cls_738(
                            0.0F,
                            0.0F,
                            Float.intBitsToFloat(id_3752(46032394 ^ 1900375095, 4)),
                            Float.intBitsToFloat(Integer.reverse(-1974547788) ^ 278904476),
                            0.0F,
                            0.0F,
                            1.0F,
                            1.0F,
                            Float.intBitsToFloat(Integer.reverse(-1451140026) ^ 1543688313),
                            id_3779(id_1430(-1404881392) ^ 1224524341),
                            Float.intBitsToFloat(Integer.rotateLeft(941231438 ^ 643884747, 7)),
                            id_3780(766885343 - -250485035),
                            Float.intBitsToFloat(Integer.rotateLeft(550497949 ^ 549715357, 12)),
                            Float.intBitsToFloat(1158355417 - -2071258663),
                            Float.intBitsToFloat(Integer.reverse(-927793068) ^ 401936284)
                        );

                        try {
                            if ((-2202151371251187327L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = var8 - 604518487 ^ -1676500229 ^ -1676500229;
                        } catch (NoSuchElementException var18) {
                            var9 = var8 - 604518487;
                        }

                        var10 += 3;
                        continue;
                    }
                    break;
                case 5:
                    if (var10 == 374292021) {
                        int var103 = (Integer.rotateRight(783899866 ^ var8, 8) + -1395663455) * 783899867;
                        var9 = var8 - 1958506097 ^ 222846738 ^ 222846738;
                        var103 = Integer.rotateLeft(1002384613 ^ var8, 10) - 1082396406;
                        var103 = (int)(-500600118675444913L ^ var8 ^ -522273408315531318L);
                        var103 = (int)(1955672378805926605L ^ var8 ^ 2172348251158453142L);
                        var9 = var8 - 159770775;
                        var103 = (int)(4313302349334047764L ^ var8 ^ 2752901551437634150L);
                        var9 = var8 - -640664623 + -909488351 - -909488351;
                        var10 += 2;
                        continue;
                    }
                    break;
                case 6:
                    if (var10 == 1083469286) {
                        int var98 = (Integer.rotateLeft(413127825 ^ var8, 6) + -4694838) * 413127825;
                        var98 = (int)(-2725387319668053169L ^ var8 ^ 587863899831277963L);
                        if (var1.method_5715()) {
                            var98 = (int)(7800103063149444440L ^ var8 ^ -1323697268354222674L);
                            var9 = Integer.reverse(Integer.reverse(var8 - 1320413507));
                            var98 = (int)(-818087981358253861L ^ var8 ^ -2318873819553446758L);
                            var9 = var8 - 1974656936 + 633073175 - 633073175;
                        } else {
                            var98 = (int)(2917020242650844620L ^ var8 ^ 5879879310101183783L);
                            var9 = Integer.reverse(Integer.reverse(var8 - 359138772));
                            var10 += 3;
                        }
                        continue;
                    }

                    if (var10 == -1872327338) {
                        int var95 = (Integer.rotateRight(-875254118 ^ var8, 12) + -1289829407) * -875254117;
                        var95 = (int)(1470750886749283157L ^ var8 ^ -5965027448552848125L);
                        var9 = var8 - -798851206 + -1041717549 - -1041717549;
                        var95 = (int)(-8267235191994341690L ^ var8 ^ 4592204393434756952L);
                        var9 = Integer.reverse(Integer.reverse(var8 - -640664623));
                        var10++;
                        continue;
                    }

                    int var94 = Integer.rotateRight(136454338 ^ var8, 4) + 8361657;
                    break;
                case 7:
                    if (var10 == 604518487) {
                        return var7;
                    }
                    break;
                case 8:
                    if (var10 == -187080712) {
                        int var92 = (Integer.rotateRight(994667998 ^ var8, 10) - 843181341) * 994667999;
                        var9 = Integer.reverse(Integer.reverse(var8 - 390169080));
                        var92 = (Integer.rotateRight(-1875623145 ^ var8, 5) - 2058469124) * -1875623145;

                        try {
                            var10 -= 5;
                            if ((-4182381529178203103L ^ var8 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var9 = (int)(var8 - -640664623 ^ -2577899440599789630L ^ -2577899440599789630L);
                        } catch (ArithmeticException var15) {
                            var9 = var8 - -640664623;
                        }

                        var10++;
                        continue;
                    }

                    if (var10 == 727113800) {
                        int var90 = Integer.rotateLeft(-11856660 ^ var8, 18) - -294311985;
                        var7 = null;
                        var9 = var8 - 1472628310 + -1374673028 - -1374673028;
                        var90 = (Integer.rotateLeft(1851054096 ^ var8, 16) + 1621346603) * 1851054097;
                        var9 = var8 - 604518487;
                        var10--;
                        continue;
                    }

                    int var82 = Integer.rotateRight(273254183 ^ var8, 5) - -45810444;
                    if (var10 == 11707224) {
                        var82 = Integer.rotateLeft(-683445811 ^ var8, 13) - 361260814;
                        var82 = (int)(1581291166737165135L ^ var8 ^ 4796477751609099826L);
                        var9 = Integer.reverse(Integer.reverse(var8 - 855928259));
                        var82 = (Integer.rotateRight(-50171721 ^ var8, 18) - -1482078876) * -50171721;
                        var82 = (int)(-8108765390340800626L ^ var8 ^ 4385687113568006974L);
                        var9 = var8 - -1290365510 + 1185120496 - 1185120496;
                        var82 = (int)(3657731413743307427L ^ var8 ^ 4890473075459606612L);
                        var9 = Integer.reverse(Integer.reverse(var8 - -640664623));
                        var10 -= 4;
                        continue;
                    }

                    if (var10 == 1974656936) {
                        var82 = Integer.rotateRight(-1372147154 ^ var8, 8) - 486355661;
                        var7 = new Cls_738(
                            0.0F,
                            0.0F,
                            Float.intBitsToFloat(-406543526 ^ -659463723),
                            Float.intBitsToFloat(Integer.reverse(1426639475) ^ -207627161),
                            Float.intBitsToFloat(-182694175 - -1282650399),
                            0.0F,
                            1.0F,
                            1.0F,
                            id_3781(-211360219 + 1255238599),
                            id_3770(Integer.reverse(1072065086) ^ 1019635708),
                            id_3782(-956996148 + 1988123843),
                            id_3773(-1085552305 + 2102922683),
                            Float.intBitsToFloat(Integer.rotateLeft(721663595 ^ 579057261, 29)),
                            Float.intBitsToFloat(-1255325774 ^ 1974288306),
                            Float.intBitsToFloat(-1650333463 + -1605117530)
                        );
                        var82 = (int)(-6212982515623444547L ^ var8 ^ -1742033609140928929L);
                        var9 = Integer.reverse(Integer.reverse(var8 - 604518487));
                        var10 -= 2;
                        continue;
                    }
                    break;
                case 9:
                    if (var10 == 1016356313) {
                        int var80 = (Integer.rotateLeft(-1664107139 ^ var8, 6) - 25530718) * -1664107139;
                        var80 = (int)(6808619377921157967L ^ var8 ^ -2598432836533284565L);
                        Cls_834.id_0022();

                        try {
                            if ((-7714882793488547761L ^ var8 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var9 = (int)(var8 - -141275678 ^ -6127420952803581239L ^ -6127420952803581239L);
                        } catch (IllegalArgumentException var17) {
                            var9 = var8 - -141275678 + -60544476 - -60544476;
                        }

                        var10--;
                        continue;
                    }
                    break;
                case 10:
                    if (var10 == -1521904758) {
                        int var78 = (Integer.rotateLeft(-290958511 ^ var8, 16) + -356534774) * -290958511;
                        var78 = (int)(3178131128029866831L ^ var8 ^ 551835102812435940L);
                        var9 = var8 - -640664623;
                        var10 -= 4;
                        continue;
                    }

                    if (var10 == 1284052634) {
                        int var75 = (Integer.rotateRight(-1381738434 ^ var8, 8) - 189025981) * -1381738433;
                        var9 = var8 - -545208357;
                        var75 = (Integer.rotateLeft(-25582187 ^ var8, 18) - -719803322) * -25582187;
                        var75 = (int)(4380607879398615887L ^ var8 ^ -1576115721120132025L);

                        try {
                            if ((-9176091199395715457L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = var8 - -640664623 + -520930308 - -520930308;
                        } catch (NoSuchElementException var14) {
                            var9 = Integer.reverse(Integer.reverse(var8 - -640664623));
                        }

                        var10 -= 5;
                        continue;
                    }
                    break;
                case 12:
                    if (var10 == 204706300) {
                        int var74 = Integer.rotateRight(-968691550 ^ var8, 11) + 108577497;

                        try {
                            var10 += 3;
                            if ((-8879752839735743957L ^ var8 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var9 = var8 - -640664623;
                        } catch (NoSuchElementException var12) {
                            var9 = var8 - -640664623 + 1149858865 - 1149858865;
                        }

                        var10 += 3;
                        continue;
                    }
                    break;
                case 13:
                    if (var10 == 583635789) {
                        int var71 = (Integer.rotateLeft(-2110123107 ^ var8, 3) - -916062402) * -2110123107;
                        var71 = (int)(4650175110820719439L ^ var8 ^ -8777371525285598016L);
                        var4 = var1.method_6003() + var2;
                        var5 = id_3783(var4 * var4 / Float.intBitsToFloat(Integer.rotateLeft(1037006615 ^ 1036989919, 16)), 0.0F, 1.0F);
                        var6 = var5 * (Float.intBitsToFloat(Integer.reverse(651511337) ^ 1456909156) - var3);
                        var7 = new Cls_738(
                            Float.intBitsToFloat(Integer.reverse(609055119) ^ -819943841),
                            Float.intBitsToFloat(-1077492344 - -2133114775),
                            0.0F,
                            0.0F,
                            var6,
                            0.0F,
                            Float.intBitsToFloat(id_3784(-1986015331 ^ -710898414, 8)),
                            Float.intBitsToFloat(-498808635 - -1562819674),
                            Float.intBitsToFloat(888479069 ^ 154784144),
                            Float.intBitsToFloat(36160740 + 1022146045),
                            id_1715(Integer.reverse(-814246087) ^ -1583013314),
                            Float.intBitsToFloat(Integer.reverse(-1711732162) ^ 1092967702),
                            id_3774(SkyShaderModule(-240709997 ^ -240685373, 17)),
                            id_3785(-1380998792 ^ 1840226680),
                            Float.intBitsToFloat(-701468703 + 1741991639)
                        );
                        var9 = var8 - -420571986 ^ 137123836 ^ 137123836;
                        var71 = Integer.rotateLeft(1786024584 ^ var8, 16) + -394568269;
                        var9 = Integer.reverse(Integer.reverse(var8 - 604518487));
                        continue;
                    }

                    if (var10 == 123857997) {
                        int var67 = (Integer.rotateRight(149947738 ^ var8, 4) + 426657057) * 149947739;
                        if (id_3786(var1)) {
                            var9 = var8 - 784270248 + -496658247 - -496658247;
                            var67 = (Integer.rotateLeft(-1925813612 ^ var8, 4) - 502564647) * -1925813611;
                            var9 = var8 - 727113800;
                        } else {
                            var67 = (int)(7300427062849760253L ^ var8 ^ 6487214459711219569L);
                            var9 = var8 - -929742154 ^ -1354245397 ^ -1354245397;
                            var67 = (int)(6788897009315055453L ^ var8 ^ -87805431105384001L);
                            var9 = var8 - 1083469286 ^ 810717461 ^ 810717461;
                        }
                        continue;
                    }

                    int var65 = Integer.rotateLeft(666891585 ^ var8, 7) + -727952870;
                    var65 = (int)(-1941795275524478129L ^ var8 ^ 5442744298136692683L);
                    break;
                case 14:
                    if (var10 == -1197637954) {
                        int var64 = Integer.rotateRight(-1189783477 ^ var8, 10) + 1844662352;

                        try {
                            var10 += 5;
                            if ((5571650671573948149L ^ var8 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var9 = (int)(var8 - -640664623 ^ -5909506742976275288L ^ -5909506742976275288L);
                        } catch (IllegalArgumentException var13) {
                            var9 = var8 - -640664623 ^ 2028759769 ^ 2028759769;
                        }

                        var10 -= 3;
                        continue;
                    }
                    break;
                case 15:
                    if (var10 == -1028061073) {
                        int var10000 = Integer.rotateRight(-1046954614 ^ var8, 11) + 1977389809;
                        var7 = null;
                        var9 = var8 - 1441387106;
                        var10000 = (Integer.rotateLeft(327974492 ^ var8, 5) - 1650519135) * 327974493;
                        var9 = var8 - 604518487 + -1554902455 - -1554902455;
                        var10 -= 3;
                        continue;
                    }
            }

            int var122 = Integer.rotateLeft(-2032906996 ^ var8, 3) - 1477637039;
            var9 = Integer.reverse(Integer.reverse(var8 - -640664623));
        }
    }

    private boolean id_3737() {
        int var1 = -1892447694;
        var1 = Integer.rotateLeft(var1 * -1007236633, 9) ^ 1623215075;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 148609749;
        if ((var2 ^ var1) != 148609749) {
            int var10000 = (-2014834457 ^ var1) - -395163624;
        }

        return this.id_3735.id_0179();
    }

    private static CallSite o0wwpzox32(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ u5aolzb526 ^ var1.hashCode() ^ var5 + sfi6l8te6wcf + var8 * 1108610079) + u5aolzb526) ^ sfi6l8te6wcf
                );
            }

            String[] var9 = rhh995xt3hdsv(new String(var7));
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

    private static CallSite id_3787(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1757175929;
            var15 = Integer.rotateLeft(var15 * -1973033991, 6) ^ -1463300245;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 24);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 13);
            int var16 = var15 ^ 775647175;
            if ((var16 ^ var15) != 775647175) {
                int var10000 = (-1183256512 ^ var15) - 1643563988;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_3743 ^ var1.hashCode()) + var5 + id_3744 + var8 ^ id_3743, 18) + id_3744);
            }

            String[] var9 = id_1025(new String(var7));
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

    private void id_3788(class_4587 var1, float var2, float var3, int var4) {
        Matrix4f var5 = var1.method_23760().method_23761();
        RenderSystem.lineWidth(1.35F);
        GL11.glEnable(2848);
        class_287 var6 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);

        for (Cls_607 var10 : id_3730) {
            this.HatModule(var6, var5, var2 * var10.id_3754 * var3, var10.id_3755 * var3, 0.0F, var4);
        }

        this.HatModule(var6, var5, var2 * id_3730[0].id_3754 * var3, id_3730[0].id_3755 * var3, 0.0F, var4);
        class_9801 var11 = var6.method_60794();
        if (var11 != null) {
            class_286.method_43433(var11);
        }

        GL11.glDisable(2848);
    }

    private static int id_1738(int var0) {
        int var1 = -1128432935;
        var1 = Integer.rotateLeft(var1 * -1650943037, 17) ^ -1215657891;
        var1 = Integer.rotateLeft(var0 ^ var1, 11);
        int var2 = var1 ^ -573311892;
        if ((var2 ^ var1) != -573311892) {
            int var10000 = (1634635445 ^ var1) + 480117005;
        }

        return var0 >> 967737118 - 967737102 & -979748674 + 979748929;
    }

    private void id_3789(class_4587 var1, float var2, float var3, int var4) {
        Matrix4f var5 = var1.method_23760().method_23761();
        int[] var6 = new int[]{2, 4, 7, 9, 11};
        RenderSystem.lineWidth(0.9F);
        class_287 var7 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

        for (int var11 : var6) {
            Cls_607 var12 = id_3730[var11];
            this.HatModule(var7, var5, 0.0F, 0.0F, 0.0F, id_3790(var4, Math.max(8, (int)(id_3772(var4) * 0.75F))));
            this.HatModule(var7, var5, var2 * var12.id_3754 * var3, var12.id_3755 * var3, 0.0F, this.id_3756(var4, var12.Cls_035));
        }

        class_9801 var13 = var7.method_60794();
        if (var13 != null) {
            class_286.method_43433(var13);
        }
    }

    private static int id_3772(int var0) {
        int var1 = 249529603;
        var1 = Integer.rotateLeft(var1 * -120821503, 7) ^ -418285807;
        int var2 = var1 ^ -467347897;
        if ((var2 ^ var1) != -467347897) {
            int var10000 = (-352627900 ^ var1) - 1606707601;
        }

        return var0 >> (Integer.reverse(150475332) ^ 575151880) & (Integer.reverse(177554649) ^ -1692227153);
    }

    private int id_3763() {
        int var1 = 386059094;
        var1 = Integer.rotateLeft(var1 * 526437871, 12) ^ -1524477588;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1549914905;
        if ((var2 ^ var1) != -1549914905) {
            int var10000 = (-1264785487 ^ var1) + -1115241524;
        }

        return this.id_3775(0);
    }

    private static int id_3791(int var0, int var1, int var2, int var3) {
        int var4 = 1365856807;
        var4 = Integer.rotateLeft(var4 * 1647108695, 9) ^ 274039596;
        var4 = var0 ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1044893943;
        if ((var5 ^ var4) != -1044893943) {
            int var10000 = (-1865319122 ^ var4) + -1702611736;
        }

        return var3 << Integer.rotateLeft(-482500638 ^ -483287070, 17)
            | var0 << (Integer.reverse(471911265) ^ -2032991192)
            | var1 << 1418271467 - 1418271459
            | var2;
    }

    private static int id_3790(int var0, int var1) {
        int var2 = 143819575;
        var2 = Integer.rotateLeft(var2 * -224288475, 15) ^ 476043410;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1233245731;
        if ((var3 ^ var2) != -1233245731) {
            int var10000 = (-1091786006 ^ var2) + 1524310999;
        }

        return M3DCubeModule(var1, 0, -1699293525 + 1699293780) << 1680087787 + -1680087763 | var0 & (Integer.reverse(1252816826) ^ 1561447085);
    }

    private int id_3756(int var1, float var2) {
        try {
            int var3 = -1380573904;
            var3 = Integer.rotateLeft(var3 * 199514923, 28) ^ 556946101;
            var3 = var1 ^ var3;
            var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 29);
            int var4 = var3 ^ -1772245568;
            if ((var4 ^ var3) != -1772245568) {
                int var10000 = (1005302000 ^ var3) + 1605730326;
            }

            if ((707 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return id_3790(var1, Math.max(0, Math.min(-1495931696 - -1495931951, (int)(id_3772(var1) * var2))));
        }
    }

    private static int id_3667(int var0) {
        int var1 = -549244754;
        var1 = Integer.rotateLeft(var1 * 1079198097, 19) ^ -470728128;
        var1 = Integer.rotateLeft(var0 ^ var1, 3);
        int var2 = var1 ^ 1378059195;
        if ((var2 ^ var1) != 1378059195) {
            int var10000 = (-1923042539 ^ var1) + 1060388058;
        }

        return var0 & Integer.rotateLeft(-860091997 ^ -1287911005, 9);
    }

    private int id_3764(int var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = 1111157287;
        var3 = Integer.rotateLeft(var3 * 2122345363, 22) ^ -1896757277;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight(var1 ^ var3, 10);
        int var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 3172329888883043916L ^ 3172329888883043916L);

        while (true) {
            var5 = Integer.reverse(var4) ^ var3 ^ 1197925710;
            if (var5 > 509077649) {
                if (var5 > 1087376124) {
                    if (var5 > 1285355768) {
                        if (var5 == 1735945932) {
                            int var10000 = Integer.rotateLeft(1605252673 ^ var3, 14) + -1703530214;
                            var10000 = (int)(-7125652851395335345L ^ var3 ^ -3636512550642214936L);

                            try {
                                var5 += 3;
                                if ((-4259963875734808605L ^ var3 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) + 671439197 - 671439197;
                            } catch (IllegalStateException var6) {
                                var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ -323985452 ^ -323985452;
                            }

                            var5 -= 5;
                            continue;
                        }

                        if (var5 == 1832092567) {
                            return var2;
                        }
                    } else {
                        if (var5 == 1180090275) {
                            int var36 = (Integer.rotateRight(-1153952265 ^ var3, 10) - -1339537372) * -1153952265;

                            try {
                                var5--;
                                if ((9062251169130029433L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 1983114767 ^ 1983114767;
                            } catch (ArithmeticException var9) {
                                var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 1719572149869597360L ^ 1719572149869597360L);
                            }
                            continue;
                        }

                        if (var5 == 1285355768) {
                            int var35 = Integer.rotateLeft(712942440 ^ var3, 8) + 699623635;

                            try {
                                if ((3810829807861434139L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) + 11185684 - 11185684;
                            } catch (IllegalArgumentException var11) {
                                var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710);
                            }

                            var5 += 5;
                            continue;
                        }
                    }
                } else {
                    if (var5 == 830909468) {
                        int var41 = (Integer.rotateLeft(1217212981 ^ var3, 12) - -847858778) * 1217212981;
                        var41 = (int)(-8484891614100788401L ^ var3 ^ -4224232302014056018L);
                        var4 = Integer.reverse(var3 ^ 1881277842 ^ 1197925710);
                        var41 = (Integer.rotateLeft(2121857269 ^ var3, 18) - 1426310374) * 2121857269;
                        var41 = (int)(-4842963031621833905L ^ var3 ^ 5827802066276897861L);
                        var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) + -439121202 - -439121202;
                        var41 = (Integer.rotateRight(1775573399 ^ var3, 16) - -718555004) * 1775573399;
                        continue;
                    }

                    if (var5 == 914634118) {
                        int var40 = (Integer.rotateRight(-591040481 ^ var3, 14) - -1069141252) * -591040481;

                        try {
                            if ((-7680988812937535137L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ -6620653478481224073L ^ -6620653478481224073L);
                        } catch (UnsupportedOperationException var12) {
                            var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 1447366042 ^ 1447366042;
                        }

                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 1087376124) {
                        int var37 = (Integer.rotateLeft(740310844 ^ var3, 8) - 1548044159) * 740310845;
                        var4 = Integer.reverse(var3 ^ -707228388 ^ 1197925710) + -293440655 - -293440655;
                        var37 = (Integer.rotateLeft(1979573849 ^ var3, 17) + 1310491650) * 1979573849;
                        var37 = (int)(-5237888246606402737L ^ var3 ^ 7906213294308377423L);

                        try {
                            if ((-5390584598919852477L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ -247348390 ^ -247348390;
                        } catch (IllegalArgumentException var7) {
                            var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 7506980942273902231L ^ 7506980942273902231L);
                        }

                        var5++;
                        continue;
                    }
                }
            } else if (var5 > -1323936334) {
                if (var5 > -1010658298) {
                    if (var5 == -326270162) {
                        int var49 = (Integer.rotateLeft(-1151531268 ^ var3, 10) - -1264486465) * -1151531267;
                        if (Cls_834.id_0025()) {
                            var49 = (int)(8334862198893437441L ^ var3 ^ 4572804041333361287L);
                            var4 = Integer.reverse(var3 ^ -204559538 ^ 1197925710) ^ 294749307 ^ 294749307;
                            var49 = (int)(1053147511143237838L ^ var3 ^ -1344026259482758934L);
                            var4 = Integer.reverse(var3 ^ -1323936334 ^ 1197925710) + -1726874160 - -1726874160;
                            var5 += 2;
                        } else {
                            var49 = (int)(7065328471988091169L ^ var3 ^ -3391412655445677621L);
                            var4 = Integer.reverse(var3 ^ -1678906663 ^ 1197925710);
                            var49 = (int)(606346120498690186L ^ var3 ^ -6603462093013009147L);
                            var4 = Integer.reverse(var3 ^ -1298903279 ^ 1197925710);
                            var5++;
                        }
                        continue;
                    }

                    if (var5 == 509077649) {
                        int var47 = (Integer.rotateRight(1140855514 ^ var3, 11) + 1080027041) * 1140855515;
                        var4 = Integer.reverse(var3 ^ -2066645338 ^ 1197925710) + 376310521 - 376310521;
                        var47 = Integer.rotateRight(1370223018 ^ var3, 13) + -399514927;

                        try {
                            var5 -= 4;
                            if ((-7844456671234318197L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710);
                        } catch (IllegalArgumentException var8) {
                            var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ -326270162 ^ 1197925710)));
                        }

                        var5 -= 4;
                        continue;
                    }

                    int var46 = Integer.rotateRight(1495040963 ^ var3, 14) + -825125928;
                } else {
                    if (var5 == -1298903279) {
                        int var55 = (Integer.rotateLeft(-914280455 ^ var3, 12) + 1795321442) * -914280455;
                        var55 = (int)(807131437711289167L ^ var3 ^ -74165245392077898L);
                        var2 = id_3792(
                                Cls_349.id_1261(var1),
                                new Cls_349(
                                    Cls_724(-1223575368 - 1938995384),
                                    Float.intBitsToFloat(398513550 + 733882994),
                                    Float.intBitsToFloat(Integer.rotateLeft(-942695464 ^ -942727898, 15)),
                                    Float.intBitsToFloat(Integer.rotateLeft(1211927801 ^ 1227976953, 6))
                                ),
                                Float.intBitsToFloat(133889539 + 915693094)
                            )
                            .Cls_623();
                        var4 = Integer.reverse(Integer.reverse(Integer.reverse(var3 ^ 1832092567 ^ 1197925710)));
                        var5++;
                        continue;
                    }

                    if (var5 == -1010658298) {
                        int var54 = Integer.rotateRight(-1840710941 ^ var3, 5) + -1154219848;

                        try {
                            var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ -5302044156327656514L ^ -5302044156327656514L);
                        } catch (IllegalArgumentException var13) {
                            var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710) + -16642129 - -16642129;
                        }

                        var5 -= 5;
                        continue;
                    }
                }
            } else {
                if (var5 == -1886213580) {
                    int var61 = (Integer.rotateLeft(1592172529 ^ var3, 14) + -2109014678) * 1592172529;
                    var61 = (int)(-7182060752837743793L ^ var3 ^ -6996197872660605575L);

                    try {
                        var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ -1593468832747593873L ^ -1593468832747593873L);
                    } catch (IllegalStateException var10) {
                        var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710);
                    }
                    continue;
                }

                if (var5 == -1614520118) {
                    int var60 = (Integer.rotateRight(-34775426 ^ var3, 18) - -1004793731) * -34775425;
                    var4 = (int)(Integer.reverse(var3 ^ -326270162 ^ 1197925710) ^ 5479414351278502153L ^ 5479414351278502153L);
                    var5--;
                    continue;
                }

                int var57 = (Integer.rotateRight(-1994472010 ^ var3, 4) - -1625845691) * -1994472009;
                if (var5 == -1323936334) {
                    var57 = Integer.rotateRight(1492379310 ^ var3, 14) - -907637171;
                    throw null;
                }
            }

            int var58 = Integer.rotateRight(-2142678329 ^ var3, 3) - -1925274284;
            var4 = Integer.reverse(var3 ^ -326270162 ^ 1197925710);
        }
    }

    private void id_3769(class_4587 var1, float var2, float var3, int var4, int var5, int var6, int var7, Cls_738 var8) {
        var1.method_22903();
        var1.method_46416(var2 * var8.id_0039, var8.id_3793, var8.id_3794);
        var1.method_22907(class_7833.field_40716.rotationDegrees(var2 * var3));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var2 * var8.id_3795));
        var1.method_22907(class_7833.field_40714.rotationDegrees(var8.id_3796));
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        this.id_2112(var1, var2, 1.22F, id_3790(var5, 48), id_3790(var5, 0));
        this.id_2112(var1, var2, 0.84F, id_3790(var6, 57), id_3790(var6, 0));
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA);
        this.id_2112(var1, var2, 1.0F, id_3790(var4, 220), id_3790(var4, 10));
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        this.id_3788(var1, var2, 1.0F, id_3790(var7, 136));
        this.id_3789(var1, var2, 0.96F, id_3790(var5, 44));
        var1.method_22909();
    }

    private static float id_3797(float var0, float var1, float var2) {
        try {
            int var4 = 181014659;
            var4 = Integer.rotateLeft(var4 * -737889981, 24) ^ 1665702502;
            int var5 = var4 ^ 113221383;
            if ((var5 ^ var4) != 113221383) {
                int var10000 = (209031044 ^ var4) - -298917433;
            }

            if ((299 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        float var3 = class_3532.method_15393(var1 - var0);
        var3 = id_3798(var3, -var2, var2);
        return var0 + var3;
    }

    private static Cls_349 id_3776(Cls_208 var0) {
        int var1 = -2143543208;
        var1 = Integer.rotateLeft(var1 * -1639164673, 5) ^ -1264589116;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 414861336;
        if ((var2 ^ var1) != 414861336) {
            int var10000 = (-1736021952 ^ var1) - 1436653832;
        }

        return var0.id_0337();
    }

    private static int SkyShaderModule(int var0, int var1) {
        int var2 = -273502825;
        var2 = Integer.rotateLeft(var2 * -310478385, 23) ^ -243135;
        var2 = Integer.rotateRight(var0 ^ var2, 24);
        int var3 = var2 ^ 1181066804;
        if ((var3 ^ var2) != 1181066804) {
            int var10000 = (-1445524573 ^ var2) + -1214270740;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static int id_3777(Color var0) {
        int var1 = id_3747.id_3748(-1238211404);
        int var2 = var1 ^ -2114937571;
        if ((var2 ^ var1) != -2114937571) {
            int var10000 = Integer.rotateLeft(935524777 ^ var1, 9) + -990258510;
            var10000 = (int)(-761012043190572209L ^ var1 ^ 5933636657520068401L);
        }

        return var0.getRGB();
    }

    private static int NoServerPackModule(int var0) {
        int var1 = id_3747.id_3748(1733488836);
        int var2 = var1 ^ 945247405;
        if ((var2 ^ var1) != 945247405) {
            int var10000 = Integer.rotateLeft(1594205289 ^ var1, 14) + -2045999118;
            var10000 = (int)(-7082180532455019697L ^ var1 ^ -1596381919443380545L);
        }

        return id_1738(var0);
    }

    private static float id_3781(int var0) {
        int var1 = 90399133;
        var1 = Integer.rotateLeft(var1 * -2124661447, 5) ^ 897737922;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -1439275941;
        if ((var2 ^ var1) != -1439275941) {
            int var10000 = (-1353382458 ^ var1) - -1419624785;
        }

        return Float.intBitsToFloat(var0);
    }

    private static class_4588 id_3771(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        int var5 = -1557075337;
        var5 = Integer.rotateLeft(var5 * -1021021477, 18) ^ 1762216796;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 10);
        var5 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var5, 17);
        int var6 = var5 ^ -261985863;
        if ((var6 ^ var5) != -261985863) {
            int var10000 = (1397916622 ^ var5) - -21587395;
        }

        return var0.method_22918(var1, var2, var3, var4);
    }

    private static float id_3778(float var0, float var1, float var2) {
        int var3 = -1584250410;
        var3 = Integer.rotateLeft(var3 * 1448891547, 8) ^ 754902876;
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 11);
        int var4 = var3 ^ -1651072745;
        if ((var4 ^ var3) != -1651072745) {
            int var10000 = (1006952641 ^ var3) + -1051636652;
        }

        return class_3532.method_16439(var0, var1, var2);
    }

    private static float id_3785(int var0) {
        int var1 = id_3747.id_3748(1015855063);
        int var2 = var1 ^ -228515123;
        if ((var2 ^ var1) != -228515123) {
            int var10000 = (Integer.rotateRight(-823290598 ^ var1, 12) + 321039713) * -823290597;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3746(float var0, float var1, float var2) {
        int var3 = -703220370;
        var3 = Integer.rotateLeft(var3 * 222869633, 13) ^ -1356081244;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var3, 2);
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ 1683298119;
        if ((var4 ^ var3) != 1683298119) {
            int var10000 = (-1304387031 ^ var3) + 1684092437;
        }

        return id_3797(var0, var1, var2);
    }

    private static float id_3783(float var0, float var1, float var2) {
        int var3 = -162411985;
        var3 = Integer.rotateLeft(var3 * 1395695281, 24) ^ 2013799622;
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 28);
        var3 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var3, 8);
        int var4 = var3 ^ -527175885;
        if ((var4 ^ var3) != -527175885) {
            int var10000 = (381822236 ^ var3) + -559583581;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static void id_3745() {
        int var0 = 947015142;
        var0 = Integer.rotateLeft(var0 * 232377929, 24) ^ -577637716;
        int var1 = var0 ^ -1733156364;
        if ((var1 ^ var0) != -1733156364) {
            int var10000 = (-1598002158 ^ var0) + 289718772;
        }

        Cls_834.id_0022();
    }

    private static float id_1715(int var0) {
        int var1 = -1270662724;
        var1 = Integer.rotateLeft(var1 * 1122278399, 4) ^ -975041459;
        var1 = Integer.rotateRight(var0 ^ var1, 21);
        int var2 = var1 ^ -976151555;
        if ((var2 ^ var1) != -976151555) {
            int var10000 = (1905402433 ^ var1) - -1878849137;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_3786(class_1657 var0) {
        int var1 = -904538717;
        var1 = Integer.rotateLeft(var1 * -648039087, 9) ^ 301045000;
        int var2 = var1 ^ 179546246;
        if ((var2 ^ var1) != 179546246) {
            int var10000 = (-1062830811 ^ var1) - -1027313719;
        }

        return var0.method_5799();
    }

    private static int id_3784(int var0, int var1) {
        int var2 = -1472401763;
        var2 = Integer.rotateLeft(var2 * 1716801605, 10) ^ 328218938;
        var2 = var0 ^ var2;
        int var3 = var2 ^ -1148459453;
        if ((var3 ^ var2) != -1148459453) {
            int var10000 = (330762462 ^ var2) + -605796157;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static float id_3780(int var0) {
        int var1 = 1022480228;
        var1 = Integer.rotateLeft(var1 * 1647869063, 11) ^ -1931181117;
        int var2 = var1 ^ 288169029;
        if ((var2 ^ var1) != 288169029) {
            int var10000 = (769446689 ^ var1) - 1799947335;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3779(int var0) {
        int var1 = id_3747.id_3748(1916189195);
        var1 = var0 ^ var1;
        int var2 = var1 ^ -647229426;
        if ((var2 ^ var1) != -647229426) {
            int var10000 = Integer.rotateLeft(-1420121595 ^ var1, 8) - -1000852010;
            var10000 = (int)(7631354207812250447L ^ var1 ^ -792489385957687807L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3751(int var0) {
        int var1 = id_3747.id_3748(-1032481474);
        var1 = Integer.rotateLeft(var0 ^ var1, 12);
        int var2 = var1 ^ -1301385517;
        if ((var2 ^ var1) != -1301385517) {
            int var10000 = Integer.rotateLeft(1880882157 ^ var1, 17) - -1748950802;
            var10000 = (int)(-5572828711384454321L ^ var1 ^ 6255644030877091971L);
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_3798(float var0, float var1, float var2) {
        int var3 = id_3747.id_3748(410851528);
        var3 = Float.floatToIntBits(var0) ^ var3;
        int var4 = var3 ^ -1938153850;
        if ((var4 ^ var3) != -1938153850) {
            int var10000 = Integer.rotateRight(-1811478962 ^ var3, 5) - -248028499;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    public static WingsModule id_3799() {
        int var0 = -1582048907;
        var0 = Integer.rotateLeft(var0 * -156353215, 10) ^ -1108489807;
        int var1 = var0 ^ 1429722884;
        if ((var1 ^ var0) != 1429722884) {
            int var10000 = (-192672143 ^ var0) - 604148278;
        }

        return id_3727;
    }

    private static float id_3782(int var0) {
        int var1 = id_3747.id_3748(451414921);
        var1 = Integer.rotateRight(var0 ^ var1, 23);
        int var2 = var1 ^ -1376536941;
        if ((var2 ^ var1) != -1376536941) {
            int var10000 = (Integer.rotateRight(-1222918886 ^ var1, 9) + 817464673) * -1222918885;
        }

        return Float.intBitsToFloat(var0);
    }

    private static Cls_349 id_3792(Cls_349 var0, Cls_349 var1, float var2) {
        int var3 = 67132705;
        var3 = Integer.rotateLeft(var3 * 411582031, 24) ^ -1049714931;
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 27);
        int var4 = var3 ^ 445975981;
        if ((var4 ^ var3) != 445975981) {
            int var10000 = (513101964 ^ var3) + -911275531;
        }

        return var0.id_0248(var1, var2);
    }
}
