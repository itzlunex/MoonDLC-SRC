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
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;

@ModuleInfo(name = "Line Glyphs", category = ModuleCategory.id_2775, desc = "Floating angular glyph lines in front of the player")
public class LineGlyphsModule extends ModuleBase {
    private static LineGlyphsModule id_2682;
    private final Cls_366 id_0234 = new Cls_366(this, "Count")
        .id_0154(Float.intBitsToFloat(Integer.reverse(-1534491537) ^ -1224634075))
        .id_0155(Float.intBitsToFloat(2061188438 + -932396374))
        .id_0156(Float.intBitsToFloat(1286452724 ^ 202225140))
        .id_0157(Float.intBitsToFloat(Integer.reverse(1917743535) ^ -1224576434));
    public final Cls_214 id_7761 = new Cls_214(this, "Slow Speed").id_0305(false);
    private final Cls_575 id_2765 = new Cls_575(this, "Color");
    private final Cls_743 id_7762 = new Cls_743(this.id_2765, "Theme").id_1416();
    private final Cls_743 id_6546 = new Cls_743(this.id_2765, "Rainbow");
    private final Cls_743 id_0846 = new Cls_743(this.id_2765, "Single");
    private final List<Cls_522> id_7763 = new ArrayList<>();
    public final Random id_6598 = new Random(-5165416610874059131L ^ -5165416610874099649L);
    private final Cls_255<Cls_024> id_7764 = this::id_6838;
    private final Cls_255<Cls_657> id_2881 = this::id_7765;
    private static final int id_7766 = 519026664;
    private static final int id_0706 = 1212293091;
    private static final int id_2490 = 660599657;
    private static final int id_7767 = -1662380055;
    private static final int q9t098vmtq1 = -1552567667;
    private static final int htij0uwf6f7 = -1705781167;

    public LineGlyphsModule() {
        id_2682 = this;
    }



    @Override
    public void nt() {
        int var1 = 1919778749;
        var1 = Integer.rotateLeft(var1 * -895775241, 28) ^ 611021856;
        int var2 = var1 ^ -26377540;
        if ((var2 ^ var1) != -26377540) {
            int var10000 = (-1946092287 ^ var1) - 1222237999;
        }

        this.id_7763.clear();
    }

    @Override
    public void nc() {
        int var1 = id_7768.id_7769(823464770);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ -1586455997;
        if ((var2 ^ var1) != -1586455997) {
            int var10000 = Integer.rotateLeft(-1872393983 ^ var1, 5) + -2136394150;
            var10000 = (int)(5969282970422668111L ^ var1 ^ -5546038792647276417L);
        }

        this.id_7763.clear();
    }

    private static int id_7677(int var0, int var1) {
        int var2 = 1783606212;
        var2 = Integer.rotateLeft(var2 * 1403824117, 16) ^ -575215949;
        var2 = var0 ^ var2;
        int var3 = var2 ^ 1304467730;
        if ((var3 ^ var2) != 1304467730) {
            int var10000 = (663696086 ^ var2) - 1343385620;
        }

        return Math.min(var0, var1);
    }

    private static class_243 id_7770(class_746 var0) {
        int var1 = id_7768.id_7769(-1492850871);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 6);
        int var2 = var1 ^ -1059742590;
        if ((var2 ^ var1) != -1059742590) {
            int var10000 = Integer.rotateRight(1741781963 ^ var1, 15) + -1766089520;
        }

        return var0.method_33571();
    }

    public int[] id_7771() {
        return new int[]{this.id_6598.nextInt(0, 4) * 90, this.id_6598.nextInt(-1, 2) * 90};
    }

    private int[] id_7772() {
        double var1 = 0.0;
        int var3 = 0;
        int var4 = 0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var13 = null;
        int var16 = 0;
        int var14 = 1408465277;
        var14 = Integer.rotateLeft(var14 * -1451728465, 4) ^ 2123220277;
        var14 = System.identityHashCode(this) ^ var14;
        int var15 = (int)(Integer.reverse(var14 ^ -789373408 ^ -1066121264) ^ 6763419945602922345L ^ 6763419945602922345L);

        while (true) {
            var16 = Integer.reverse(var15) ^ var14 ^ -1066121264;
            if (var16 == 7341665) {
                return var13;
            }

            if (var16 != -1773511796) {
                int var10000 = (Integer.rotateRight(239095670 ^ var14, 4) - -1104724347) * 239095671;
                if (var16 != 46233427) {
                    switch (var16) {
                        case -1986432170:
                            var10000 = Integer.rotateLeft(-861115859 ^ var14, 12) - -851543378;
                            var10000 = (int)(1017466139499096911L ^ var14 ^ 8453400649033953772L);
                            var4 = var3 + 1;

                            try {
                                if ((-3930154229052542221L ^ var14 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var15 = Integer.reverse(var14 ^ 443451155 ^ -1066121264) + 2071361013 - 2071361013;
                            } catch (ArithmeticException var22) {
                                var15 = (int)(Integer.reverse(var14 ^ 443451155 ^ -1066121264) ^ 3486137321687043763L ^ 3486137321687043763L);
                            }
                            break;
                        case -1317995537:
                            var10000 = Integer.rotateLeft(-1275928092 ^ var14, 9) - -825820713;
                            var15 = Integer.reverse(var14 ^ 898673808 ^ -1066121264);
                            var10000 = (Integer.rotateLeft(1717114741 ^ var14, 15) - 1764193894) * 1717114741;
                            var10000 = (int)(-6562948312405316785L ^ var14 ^ -8079313583043189754L);
                            var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) ^ -56241739 ^ -56241739;
                            var16++;
                            break;
                        case -789373408:
                            var10000 = (Integer.rotateLeft(-357288040 ^ var14, 16) + 1882217123) * -357288039;
                            var1 = ((Number)mc.field_1690.method_41808().method_41753()).doubleValue();
                            var3 = Math.round((float)(id_4107(mc.field_1724) - var1 * Double.longBitsToDouble(-6340176117573911749L ^ -7499853021621814469L)));
                            var4 = Math.round((float)(mc.field_1724.method_36454() + var1 * id_7773(2765237308564254758L ^ 1839747585139617830L))) + 1;
                            if (var4 <= var3) {
                                try {
                                    var16 -= 4;
                                    var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -1986432170 ^ -1066121264)));
                                } catch (UnsupportedOperationException var21) {
                                    var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -1986432170 ^ -1066121264)));
                                }
                            } else {
                                try {
                                    var16 += 4;
                                    if ((-7248993647955275541L ^ var14 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var15 = Integer.reverse(var14 ^ 443451155 ^ -1066121264);
                                } catch (IllegalStateException var20) {
                                    var15 = Integer.reverse(var14 ^ 443451155 ^ -1066121264) ^ -114668378 ^ -114668378;
                                }
                            }
                            break;
                        case -329730691:
                            var10000 = Integer.rotateLeft(845978816 ^ var14, 9) + 528783995;
                            var15 = Integer.reverse(var14 ^ 2064647469 ^ -1066121264);
                            var10000 = Integer.rotateLeft(973450593 ^ var14, 10) + 185441786;
                            var10000 = (int)(-524947137225233585L ^ var14 ^ -303848826388063041L);

                            try {
                                var16 -= 3;
                                if ((1753240188133566183L ^ var14 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) + 156882665 - 156882665;
                            } catch (NoSuchElementException var18) {
                                var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -789373408 ^ -1066121264)));
                            }
                            break;
                        case -176255252:
                            var10000 = Integer.rotateRight(-464447421 ^ var14, 15) + -1439723688;
                            var15 = Integer.reverse(var14 ^ -312085804 ^ -1066121264) + -134578188 - -134578188;
                            var10000 = (Integer.rotateRight(329425278 ^ var14, 5) - 1695493501) * 329425279;
                            var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) + -2147065584 - -2147065584;
                            break;
                        case 413724403:
                            var10000 = (Integer.rotateRight(-165512361 ^ var14, 17) - -762671420) * -165512361;
                            var15 = (int)(Integer.reverse(var14 ^ 1931852562 ^ -1066121264) ^ -2522013422524668061L ^ -2522013422524668061L);
                            var10000 = (Integer.rotateRight(396501971 ^ var14, 5) + -520096312) * 396501971;
                            var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -789373408 ^ -1066121264)));
                            break;
                        case 422831730:
                            var10000 = Integer.rotateLeft(-1451779540 ^ var14, 8) - -1982248305;
                            var15 = Integer.reverse(var14 ^ -999473521 ^ -1066121264);
                            var10000 = (Integer.rotateLeft(-1249461091 ^ var14, 9) - -5343682) * -1249461091;
                            var10000 = (int)(8589510868374711119L ^ var14 ^ -2868648814175501383L);
                            var10000 = (int)(-4337701412572296427L ^ var14 ^ 4208771519709194827L);
                            var15 = Integer.reverse(var14 ^ 1202174639 ^ -1066121264);
                            var10000 = (int)(6671752517325991019L ^ var14 ^ 6508015520899470588L);
                            var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) ^ 56998051 ^ 56998051;
                            var16 += 3;
                            break;
                        case 443451155:
                            var10000 = (Integer.rotateRight(-97116902 ^ var14, 18) + 1357587809) * -97116901;
                            var5 = Math.toRadians(this.id_6598.nextInt(var3, var4));
                            var7 = this.id_6598.nextInt(1820292265 - 1820292259, 360237550 + -360237526);
                            var9 = (int)(-(Math.sin(var5) * var7));
                            var10 = this.id_6598.nextInt(0, Integer.rotateLeft(1028407458 ^ 1028604066, 18));
                            var11 = (int)(Math.cos(var5) * var7);
                            class_243 var12 = id_7770(mc.field_1724);
                            var13 = new int[]{(int)var12.field_1352 + var9, (int)var12.field_1351 + var10, (int)var12.field_1350 + var11};
                            var10000 = (int)(-5473926730447813437L ^ var14 ^ -7766212388006607424L);
                            var15 = Integer.reverse(var14 ^ 7341665 ^ -1066121264);
                            break;
                        case 978727467:
                            var10000 = (Integer.rotateLeft(-728704748 ^ var14, 13) - -1041766233) * -728704747;
                            var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ 1963603124 ^ -1066121264)));
                            var10000 = Integer.rotateRight(1749877767 ^ var14, 16) - -1515119596;
                            var15 = (int)(Integer.reverse(var14 ^ -789373408 ^ -1066121264) ^ 7186522177045318963L ^ 7186522177045318963L);
                            var10000 = Integer.rotateLeft(1110300100 ^ var14, 11) - 132809207;
                            var16 -= 4;
                            break;
                        case 1798524004:
                            var10000 = Integer.rotateRight(-832381717 ^ var14, 12) + 39215024;
                            var15 = Integer.reverse(var14 ^ -1971463867 ^ -1066121264) ^ -1303858149 ^ -1303858149;
                            var10000 = Integer.rotateRight(-329798041 ^ var14, 16) - -1560560204;

                            try {
                                var16 -= 3;
                                var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) ^ -222249526 ^ -222249526;
                            } catch (IllegalStateException var19) {
                                var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264);
                            }

                            var16 -= 5;
                            break;
                        case 1949626185:
                            var10000 = Integer.rotateRight(-1439652085 ^ var14, 8) + -1606297200;
                            var15 = (int)(Integer.reverse(var14 ^ -1772427792 ^ -1066121264) ^ -8395404330822109539L ^ -8395404330822109539L);
                            var10000 = (Integer.rotateLeft(590004636 ^ var14, 7) - 1183519007) * 590004637;
                            var10000 = (int)(7431664989243684937L ^ var14 ^ -2689361922587532396L);
                            var15 = Integer.reverse(var14 ^ -1074340716 ^ -1066121264) + 1553701840 - 1553701840;
                            var10000 = (int)(-1122514476407955707L ^ var14 ^ -900957131062358775L);
                            var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) + -1317213966 - -1317213966;
                            var16++;
                            break;
                        default:
                            var10000 = (Integer.rotateRight(1910051550 ^ var14, 17) - -844699619) * 1910051551;
                            var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264) + 1233990670 - 1233990670;
                    }
                } else {
                    var10000 = Integer.rotateRight(1481709994 ^ var14, 14) + -1238385967;

                    try {
                        var16 += 2;
                        if ((2486572301128674155L ^ var14 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -789373408 ^ -1066121264)));
                    } catch (IllegalArgumentException var17) {
                        var15 = Integer.reverse(var14 ^ -789373408 ^ -1066121264);
                    }

                    var16 += 2;
                }
            } else {
                int var84 = (Integer.rotateLeft(862128345 ^ var14, 9) + 1029419394) * 862128345;
                var84 = (int)(-1021852141585372337L ^ var14 ^ -5712671978860032398L);
                var15 = (int)(Integer.reverse(var14 ^ -1256581716 ^ -1066121264) ^ -4271416299321160735L ^ -4271416299321160735L);
                var84 = (Integer.rotateRight(340298143 ^ var14, 5) - 2032552316) * 340298143;
                var15 = Integer.reverse(Integer.reverse(Integer.reverse(var14 ^ -789373408 ^ -1066121264)));
                var16 -= 5;
            }
        }
    }

    private static String id_7774(String var0, int var1, int var2, int var3) {
        int var6 = 2099609052;
        var6 = Integer.rotateLeft(var6 * -1654213809, 3) ^ -1343531271;
        var6 = var2 ^ var6;
        var6 = Integer.rotateLeft(var3 ^ var6, 19);
        int var7 = var6 ^ -431207121;
        if ((var7 ^ var6) != -431207121) {
            int var10000 = (-1687605005 ^ var6) + 1223595137;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1208678981 ^ var2 - var5) + id_0706, 19) ^ id_7766 + var5 * 1147859267);
        }

        return new String(var4);
    }

    public int[] id_1664(int[] var1, int[] var2, int var3) {
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] var13 = null;
        int var16 = 0;
        int var14 = -1808555478;
        var14 = Integer.rotateLeft(var14 * -944492675, 25) ^ 1573412514;
        var14 = Integer.rotateLeft(System.identityHashCode(this) ^ var14, 11);
        var14 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var14;
        int var15 = (int)(var14 - 369021591 ^ -3699057152279310902L ^ -3699057152279310902L);

        while (true) {
            switch (var14 - var15) {
                case -1802709414:
                    int var72 = (Integer.rotateLeft(-53821552 ^ var14, 18) + -1595223637) * -53821551;
                    var15 = var14 - -1187757813 ^ 537673028 ^ 537673028;
                    var72 = Integer.rotateRight(549736419 ^ var14, 7) + -64795720;
                    var15 = var14 - 369021591;
                    break;
                case -1148412147:
                    int var69 = (Integer.rotateLeft(1757490425 ^ var14, 16) + -1279127198) * 1757490425;
                    var69 = (int)(-6164439685946610865L ^ var14 ^ -506510809619695306L);
                    var11 = (int)(-(Math.sin(var4) * var8));
                    var12 = (int)(id_7775(var4) * var8);
                    var13 = new int[]{var1[0] + var11, var1[1] + var10, var1[2] + var12};
                    var15 = Integer.reverse(Integer.reverse(var14 - -40483684));
                    var69 = (Integer.rotateRight(-1835244490 ^ var14, 5) - -984759867) * -1835244489;
                    var16 += 3;
                    break;
                case -973051081:
                    int var65 = Integer.rotateRight(-1718711290 ^ var14, 6) - -1667197963;
                    var15 = (int)(var14 - 1520440907 ^ 2815191047533832501L ^ 2815191047533832501L);
                    var65 = Integer.rotateLeft(-366163452 ^ var14, 16) - 1607079351;
                    var65 = (int)(-5713690176379978499L ^ var14 ^ 3994126367634279608L);
                    var15 = Integer.reverse(Integer.reverse(var14 - -106134014));
                    var65 = (int)(5441951698578721108L ^ var14 ^ -7419221273792791846L);
                    var15 = Integer.reverse(Integer.reverse(var14 - 369021591));
                    var16 += 4;
                    break;
                case -846343680:
                    int var63 = Integer.rotateLeft(1831660013 ^ var14, 16) - 1020130030;
                    var63 = (int)(-5792113111404844209L ^ var14 ^ 8273256663939085037L);
                    var8 = 0.0;

                    try {
                        var16 -= 3;
                        if ((5863644423274606889L ^ var14 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var15 = (int)(var14 - -1148412147 ^ -7331682121157953794L ^ -7331682121157953794L);
                    } catch (IllegalStateException var22) {
                        var15 = (int)(var14 - -1148412147 ^ -4548696376607738006L ^ -4548696376607738006L);
                    }

                    var16 += 2;
                    break;
                case -603425171:
                    int var59 = Integer.rotateLeft(-191996659 ^ var14, 17) - -1583684658;
                    var59 = (int)(3908265964802992975L ^ var14 ^ 1950202787110961576L);
                    var15 = var14 - -1205167332 ^ -755035821 ^ -755035821;
                    var59 = (Integer.rotateLeft(-1675588647 ^ var14, 6) + -330396030) * -1675588647;
                    var59 = (int)(6814550848016018255L ^ var14 ^ -5280326414632414987L);
                    var15 = var14 - 369021591;
                    break;
                case -542678262:
                    int var56 = Integer.rotateLeft(-2134352823 ^ var14, 3) + -1667183598;
                    var56 = (int)(4790407734360337231L ^ var14 ^ 1844368195867715876L);
                    var15 = var14 - 637402297 ^ -533339742 ^ -533339742;
                    var56 = (Integer.rotateRight(-60508998 ^ var14, 18) + -1802534463) * -60508997;
                    var15 = (int)(var14 - 369021591 ^ 2175628738783400413L ^ 2175628738783400413L);
                    var16 -= 4;
                    break;
                case -160813767:
                    int var54 = Integer.rotateLeft(1231500581 ^ var14, 12) - -404943178;
                    var54 = (int)(-8370613804348413105L ^ var14 ^ -3800893937041229190L);

                    try {
                        var16--;
                        if ((-8822728253144542705L ^ var14 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var15 = var14 - 369021591 ^ 1997735678 ^ 1997735678;
                    } catch (UnsupportedOperationException var18) {
                        var15 = (int)(var14 - 369021591 ^ -5515681972763059318L ^ -5515681972763059318L);
                    }

                    var16 -= 2;
                    break;
                case -40483684:
                    return var13;
                case 100214340:
                    int var52 = (Integer.rotateRight(-1549592325 ^ var14, 7) + -719477344) * -1549592325;
                    var15 = (int)(var14 - 695353856 ^ 1222430776432515633L ^ 1222430776432515633L);
                    var52 = Integer.rotateRight(-1254883742 ^ var14, 9) + -173445863;
                    var15 = var14 - 369021591;
                    var16 += 2;
                    break;
                case 369021591:
                    int var51 = Integer.rotateRight(251691426 ^ var14, 4) + -714255911;
                    var4 = Math.toRadians(var2[0]);
                    var6 = id_7776(var2[1]);
                    var8 = var3;
                    var10 = (int)(Math.sin(var6) * var8);
                    if (var6 != 0.0) {
                        try {
                            var16--;
                            var15 = (int)(var14 - -846343680 ^ 8231005413678954179L ^ 8231005413678954179L);
                        } catch (UnsupportedOperationException var21) {
                            var15 = (int)(var14 - -846343680 ^ 8435905484079766789L ^ 8435905484079766789L);
                        }

                        var16 -= 5;
                    } else {
                        try {
                            var15 = (int)(var14 - -1148412147 ^ -8889899099336288245L ^ -8889899099336288245L);
                        } catch (NoSuchElementException var20) {
                            var15 = (int)(var14 - -1148412147 ^ -4198555774890453327L ^ -4198555774890453327L);
                        }

                        var16 += 3;
                    }
                    break;
                case 473917415:
                    int var48 = Integer.rotateLeft(-1931132371 ^ var14, 4) - 337683118;
                    var48 = (int)(5645240212064103247L ^ var14 ^ 2688793125999686014L);
                    var15 = var14 - -1703674597;
                    var48 = Integer.rotateLeft(871540544 ^ var14, 9) + 1321197563;
                    var15 = var14 - 369021591 ^ -20700295 ^ -20700295;
                    break;
                case 648507300:
                    int var45 = Integer.rotateLeft(1468826505 ^ var14, 13) + -1637774126;
                    var45 = (int)(-7692660861716599985L ^ var14 ^ -6478283915513002067L);
                    var15 = var14 - 1614620039 ^ -1156332387 ^ -1156332387;
                    var45 = Integer.rotateLeft(1818789732 ^ var14, 16) - 621151319;

                    try {
                        var16--;
                        if ((-2403554806379383971L ^ var14 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var15 = Integer.reverse(Integer.reverse(var14 - 369021591));
                    } catch (NoSuchElementException var17) {
                        var15 = var14 - 369021591 + 972805526 - 972805526;
                    }

                    var16 += 5;
                    break;
                case 684199686:
                    int var42 = Integer.rotateLeft(-1702772116 ^ var14, 6) - -1173083569;
                    var15 = var14 - -89963354;
                    var42 = Integer.rotateLeft(-1843752499 ^ var14, 5) - -1248508146;
                    var42 = (int)(5811965619814591311L ^ var14 ^ -9038580303673095039L);

                    try {
                        var16 -= 5;
                        var15 = (int)(var14 - 369021591 ^ -5937319210882488373L ^ -5937319210882488373L);
                    } catch (UnsupportedOperationException var19) {
                        var15 = Integer.reverse(Integer.reverse(var14 - 369021591));
                    }

                    var16 -= 5;
                    break;
                case 1199984749:
                    int var40 = (Integer.rotateLeft(1190855540 ^ var14, 11) - -1664939449) * 1190855541;
                    var15 = var14 - 369021591 ^ 1848523800 ^ 1848523800;
                    var40 = Integer.rotateRight(1800242510 ^ var14, 16) - 46187437;
                    break;
                case 1675219915:
                    int var38 = (Integer.rotateLeft(-1799920491 ^ var14, 5) - 110284102) * -1799920491;
                    var38 = (int)(6198583285716937551L ^ var14 ^ 7503141127658734042L);
                    var15 = var14 - 369021591;
                    var16 += 2;
                    break;
                default:
                    int var10000 = Integer.rotateRight(908879043 ^ var14, 9) + -1816276264;
                    var15 = var14 - 369021591;
            }
        }
    }

    private static double id_3556(double var0, double var2) {
        int var4 = 1051056544;
        var4 = Integer.rotateLeft(var4 * 1840148969, 25) ^ -1439741486;
        var4 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var4, 22);
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var4, 17);
        int var5 = var4 ^ -1025621796;
        if ((var5 ^ var4) != -1025621796) {
            int var10000 = (-59008644 ^ var4) + -1272789107;
        }

        return Math.min(var0, var2);
    }

    private static String[] gt81mwjeei75(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_4107(class_746 var0) {
        int var1 = -110910231;
        var1 = Integer.rotateLeft(var1 * -1500378439, 15) ^ 1567401772;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 444272340;
        if ((var2 ^ var1) != 444272340) {
            int var10000 = (-484922819 ^ var1) - 805079740;
        }

        return var0.method_36454();
    }

    private static double id_7777(class_243 var0, class_243 var1) {
        int var2 = 103604952;
        var2 = Integer.rotateLeft(var2 * 2140573629, 24) ^ 1675671032;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1921887139;
        if ((var3 ^ var2) != -1921887139) {
            int var10000 = (-1956727163 ^ var2) - 430498562;
        }

        return var0.method_1022(var1);
    }

    private static CallSite id_0387(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -565714997;
            var15 = Integer.rotateLeft(var15 * -1827192955, 27) ^ -1019930716;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 14);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 24);
            int var16 = var15 ^ 464742745;
            if ((var16 ^ var15) != 464742745) {
                int var10000 = (-973818222 ^ var15) + -598641087;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_2490 ^ var1.hashCode() ^ var5 + id_7767 + var8 * 1909807613) + id_2490) ^ id_7767);
            }

            String[] var9 = id_7778(new String(var7));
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

    private void id_7779(class_4587 var1, List var2, Cls_522 var3, class_243 var4, int var5, float var6, float var7) {
        if (!(var6 <= 0.01F)) {
            RenderSystem.lineWidth(var6);
            class_287 var8 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);
            Matrix4f var9 = var1.method_23760().method_23761();
            int var10 = var5;

            for (int var11 = 0; var11 < var2.size(); var11++) {
                class_243 var12 = (class_243)var2.get(var11);
                float var13 = var3.id_7780() * (0.25F + (float)var11 / var2.size() / 1.75F) * var7;
                Color var14 = this.id_7781(var10, var13);
                var8.method_22918(
                        var9,
                        (float)(var12.field_1352 - var4.field_1352),
                        (float)(var12.field_1351 - var4.field_1351),
                        (float)(var12.field_1350 - var4.field_1350)
                    )
                    .method_1336(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha());
                var10 += 180;
            }

            class_9801 var15 = var8.method_60794();
            if (var15 != null) {
                class_286.method_43433(var15);
            }
        }
    }

    private Color id_7781(int var1, float var2) {
        int var7 = -37042921;
        var7 = Integer.rotateLeft(var7 * -1337561751, 9) ^ 49256083;
        var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 28);
        var7 = Integer.rotateLeft(var1 ^ var7, 27);
        int var8 = var7 ^ -353965370;
        if ((var8 ^ var7) != -353965370) {
            int var10000 = (388771793 ^ var7) + 1884228541;
        }

        String var4 = id_6146(id_7782(this.id_2765));
        byte var5 = -1;
        switch (id_7783(var4)) {
            case -1818398616:
                if (var4.equals("Single")) {
                    var5 = 1;
                }
                break;
            case -1656737386:
                if (id_7784(var4, "Rainbow")) {
                    var5 = 0;
                }
        }
        Color var3 = switch (var5) {
            case 0 -> {
                float var6 = ((float)System.currentTimeMillis() / Float.intBitsToFloat(105405596 + 995599204) + var1 * 2.0F)
                    % Float.intBitsToFloat(-1369955526 - 1789141818)
                    / Float.intBitsToFloat(1307299192 ^ 241159544);
                yield Color.getHSBColor(var6, 1.0F, 1.0F);
            }
            case 1 -> Cls_217.id_1905();
            default -> Cls_217.id_1860(var1);
        };
        int var9 = Math.max(0, id_7677(1019056141 ^ 1019056370, (int)(var2 * Float.intBitsToFloat(-1847385341 + -1315185411))));
        return new Color(var3.getRed(), var3.getGreen(), id_7785(var3), var9);
    }

    private void id_7786() {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            this.id_7763.removeIf(Cls_522::id_7787);
            int var1 = (int)this.id_0234.id_1840();

            while (this.id_7763.size() > var1) {
                this.id_7763.removeFirst();
            }

            int var2 = 8;

            while (var2-- > 0 && this.id_7763.size() < var1) {
                this.id_7763.add(new Cls_522(this, this.id_7772(), this.id_6598.nextInt(7, 13)));
            }

            this.id_7763.forEach(Cls_522::Cls_073);
        } else {
            this.id_7763.clear();
        }
    }

    private void id_6716(class_4587 var1, float var2) {
        if (!this.id_7763.isEmpty() && mc.field_1773 != null) {
            class_243 var3 = mc.field_1773.method_19418().method_19326();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(class_10142.field_53876);
            int var4 = 0;

            for (Cls_522 var6 : this.id_7763) {
                List var7 = var6.id_7788(var2);
                if (var7.size() < 2) {
                    var4++;
                } else {
                    float var8 = this.id_7789(var6, var3);
                    this.id_7779(var1, var7, var6, var3, var4, var8 * 3.0F, 0.35F);
                    this.id_7779(var1, var7, var6, var3, var4, var8, 1.0F);
                    var4++;
                }
            }

            RenderSystem.lineWidth(1.0F);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
        }
    }

    private void id_7765(Cls_657 var1) {
        int var2 = id_7768.id_7769(-241022653);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 11);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 221110077;
        if ((var3 ^ var2) != 221110077) {
            int var10000 = (Integer.rotateRight(-57698690 ^ var2, 18) - -1715414915) * -57698689;
        }

        this.id_6716(var1.id_0335(), var1.id_0333());
    }

    private void id_6838(Cls_024 var1) {
        int var2 = -1907595726;
        var2 = Integer.rotateLeft(var2 * 800053117, 18) ^ 2032053302;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 11);
        int var3 = var2 ^ -1532144394;
        if ((var3 ^ var2) != -1532144394) {
            int var10000 = (719401668 ^ var2) - -420642382;
        }

        this.id_7786();
    }

    private float id_7789(Cls_522 var1, class_243 var2) {
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;
        int var11 = 0;
        int var9 = -137518548;
        var9 = Integer.rotateLeft(var9 * 763196499, 23) ^ 456554573;
        var9 = System.identityHashCode(this) ^ var9;
        int var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ 2118911486 ^ -1098064621)));

        while (true) {
            switch (Integer.reverse(var10) ^ var9 ^ -1098064621) {
                case -1907761207:
                    int var66 = Integer.rotateLeft(1049139617 ^ var9, 10) + -1763165766;
                    var66 = (int)(-271843683679802545L ^ var9 ^ -7905924997389462107L);
                    var10 = Integer.reverse(var9 ^ 1622488029 ^ -1098064621);
                    var66 = Integer.rotateLeft(472143200 ^ var9, 6) + 1824781787;
                    var66 = (int)(-3909410559620171214L ^ var9 ^ 787846160114138796L);
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) + -1083870802 - -1083870802;
                    var11 -= 5;
                    break;
                case -1870144838:
                    int var63 = (Integer.rotateLeft(-171172719 ^ var9, 17) + -938142518) * -171172719;
                    var63 = (int)(3998829971623963471L ^ var9 ^ -7482586632416541908L);
                    var10 = (int)(Integer.reverse(var9 ^ -2038615592 ^ -1098064621) ^ 6898880466142074341L ^ 6898880466142074341L);
                    var63 = (Integer.rotateRight(899214591 ^ var9, 9) - -2115874276) * 899214591;
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) + -1043135039 - -1043135039;
                    var11 += 3;
                    break;
                case -1773243349:
                    int var61 = (Integer.rotateRight(-351686957 ^ var9, 16) + 2055850696) * -351686957;
                    var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ -739608684 ^ -1098064621)));
                    var61 = (Integer.rotateRight(-1255011814 ^ var9, 9) + -177416095) * -1255011813;
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) + -1339902240 - -1339902240;
                    break;
                case -1225686266:
                    int var58 = Integer.rotateRight(1630468098 ^ var9, 15) + -921852039;
                    var58 = (int)(-5097237821950496233L ^ var9 ^ 1088412449256300372L);
                    var10 = Integer.reverse(var9 ^ -822481995 ^ -1098064621) + 431323470 - 431323470;
                    var58 = (int)(2303335223762711764L ^ var9 ^ -3229737645897706945L);
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) + 1346364777 - 1346364777;
                    var11 += 2;
                    break;
                case -799695144:
                    int var55 = (Integer.rotateRight(-372591846 ^ var9, 16) + 1407799137) * -372591845;
                    var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ -1462920813 ^ -1098064621)));
                    var55 = (Integer.rotateRight(1811419807 ^ var9, 16) - 392683644) * 1811419807;
                    var10 = Integer.reverse(var9 ^ -1083881135 ^ -1098064621);
                    var55 = (Integer.rotateRight(-810808233 ^ var9, 12) - 707993028) * -810808233;
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) + 1328121436 - 1328121436;
                    var11 += 5;
                    break;
                case -599490594:
                    int var54 = (Integer.rotateRight(-1139764358 ^ var9, 10) + -899712255) * -1139764357;

                    try {
                        var11 += 4;
                        var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) ^ 512310237 ^ 512310237;
                    } catch (IllegalStateException var12) {
                        var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621) ^ -1927175071 ^ -1927175071;
                    }

                    var11 += 5;
                    break;
                case -501439662:
                    int var52 = Integer.rotateRight(794883715 ^ var9, 8) + -1055164136;
                    int[] var3 = (int[])var1.id_7308.getFirst();
                    class_243 var4 = new class_243(var3[0], var3[1], var3[2]);
                    var5 = id_7777(var2, var4);
                    var7 = (float)id_7790(0.0, id_3556(1.0, 1.0 - var5 / Double.longBitsToDouble(-756149991330837265L ^ -5353199310969271057L)));
                    var8 = Float.intBitsToFloat(21558988 - -1020306126) + Float.intBitsToFloat(Integer.reverse(2134262973) ^ -49018216) * var7;
                    var10 = Integer.reverse(var9 ^ 1839589607 ^ -1098064621) ^ -1699057223 ^ -1699057223;
                    var52 = (Integer.rotateRight(-1370384426 ^ var9, 8) - 541000229) * -1370384425;
                    var10 = Integer.reverse(var9 ^ 1399809994 ^ -1098064621);
                    var11 += 3;
                    break;
                case -160328456:
                    int var46 = (Integer.rotateLeft(177030773 ^ var9, 4) - 1266231142) * 177030773;
                    var46 = (int)(-4017236945987638449L ^ var9 ^ 3305786274949381550L);
                    var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ -629348262 ^ -1098064621)));
                    var46 = Integer.rotateLeft(-405508919 ^ var9, 15) + 387369874;
                    var46 = (int)(2695055780923894607L ^ var9 ^ 8689839629470918428L);
                    var46 = (int)(-8828938478248038064L ^ var9 ^ 7135501491674457891L);
                    var10 = Integer.reverse(var9 ^ -31844541 ^ -1098064621) + -616666360 - -616666360;
                    var46 = (int)(-6330111467254996270L ^ var9 ^ 2819701919134711196L);
                    var10 = (int)(Integer.reverse(var9 ^ 2118911486 ^ -1098064621) ^ -5804606301987046207L ^ -5804606301987046207L);
                    var11--;
                    break;
                case 1011926588:
                    int var43 = Integer.rotateRight(794476203 ^ var9, 8) + -1067797008;
                    var10 = Integer.reverse(var9 ^ 1990263343 ^ -1098064621) ^ 1817181337 ^ 1817181337;
                    var43 = Integer.rotateLeft(904849089 ^ var9, 9) + -1941204838;
                    var43 = (int)(-622542400646747313L ^ var9 ^ 7820644901388305257L);

                    try {
                        var11 -= 3;
                        if ((8985112607854549697L ^ var9 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621);
                    } catch (IllegalArgumentException var13) {
                        var10 = (int)(Integer.reverse(var9 ^ 2118911486 ^ -1098064621) ^ 858190520337256217L ^ 858190520337256217L);
                    }

                    var11 += 2;
                    break;
                case 1019332597:
                    int var41 = Integer.rotateLeft(842974312 ^ var9, 9) + 435644371;
                    var10 = (int)(Integer.reverse(var9 ^ -257343916 ^ -1098064621) ^ 6578554725063963963L ^ 6578554725063963963L);
                    var41 = Integer.rotateRight(1009711530 ^ var9, 10) + 1309530833;
                    var10 = Integer.reverse(var9 ^ 2118911486 ^ -1098064621);
                    var11++;
                    break;
                case 1399809994:
                    return var8;
                case 1457429800:
                    int var39 = (Integer.rotateLeft(-230257448 ^ var9, 17) + 1525198179) * -230257447;
                    var8 = 1.0F;
                    var10 = Integer.reverse(var9 ^ -1156245861 ^ -1098064621) ^ -705802902 ^ -705802902;
                    var39 = Integer.rotateRight(789305902 ^ var9, 8) - -1228076339;
                    var10 = Integer.reverse(var9 ^ 1399809994 ^ -1098064621) + -1331783652 - -1331783652;
                    var11 += 5;
                    break;
                case 1661223072:
                    int var37 = Integer.rotateRight(-1333131162 ^ var9, 9) - 1695851413;
                    var10 = Integer.reverse(var9 ^ 83492645 ^ -1098064621) + -858598353 - -858598353;
                    var37 = (Integer.rotateLeft(2081237872 ^ var9, 18) + 167109067) * 2081237873;
                    var10 = (int)(Integer.reverse(var9 ^ 2118911486 ^ -1098064621) ^ 3339568258553184366L ^ 3339568258553184366L);
                    var11 += 5;
                    break;
                case 2118911486:
                    int var34 = (Integer.rotateRight(-317906629 ^ var9, 16) + -1191926432) * -317906629;
                    if (var1.id_7308.isEmpty()) {
                        var34 = (int)(-3407581135786056708L ^ var9 ^ 6013845915056344250L);
                        var10 = Integer.reverse(var9 ^ -2128634612 ^ -1098064621);
                        var34 = (int)(-8537990756451630706L ^ var9 ^ 1169133736856043220L);
                        var10 = Integer.reverse(var9 ^ 1457429800 ^ -1098064621);
                        var11 -= 5;
                    } else {
                        try {
                            var11++;
                            var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ -501439662 ^ -1098064621)));
                        } catch (IllegalArgumentException var14) {
                            var10 = (int)(Integer.reverse(var9 ^ -501439662 ^ -1098064621) ^ 5230588842543726024L ^ 5230588842543726024L);
                        }

                        var11 -= 4;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateLeft(774757281 ^ var9, 8) + -1679083590;
                    var10000 = (int)(-1396268045917951153L ^ var9 ^ 1605677415617033455L);
                    var10 = Integer.reverse(Integer.reverse(Integer.reverse(var9 ^ 2118911486 ^ -1098064621)));
            }
        }
    }

    private static CallSite e00wkboy(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ q9t098vmtq1 ^ var1.hashCode() ^ var5 + htij0uwf6f7 ^ var8 * 770056313 ^ q9t098vmtq1, 23)
                        ^ htij0uwf6f7
                );
            }

            String[] var9 = gt81mwjeei75(new String(var7));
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

    public int[] id_7791(int[] var1) {
        int var2 = var1[0];
        int var3 = var1[1];
        int var4 = var3;

        for (int var5 = 150; var5 > 0 && Math.abs(var4 - var3) != 90; var5--) {
            var4 = this.id_6598.nextInt(-2, 2) * 90;
        }

        int var7 = var2;

        for (int var6 = 5; var6 > 0 && Math.abs(var7 - var2) != 90; var6--) {
            var7 = this.id_6598.nextInt(0, 4) * 90;
        }

        return new int[]{var7, var4};
    }

    private static double id_7775(double var0) {
        int var2 = -752603700;
        var2 = Integer.rotateLeft(var2 * -2111439729, 18) ^ 2056904822;
        var2 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var2, 3);
        int var3 = var2 ^ 278224091;
        if ((var3 ^ var2) != 278224091) {
            int var10000 = (-1011781353 ^ var2) - 1861875133;
        }

        return Math.cos(var0);
    }

    private static double id_7773(long var0) {
        int var2 = 995164104;
        var2 = Integer.rotateLeft(var2 * -1175811607, 23) ^ -1858130041;
        int var3 = var2 ^ 1419661317;
        if ((var3 ^ var2) != 1419661317) {
            int var10000 = (1875816397 ^ var2) - -1687777043;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_7785(Color var0) {
        int var1 = 1237515389;
        var1 = Integer.rotateLeft(var1 * 608592649, 10) ^ -133096056;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 333086096;
        if ((var2 ^ var1) != 333086096) {
            int var10000 = (1511555565 ^ var1) + 986093944;
        }

        return var0.getBlue();
    }

    private static int id_7783(String var0) {
        int var1 = -1333707799;
        var1 = Integer.rotateLeft(var1 * 1597452511, 26) ^ -1820350719;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -509668818;
        if ((var2 ^ var1) != -509668818) {
            int var10000 = (1360931271 ^ var1) - -1540454799;
        }

        return var0.hashCode();
    }

    private static String id_7792(String var0, int var1, int var2, int var3) {
        int var4 = 546800624;
        var4 = Integer.rotateLeft(var4 * -2067268021, 7) ^ 534749423;
        var4 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var4, 6);
        var4 = var1 ^ var4;
        int var5 = var4 ^ -1420111929;
        if ((var5 ^ var4) != -1420111929) {
            int var10000 = (-1949479881 ^ var4) - 510110825;
        }

        return id_7774(var0, var1, var2, var3);
    }

    private static String[] id_7778(String var0) {
        int var1 = -1451939380;
        var1 = Integer.rotateLeft(var1 * 406744863, 15) ^ -1111091396;
        int var2 = var1 ^ 700006803;
        if ((var2 ^ var1) != 700006803) {
            int var10000 = (-2134087585 ^ var1) + 1085719946;
        }

        return var0.split("\u0002\u0015", -1);
    }

    private static double id_7790(double var0, double var2) {
        int var4 = 3324107;
        var4 = Integer.rotateLeft(var4 * 960591753, 22) ^ -1521106235;
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var4, 21);
        int var5 = var4 ^ 1176194920;
        if ((var5 ^ var4) != 1176194920) {
            int var10000 = (1177155491 ^ var4) + 1595967785;
        }

        return Math.max(var0, var2);
    }

    private static Cls_743 id_7782(Cls_575 var0) {
        int var1 = id_7768.id_7769(61117999);
        int var2 = var1 ^ 1122480032;
        if ((var2 ^ var1) != 1122480032) {
            int var10000 = Integer.rotateRight(1094924687 ^ var1, 11) - -343828596;
        }

        return var0.id_0343();
    }

    private static double id_7776(double var0) {
        int var2 = 509317364;
        var2 = Integer.rotateLeft(var2 * 835830313, 24) ^ 108553493;
        var2 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var2, 7);
        int var3 = var2 ^ -300631581;
        if ((var3 ^ var2) != -300631581) {
            int var10000 = (-263247593 ^ var2) + -565241912;
        }

        return Math.toRadians(var0);
    }

    public static LineGlyphsModule id_7793() {
        int var0 = id_7768.id_7769(-727317337);
        int var1 = var0 ^ -847966986;
        if ((var1 ^ var0) != -847966986) {
            int var10000 = (Integer.rotateLeft(433260625 ^ var0, 6) + 619421962) * 433260625;
            var10000 = (int)(-2638644923207455921L ^ var0 ^ -5645117984449488110L);
        }

        return id_2682;
    }

    private static boolean id_7784(String var0, Object var1) {
        int var2 = 1612659602;
        var2 = Integer.rotateLeft(var2 * -1996029863, 23) ^ 953455668;
        int var3 = var2 ^ 994423936;
        if ((var3 ^ var2) != 994423936) {
            int var10000 = (1532661522 ^ var2) - -1124905845;
        }

        return var0.equals(var1);
    }

    private static String id_6146(Cls_743 var0) {
        int var1 = 1387212895;
        var1 = Integer.rotateLeft(var1 * 1632197337, 6) ^ -588904218;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -1664990845;
        if ((var2 ^ var1) != -1664990845) {
            int var10000 = (-831688228 ^ var1) + 411916758;
        }

        return var0.getName();
    }
}
