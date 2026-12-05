package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_5944;
import net.minecraft.class_630;
import net.minecraft.class_6367;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class Cls_020 {
    private static final class_10156 Cls_026 = null;
    private static final class_10156 id_0723 = null;
    private static final class_10156 id_0724 = null;
    private static final class_10156 id_0725 = null;
    private static final Map id_0726 = new java.util.HashMap();
    private static final Map id_0727 = new java.util.HashMap();
    private static final Field id_0728 = null;
    private static final Field id_0729 = null;
    private class_6367 id_0730;
    private long id_0731 = 6875850632202140778L ^ -2347521404652635030L;
    private static final int id_0365 = 967540057;
    private static final int Cls_437 = 653626740;
    private static final int Cls_744 = 420727896;
    private static final int id_0732 = -352741169;
    private static final int q8b94tx = 404240766;
    private static final int qxh7t5pw = 1771656115;

    public Cls_020() {
    }



    private static String Cls_163(String var0, int var1, int var2, int var3) {
        int var4 = id_0736.Cls_577(1185301359);
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var1 ^ var4;
        int var5 = var4 ^ -246355810;
        if ((var5 ^ var4) != -246355810) {
            int var10000 = (Integer.rotateLeft(-1208570895 ^ var4, 9) + 1262252394) * -1208570895;
            var10000 = (int)(8449885175253625679L ^ var4 ^ -655129597322901671L);
        }

        return id_0737(var0, var1, var2, var3);
    }

    private Cls_401 id_0738(class_4665 var1, float var2, float var3, float var4, class_243 var5) {
        int var14 = -1539490857;
        var14 = Integer.rotateLeft(var14 * -359297237, 12) ^ 2090163990;
        var14 = System.identityHashCode(this) ^ var14;
        var14 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var14;
        int var15 = var14 ^ 916047715;
        if ((var15 ^ var14) != 916047715) {
            int var10000 = (-1834681164 ^ var14) - -1018958451;
        }

        Vector3f var6 = var1.method_23761().transformPosition(var2, var3, var4, new Vector3f());
        double var7 = var6.x + var5.field_1352;
        double var9 = var6.y + var5.field_1351;
        double var11 = var6.z + var5.field_1350;
        Vector2f var13 = Cls_047.id_0701(var7, var9, var11);
        return !this.id_0739(var13)
            ? new Cls_401(var2, var3, var4, this.id_0740(var2, var4), this.id_0741(var3), true)
            : new Cls_401(var2, var3, var4, this.id_0742(var13), this.id_0743(var13), true);
    }

    private void id_0744(int var1, int var2) {
        int var5 = 0;
        int var3 = -1688586059;
        var3 = Integer.rotateLeft(var3 * -1942151085, 22) ^ -1520389327;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = 45129284 * -1219085323 + -444858994 ^ var3;

        while (true) {
            var5 = ((var4 ^ var3) - -444858994) * -1563404195;
            if (var5 == -2141921797) {
                int var10000 = (Integer.rotateLeft(-896503600 ^ var3, 12) + -1948563349) * -896503599;
                var4 = 833184366 * -1219085323 + -444858994 ^ var3 ^ -2101416112 ^ -2101416112;
                var10000 = (Integer.rotateRight(-707173517 ^ var3, 13) + -374298072) * -707173517;
                if (!id_0736.id_0745(var3, 651929317)) {
                    var10000 = Integer.rotateLeft(611006625 ^ var3, 7) + 1834580666;
                    var10000 = (int)(-1812251777612584113L ^ var3 ^ -3438354167037927326L);
                }

                var4 = Integer.reverse(Integer.reverse(45129284 * -1219085323 + -444858994 ^ var3));
            } else if (var5 != -587393061) {
                int var48 = (Integer.rotateRight(626820339 ^ var3, 7) + -1970161496) * 626820339;
                if (var5 != -507995247) {
                    if (var5 != -242442120) {
                        if (var5 != 207479206) {
                            switch (var5) {
                                case -2025587723:
                                    var48 = (Integer.rotateRight(-1330437762 ^ var3, 9) - 1779346813) * -1330437761;
                                    Cls_834.id_0022();

                                    try {
                                        var5--;
                                        if ((-2318690431161638639L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = (int)(-587393061 * -1219085323 + -444858994 ^ var3 ^ 502580863370655112L ^ 502580863370655112L);
                                    } catch (IllegalStateException var12) {
                                        var4 = (-587393061 * -1219085323 + -444858994 ^ var3) + -586576750 - -586576750;
                                    }

                                    var5 -= 5;
                                    break;
                                case -1857774864:
                                    var48 = (Integer.rotateLeft(664832476 ^ var3, 7) - -791785249) * 664832477;
                                    if (id_0736.id_0745(var3, -1762376153)) {
                                        var48 = Integer.rotateRight(-1807427485 ^ var3, 5) + -122432712;
                                    }

                                    var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ -1861258877449298839L ^ -1861258877449298839L);
                                    var5 += 2;
                                    break;
                                case -1647091738:
                                    var48 = (Integer.rotateRight(1033600982 ^ var3, 10) - 2050103845) * 1033600983;
                                    if (!id_0736.id_0745(var3, -1728106454)) {
                                        var48 = Integer.rotateRight(-1706054034 ^ var3, 6) - -1274823027;
                                    }

                                    var4 = (45129284 * -1219085323 + -444858994 ^ var3) + 1968958719 - 1968958719;
                                    var5 += 5;
                                    break;
                                case -1495458855:
                                    var48 = Integer.rotateLeft(-617230560 ^ var3, 14) + -1881033701;
                                    if (this.id_0730.field_1482 != var1) {
                                        var48 = (int)(-3174515476599107125L ^ var3 ^ 5227652338821368370L);
                                        var4 = (1643729545 * -1219085323 + -444858994 ^ var3) + 1914210566 - 1914210566;
                                        var48 = (int)(-2693420492989249275L ^ var3 ^ -1884416079016748817L);
                                        var4 = -507995247 * -1219085323 + -444858994 ^ var3;
                                        var5 += 2;
                                    } else {
                                        try {
                                            var5 -= 4;
                                            if ((4037068454563301311L ^ var3 | 1L) == 0L) {
                                                throw new ArithmeticException();
                                            }

                                            var4 = 842262962 * -1219085323 + -444858994 ^ var3 ^ -108655406 ^ -108655406;
                                        } catch (ArithmeticException var10) {
                                            var4 = 842262962 * -1219085323 + -444858994 ^ var3 ^ -519439894 ^ -519439894;
                                        }
                                    }
                                    break;
                                case -1450510915:
                                    var48 = Integer.rotateLeft(-2102980000 ^ var3, 3) + -694626085;
                                    this.id_0730 = new class_6367(var1, var2, false);
                                    var48 = (int)(8092831876728230181L ^ var3 ^ -424075021230715570L);
                                    var4 = 99715853 * -1219085323 + -444858994 ^ var3;
                                    var5 += 4;
                                    break;
                                case -1400076839:
                                    var48 = (Integer.rotateRight(141379250 ^ var3, 4) + 161033929) * 141379251;
                                    this.id_0730 = new class_6367(var1, var2, false);

                                    try {
                                        var5 -= 3;
                                        if ((-8969976473791611807L ^ var3 | 1L) == 0L) {
                                            throw new NoSuchElementException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(99715853 * -1219085323 + -444858994 ^ var3));
                                    } catch (NoSuchElementException var13) {
                                        var4 = (99715853 * -1219085323 + -444858994 ^ var3) + -1028276917 - -1028276917;
                                    }

                                    var5 -= 4;
                                    break;
                                case -594862142:
                                    var48 = (Integer.rotateLeft(-315968368 ^ var3, 16) + -1131840341) * -315968367;
                                    var4 = (int)(-1884779989 * -1219085323 + -444858994 ^ var3 ^ -8889489747709162288L ^ -8889489747709162288L);
                                    var48 = Integer.rotateLeft(1142356716 ^ var3, 11) - 1126564303;
                                    if (id_0736.id_0745(var3, -1199462637)) {
                                        var48 = (Integer.rotateRight(-1171179177 ^ var3, 10) - -1873571644) * -1171179177;
                                    }

                                    var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ -3318884056911843759L ^ -3318884056911843759L);
                                    break;
                                case -123774810:
                                    var48 = (Integer.rotateRight(-1957284361 ^ var3, 4) - -473028572) * -1957284361;
                                    var4 = (-2007591885 * -1219085323 + -444858994 ^ var3) + 729726624 - 729726624;
                                    var48 = (Integer.rotateRight(-714797770 ^ var3, 13) - -610649915) * -714797769;
                                    var48 = (int)(4381511279891248109L ^ var3 ^ 9216122003696505933L);
                                    var4 = (45129284 * -1219085323 + -444858994 ^ var3) + -2083454182 - -2083454182;
                                    break;
                                case 45129284:
                                    var48 = (Integer.rotateLeft(1072020952 ^ var3, 10) + -1053844381) * 1072020953;
                                    if (Cls_834.id_0021()) {
                                        try {
                                            var5 -= 4;
                                            var4 = Integer.reverse(Integer.reverse(-587393061 * -1219085323 + -444858994 ^ var3));
                                        } catch (UnsupportedOperationException var9) {
                                            var4 = -587393061 * -1219085323 + -444858994 ^ var3;
                                        }
                                    } else {
                                        var4 = Integer.reverse(Integer.reverse(-2025587723 * -1219085323 + -444858994 ^ var3));
                                        var48 = (Integer.rotateRight(2037757174 ^ var3, 18) - -1180792571) * 2037757175;
                                        var5 -= 3;
                                    }
                                    break;
                                case 99715853:
                                    var48 = (Integer.rotateLeft(-1837729476 ^ var3, 5) - -1061794433) * -1837729475;
                                    return;
                                case 557856776:
                                    var48 = Integer.rotateLeft(-163957760 ^ var3, 17) + -714478789;
                                    var4 = (-1800996739 * -1219085323 + -444858994 ^ var3) + -978773380 - -978773380;
                                    var48 = Integer.rotateRight(349674251 ^ var3, 5) + -1971755632;
                                    if (!id_0736.id_0745(var3, -752856462)) {
                                        var48 = (Integer.rotateRight(-779039690 ^ var3, 13) - 1692817861) * -779039689;
                                    }

                                    var4 = (45129284 * -1219085323 + -444858994 ^ var3) + 2074883348 - 2074883348;
                                    break;
                                case 711392770:
                                    var48 = Integer.rotateLeft(-630884027 ^ var3, 14) - 1990676118;
                                    var48 = (int)(1790136287967374159L ^ var3 ^ 6016953250626509950L);

                                    try {
                                        var5 += 2;
                                        if ((-4286993347322705143L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ 2548687644346292440L ^ 2548687644346292440L);
                                    } catch (IllegalStateException var7) {
                                        var4 = 45129284 * -1219085323 + -444858994 ^ var3 ^ -787666834 ^ -787666834;
                                    }

                                    var5 -= 3;
                                    break;
                                case 842262962:
                                    var48 = (Integer.rotateLeft(-1446261768 ^ var3, 8) + -1811197373) * -1446261767;
                                    if (this.id_0730.field_1481 != var2) {
                                        var4 = (int)(-1233100833 * -1219085323 + -444858994 ^ var3 ^ 6692838402030893735L ^ 6692838402030893735L);
                                        var48 = Integer.rotateRight(1128554639 ^ var3, 11) - 698699916;
                                        var4 = -507995247 * -1219085323 + -444858994 ^ var3;
                                        var5 -= 4;
                                    } else {
                                        var48 = (int)(6060712013722562521L ^ var3 ^ 1125481489594910182L);
                                        var4 = (99715853 * -1219085323 + -444858994 ^ var3) + 184612838 - 184612838;
                                    }
                                    break;
                                case 1321567212:
                                    var48 = (Integer.rotateRight(-201088493 ^ var3, 17) + -1865531512) * -201088493;
                                    var4 = -25935387 * -1219085323 + -444858994 ^ var3 ^ 2085153695 ^ 2085153695;
                                    var48 = Integer.rotateRight(-1158510397 ^ var3, 10) + -1480839464;
                                    var48 = (int)(-1813363186610077224L ^ var3 ^ -4979602262975946630L);
                                    var4 = Integer.reverse(Integer.reverse(45129284 * -1219085323 + -444858994 ^ var3));
                                    var5 += 5;
                                    break;
                                case 1428763949:
                                    var48 = Integer.rotateLeft(1685853644 ^ var3, 15) - 795099887;
                                    var4 = -36871238 * -1219085323 + -444858994 ^ var3;
                                    var48 = Integer.rotateRight(326289611 ^ var3, 5) + 1598287824;

                                    try {
                                        var5 += 2;
                                        if ((-6621884676844677769L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = (45129284 * -1219085323 + -444858994 ^ var3) + -1311314976 - -1311314976;
                                    } catch (ArithmeticException var8) {
                                        var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ 9007009723146738113L ^ 9007009723146738113L);
                                    }

                                    var5 += 5;
                                    break;
                                case 1899057753:
                                    var48 = Integer.rotateRight(-46467985 ^ var3, 18) - -1367263060;
                                    var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ 5666297797854724055L ^ 5666297797854724055L);
                                    var5 -= 3;
                                    break;
                                default:
                                    var48 = Integer.rotateRight(-927644153 ^ var3, 12) - 1381046804;
                                    var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ -2781822561541634117L ^ -2781822561541634117L);
                            }
                        } else {
                            var48 = Integer.rotateRight(1832872066 ^ var3, 16) + 1057703673;

                            try {
                                var5 -= 5;
                                if ((-2779398909543776877L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = (int)(45129284 * -1219085323 + -444858994 ^ var3 ^ 4679288152385653736L ^ 4679288152385653736L);
                            } catch (ArithmeticException var6) {
                                var4 = Integer.reverse(Integer.reverse(45129284 * -1219085323 + -444858994 ^ var3));
                            }

                            var5 -= 5;
                        }
                    } else {
                        var48 = Integer.rotateRight(66079882 ^ var3, 3) + 2121720817;
                        var4 = -1145636941 * -1219085323 + -444858994 ^ var3 ^ -1055533990 ^ -1055533990;
                        var48 = (Integer.rotateLeft(-156291439 ^ var3, 17) + -476822838) * -156291439;
                        var48 = (int)(3755299141187857231L ^ var3 ^ -276827228623747606L);
                        if (id_0736.id_0745(var3, -190064951)) {
                            var48 = Integer.rotateLeft(-165984115 ^ var3, 17) - -777295794;
                            var48 = (int)(3794817805293251407L ^ var3 ^ 3463412261907448962L);
                        }

                        var4 = 45129284 * -1219085323 + -444858994 ^ var3 ^ -1872068161 ^ -1872068161;
                        var5++;
                    }
                } else {
                    var48 = (Integer.rotateRight(-1605932109 ^ var3, 7) + 1828956648) * -1605932109;
                    this.id_0730.method_1234(var1, var2);

                    try {
                        var4 = 99715853 * -1219085323 + -444858994 ^ var3;
                    } catch (IllegalStateException var11) {
                        var4 = 99715853 * -1219085323 + -444858994 ^ var3 ^ -1357234707 ^ -1357234707;
                    }

                    var5 += 4;
                }
            } else {
                int var91 = (Integer.rotateLeft(-518432044 ^ var3, 15) - 1181720295) * -518432043;
                if (this.id_0730 != null) {
                    var91 = (int)(46977151241956105L ^ var3 ^ 3999324148503784604L);
                    var4 = (-1495458855 * -1219085323 + -444858994 ^ var3) + 29437204 - 29437204;
                    var5 -= 4;
                } else {
                    var91 = (int)(-378419633824917337L ^ var3 ^ -2899501112117143378L);
                    var4 = (-1400076839 * -1219085323 + -444858994 ^ var3) + 1396630169 - 1396630169;
                    var5 -= 2;
                }
            }
        }
    }

    private class_10156 id_0746(Cls_488 var1) {
        class_10156 var2 = null;
        int var5 = 0;
        int var3 = -1046445266;
        var3 = Integer.rotateLeft(var3 * -828173317, 13) ^ 1257889184;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = -1047944999 + var3;

        while (true) {
            var5 = var4 - var3;
            switch (var5 & 15) {
                case 2:
                    if (var5 == -1094520430) {
                        int var101 = (Integer.rotateRight(568886838 ^ var3, 7) - 528867269) * 568886839;
                        var2 = Cls_026;
                        var4 = (int)(680279769 + var3 ^ 3770806465145258942L ^ 3770806465145258942L);
                        continue;
                    }

                    if (var5 == -157996846) {
                        int var97 = Integer.rotateRight(-924567669 ^ var3, 12) + 1476417808;
                        var4 = 1668956865 + var3 + 131324260 - 131324260;
                        var97 = Integer.rotateRight(621593926 ^ var3, 7) - -2132180299;
                        var97 = (int)(8815166199392566933L ^ var3 ^ 8689960557904484730L);
                        var4 = 1611098605 + var3 ^ 1403599993 ^ 1403599993;
                        var97 = (int)(-3290259406595736575L ^ var3 ^ -5732544383083607684L);
                        var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        var5 += 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == -360643949) {
                        int var95 = Integer.rotateRight(-1263369142 ^ var3, 9) + -436493263;
                        var2 = id_0724;

                        try {
                            var4 = 680279769 + var3;
                        } catch (IllegalArgumentException var10) {
                            var4 = 680279769 + var3;
                        }
                        continue;
                    }

                    if (var5 == 101053059) {
                        int var92 = (Integer.rotateRight(-570430061 ^ var3, 14) + -430218232) * -570430061;
                        var4 = 1140080587 + var3 ^ -15258958 ^ -15258958;
                        var92 = (Integer.rotateLeft(372925461 ^ var3, 5) - -1250968122) * 372925461;
                        var92 = (int)(-3132031267020412081L ^ var3 ^ 7575198721696597184L);
                        var4 = -1047944999 + var3 ^ -786277961 ^ -786277961;
                        var5 += 2;
                        continue;
                    }

                    if (var5 == 529331875) {
                        int var89 = (Integer.rotateLeft(-732067299 ^ var3, 13) - -1146005314) * -732067299;
                        var89 = (int)(1652579308794080079L ^ var3 ^ -5390664605502963697L);
                        var4 = Integer.reverse(Integer.reverse(-1085759374 + var3));
                        var89 = (Integer.rotateLeft(-461919656 ^ var3, 15) + -1361362973) * -461919655;
                        var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        var5 -= 5;
                        continue;
                    }

                    if (var5 == -618793741) {
                        int var86 = Integer.rotateRight(1447022311 ^ var3, 13) - 1981263156;
                        var86 = (int)(8357740129562675486L ^ var3 ^ -5923505046181688792L);
                        var4 = (int)(-28016871 + var3 ^ -1915875708835334312L ^ -1915875708835334312L);
                        var86 = (int)(4329895920220577679L ^ var3 ^ 4592777587112662524L);
                        var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -2003454780) {
                        int var84 = (Integer.rotateRight(-129548102 ^ var3, 18) + 352220609) * -129548101;
                        var2 = id_0723;
                        var84 = (int)(-1483536968520955613L ^ var3 ^ 2921064844551551747L);
                        var4 = 680279769 + var3 + 634962223 - 634962223;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -2097776620) {
                        int var81 = Integer.rotateRight(1190977226 ^ var3, 11) + -1661167183;
                        if (var1.id_0747()) {
                            var4 = 1506586037 + var3;
                            var5 -= 2;
                        } else {
                            var81 = (int)(5461015202205386903L ^ var3 ^ 2718446122389027395L);
                            var4 = -410847280 + var3;
                            var81 = (int)(-2051033092434994999L ^ var3 ^ 8500844589143583427L);
                            var4 = -1094520430 + var3 + -395351001 - -395351001;
                        }
                        continue;
                    }

                    int var74 = (Integer.rotateLeft(-88777611 ^ var3, 18) - 1616105830) * -88777611;
                    var74 = (int)(4037461982680771407L ^ var3 ^ 1864634394190929374L);
                    if (var5 == -531371068) {
                        var74 = Integer.rotateRight(67134118 ^ var3, 3) - -2140565163;

                        try {
                            if ((-1690698971873269029L ^ var3 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var4 = (int)(-1047944999 + var3 ^ -8566828129105455578L ^ -8566828129105455578L);
                        } catch (IllegalStateException var8) {
                            var4 = -1047944999 + var3 ^ -783359597 ^ -783359597;
                        }
                        continue;
                    }

                    if (var5 == -1688651212) {
                        var74 = Integer.rotateLeft(734541257 ^ var3, 8) + 1369186962;
                        var74 = (int)(-1622813242771051697L ^ var3 ^ -3848181733128634588L);
                        var4 = -805949471 + var3;
                        var74 = (Integer.rotateRight(-783677249 ^ var3, 13) - 1549053532) * -783677249;
                        var4 = -1047944999 + var3;
                        continue;
                    }

                    if (var5 == -2090618332) {
                        var74 = (Integer.rotateLeft(1486651960 ^ var3, 14) + -1085185021) * 1486651961;
                        var2 = id_0723;
                        var4 = 680279769 + var3 + 1702548147 - 1702548147;
                        var5 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == -1314505355) {
                        int var71 = Integer.rotateRight(-1222182193 ^ var3, 9) - 840302156;
                        var4 = 650133309 + var3 + -851674281 - -851674281;
                        var71 = (Integer.rotateRight(511711250 ^ var3, 6) + -1243575959) * 511711251;
                        var4 = Integer.reverse(Integer.reverse(-301056394 + var3));
                        var71 = (Integer.rotateRight(-849522601 ^ var3, 12) - -492152380) * -849522601;
                        var4 = -1047944999 + var3;
                        var5 += 3;
                        continue;
                    }

                    if (var5 == 1506586037) {
                        int var69 = Integer.rotateLeft(173316388 ^ var3, 4) - 1151085207;
                        var2 = id_0725;
                        var4 = 638445749 + var3 + -1414887255 - -1414887255;
                        var69 = Integer.rotateRight(1917456803 ^ var3, 17) + -615136776;
                        var4 = (int)(680279769 + var3 ^ -7054098208623794673L ^ -7054098208623794673L);
                        var5 -= 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == 1271122534) {
                        int var65 = (Integer.rotateRight(565713151 ^ var3, 7) - 430482972) * 565713151;
                        var4 = (int)(-57444127 + var3 ^ -3477909653614060865L ^ -3477909653614060865L);
                        var65 = (Integer.rotateLeft(-105801095 ^ var3, 18) + 1088377826) * -105801095;
                        var65 = (int)(4252299940498565967L ^ var3 ^ -7640212619374502953L);
                        var65 = (int)(-682886039205243311L ^ var3 ^ 3528335570222989530L);
                        var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        var5 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == 1094562359) {
                        int var63 = (Integer.rotateRight(1384671002 ^ var3, 13) + 48372577) * 1384671003;
                        if (var1.id_0748()) {
                            var63 = (int)(-2986846634688080932L ^ var3 ^ -3391257786118700856L);
                            var4 = Integer.reverse(Integer.reverse(-360643949 + var3));
                            var5 -= 3;
                        } else {
                            try {
                                var5 -= 5;
                                if ((-8410778885863740353L ^ var3 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var4 = -2097776620 + var3;
                            } catch (IllegalArgumentException var9) {
                                var4 = -2097776620 + var3 + -159946244 - -159946244;
                            }
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var5 == 620971672) {
                        int var60 = Integer.rotateRight(1059465803 ^ var3, 10) + -1443054000;
                        var4 = -239178057 + var3 + 945732878 - 945732878;
                        var60 = Integer.rotateRight(-703787442 ^ var3, 13) - -269329747;
                        var60 = (int)(-4792610938972107670L ^ var3 ^ -8211087523134122197L);
                        var4 = -1047944999 + var3 ^ -1458473351 ^ -1458473351;
                        continue;
                    }
                    break;
                case 9:
                    if (var5 == -1047944999) {
                        int var57 = Integer.rotateLeft(1473957000 ^ var3, 13) + -1478728781;
                        if (!id_0749(var1)) {
                            try {
                                var5 -= 4;
                                if ((-442535379072501577L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = 1094562359 + var3 + 1985039729 - 1985039729;
                            } catch (UnsupportedOperationException var11) {
                                var4 = 1094562359 + var3 + 1057417908 - 1057417908;
                            }

                            var5 += 3;
                        } else {
                            var57 = (int)(7263451403520219485L ^ var3 ^ 1176021104827655240L);
                            var4 = 486805819 + var3 + 1301931481 - 1301931481;
                            var57 = (int)(8963761588255198197L ^ var3 ^ -6473780634802367206L);
                            var4 = -2003454780 + var3 + 1386517728 - 1386517728;
                            var5 -= 4;
                        }
                        continue;
                    }

                    if (var5 == 680279769) {
                        return var2;
                    }

                    if (var5 == -639964295) {
                        int var53 = Integer.rotateLeft(1177537636 ^ var3, 11) - -2077794473;
                        var4 = Integer.reverse(Integer.reverse(850272651 + var3));
                        var53 = (Integer.rotateLeft(-1893425135 ^ var3, 4) + 1506607434) * -1893425135;
                        var53 = (int)(5590671570236664655L ^ var3 ^ -2222382267647838467L);
                        var4 = Integer.reverse(Integer.reverse(-1019853033 + var3));
                        var53 = (Integer.rotateLeft(-473299020 ^ var3, 15) - -1714123257) * -473299019;
                        var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        var5 -= 3;
                        continue;
                    }
                    break;
                case 10:
                    if (var5 == 2048084746) {
                        int var52 = (Integer.rotateRight(33357814 ^ var3, 3) - 1107336709) * 33357815;
                        var4 = -1047944999 + var3 + 2076057618 - 2076057618;
                        continue;
                    }
                    break;
                case 11:
                    if (var5 == 347737339) {
                        int var50 = Integer.rotateRight(1490918414 ^ var3, 14) - -952924947;
                        var4 = 321900061 + var3;
                        var50 = Integer.rotateRight(-503953438 ^ var3, 15) + 1630557081;
                        var4 = -1047944999 + var3 + 2105745956 - 2105745956;
                        var5 += 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var5 == -1155790340) {
                        int var48 = Integer.rotateLeft(257058412 ^ var3, 4) - -547879345;
                        var4 = -29422540 + var3 ^ 367332954 ^ 367332954;
                        var48 = (Integer.rotateRight(-568096486 ^ var3, 14) + -357877407) * -568096485;

                        try {
                            if ((2144468603264372437L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        } catch (UnsupportedOperationException var7) {
                            var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var5 == -1537131251) {
                        int var10000 = Integer.rotateRight(-23281498 ^ var3, 18) - -648481963;

                        try {
                            var5 += 3;
                            var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        } catch (UnsupportedOperationException var6) {
                            var4 = Integer.reverse(Integer.reverse(-1047944999 + var3));
                        }

                        var5 -= 4;
                        continue;
                    }
            }

            int var96 = (Integer.rotateRight(787110074 ^ var3, 8) + -1296147007) * 787110075;
            var4 = -1047944999 + var3;
        }
    }

    private static int id_0750(int var0, int var1) {
        int var2 = id_0736.Cls_577(-1798012587);
        var2 = Integer.rotateLeft(var0 ^ var2, 15);
        var2 = var1 ^ var2;
        int var3 = var2 ^ -385573296;
        if ((var3 ^ var2) != -385573296) {
            int var10000 = Integer.rotateLeft(2110791429 ^ var2, 18) - 1083269334;
            var10000 = (int)(-4655964210003121329L ^ var2 ^ -6989442473219534060L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    public void id_0751(class_4587 var1, class_591 var2, Cls_488 var3) {
        if (var3.id_0752()) {
            this.id_0753(var1, var2, var3);
        } else if (var3.id_0394()) {
            this.id_0754(var1, var2, var3);
        } else {
            if (var3.id_0755() || var3.id_0756() || var3.id_0748() || var3.id_0747()) {
                this.id_0757(var1, var2, var3);
            }
        }
    }

    private static class_284 id_0758(class_5944 var0, String var1) {
        int var2 = 975380351;
        var2 = Integer.rotateLeft(var2 * -832142371, 5) ^ 1565647371;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1453808370;
        if ((var3 ^ var2) != 1453808370) {
            int var10000 = (1820607885 ^ var2) - 275433251;
        }

        return var0.method_34582(var1);
    }

    private void id_0757(class_4587 var1, class_591 var2, Cls_488 var3) {
        if (!this.id_0759()) {
            this.id_0754(var1, var2, var3);
        } else {
            boolean var4 = !var3.id_0760();
            int var5 = var3.id_0761();
            Cls_349 var6 = var3.id_0762();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int var7 = 0; var7 < var5; var7++) {
                float var8 = var7 * 0.011F;
                int var9 = Math.max(18, Math.round(var3.id_0763() / (1.0F + var7 * 0.95F)));
                this.id_0764(var1, var2.field_3398, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3391, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3401, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_27433, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3392, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3397, var4, var8, var9, var6, var3);
            }

            GL11.glDisable(2960);
        }
    }

    private float id_0742(Vector2f var1) {
        int var3 = 422664702;
        var3 = Integer.rotateLeft(var3 * -1400717211, 16) ^ 1891340893;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 12);
        int var4 = var3 ^ -1467980185;
        if ((var4 ^ var3) != -1467980185) {
            int var10000 = (-1313783911 ^ var3) - -1925549188;
        }

        float var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4486());
        return class_3532.method_15363(var1.x / var2, 0.0F, 1.0F);
    }

    private static boolean id_0749(Cls_488 var0) {
        int var1 = -1357690200;
        var1 = Integer.rotateLeft(var1 * 1093734983, 5) ^ -1421996510;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ -370481378;
        if ((var2 ^ var1) != -370481378) {
            int var10000 = (1190768054 ^ var1) + -153747808;
        }

        return var0.id_0756();
    }

    private void id_0764(class_4587 var1, class_630 var2, boolean var3, float var4, int var5, Cls_349 var6, Cls_488 var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_0765(var2)) {
                float var11 = var10.field_3645 / 16.0F - var4;
                float var12 = var10.field_3644 / 16.0F - var4;
                float var13 = var10.field_3643 / 16.0F - var4;
                float var14 = var10.field_3648 / 16.0F + var4;
                float var15 = var10.field_3647 / 16.0F + var4;
                float var16 = var10.field_3646 / 16.0F + var4;
                this.id_0766(var8, var11, var12, var13, var14, var15, var16, var3, var5, var6, var7);
            }

            for (class_630 var18 : this.id_0767(var2)) {
                this.id_0764(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    private boolean id_0739(Vector2f var1) {
        int var2 = id_0736.Cls_577(777783249);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 313947279;
        if ((var3 ^ var2) != 313947279) {
            int var10000 = (Integer.rotateRight(1021997918 ^ var2, 10) - 1690408861) * 1021997919;
        }

        return var1.x != Float.intBitsToFloat(1419694802 + 719400237)
            && var1.y != Float.intBitsToFloat(1197464585 ^ 941630454)
            && !Float.isNaN(var1.x)
            && !Float.isNaN(var1.y);
    }

    private static String id_0768(String var0, int var1, int var2, int var3) {
        int var4 = -1972745272;
        var4 = Integer.rotateLeft(var4 * 1110615605, 27) ^ -470725390;
        var4 = Integer.rotateRight(var1 ^ var4, 13);
        var4 = var3 ^ var4;
        int var5 = var4 ^ 980013047;
        if ((var5 ^ var4) != 980013047) {
            int var10000 = (-1341946817 ^ var4) + 163388050;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private static void id_0769(class_284 var0, float var1) {
        int var2 = id_0736.Cls_577(1046033881);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 3);
        int var3 = var2 ^ 596597971;
        if ((var3 ^ var2) != 596597971) {
            int var10000 = Integer.rotateRight(500590858 ^ var2, 6) + -1588308111;
        }

        var0.method_1251(var1);
    }

    private static String id_0770(String var0, int var1, int var2, int var3) {
        int var4 = 112263031;
        var4 = Integer.rotateLeft(var4 * 1204869039, 8) ^ -446489013;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(var1 ^ var4, 25);
        int var5 = var4 ^ 1606321883;
        if ((var5 ^ var4) != 1606321883) {
            int var10000 = (1494120876 ^ var4) + 935119872;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private void id_0771(class_4587 var1, class_630 var2, int var3, int var4, boolean var5, float var6, float var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_0765(var2)) {
                float var11 = var10.field_3645 / 16.0F - var7;
                float var12 = var10.field_3644 / 16.0F - var7;
                float var13 = var10.field_3643 / 16.0F - var7;
                float var14 = var10.field_3648 / 16.0F + var7;
                float var15 = var10.field_3647 / 16.0F + var7;
                float var16 = var10.field_3646 / 16.0F + var7;
                this.id_0772(var8, var11, var12, var13, var14, var15, var16, var3, var4, var5, var6);
            }

            for (class_630 var18 : this.id_0767(var2)) {
                this.id_0771(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    private List<class_628> id_0765(class_630 var1) {
        int var4 = 1905613377;
        var4 = Integer.rotateLeft(var4 * 1978453183, 17) ^ -1637727179;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 3);
        int var5 = var4 ^ -1352585108;
        if ((var5 ^ var4) != -1352585108) {
            int var10000 = (-554407379 ^ var4) - 429055745;
        }

        List var2 = (List)id_0726.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0728 == null) {
            return List.of();
        }

        try {
            List var3 = (List)id_0728.get(var1);
            var2 = var3 != null && !var3.isEmpty() ? id_0776(var3) : id_0777();
            id_0726.put(var1, var2);
            return var2;
        } catch (Exception var6) {
            return id_0778();
        }
    }

    private void id_0779(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
        int var10 = var8 >> 24 & 0xFF;
        int var11 = var8 >> 16 & 0xFF;
        int var12 = var8 >> 8 & 0xFF;
        int var13 = var8 & 0xFF;
        Matrix4f var14 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var9) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var15 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        class_286.method_43433(var15.method_60800());
        RenderSystem.depthMask(true);
        if (!var9) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private float id_0743(Vector2f var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = -192892421;
        var4 = Integer.rotateLeft(var4 * -1035051505, 19) ^ -1694341779;
        int var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);

        while (true) {
            var6 = Integer.reverse(var5) ^ var4 ^ -1589314635;
            if (var6 > 21971256) {
                if (var6 > 807267291) {
                    if (var6 > 1008847665) {
                        if (var6 == 1445819122) {
                            int var42 = (Integer.rotateLeft(-297883824 ^ var4, 16) + -571219477) * -297883823;
                            if (Cls_834.id_0021()) {
                                var42 = (int)(782230335436901990L ^ var4 ^ -1603224071952418713L);
                                var5 = Integer.reverse(var4 ^ -64737428 ^ -1589314635);
                                var6 -= 2;
                            } else {
                                try {
                                    var5 = Integer.reverse(var4 ^ -1595783718 ^ -1589314635) ^ -1919182239 ^ -1919182239;
                                } catch (UnsupportedOperationException var12) {
                                    var5 = (int)(Integer.reverse(var4 ^ -1595783718 ^ -1589314635) ^ 3518196779342078766L ^ 3518196779342078766L);
                                }
                            }
                            continue;
                        }

                        if (var6 == 1814806098) {
                            int var10000 = (Integer.rotateLeft(-1707388203 ^ var4, 6) - -1316182266) * -1707388203;
                            var10000 = (int)(6379908421177895759L ^ var4 ^ 333410520884911298L);
                            var5 = (int)(Integer.reverse(var4 ^ 483945750 ^ -1589314635) ^ -1031298879222383759L ^ -1031298879222383759L);
                            var10000 = (Integer.rotateRight(159754111 ^ var4, 4) - 730654620) * 159754111;

                            try {
                                var6 += 3;
                                if ((2876693411037392705L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);
                            } catch (IllegalArgumentException var7) {
                                var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);
                            }

                            var6++;
                            continue;
                        }
                    } else {
                        if (var6 == 859473328) {
                            int var50 = Integer.rotateLeft(-1247176344 ^ var4, 9) + 65483475;
                            var5 = Integer.reverse(var4 ^ 755101920 ^ -1589314635) + -349969017 - -349969017;
                            var50 = (Integer.rotateRight(1066067514 ^ var4, 10) + -1238400959) * 1066067515;
                            var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) + -177789519 - -177789519;
                            var6 -= 2;
                            continue;
                        }

                        if (var6 == 1008847665) {
                            int var45 = Integer.rotateRight(-1266316538 ^ var4, 9) - -527862539;
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 1960948875 ^ -1589314635)));
                            var45 = Integer.rotateLeft(-627290903 ^ var4, 14) + 2102062962;
                            var45 = (int)(1742579506668170063L ^ var4 ^ 4096168009552993676L);
                            var45 = (int)(8353766675830620501L ^ var4 ^ -1702098488008029684L);
                            var5 = Integer.reverse(var4 ^ 541251347 ^ -1589314635) ^ -2137279930 ^ -2137279930;
                            var45 = (int)(6579166472092372278L ^ var4 ^ 3992444094953233226L);
                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 1445819122 ^ -1589314635)));
                            var6 -= 3;
                            continue;
                        }

                        int var44 = Integer.rotateRight(-354375505 ^ var4, 16) - 1972505708;
                    }
                } else {
                    if (var6 == 424118889) {
                        int var59 = (Integer.rotateLeft(-1822309763 ^ var4, 5) - -583783330) * -1822309763;
                        var59 = (int)(5896175359960083279L ^ var4 ^ 2733829122273382007L);
                        var5 = (int)(Integer.reverse(var4 ^ -750363161 ^ -1589314635) ^ -3148717840633554685L ^ -3148717840633554685L);
                        var59 = (Integer.rotateRight(1361927570 ^ var4, 13) + -656673815) * 1361927571;

                        try {
                            var6 += 5;
                            var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) + -1910123966 - -1910123966;
                        } catch (NoSuchElementException var9) {
                            var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);
                        }

                        var6 -= 2;
                        continue;
                    }

                    if (var6 == 613957022) {
                        int var56 = (Integer.rotateRight(-1098346081 ^ var4, 10) - 384254332) * -1098346081;
                        var5 = Integer.reverse(var4 ^ 948665048 ^ -1589314635) ^ -1028533493 ^ -1028533493;
                        var56 = Integer.rotateRight(-847016921 ^ var4, 12) - -414476300;
                        var5 = (int)(Integer.reverse(var4 ^ -1818382672 ^ -1589314635) ^ 8307685059605089893L ^ 8307685059605089893L);
                        var56 = (Integer.rotateRight(-1125845729 ^ var4, 10) - -468234756) * -1125845729;
                        var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 1445819122 ^ -1589314635)));
                        continue;
                    }

                    int var52 = Integer.rotateRight(-389197109 ^ var4, 16) + 893035984;
                    if (var6 == 807267291) {
                        var52 = (Integer.rotateRight(1588866547 ^ var4, 14) + 2083467176) * 1588866547;
                        var5 = Integer.reverse(var4 ^ -810326753 ^ -1589314635) + -1976198616 - -1976198616;
                        var52 = Integer.rotateLeft(1200984416 ^ var4, 11) + -1350944293;
                        var5 = Integer.reverse(var4 ^ 575877947 ^ -1589314635);
                        var52 = (Integer.rotateLeft(1118546492 ^ var4, 11) - 388447359) * 1118546493;
                        var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);
                        continue;
                    }
                }
            } else if (var6 > -1595783718) {
                if (var6 > -871514614) {
                    if (var6 == -64737428) {
                        int var62 = (Integer.rotateLeft(-1696448483 ^ var4, 6) - -977050946) * -1696448483;
                        var62 = (int)(6363848095349140303L ^ var4 ^ 2391555550593228144L);
                        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4502());
                        var3 = class_3532.method_15363(1.0F - var1.y / var2, 0.0F, 1.0F);

                        try {
                            var6 += 5;
                            if ((8613922347399863651L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = Integer.reverse(var4 ^ 21971256 ^ -1589314635) ^ -666241120 ^ -666241120;
                        } catch (IllegalArgumentException var11) {
                            var5 = Integer.reverse(var4 ^ 21971256 ^ -1589314635);
                        }

                        var6 -= 4;
                        continue;
                    }

                    if (var6 == 21971256) {
                        return var3;
                    }
                } else {
                    if (var6 == -1122400897) {
                        int var69 = Integer.rotateRight(1840488354 ^ var4, 16) + 1293808601;

                        try {
                            var6 += 4;
                            if ((4615374204363627561L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = Integer.reverse(Integer.reverse(Integer.reverse(var4 ^ 1445819122 ^ -1589314635)));
                        } catch (IllegalArgumentException var8) {
                            var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) + -1686584575 - -1686584575;
                        }
                        continue;
                    }

                    if (var6 == -871514614) {
                        int var64 = (Integer.rotateLeft(-702827719 ^ var4, 13) + -239578334) * -702827719;
                        var64 = (int)(1488753055507999567L ^ var4 ^ -4073361714497092477L);
                        var5 = Integer.reverse(var4 ^ 135549014 ^ -1589314635);
                        var64 = Integer.rotateLeft(493118656 ^ var4, 6) + -1819946373;
                        var5 = Integer.reverse(var4 ^ 904647996 ^ -1589314635);
                        var64 = (Integer.rotateLeft(406101437 ^ var4, 6) - -222512866) * 406101437;
                        var64 = (int)(-2700414301044937905L ^ var4 ^ -7318205246017627939L);
                        var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) ^ -2008946315 ^ -2008946315;
                        var6--;
                        continue;
                    }
                }
            } else {
                if (var6 == -2110763740) {
                    int var78 = (Integer.rotateRight(346465619 ^ var4, 5) + -2071223224) * 346465619;
                    var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635);
                    var78 = Integer.rotateLeft(1760195713 ^ var4, 16) + -1195263270;
                    var78 = (int)(-6171942787654292657L ^ var4 ^ 5190542719003982176L);
                    var6--;
                    continue;
                }

                if (var6 == -1809281566) {
                    int var75 = (Integer.rotateLeft(-782545960 ^ var4, 13) + 1584123491) * -782545959;
                    var5 = Integer.reverse(var4 ^ -1956856735 ^ -1589314635) + -600584184 - -600584184;
                    var75 = (Integer.rotateLeft(1142071544 ^ var4, 11) + 1117723971) * 1142071545;
                    var5 = Integer.reverse(var4 ^ -701653086 ^ -1589314635) ^ -1330402576 ^ -1330402576;
                    var75 = (Integer.rotateLeft(-1780640936 ^ var4, 5) + 707950307) * -1780640935;
                    var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) + 1910595301 - 1910595301;
                    var6 -= 5;
                    continue;
                }

                int var70 = Integer.rotateLeft(1728825676 ^ var4, 15) - 2127232879;
                if (var6 == -1595783718) {
                    var70 = Integer.rotateLeft(301863557 ^ var4, 5) - 841080150;
                    var70 = (int)(-3220992134348477617L ^ var4 ^ -8934997512243639480L);
                    Cls_834.id_0022();

                    try {
                        var6 += 3;
                        if ((-842631372983847637L ^ var4 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var5 = Integer.reverse(var4 ^ -64737428 ^ -1589314635);
                    } catch (ArithmeticException var10) {
                        var5 = Integer.reverse(var4 ^ -64737428 ^ -1589314635) + -166100418 - -166100418;
                    }

                    var6 -= 5;
                    continue;
                }
            }

            int var71 = Integer.rotateLeft(1836591209 ^ var4, 16) + 1172997106;
            var71 = (int)(-5779659475772970161L ^ var4 ^ -1019921167139933628L);
            var5 = Integer.reverse(var4 ^ 1445819122 ^ -1589314635) + -1976458571 - -1976458571;
        }
    }

    private static float id_0331(Cls_488 var0) {
        int var1 = 247029992;
        var1 = Integer.rotateLeft(var1 * -31618233, 17) ^ 548618292;
        int var2 = var1 ^ 516588542;
        if ((var2 ^ var1) != 516588542) {
            int var10000 = (276030230 ^ var1) + -448297967;
        }

        return var0.id_0780();
    }

    public void id_0781() {
        try {
            int var1 = 1568256936;
            var1 = Integer.rotateLeft(var1 * 1030681807, 28) ^ -1991228110;
            var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 2);
            int var2 = var1 ^ -173723607;
            if ((var2 ^ var1) != -173723607) {
                int var10000 = (-1461943423 ^ var1) + -892265099;
            }

            if ((930 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (this.id_0730 != null) {
            this.id_0730.method_1238();
            this.id_0730 = null;
        }

        this.id_0731 = 3780361258360013481L ^ -5443010778494762327L;
    }

    private long id_0782(class_310 var1) {
        int var5 = id_0736.Cls_577(-737048100);
        var5 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var5;
        int var6 = var5 ^ -778427204;
        if ((var6 ^ var5) != -778427204) {
            int var10000 = Integer.rotateLeft(93039968 ^ var5, 3) + -1337483813;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            long var2 = var1.field_1687 != null ? var1.field_1687.method_8510() : 0L;
            int var4 = Math.round(var1.method_61966().method_60637(false) * Float.intBitsToFloat(-2080690715 - 1038020069));
            return var2 << Integer.rotateLeft(-845141223 ^ -845141219, 2) ^ var4 & (498645990350360223L ^ 498645990350352736L);
        }
    }

    private static String id_0737(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1980841813;
            var6 = Integer.rotateLeft(var6 * 1019677661, 11) ^ -1275730798;
            var6 = var1 ^ var6;
            var6 = var2 ^ var6;
            int var7 = var6 ^ -260500756;
            if ((var7 ^ var6) != -260500756) {
                int var10000 = (2039992903 ^ var6) + -329309991;
            }

            if ((871 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1774696460) + var2 ^ var5 * -1976814271) ^ id_0365) + Cls_437);
        }

        return new String(var4);
    }

    private void id_0766(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, int var9, Cls_349 var10, Cls_488 var11) {
        if (this.id_0730 != null && var9 > 0) {
            class_310 var12 = class_310.method_1551();
            if (var12.method_1561().field_4686 != null) {
                class_243 var13 = var12.method_1561().field_4686.method_19326();
                Cls_401 var14 = this.id_0738(var1, var2, var3, var4, var13);
                Cls_401 var15 = this.id_0738(var1, var2, var3, var7, var13);
                Cls_401 var16 = this.id_0738(var1, var2, var6, var4, var13);
                Cls_401 var17 = this.id_0738(var1, var2, var6, var7, var13);
                Cls_401 var18 = this.id_0738(var1, var5, var3, var4, var13);
                Cls_401 var19 = this.id_0738(var1, var5, var3, var7, var13);
                Cls_401 var20 = this.id_0738(var1, var5, var6, var4, var13);
                Cls_401 var21 = this.id_0738(var1, var5, var6, var7, var13);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableCull();
                if (!var8) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthFunc(515);
                }

                GL11.glEnable(32823);
                GL11.glPolygonOffset(-1.2F, -1.2F);
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, this.id_0730.method_30277());
                class_5944 var22 = RenderSystem.setShader(this.id_0746(var11));
                this.id_0783(var22, var10, var11);
                class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                Matrix4f var24 = var1.method_23761();
                boolean var25 = false;
                var25 |= this.id_0784(var23, var24, var14, var18, var19, var15, var9);
                var25 |= this.id_0784(var23, var24, var16, var17, var21, var20, var9);
                var25 |= this.id_0784(var23, var24, var14, var16, var20, var18, var9);
                var25 |= this.id_0784(var23, var24, var15, var19, var21, var17, var9);
                var25 |= this.id_0784(var23, var24, var14, var15, var17, var16, var9);
                var25 |= this.id_0784(var23, var24, var18, var20, var21, var19, var9);
                if (var25) {
                    class_286.method_43433(var23.method_60800());
                } else {
                    class_9801 var26 = var23.method_60794();
                    if (var26 != null) {
                        var26.close();
                    }
                }

                RenderSystem.depthMask(true);
                GL11.glDisable(32823);
                GL11.glPolygonOffset(0.0F, 0.0F);
                if (var8) {
                    RenderSystem.depthFunc(515);
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private static class_284 id_0785(class_5944 var0, String var1) {
        int var2 = -716904175;
        var2 = Integer.rotateLeft(var2 * -1384517465, 13) ^ 31422261;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 14);
        int var3 = var2 ^ 345740163;
        if ((var3 ^ var2) != 345740163) {
            int var10000 = (-1042318702 ^ var2) - -465328870;
        }

        return var0.method_34582(var1);
    }

    private static String id_0786(String var0, int var1, int var2, int var3) {
        int var4 = 2039512311;
        var4 = Integer.rotateLeft(var4 * 1669965837, 15) ^ 1861620585;
        var4 = Integer.rotateRight(var1 ^ var4, 10);
        var4 = Integer.rotateLeft(var3 ^ var4, 7);
        int var5 = var4 ^ 2081635411;
        if ((var5 ^ var4) != 2081635411) {
            int var10000 = (92487844 ^ var4) - -385755632;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private static CallSite cwrs4vw1tbjf(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ q8b94tx ^ var1.hashCode()) + var5 + qxh7t5pw + var8 ^ q8b94tx, 13) + qxh7t5pw);
            }

            String[] var9 = gdmpuo2ayfr3(new String(var7));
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

    private static class_284 id_0010(class_5944 var0, String var1) {
        int var2 = id_0736.Cls_577(413544821);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ -1890706119;
        if ((var3 ^ var2) != -1890706119) {
            int var10000 = Integer.rotateLeft(-1746391988 ^ var2, 5) - 1769667695;
        }

        return var0.method_34582(var1);
    }

    private boolean id_0759() {
        int var5 = id_0736.Cls_577(1792244660);
        int var6 = var5 ^ 2036000338;
        if ((var6 ^ var5) != 2036000338) {
            int var10000 = Integer.rotateRight(327785958 ^ var5, 5) - 1644674581;
        }

        class_310 var1 = class_310.method_1551();
        class_276 var2 = var1.method_1522();
        if (var2 == null) {
            return false;
        }

        long var3 = this.id_0782(var1);
        if (this.id_0730 != null && this.id_0731 == var3) {
            return true;
        }

        this.id_0744(var2.field_1482, var2.field_1481);
        this.id_0730.method_1235(false);
        GL30.glBindFramebuffer(978923259 - 978887251, var2.field_1476);
        GL30.glBlitFramebuffer(
            0,
            0,
            var2.field_1482,
            var2.field_1481,
            0,
            0,
            this.id_0730.field_1482,
            this.id_0730.field_1481,
            Integer.reverse(-2022380902) ^ 1498902241,
            900065472 ^ 900058817
        );
        var2.method_1235(false);
        this.id_0731 = var3;
        return true;
    }

    private void id_0754(class_4587 var1, class_591 var2, Cls_488 var3) {
        boolean var4 = !var3.id_0760();
        Cls_349 var5 = var3.id_0762();
        int var6 = var3.id_0761();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var6; var7++) {
            float var8 = var7 * 0.012F;
            int var9 = Math.max(8, Math.round(var3.id_0763() / (1.0F + var7 * 1.5F)));
            int var10 = Math.max(4, Math.round(var3.id_0787() / (1.0F + var7 * 1.5F)));
            int var11 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var9).Cls_623();
            int var12 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var10).Cls_623();
            this.id_0771(var1, var2.field_3398, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3391, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3401, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_27433, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3392, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3397, var11, var12, var4, var3.Cls_619(), var8);
        }

        GL11.glDisable(2960);
    }

    private void id_0788(class_4587 var1, class_630 var2, int var3, boolean var4, float var5) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var6 = var1.method_23760();

            for (class_628 var8 : this.id_0765(var2)) {
                float var9 = var8.field_3645 / 16.0F - var5;
                float var10 = var8.field_3644 / 16.0F - var5;
                float var11 = var8.field_3643 / 16.0F - var5;
                float var12 = var8.field_3648 / 16.0F + var5;
                float var13 = var8.field_3647 / 16.0F + var5;
                float var14 = var8.field_3646 / 16.0F + var5;
                this.id_0779(var6, var9, var10, var11, var12, var13, var14, var3, var4);
            }

            for (class_630 var16 : this.id_0767(var2)) {
                this.id_0788(var1, var16, var3, var4, var5);
            }

            var1.method_22909();
        }
    }

    private List<class_630> id_0767(class_630 var1) {
        int var8 = 172495679;
        var8 = Integer.rotateLeft(var8 * -965232095, 21) ^ 556034415;
        var8 = System.identityHashCode(this) ^ var8;
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ 1477102659;
        if ((var9 ^ var8) != 1477102659) {
            int var10000 = (1380114300 ^ var8) + -1290117495;
        }

        List var2 = (List)id_0727.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0729 == null) {
            return List.of();
        }

        try {
            Map var3 = (Map)id_0789(id_0729, var1);
            if (var3 != null && !var3.isEmpty()) {
                ArrayList var4 = new ArrayList(var3.size());

                for (Object var6 : var3.values()) {
                    if (var6 instanceof class_630 var7) {
                        var4.add(var7);
                    }
                }

                var2 = var4.isEmpty() ? List.of() : List.copyOf(var4);
            } else {
                var2 = List.of();
            }

            id_0727.put(var1, var2);
            return var2;
        } catch (Exception var10) {
            return id_0790();
        }
    }

    private static CallSite id_0773(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -176502035;
            var15 = Integer.rotateLeft(var15 * 1773954971, 18) ^ 1167637453;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ 490963295;
            if ((var16 ^ var15) != 490963295) {
                int var10000 = (-398898254 ^ var15) + 1806771489;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_744 ^ var1.hashCode()) + var5 + id_0732 + var8 ^ Cls_744, 24) + id_0732);
            }

            String[] var9 = id_0791(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private void id_0772(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10, float var11) {
        int var12 = var8 >> 24 & 0xFF;
        int var13 = var8 >> 16 & 0xFF;
        int var14 = var8 >> 8 & 0xFF;
        int var15 = var8 & 0xFF;
        int var16 = var9 >> 24 & 0xFF;
        int var17 = var9 >> 16 & 0xFF;
        int var18 = var9 >> 8 & 0xFF;
        int var19 = var9 & 0xFF;
        Matrix4f var20 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var10) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        GL11.glEnable(32823);
        GL11.glPolygonOffset(-1.0F, -1.0F);
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var21 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        class_286.method_43433(var21.method_60800());
        RenderSystem.depthMask(true);
        if (var11 > 0.0F) {
            GL11.glPolygonOffset(-2.0F, -2.0F);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            RenderSystem.setShader(class_10142.field_53864);
            RenderSystem.lineWidth(var11);
            class_287 var22 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
            this.id_0792(var22, var1, var2, var3, var4, var5, var3, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var4, var5, var3, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var7, var2, var3, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var7, var2, var3, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var6, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var6, var4, var5, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var6, var7, var2, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var6, var7, var2, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var4, var2, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var7, var5, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var7, var2, var6, var7, var13, var14, var15, var12);
            class_286.method_43433(var22.method_60800());
            RenderSystem.lineWidth(1.0F);
            GL11.glDisable(2848);
            GL11.glDisable(32823);
            GL11.glPolygonOffset(0.0F, 0.0F);
        }

        if (var10) {
            RenderSystem.depthFunc(515);
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0753(class_4587 var1, class_591 var2, Cls_488 var3) {
        boolean var4 = !var3.id_0760();
        int var5 = var3.id_0761();
        Cls_349 var6 = var3.id_0793();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var7 * 0.008F;
            int var9 = Math.max(4, Math.round(var3.id_0763() / (1.0F + var7 * 0.85F)));
            int var10 = new Cls_349(var6.id_0349(), var6.id_0325(), var6.id_0352(), var9).Cls_623();
            this.id_0788(var1, var2.field_3398, var10, var4, var8);
            this.id_0788(var1, var2.field_3391, var10, var4, var8);
            this.id_0788(var1, var2.field_3401, var10, var4, var8);
            this.id_0788(var1, var2.field_27433, var10, var4, var8);
            this.id_0788(var1, var2.field_3392, var10, var4, var8);
            this.id_0788(var1, var2.field_3397, var10, var4, var8);
        }

        GL11.glDisable(2960);
    }

    private void id_0783(class_5944 var1, Cls_349 var2, Cls_488 var3) {
        int var5 = 1857750428;
        var5 = Integer.rotateLeft(var5 * -1886772275, 7) ^ -1147873019;
        var5 = Integer.rotateRight(System.identityHashCode(this) ^ var5, 5);
        var5 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var5;
        int var6 = var5 ^ 1226017022;
        if ((var6 ^ var5) != 1226017022) {
            int var10000 = (665357666 ^ var5) + -1948708681;
        }

        if (var1 != null) {
            if (var1.method_34582(id_0794("\uf753\ueb5fŁ혪\uf1b8怽蛏劋糿", 908360234 ^ -986503, id_0795(-2065022975) ^ 1733085722, -548655549 - 327241412)) != null) {
                id_0796(var1, "TintColor")
                    .method_1249(
                        var2.id_0349() / Float.intBitsToFloat(Integer.reverse(-329952376) ^ 1387637303),
                        var2.id_0325() / Float.intBitsToFloat(-103739017 + 1236135561),
                        var2.id_0352() / Float.intBitsToFloat(1224948332 ^ 175913580)
                    );
            }

            if (var1.method_34582(id_0797("ㄒ⒞䜀ၫ㱩ꙧ삐鳀늢鼚讜凱", id_0750(988559984 ^ 684803130, 4), -1307331294 ^ -38629759, Integer.rotateLeft(1194640539 ^ -1731840468, 10)))
                != null) {
                id_0769(var1.method_34582("TintSt".concat("rength")), var3.id_0798());
            }

            if (id_0785(var1, id_0737("셭镡뜏ꁄ찊ᖌれ⳹䊪\u0fe6id_0799", 360926077 ^ 1853219630, id_0800(1744825295) ^ -1398710905, -821895957 - 54001004)) != null) {
                id_0801(var1, "TintOpacity").method_1251(id_0331(var3));
            }

            if (var3.id_0756()) {
                if (id_0758(var1, "Time") != null) {
                    id_0802(var1, id_0786("㣅ⲩ㻄ួ", id_0803(-341657859) ^ -1246660628, Integer.reverse(-1410774364) ^ 1556670758, -1481866284 + 605969323))
                        .method_1251((float)(System.nanoTime() / Double.longBitsToDouble(-4086448461626983085L ^ -8752805647046132397L)) * var3.id_0804());
                }

                if (id_0805(var1, "Distortion") != null) {
                    var1.method_34582("Distortion").method_1251(var3.id_0806());
                }
            }

            if (var3.id_0748()) {
                if (var1.method_34582(id_0770("⥷㴛ຖ䠯", id_0807(-1790199926) ^ 897629126, id_0808(1971839120) ^ -1610561651, Integer.reverse(1208437227) ^ 475545453))
                    != null) {
                    var1.method_34582("Time").method_1251((float)(System.nanoTime() / Double.longBitsToDouble(-434440161106519389L ^ -5173154256834454877L)));
                }

                if (var1.method_34582(
                        id_0809("梹紦佖蠀摔\uee57\ud8d5ҽ", id_0810(-463995754) ^ -1490875478, Integer.reverse(-1724980598) ^ 1578372027, -36601277 - 839295684)
                    )
                    != null) {
                    id_0811(id_0010(var1, "BlurSize"), var3.id_0812());
                }

                if (id_0813(var1, "Refraction") != null) {
                    id_0814(var1, "Refraction").method_1251(var3.id_0815());
                }

                if (var1.method_34582("Brightness") != null) {
                    var1.method_34582("Brightness").method_1251(var3.id_0816());
                }

                if (var1.method_34582("EnableChromatic") != null) {
                    var1.method_34582("EnableCh".concat("romatic")).method_35649(var3.id_0817() ? 1 : 0);
                }
            }

            if (var3.id_0747()) {
                Cls_349 var4 = var3.id_0818();
                if (var1.method_34582("SmokeColor") != null) {
                    var1.method_34582("SmokeColor")
                        .method_1249(
                            var4.id_0349() / Float.intBitsToFloat(-1437964599 + -1724606153),
                            var4.id_0325() / Float.intBitsToFloat(1183498658 ^ 99991970),
                            var4.id_0352() / Float.intBitsToFloat(Integer.reverse(1995717344) ^ 1143156590)
                        );
                }

                if (var1.method_34582("SmokeI".concat("ntensity")) != null) {
                    var1.method_34582("SmokeIntensity").method_1251(var3.id_0178());
                }

                if (var1.method_34582("Time") != null) {
                    var1.method_34582("Time")
                        .method_1251((float)(System.nanoTime() / Double.longBitsToDouble(3158174171882554231L ^ 7645383495381910391L)) * var3.id_0819());
                }
            }
        }
    }

    private float id_0740(float var1, float var2) {
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 1376926723;
        var4 = Integer.rotateLeft(var4 * -255777449, 12) ^ -1792903611;
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));

        while (true) {
            switch (((var5 ^ var4) - -1963200042) * 768245427) {
                case -2004120332:
                    int var52 = Integer.rotateLeft(88873248 ^ var4, 3) + -1466652133;
                    var3 = class_3532.method_15363(
                        Float.intBitsToFloat(-1062570196 - -2119534804)
                            + var1 * Float.intBitsToFloat(-833437288 + 1885704276)
                            + var2 * Float.intBitsToFloat(Integer.reverse(166870199) ^ -754704772),
                        0.0F,
                        1.0F
                    );
                    var5 = (int)(-434100066 * -2012848005 + -1963200042 ^ var4 ^ -913238654217738199L ^ -913238654217738199L);
                    var6 += 2;
                    break;
                case -1607221783:
                    int var49 = Integer.rotateLeft(2067362405 ^ var4, 18) - -263030410;
                    var49 = (int)(-5076721883746604209L ^ var4 ^ 5026161332604952262L);
                    var5 = Integer.reverse(Integer.reverse(1990413556 * -2012848005 + -1963200042 ^ var4));
                    var49 = Integer.rotateRight(-1516228250 ^ var4, 7) - 314808981;
                    var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));
                    var6 -= 4;
                    break;
                case -1558852676:
                    int var47 = Integer.rotateLeft(1155745833 ^ var4, 11) + 1541626930;
                    var47 = (int)(-8767974025271645361L ^ var4 ^ 3555736054268469618L);

                    try {
                        if ((-3656257379150003117L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));
                    } catch (NoSuchElementException var10) {
                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    }

                    var6 += 2;
                    break;
                case -1516730430:
                    int var46 = Integer.rotateRight(-2019724662 ^ var4, 3) + 1886289393;

                    try {
                        if ((-513467412432474075L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    } catch (IllegalStateException var8) {
                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    }

                    var6 -= 5;
                    break;
                case -919878297:
                    int var42 = Integer.rotateLeft(843634469 ^ var4, 9) - 456109238;
                    var42 = (int)(-1082419615774741681L ^ var4 ^ 1099022457537842213L);
                    var5 = (int)(-92639512 * -2012848005 + -1963200042 ^ var4 ^ 1442598085089930136L ^ 1442598085089930136L);
                    var42 = (Integer.rotateLeft(-1182863760 ^ var4, 10) + 2059173579) * -1182863759;
                    var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    var42 = Integer.rotateRight(1392594563 ^ var4, 13) + 294002968;
                    var6 += 5;
                    break;
                case -639360085:
                    int var41 = (Integer.rotateRight(1505851071 ^ var4, 14) - -490012580) * 1505851071;

                    try {
                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    } catch (NoSuchElementException var9) {
                        var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));
                    }
                    break;
                case -550424818:
                    int var40 = (Integer.rotateRight(1591029975 ^ var4, 14) - -2144433852) * 1591029975;
                    Cls_834.id_0022();
                    throw null;
                case -434100066:
                    return var3;
                case 272430837:
                    int var38 = Integer.rotateRight(-2055787473 ^ var4, 3) - 768342252;
                    var38 = (int)(-8396914984313750088L ^ var4 ^ -6201965666277868767L);
                    var5 = 930731426 * -2012848005 + -1963200042 ^ var4 ^ 2070897373 ^ 2070897373;
                    break;
                case 800306233:
                    int var33 = (Integer.rotateRight(609887550 ^ var4, 7) - 1799889341) * 609887551;
                    var5 = (737091442 * -2012848005 + -1963200042 ^ var4) + 120466194 - 120466194;
                    var33 = (Integer.rotateLeft(-1222669255 ^ var4, 9) + 825203234) * -1222669255;
                    var33 = (int)(8479471074651990863L ^ var4 ^ -5082168031028099445L);
                    var33 = (int)(-4387059289926219347L ^ var4 ^ -1381688031022666771L);
                    var5 = -1798128256 * -2012848005 + -1963200042 ^ var4 ^ -195301539 ^ -195301539;
                    var33 = (int)(3562559080415596407L ^ var4 ^ 8955323973580214064L);
                    var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    var6++;
                    break;
                case 930731426:
                    int var32 = (Integer.rotateRight(-1670987341 ^ var4, 6) + -187755544) * -1670987341;
                    if (Cls_834.id_0021()) {
                        var5 = (-2004120332 * -2012848005 + -1963200042 ^ var4) + 811579281 - 811579281;
                        var6 += 3;
                    } else {
                        try {
                            var6 += 5;
                            var5 = -550424818 * -2012848005 + -1963200042 ^ var4 ^ 1376575374 ^ 1376575374;
                        } catch (NoSuchElementException var12) {
                            var5 = -550424818 * -2012848005 + -1963200042 ^ var4;
                        }

                        var6 -= 5;
                    }
                    break;
                case 1043129286:
                    int var30 = (Integer.rotateRight(-755631845 ^ var4, 13) + -1876506240) * -755631845;
                    var5 = 337155248 * -2012848005 + -1963200042 ^ var4;
                    var30 = (Integer.rotateLeft(-1069114756 ^ var4, 11) - 1290425407) * -1069114755;

                    try {
                        var6 -= 5;
                        if ((4718540523904847791L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    } catch (IllegalArgumentException var11) {
                        var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));
                    }
                    break;
                case 1301037342:
                    int var28 = (Integer.rotateLeft(-1738247152 ^ var4, 6) + 2022157611) * -1738247151;
                    var5 = 1290687497 * -2012848005 + -1963200042 ^ var4;
                    var28 = (Integer.rotateLeft(638932792 ^ var4, 7) + -1594675453) * 638932793;

                    try {
                        var6--;
                        if ((-3379755653235679585L ^ var4 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    } catch (IllegalArgumentException var7) {
                        var5 = 930731426 * -2012848005 + -1963200042 ^ var4;
                    }
                    break;
                case 1985348408:
                    int var26 = (Integer.rotateRight(-619661257 ^ var4, 14) - -1956385308) * -619661257;
                    var5 = (int)(1713284157 * -2012848005 + -1963200042 ^ var4 ^ 3912579030112370282L ^ 3912579030112370282L);
                    var26 = (Integer.rotateLeft(-204025924 ^ var4, 17) - -1956591873) * -204025923;
                    var5 = 930731426 * -2012848005 + -1963200042 ^ var4 ^ 1973130722 ^ 1973130722;
                    var6 += 4;
                    break;
                case 2109117373:
                    int var23 = Integer.rotateLeft(2075548320 ^ var4, 18) + -9267045;
                    var5 = -910189195 * -2012848005 + -1963200042 ^ var4;
                    var23 = (Integer.rotateLeft(421337713 ^ var4, 6) + 249811690) * 421337713;
                    var23 = (int)(-2616674619300189361L ^ var4 ^ -7644716219001988466L);
                    var5 = (int)(930731426 * -2012848005 + -1963200042 ^ var4 ^ -402270801507498419L ^ -402270801507498419L);
                    var6++;
                    break;
                default:
                    int var10000 = Integer.rotateRight(-630440566 ^ var4, 14) + 2004423409;
                    var5 = Integer.reverse(Integer.reverse(930731426 * -2012848005 + -1963200042 ^ var4));
            }
        }
    }

    private boolean id_0784(class_287 var1, Matrix4f var2, Cls_401 var3, Cls_401 var4, Cls_401 var5, Cls_401 var6, int var7) {
        try {
            int var9 = 1078676718;
            var9 = Integer.rotateLeft(var9 * -174519639, 3) ^ -712402948;
            var9 = Integer.rotateRight(System.identityHashCode(this) ^ var9, 23);
            var9 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 26);
            int var10 = var9 ^ 109532101;
            if ((var10 ^ var9) != 109532101) {
                int var10000 = (1187782443 ^ var9) + -1592943191;
            }

            if ((748 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var3.valid() && var4.valid() && var5.valid() && var6.valid()) {
            int var8 = class_3532.method_15340(var7, 0, -507407204 + 507407459) << (-474309332 ^ -474309324) | -1958404031 + 1975181246;
            var1.method_22918(var2, var3.x(), var3.y(), var3.z()).method_22913(var5.u(), var5.v()).method_39415(var8);
            var1.method_22918(var2, var4.x(), var4.y(), var4.z()).method_22913(var6.u(), var6.v()).method_39415(var8);
            var1.method_22918(var2, var5.x(), var5.y(), var5.z()).method_22913(var3.u(), var3.v()).method_39415(var8);
            var1.method_22918(var2, var6.x(), var6.y(), var6.z()).method_22913(var4.u(), var4.v()).method_39415(var8);
            return true;
        } else {
            return false;
        }
    }

    private float id_0741(float var1) {
        byte var4 = 0;
        int var2 = 671901162;
        var2 = Integer.rotateLeft(var2 * -313370873, 26) ^ 1509991877;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 3);
        int var3 = var2 - -1764905034 + 409645894 - 409645894;

        while (true) {
            switch (var2 - var3) {
                case -1991441941:
                    int var61 = (Integer.rotateLeft(-543400976 ^ var2, 14) + 407683403) * -543400975;
                    var61 = (int)(2340489122470426584L ^ var2 ^ -3343500836929540825L);
                    var3 = var2 - -1097706296 + 198906378 - 198906378;
                    var61 = (int)(3220832349104451413L ^ var2 ^ -7018527581715696460L);
                    var3 = var2 - -1764905034 + -1477246708 - -1477246708;
                    var4 += 5;
                    break;
                case -1764905034:
                    int var56 = (Integer.rotateLeft(1246234420 ^ var2, 12) - 51805831) * 1246234421;
                    if (!Cls_834.id_0021()) {
                        var56 = (int)(-4263834578553037347L ^ var2 ^ 6874045613736731766L);
                        var3 = var2 - -817496133 ^ -1314652765 ^ -1314652765;
                        var56 = (int)(-2847209219049081023L ^ var2 ^ -6779854733220504280L);
                        var3 = var2 - 120930946 + 152716285 - 152716285;
                        var4 -= 2;
                    } else {
                        var3 = (int)(var2 - 1912132987 ^ 3192983383186577727L ^ 3192983383186577727L);
                        var56 = (Integer.rotateLeft(-1325487243 ^ var2, 9) - 1932812902) * -1325487243;
                        var56 = (int)(8235963626017844047L ^ var2 ^ -585323803098658487L);
                    }
                    break;
                case -1642173154:
                    int var53 = Integer.rotateLeft(-579403380 ^ var2, 14) - -708391121;
                    var53 = (int)(4623587956485242460L ^ var2 ^ 7786442918677392773L);
                    var3 = var2 - 234843166;
                    var53 = (int)(7429097057803997520L ^ var2 ^ 1559288009311347683L);
                    var3 = var2 - -1764905034 ^ -1580173185 ^ -1580173185;
                    var4 += 3;
                    break;
                case -1041656876:
                    int var50 = (Integer.rotateRight(1947721691 ^ var2, 17) + 323074752) * 1947721691;
                    var3 = var2 - 1413231151 ^ -1784997677 ^ -1784997677;
                    var50 = (Integer.rotateLeft(-1153655272 ^ var2, 10) + -1330330589) * -1153655271;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1619956281));
                    var50 = (Integer.rotateLeft(287932124 ^ var2, 5) - 409205727) * 287932125;
                    var3 = Integer.reverse(Integer.reverse(var2 - -1764905034));
                    break;
                case -875302917:
                    int var47 = Integer.rotateLeft(1489672676 ^ var2, 14) - -991542825;
                    var3 = var2 - 1242591590;
                    var47 = (Integer.rotateRight(1969454654 ^ var2, 17) - 996796605) * 1969454655;
                    var47 = (int)(4059286595540932778L ^ var2 ^ 737866595198819707L);
                    var3 = var2 - -1764905034 ^ 754223096 ^ 754223096;
                    break;
                case -756673209:
                    int var42 = (Integer.rotateLeft(1661060625 ^ var2, 15) + 26516298) * 1661060625;
                    var42 = (int)(-6794972873915831473L ^ var2 ^ 3253994879234666167L);
                    var3 = var2 - -992864627;
                    var42 = (Integer.rotateRight(369330871 ^ var2, 5) - -1362400412) * 369330871;
                    var3 = var2 - -1764905034 + -1892609056 - -1892609056;
                    var42 = Integer.rotateLeft(1700883013 ^ var2, 15) - 1261010326;
                    var42 = (int)(-6353518628946252977L ^ var2 ^ 8466911447916012150L);
                    var4 += 5;
                    break;
                case -421575681:
                    int var40 = Integer.rotateLeft(-776534324 ^ var2, 13) - 1770484207;
                    var40 = (int)(-2340734505634149538L ^ var2 ^ -1599885172871130407L);
                    var3 = var2 - -1764905034 + -1057571567 - -1057571567;
                    var4 += 3;
                    break;
                case -368218967:
                    int var36 = (Integer.rotateLeft(-26626503 ^ var2, 18) + -752177118) * -26626503;
                    var36 = (int)(4385125068302510927L ^ var2 ^ -3641016150269504409L);
                    var36 = (int)(7362072193496558019L ^ var2 ^ 6214453990900457863L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1126793461));
                    var36 = (int)(7606005448953949279L ^ var2 ^ 1594394768288874186L);
                    var3 = var2 - -1764905034;
                    var4 -= 4;
                    break;
                case -23074528:
                    int var35 = (Integer.rotateLeft(-1483347780 ^ var2, 7) - 1334103551) * -1483347779;
                    var3 = var2 - -1764905034 ^ -1790171318 ^ -1790171318;
                    break;
                case 120930946:
                    int var32 = Integer.rotateRight(402697195 ^ var2, 6) + -328044368;
                    Cls_834.id_0022();
                    var32 = (int)(-6864227341675284003L ^ var2 ^ 5063030475860012203L);
                    var3 = (int)(var2 - -749462286 ^ 5054398668347830720L ^ 5054398668347830720L);
                    var32 = (int)(-833430341138098400L ^ var2 ^ -2127182886642236145L);
                    var3 = Integer.reverse(Integer.reverse(var2 - 1912132987));
                    var4 -= 3;
                    break;
                case 821199008:
                    int var29 = (Integer.rotateRight(-1396430854 ^ var2, 8) + -266439039) * -1396430853;
                    var3 = var2 - -1849240193;
                    var29 = (Integer.rotateLeft(803332029 ^ var2, 8) - -793266402) * 803332029;
                    var29 = (int)(-1345607068415628465L ^ var2 ^ 2193397166988883831L);

                    try {
                        var4 -= 5;
                        var3 = Integer.reverse(Integer.reverse(var2 - -1764905034));
                    } catch (IllegalStateException var5) {
                        var3 = var2 - -1764905034 ^ -1662120413 ^ -1662120413;
                    }

                    var4 -= 5;
                    break;
                case 965075603:
                    int var27 = (Integer.rotateRight(1480717307 ^ var2, 14) + -1269159264) * 1480717307;
                    var3 = var2 - 694123973 ^ -217590081 ^ -217590081;
                    var27 = (Integer.rotateRight(493348434 ^ var2, 6) + -1812823255) * 493348435;
                    var3 = var2 - -1764905034 ^ -1606215460 ^ -1606215460;
                    var4 -= 5;
                    break;
                case 995933633:
                    int var24 = (Integer.rotateRight(945036382 ^ var2, 10) - -695398755) * 945036383;
                    var3 = Integer.reverse(Integer.reverse(var2 - 593686498));
                    var24 = Integer.rotateLeft(-401884447 ^ var2, 16) + 499728506;
                    var24 = (int)(3078514756078070607L ^ var2 ^ -3114094993867147101L);

                    try {
                        var4 += 5;
                        if ((4270667199764676149L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(var2 - -1764905034 ^ 8224004890624723743L ^ 8224004890624723743L);
                    } catch (UnsupportedOperationException var6) {
                        var3 = Integer.reverse(Integer.reverse(var2 - -1764905034));
                    }
                    break;
                case 1912132987:
                    int var22 = (Integer.rotateLeft(250251677 ^ var2, 4) - -758888130) * 250251677;
                    var22 = (int)(-3722181523205199025L ^ var2 ^ -5606837387616832159L);
                    return class_3532.method_15363(
                        Float.intBitsToFloat(-1075034168 ^ -2132767995) - var1 * Float.intBitsToFloat(-730587588 - -1777150322), 0.0F, 1.0F
                    );
                default:
                    int var10000 = Integer.rotateLeft(693964301 ^ var2, 8) - 111301326;
                    var10000 = (int)(-1445760826675500209L ^ var2 ^ -4823211052454348274L);
                    var3 = var2 - -1764905034 ^ -1043142146 ^ -1043142146;
            }
        }
    }

    private void id_0792(
        class_287 var1, class_4665 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
    ) {
        float var13 = var6 - var3;
        float var14 = var7 - var4;
        float var15 = var8 - var5;
        float var16 = (float)Math.sqrt(var13 * var13 + var14 * var14 + var15 * var15);
        if (var16 != 0.0F) {
            Vector3f var17 = var2.method_56820(var13 / var16, var14 / var16, var15 / var16, new Vector3f());
            Matrix4f var18 = var2.method_23761();
            var1.method_22918(var18, var3, var4, var5).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
            var1.method_22918(var18, var6, var7, var8).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
        }
    }

    private static void id_0811(class_284 var0, float var1) {
        int var2 = -136286740;
        var2 = Integer.rotateLeft(var2 * 1591597125, 23) ^ -1807435817;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 22);
        int var3 = var2 ^ 830375921;
        if ((var3 ^ var2) != 830375921) {
            int var10000 = (-962663907 ^ var2) + -1903596348;
        }

        var0.method_1251(var1);
    }

    private static String id_0809(String var0, int var1, int var2, int var3) {
        int var4 = 1310417087;
        var4 = Integer.rotateLeft(var4 * -1221509389, 10) ^ -1224967810;
        var4 = var3 ^ var4;
        int var5 = var4 ^ -645649908;
        if ((var5 ^ var4) != -645649908) {
            int var10000 = (-1751168333 ^ var4) - -835119501;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private static class_284 id_0814(class_5944 var0, String var1) {
        int var2 = -2092477403;
        var2 = Integer.rotateLeft(var2 * 688682087, 17) ^ -31116850;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 8);
        int var3 = var2 ^ -1296029480;
        if ((var3 ^ var2) != -1296029480) {
            int var10000 = (830962941 ^ var2) - -1535568936;
        }

        return var0.method_34582(var1);
    }

    private static Object id_0789(Field var0, Object var1) {
        int var2 = id_0736.Cls_577(161294551);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 18);
        int var3 = var2 ^ -265835363;
        if ((var3 ^ var2) != -265835363) {
            int var10000 = Integer.rotateRight(-105216950 ^ var2, 18) + 1106486321;
        }

        try {
            return var0.get(var1);
        } catch (IllegalAccessException varEx) {
            throw new RuntimeException(varEx);
        }
    }

    private static int id_0795(int var0) {
        int var1 = -180257951;
        var1 = Integer.rotateLeft(var1 * 1146819053, 28) ^ -1767990420;
        int var2 = var1 ^ 129529460;
        if ((var2 ^ var1) != 129529460) {
            int var10000 = (-218559211 ^ var1) - 765556538;
        }

        return Integer.reverse(var0);
    }

    private static class_284 id_0801(class_5944 var0, String var1) {
        int var2 = id_0736.Cls_577(547043272);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 10);
        int var3 = var2 ^ -804745271;
        if ((var3 ^ var2) != -804745271) {
            int var10000 = Integer.rotateLeft(-258754559 ^ var2, 17) + 641787738;
            var10000 = (int)(3612192823749962575L ^ var2 ^ -3384310971509388909L);
        }

        return var0.method_34582(var1);
    }

    private static int id_0808(int var0) {
        int var1 = id_0736.Cls_577(2068027460);
        int var2 = var1 ^ 1410913526;
        if ((var2 ^ var1) != 1410913526) {
            int var10000 = (Integer.rotateRight(794512562 ^ var1, 8) + -1066669879) * 794512563;
        }

        return Integer.reverse(var0);
    }

    private static int id_0803(int var0) {
        int var1 = -360111068;
        var1 = Integer.rotateLeft(var1 * -767115789, 22) ^ 897216229;
        int var2 = var1 ^ -1801677760;
        if ((var2 ^ var1) != -1801677760) {
            int var10000 = (2115350628 ^ var1) - -1280267254;
        }

        return Integer.reverse(var0);
    }

    private static String id_0794(String var0, int var1, int var2, int var3) {
        int var4 = -1693973967;
        var4 = Integer.rotateLeft(var4 * -1201328979, 26) ^ 1621665538;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = var2 ^ var4;
        int var5 = var4 ^ -364064437;
        if ((var5 ^ var4) != -364064437) {
            int var10000 = (1900335994 ^ var4) + 743761851;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private static class_284 id_0805(class_5944 var0, String var1) {
        int var2 = -1679977001;
        var2 = Integer.rotateLeft(var2 * -509387067, 13) ^ -894559232;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 412071891;
        if ((var3 ^ var2) != 412071891) {
            int var10000 = (-2091769340 ^ var2) + 797231231;
        }

        return var0.method_34582(var1);
    }

    private static int id_0810(int var0) {
        int var1 = id_0736.Cls_577(-1552145493);
        var1 = Integer.rotateRight(var0 ^ var1, 18);
        int var2 = var1 ^ 171810767;
        if ((var2 ^ var1) != 171810767) {
            int var10000 = Integer.rotateLeft(-1455309724 ^ var1, 8) - -2091684009;
        }

        return Integer.reverse(var0);
    }

    private static List id_0778() {
        int var0 = 1375208916;
        var0 = Integer.rotateLeft(var0 * 1699392325, 22) ^ 668967601;
        int var1 = var0 ^ 1283537426;
        if ((var1 ^ var0) != 1283537426) {
            int var10000 = (494485446 ^ var0) + 1584838083;
        }

        return List.of();
    }

    private static class_284 id_0813(class_5944 var0, String var1) {
        int var2 = 1366066563;
        var2 = Integer.rotateLeft(var2 * 101933679, 8) ^ 1544630049;
        int var3 = var2 ^ 174029643;
        if ((var3 ^ var2) != 174029643) {
            int var10000 = (1530134216 ^ var2) - 1010867791;
        }

        return var0.method_34582(var1);
    }

    private static int id_0800(int var0) {
        int var1 = 468610860;
        var1 = Integer.rotateLeft(var1 * -1500706237, 17) ^ -1430048860;
        int var2 = var1 ^ -2012170548;
        if ((var2 ^ var1) != -2012170548) {
            int var10000 = (-1812014624 ^ var1) + 577998669;
        }

        return Integer.reverse(var0);
    }

    private static class_284 id_0802(class_5944 var0, String var1) {
        int var2 = id_0736.Cls_577(283611603);
        int var3 = var2 ^ -895321794;
        if ((var3 ^ var2) != -895321794) {
            int var10000 = Integer.rotateLeft(-632952595 ^ var2, 14) - 1926550510;
            var10000 = (int)(1798984435993209679L ^ var2 ^ 8129141475863272511L);
        }

        return var0.method_34582(var1);
    }

    private static String id_0797(String var0, int var1, int var2, int var3) {
        int var4 = 1967515160;
        var4 = Integer.rotateLeft(var4 * 642182607, 15) ^ -1782354814;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateLeft(var1 ^ var4, 27);
        int var5 = var4 ^ 408931509;
        if ((var5 ^ var4) != 408931509) {
            int var10000 = (1830431405 ^ var4) + 1488244780;
        }

        return id_0737(var0, var1, var2, var3);
    }

    private static String[] id_0791(String var0) {
        int var5 = -1350749636;
        var5 = Integer.rotateLeft(var5 * 319651439, 19) ^ -57581809;
        int var6 = var5 ^ 1754983161;
        if ((var6 ^ var5) != 1754983161) {
            int var10000 = (-941107003 ^ var5) - 691406145;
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

    private static List id_0777() {
        int var0 = 117266644;
        var0 = Integer.rotateLeft(var0 * 403469969, 20) ^ -672048246;
        int var1 = var0 ^ -1842677239;
        if ((var1 ^ var0) != -1842677239) {
            int var10000 = (-1797807395 ^ var0) - -999146796;
        }

        return List.of();
    }

    private static int id_0807(int var0) {
        int var1 = -93573406;
        var1 = Integer.rotateLeft(var1 * -1237970795, 9) ^ 1808213294;
        var1 = Integer.rotateRight(var0 ^ var1, 15);
        int var2 = var1 ^ -1790574916;
        if ((var2 ^ var1) != -1790574916) {
            int var10000 = (1865011294 ^ var1) - 2031569239;
        }

        return Integer.reverse(var0);
    }

    private static List id_0776(Collection var0) {
        int var1 = 1009932221;
        var1 = Integer.rotateLeft(var1 * -852576915, 20) ^ -1578492966;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 27);
        int var2 = var1 ^ 1219660079;
        if ((var2 ^ var1) != 1219660079) {
            int var10000 = (1954602642 ^ var1) - 2082536648;
        }

        return List.copyOf(var0);
    }

    private static List id_0790() {
        int var0 = -1683605101;
        var0 = Integer.rotateLeft(var0 * 1074715299, 17) ^ 1730791482;
        int var1 = var0 ^ -1338562614;
        if ((var1 ^ var0) != -1338562614) {
            int var10000 = (730930777 ^ var0) - 1508362653;
        }

        return List.of();
    }

    private static class_284 id_0796(class_5944 var0, String var1) {
        int var2 = id_0736.Cls_577(-1876348983);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        int var3 = var2 ^ 928891798;
        if ((var3 ^ var2) != 928891798) {
            int var10000 = (Integer.rotateRight(-1485509537 ^ var2, 7) - 1267089084) * -1485509537;
        }

        return var0.method_34582(var1);
    }

    private static String[] gdmpuo2ayfr3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
