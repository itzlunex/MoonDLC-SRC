package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_312;

public class Cls_369 implements Cls_595 {
    @Expose
    @SerializedName("x")
    private float x;
    @Expose
    @SerializedName("y")
    private float y;
    public float initialXVal;
    public float initialYVal;
    private float startX;
    private float startY;
    private float dragStartX;
    private float dragStartY;
    private float resizeStartMouseX;
    private float resizeStartMouseY;
    private float resizeStartScale;
    private float resizeStartWidth;
    private float resizeStartHeight;
    private int shiftAxis;
    private boolean dragging;
    private boolean resizing;
    private float width = 0.0F;
    private float height = 0.0F;
    @Expose
    @SerializedName("scale")
    private float scale = 1.0F;
    @Expose
    @SerializedName("name")
    private final String name;
    private final IModule module;
    public static boolean dragBlocked;
    private static final int ds58rqbi9zjz = -1490255808;
    private static final int kvtwvl5j4q0o = 909886248;
    private static final int wk8a1bns = -99873073;
    private static final int f4w2dujze = -1933763921;

    public String getName() {
        int var1 = 496363234;
        var1 = Integer.rotateLeft(var1 * 337270219, 7) ^ -1665175521;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1689552861;
        if ((var2 ^ var1) != 1689552861) {
            int var10000 = (2032230719 ^ var1) + 2089240154;
        }

        return this.name;
    }

    public Cls_369(IModule var1, String var2, float var3, float var4) {
        this.module = var1;
        this.name = var2;
        this.x = this.roundToHalf(var3);
        this.y = this.roundToHalf(var4);
        this.initialXVal = var3;
        this.initialYVal = var4;
        Cls_617.id_6410().id_2266(new Cls_775<Cls_617>(-1, this::deobf_lambda_new_0));
    }



    public IModule getModule() {
        int var1 = 96262544;
        var1 = Integer.rotateLeft(var1 * 856296277, 10) ^ -1446903411;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1783857990;
        if ((var2 ^ var1) != 1783857990) {
            int var10000 = (1877957334 ^ var1) - -1519927801;
        }

        return this.module;
    }

    public boolean isActive() {
        try {
            int var1 = -2005742596;
            var1 = Integer.rotateLeft(var1 * -657854881, 17) ^ -879418802;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ 1439872387;
            if ((var2 ^ var1) != 1439872387) {
                int var10000 = (-576684417 ^ var1) + -74037006;
            }

            if ((880 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            ma16umsakzvf();
            throw null;
        } else {
            return this.dragging || this.resizing;
        }
    }

    private void deobf_lambda_new_0(Cls_617 var1) {
        int var4 = 0;
        int var2 = -1061818194;
        var2 = Integer.rotateLeft(var2 * -1493447451, 19) ^ -1437508891;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1243834728;

        while (true) {
            var4 = var3 ^ var2;
            if (var4 > 488894510) {
                if (var4 > 1243834728) {
                    if (var4 > 1310412784) {
                        if (var4 == 1315066702) {
                            int var47 = (Integer.rotateRight(-1767712042 ^ var2, 5) - 1108746021) * -1767712041;
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -79032684));
                            var47 = Integer.rotateRight(1959483715 ^ var2, 17) + 687697496;
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1243834728));
                            var47 = Integer.rotateRight(900575662 ^ var2, 9) - -2073681075;
                            continue;
                        }

                        if (var4 == 1573308006) {
                            int var46 = Integer.rotateRight(-1056323446 ^ var2, 11) + 1686956017;
                            Cls_834.id_0022();
                            throw null;
                        }

                        int var10000 = Integer.rotateLeft(872329801 ^ var2, 9) + 1345664530;
                        var10000 = (int)(-1059440527128859825L ^ var2 ^ -4208469703318286519L);
                        if (var4 == 2134056503) {
                            var10000 = (Integer.rotateRight(-1135676706 ^ var2, 10) - -772995043) * -1135676705;
                            var3 = var2 ^ 1031921569 ^ 48776546 ^ 48776546;
                            var10000 = Integer.rotateLeft(-1295681687 ^ var2, 9) + -1438182158;
                            var10000 = (int)(8104185009945242447L ^ var2 ^ 5753492672425315646L);

                            try {
                                var4 += 4;
                                if ((1096544488128990811L ^ var2 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var3 = var2 ^ 1243834728;
                            } catch (UnsupportedOperationException var5) {
                                var3 = var2 ^ 1243834728;
                            }

                            var4 += 5;
                            continue;
                        }
                    } else {
                        if (var4 == 1308175581) {
                            int var55 = (Integer.rotateLeft(1849856373 ^ var2, 16) - 1584217190) * 1849856373;
                            var55 = (int)(-5985214325636928689L ^ var2 ^ -8944004711498320847L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1243834728));
                            var55 = Integer.rotateRight(2093993510 ^ var2, 18) - 562533845;
                            continue;
                        }

                        if (var4 == 1310412784) {
                            int var52 = (Integer.rotateRight(-820169262 ^ var2, 12) + 417801129) * -820169261;
                            var3 = var2 ^ 966125116;
                            var52 = (Integer.rotateLeft(-1909103527 ^ var2, 4) + 1020577282) * -1909103527;
                            var52 = (int)(5514598800252267343L ^ var2 ^ 7617982918156694750L);
                            var3 = var2 ^ 1243834728 ^ -890490521 ^ -890490521;
                            var4 -= 4;
                            continue;
                        }

                        int var50 = (Integer.rotateLeft(-749305867 ^ var2, 13) - -1680400922) * -749305867;
                        var50 = (int)(1289386050926734159L ^ var2 ^ 6836608382807936536L);
                    }
                } else if (var4 > 510921672) {
                    if (var4 == 874209079) {
                        int var62 = (Integer.rotateLeft(2078684052 ^ var2, 18) - 87940647) * 2078684053;
                        var3 = var2 ^ 914811376 ^ -980805586 ^ -980805586;
                        var62 = Integer.rotateLeft(-868505875 ^ var2, 12) - -1080633874;
                        var62 = (int)(1047378078454836047L ^ var2 ^ -1382460937143209789L);

                        try {
                            var3 = (int)(var2 ^ 1243834728 ^ 4641738822431387790L ^ 4641738822431387790L);
                        } catch (UnsupportedOperationException var10) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1243834728));
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 1243834728) {
                        int var59 = (Integer.rotateLeft(1156841245 ^ var2, 11) - 1575584702) * 1156841245;
                        var59 = (int)(-8772641400591946929L ^ var2 ^ 6859126380944728403L);
                        if (!Cls_834.id_0021()) {
                            try {
                                var4 -= 4;
                                if ((2880743103303506333L ^ var2 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var3 = (int)(var2 ^ 1573308006 ^ 7468047120478205879L ^ 7468047120478205879L);
                            } catch (NoSuchElementException var12) {
                                var3 = var2 ^ 1573308006 ^ 876697589 ^ 876697589;
                            }
                        } else {
                            var59 = (int)(-1489528891941843761L ^ var2 ^ -4626746081223869575L);
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -242304769));
                        }
                        continue;
                    }

                    int var58 = Integer.rotateLeft(-1719891256 ^ var2, 6) + -1703776909;
                } else {
                    if (var4 == 504359780) {
                        int var69 = (Integer.rotateLeft(-402933296 ^ var2, 15) + 467214187) * -402933295;
                        return;
                    }

                    if (var4 == 510921672) {
                        int var65 = (Integer.rotateLeft(1154248312 ^ var2, 11) + 1495203779) * 1154248313;
                        var3 = var2 ^ 528208746 ^ 1310608599 ^ 1310608599;
                        var65 = (Integer.rotateRight(189536599 ^ var2, 4) - 1653911748) * 189536599;
                        var65 = (int)(9053220438758074204L ^ var2 ^ -181544463508744554L);
                        var3 = (int)(var2 ^ -1049265228 ^ 9198347732049123056L ^ 9198347732049123056L);
                        var65 = (int)(-1323900713884883022L ^ var2 ^ -2030698259369789808L);
                        var3 = (int)(var2 ^ 1243834728 ^ 5687668863573683751L ^ 5687668863573683751L);
                        var4 -= 2;
                        continue;
                    }
                }
            } else if (var4 > -1168616967) {
                if (var4 > -527229366) {
                    if (var4 == -242304769) {
                        int var76 = Integer.rotateRight(1676488003 ^ var2, 15) + 504765016;
                        if (this.dragging) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1300694515));
                            var76 = Integer.rotateRight(-84042357 ^ var2, 18) + 1762898704;
                            var3 = var2 ^ -527229366 ^ 93170475 ^ 93170475;
                            var4--;
                        } else {
                            var3 = (var2 ^ -977480961) + 1881809626 - 1881809626;
                            var76 = (Integer.rotateLeft(1114146129 ^ var2, 11) + 252036106) * 1114146129;
                            var76 = (int)(-9161962748407125169L ^ var2 ^ -6077463548677018523L);
                            var3 = var2 ^ 504359780;
                            var4 -= 2;
                        }
                        continue;
                    }

                    if (var4 == 258979778) {
                        int var73 = Integer.rotateRight(1668955271 ^ var2, 15) - 271250324;
                        var3 = (int)(var2 ^ 1848142029 ^ -4910089477317928965L ^ -4910089477317928965L);
                        var73 = Integer.rotateRight(783034639 ^ var2, 8) - -1422485492;
                        var73 = (int)(-6738939802674563085L ^ var2 ^ 1051776455358343461L);
                        var3 = var2 ^ 1243834728;
                        continue;
                    }

                    int var70 = (Integer.rotateRight(1333265050 ^ var2, 12) + -1545211935) * 1333265051;
                    if (var4 == 488894510) {
                        var70 = Integer.rotateRight(2141295211 ^ var2, 18) + 2028886576;
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 670773916));
                        var70 = Integer.rotateRight(435204770 ^ var2, 6) + 679690457;

                        try {
                            var4--;
                            if ((3283008731585256847L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 ^ 1243834728));
                        } catch (UnsupportedOperationException var7) {
                            var3 = var2 ^ 1243834728 ^ 2021407644 ^ 2021407644;
                        }

                        var4 += 5;
                        continue;
                    }
                } else {
                    if (var4 == -949125340) {
                        int var82 = Integer.rotateRight(1863657699 ^ var2, 16) + 2012058296;
                        var3 = var2 ^ 1363138720 ^ 880321889 ^ 880321889;
                        var82 = (Integer.rotateRight(-1406725450 ^ var2, 8) - -585571515) * -1406725449;
                        var3 = (var2 ^ 1243834728) + 1763651970 - 1763651970;
                        var4 += 2;
                        continue;
                    }

                    if (var4 == -527229366) {
                        int var81 = (Integer.rotateRight(365108146 ^ var2, 5) + -1493304887) * 365108147;
                        this.clampToScreen();

                        try {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 504359780));
                        } catch (IllegalArgumentException var11) {
                            var3 = (var2 ^ 504359780) + -514278030 - -514278030;
                        }

                        var4 += 5;
                        continue;
                    }

                    int var80 = Integer.rotateLeft(-995870460 ^ var2, 11) - -733968713;
                }
            } else if (var4 > -1324354920) {
                if (var4 == -1236087576) {
                    int var87 = (Integer.rotateRight(-1747000974 ^ var2, 5) + 1750789129) * -1747000973;
                    var3 = var2 ^ 618610036 ^ -2045594228 ^ -2045594228;
                    var87 = Integer.rotateLeft(1531271332 ^ var2, 14) - 298015511;

                    try {
                        var3 = (int)(var2 ^ 1243834728 ^ 551124612494436416L ^ 551124612494436416L);
                    } catch (IllegalStateException var9) {
                        var3 = (int)(var2 ^ 1243834728 ^ -5727977292961367680L ^ -5727977292961367680L);
                    }
                    continue;
                }

                if (var4 == -1168616967) {
                    int var85 = Integer.rotateRight(-1821991221 ^ var2, 5) + -573908528;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1509085989));
                    var85 = (Integer.rotateRight(1572318226 ^ var2, 14) + 1570469225) * 1572318227;

                    try {
                        if ((839040888799932065L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (int)(var2 ^ 1243834728 ^ 2259262658060139592L ^ 2259262658060139592L);
                    } catch (ArithmeticException var6) {
                        var3 = var2 ^ 1243834728;
                    }
                    continue;
                }

                int var84 = (Integer.rotateRight(-1304315109 ^ var2, 9) + -1705818240) * -1304315109;
            } else {
                if (var4 == -1774020268) {
                    int var91 = Integer.rotateRight(-499311921 ^ var2, 15) - 1774444108;
                    var3 = (int)(var2 ^ 330492132 ^ 9035182678488787332L ^ 9035182678488787332L);
                    var91 = (Integer.rotateRight(911807735 ^ var2, 9) - -1725486812) * 911807735;
                    var91 = (int)(2580021543163294757L ^ var2 ^ -2690374630649238963L);
                    var3 = var2 ^ 1243834728 ^ -1160374600 ^ -1160374600;
                    var4 -= 5;
                    continue;
                }

                if (var4 == -1324354920) {
                    int var90 = Integer.rotateLeft(-1374531476 ^ var2, 8) - 412441679;

                    try {
                        var4 += 4;
                        if ((7229564196178877337L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = (int)(var2 ^ 1243834728 ^ -1737518157368025123L ^ -1737518157368025123L);
                    } catch (UnsupportedOperationException var8) {
                        var3 = (var2 ^ 1243834728) + -359305525 - -359305525;
                    }

                    var4--;
                    continue;
                }
            }

            int var89 = Integer.rotateRight(1051634215 ^ var2, 10) - -1685833228;
            var3 = var2 ^ 1243834728;
        }
    }

    public void setScale(float var1) {
        int var4 = 0;
        int var2 = -211146415;
        var2 = Integer.rotateLeft(var2 * -293884209, 24) ^ 1264724889;
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 13);
        int var3 = var2 - 797984417;

        while (true) {
            var4 = var2 - var3;
            switch (var4 & 7) {
                case 0:
                    if (var4 == -913463808) {
                        int var91 = Integer.rotateLeft(1671834216 ^ var2, 15) + 360497619;
                        var3 = Integer.reverse(Integer.reverse(var2 - -35206200));
                        var91 = Integer.rotateRight(2045254727 ^ var2, 18) - -948368428;
                        var3 = var2 - 797984417 ^ -254847639 ^ -254847639;
                        var91 = (Integer.rotateLeft(1585238941 ^ var2, 14) - 1971011390) * 1585238941;
                        var91 = (int)(-7147637431773893809L ^ var2 ^ 446000511569138765L);
                        var4--;
                        continue;
                    }

                    if (var4 == -1227815656) {
                        int var88 = Integer.rotateRight(446627399 ^ var2, 6) - 1033791956;
                        var3 = (int)(var2 - -1547232112 ^ 2189965199563310303L ^ 2189965199563310303L);
                        var88 = (Integer.rotateLeft(-500163 ^ var2, 18) - 57739422) * -500163;
                        var88 = (int)(4416606268049124175L ^ var2 ^ 2121339572951045956L);

                        try {
                            var4 -= 2;
                            if ((-2689961246463992053L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 - 797984417;
                        } catch (NoSuchElementException var7) {
                            var3 = var2 - 797984417 ^ -464042483 ^ -464042483;
                        }

                        var4 += 4;
                        continue;
                    }

                    int var85 = Integer.rotateRight(-1665356126 ^ var2, 6) + -13187879;
                    break;
                case 1:
                    if (var4 == 2108343953) {
                        int var82 = Integer.rotateRight(-595404470 ^ var2, 14) + -1204424911;
                        var82 = (int)(7070465689581861082L ^ var2 ^ 6006162022299036143L);
                        var3 = (int)(var2 - 1624116063 ^ -8093749395417330249L ^ -8093749395417330249L);
                        var82 = (int)(-4890098266249982868L ^ var2 ^ 4495307552585602452L);
                        var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        var4 += 3;
                        continue;
                    }

                    if (var4 == 797984417) {
                        int var80 = (Integer.rotateLeft(-2081373508 ^ var2, 3) - -24824833) * -2081373507;
                        if (Cls_834.id_0025()) {
                            var80 = (int)(-8807687542896741527L ^ var2 ^ 6971676335826839128L);
                            var3 = var2 - -768805898 + 2121554022 - 2121554022;
                            var4 += 2;
                        } else {
                            try {
                                var4--;
                                if ((1783662423136130421L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = var2 - 817917765 ^ -1700161884 ^ -1700161884;
                            } catch (IllegalArgumentException var11) {
                                var3 = Integer.reverse(Integer.reverse(var2 - 817917765));
                            }

                            var4++;
                        }
                        continue;
                    }

                    int var78 = (Integer.rotateLeft(2143651473 ^ var2, 18) + 2101930698) * 2143651473;
                    var78 = (int)(-4794318558444852401L ^ var2 ^ -6041434751658043585L);
                    break;
                case 2:
                    if (var4 == -1036815526) {
                        int var74 = (Integer.rotateRight(-950368258 ^ var2, 11) - 676599549) * -950368257;
                        var3 = (int)(var2 - -2035455575 ^ -8418061035931723361L ^ -8418061035931723361L);
                        var74 = (Integer.rotateLeft(1163042456 ^ var2, 11) + 1767822243) * 1163042457;
                        var74 = (int)(2135899818221292243L ^ var2 ^ -8767904299586840935L);
                        var3 = var2 - -1934735682;
                        var74 = (int)(-1746451607129985265L ^ var2 ^ 5366227544355398231L);
                        var3 = (int)(var2 - 797984417 ^ -658583584487826103L ^ -658583584487826103L);
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == 1612832418) {
                        int var72 = Integer.rotateRight(-1424278810 ^ var2, 8) - -1129725675;
                        var1 = 1.0F;
                        var72 = (int)(-5496567242619588895L ^ var2 ^ 8583521738328165025L);
                        var3 = var2 - -136170603 ^ 1515424258 ^ 1515424258;
                        var4 -= 4;
                        continue;
                    }

                    int var70 = (Integer.rotateLeft(-723245487 ^ var2, 13) + -872529142) * -723245487;
                    var70 = (int)(1609623914937641807L ^ var2 ^ -1321662342173720196L);
                    break;
                case 3:
                    if (var4 == 1246860147) {
                        int var69 = Integer.rotateRight(-77325905 ^ var2, 18) - 1971108716;

                        try {
                            var4--;
                            if ((3777965095603926005L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        } catch (IllegalStateException var10) {
                            var3 = var2 - 797984417;
                        }

                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 1678994491) {
                        int var68 = Integer.rotateRight(-1367003965 ^ var2, 8) + 645794520;

                        try {
                            var4 -= 2;
                            if ((1431080993822485649L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        } catch (ArithmeticException var8) {
                            var3 = (int)(var2 - 797984417 ^ -3146170786096480489L ^ -3146170786096480489L);
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == -1106101549) {
                        int var64 = (Integer.rotateLeft(-1095515527 ^ var2, 10) + 472001506) * -1095515527;
                        var64 = (int)(8935542175661615951L ^ var2 ^ 2736080922087085523L);
                        var3 = var2 - -892412886;
                        var64 = Integer.rotateLeft(1158481385 ^ var2, 11) + 1626429042;
                        var64 = (int)(-8665018230347863217L ^ var2 ^ -6136010343832837458L);
                        var3 = (int)(var2 - 797984417 ^ -6845730824864339449L ^ -6845730824864339449L);
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == -1741215388) {
                        int var62 = Integer.rotateLeft(-1787500252 ^ var2, 5) - 495311511;
                        var3 = var2 - -696235213 ^ -122950436 ^ -122950436;
                        var62 = (Integer.rotateRight(446002967 ^ var2, 6) - 1014434564) * 446002967;

                        try {
                            var4 -= 4;
                            if ((5527297500235847571L ^ var2 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var3 = var2 - 797984417 + 397144213 - 397144213;
                        } catch (NoSuchElementException var5) {
                            var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        }
                        continue;
                    }

                    if (var4 == -45455884) {
                        int var61 = (Integer.rotateLeft(1853404080 ^ var2, 16) + 1694196107) * 1853404081;

                        try {
                            var4 -= 2;
                            var3 = var2 - 797984417;
                        } catch (IllegalStateException var9) {
                            var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        }

                        var4--;
                        continue;
                    }

                    int var57 = (Integer.rotateRight(-9876033 ^ var2, 18) - -232912548) * -9876033;
                    if (var4 == 931016268) {
                        var57 = Integer.rotateLeft(-1077548475 ^ var2, 10) - 1028980118;
                        var57 = (int)(9040770059824589647L ^ var2 ^ 8466911447916042047L);
                        var3 = (int)(var2 - 1758625102 ^ -5386171252014988082L ^ -5386171252014988082L);
                        var57 = (Integer.rotateLeft(-672302188 ^ var2, 13) - 706713127) * -672302187;
                        var3 = var2 - 797984417;
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 817917765) {
                        int var55 = (Integer.rotateRight(-1988824325 ^ var2, 4) + -1450767456) * -1988824325;
                        if (var1 <= izlmnlih22x(Integer.reverse(859162388) ^ 401563649)) {
                            var3 = Integer.reverse(Integer.reverse(var2 - 688442768));
                            var55 = Integer.rotateRight(-370210622 ^ var2, 16) + 1481617081;
                            var3 = var2 - 1612832418 ^ 984143345 ^ 984143345;
                        } else {
                            try {
                                var4 += 3;
                                if ((5441095226211979463L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = var2 - -136170603 ^ 1360646812 ^ 1360646812;
                            } catch (IllegalStateException var12) {
                                var3 = Integer.reverse(Integer.reverse(var2 - -136170603));
                            }
                        }
                        continue;
                    }

                    if (var4 == -136170603) {
                        int var54 = (Integer.rotateLeft(-1378269868 ^ var2, 8) - 296551527) * -1378269867;
                        this.scale = Math.max(Float.intBitsToFloat(jfg3ellx(1795825259 ^ 1795825051, 20)), Math.min(2.0F, var1));
                        return;
                    }

                    int var52 = Integer.rotateLeft(-233956955 ^ var2, 17) - 1410513462;
                    var52 = (int)(3511883673573321551L ^ var2 ^ -7908176797203051352L);
                    break;
                case 6:
                    if (var4 == 1427855150) {
                        int var49 = (Integer.rotateRight(-1302812265 ^ var2, 9) - -1659230076) * -1302812265;
                        var3 = (int)(var2 - -1770731465 ^ -3047866816388444763L ^ -3047866816388444763L);
                        var49 = Integer.rotateLeft(-1432384731 ^ var2, 8) - -1381009226;
                        var49 = (int)(7506696939574192975L ^ var2 ^ -5242045817799737973L);
                        var3 = var2 - 797984417 ^ -1920039285 ^ -1920039285;
                        var4 -= 4;
                        continue;
                    }

                    if (var4 == -768805898) {
                        int var48 = (Integer.rotateLeft(521978992 ^ var2, 6) + -925275957) * 521978993;
                        throw null;
                    }

                    if (var4 == -2084529370) {
                        int var45 = Integer.rotateLeft(1576431393 ^ var2, 14) + 1697977402;
                        var45 = (int)(-6970233996591174833L ^ var2 ^ 9171724789599474520L);
                        var3 = (int)(var2 - 2087743692 ^ -5991212897712204450L ^ -5991212897712204450L);
                        var45 = (Integer.rotateRight(1889963959 ^ var2, 17) - -1467414940) * 1889963959;

                        try {
                            var4 -= 4;
                            if ((4493829292637274033L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.reverse(Integer.reverse(var2 - 797984417));
                        } catch (IllegalStateException var6) {
                            var3 = var2 - 797984417 ^ -415554483 ^ -415554483;
                        }

                        var4 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -93133857) {
                        int var10000 = Integer.rotateLeft(-2037359680 ^ var2, 3) + 1339603835;
                        var3 = var2 - -702471025 + -2038702383 - -2038702383;
                        var10000 = (Integer.rotateRight(680432114 ^ var2, 8) + -308196471) * 680432115;
                        var3 = var2 - 797984417;
                        var10000 = (Integer.rotateRight(-260267150 ^ var2, 17) + 594897417) * -260267149;
                        continue;
                    }
            }

            int var86 = Integer.rotateLeft(-1963284019 ^ var2, 4) - -659017970;
            var86 = (int)(5208421697095789391L ^ var2 ^ -968129771425153727L);
            var3 = var2 - 797984417 + -681622917 - -681622917;
        }
    }

    public float getY() {
        int var1 = -636784662;
        var1 = Integer.rotateLeft(var1 * 17842353, 19) ^ -371182515;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -382876975;
        if ((var2 ^ var1) != -382876975) {
            int var10000 = (858172731 ^ var1) + 98812246;
        }

        return this.y;
    }

    public float getScale() {
        int var1 = -1897668036;
        var1 = Integer.rotateLeft(var1 * -379364841, 17) ^ -1528439699;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2072505879;
        if ((var2 ^ var1) != 2072505879) {
            int var10000 = (-177992661 ^ var1) + -110382002;
        }

        return this.scale;
    }

    public float getX() {
        int var1 = 121858987;
        var1 = Integer.rotateLeft(var1 * -334498367, 6) ^ 1673152671;
        int var2 = var1 ^ -1556015281;
        if ((var2 ^ var1) != -1556015281) {
            int var10000 = (-1543340828 ^ var1) - -122831100;
        }

        return this.x;
    }

    public float getStartY() {
        int var1 = 317294584;
        var1 = Integer.rotateLeft(var1 * -565653349, 23) ^ 743734008;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -195856633;
        if ((var2 ^ var1) != -195856633) {
            int var10000 = (-423956225 ^ var1) - 1281599543;
        }

        return this.startY;
    }

    public float getStartX() {
        int var1 = Cls_763.id_2974(-555904932);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1504150306;
        if ((var2 ^ var1) != -1504150306) {
            int var10000 = Integer.rotateRight(2022042754 ^ var1, 18) + -1667939591;
        }

        return this.startX;
    }

    public float getWidth() {
        int var1 = -1552803147;
        var1 = Integer.rotateLeft(var1 * -39998659, 20) ^ -38691144;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 743889151;
        if ((var2 ^ var1) != 743889151) {
            int var10000 = (-1893416374 ^ var1) + 400983896;
        }

        return this.width;
    }

    public float getHeight() {
        int var1 = 866622704;
        var1 = Integer.rotateLeft(var1 * -880839355, 22) ^ -326451366;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ -1895741739;
        if ((var2 ^ var1) != -1895741739) {
            int var10000 = (-1129915867 ^ var1) - 1342691672;
        }

        return this.height;
    }

    public float getResizeStartScale() {
        int var1 = -1373842435;
        var1 = Integer.rotateLeft(var1 * 820224387, 22) ^ -1079240507;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ 921993744;
        if ((var2 ^ var1) != 921993744) {
            int var10000 = (-1729605139 ^ var1) - 974373714;
        }

        return this.resizeStartScale;
    }

    public float getResizeStartMouseX() {
        return this.resizeStartMouseX;
    }

    public void setResizeStartMouseY(float var1) {
        this.resizeStartMouseY = var1;
    }

    public void setResizeStartHeight(float var1) {
        int var2 = 151016015;
        var2 = Integer.rotateLeft(var2 * 316037861, 8) ^ -362359352;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 16);
        int var3 = var2 ^ -370174004;
        if ((var3 ^ var2) != -370174004) {
            int var10000 = (-521157245 ^ var2) - -740722256;
        }

        this.resizeStartHeight = var1;
    }

    public float getResizeHandleSize() {
        int var1 = Cls_763.id_2974(276612431);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ 1235585336;
        if ((var2 ^ var1) != 1235585336) {
            int var10000 = (Integer.rotateRight(1507413111 ^ var1, 14) - -441589340) * 1507413111;
        }

        return Math.max(
            Float.intBitsToFloat(Integer.reverse(432838224) ^ 1252602776),
            Float.intBitsToFloat(2143164094 - 1054742206) * Math.min(this.scale, Float.intBitsToFloat(-367803554 - -1435253922))
        );
    }

    public void setResizeStartMouseX(float var1) {
        this.resizeStartMouseX = var1;
    }

    public void setResizeStartScale(float var1) {
        int var2 = -468059392;
        var2 = Integer.rotateLeft(var2 * -1005247477, 3) ^ 1953229729;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 6);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 19);
        int var3 = var2 ^ 1888123343;
        if ((var3 ^ var2) != 1888123343) {
            int var10000 = (-1802272049 ^ var2) - -64185446;
        }

        this.resizeStartScale = var1;
    }

    public float getResizeStartMouseY() {
        return this.resizeStartMouseY;
    }

    public float getResizeStartWidth() {
        int var1 = -2898438;
        var1 = Integer.rotateLeft(var1 * -1305489267, 9) ^ -1891074647;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = var1 ^ 1434938500;
        if ((var2 ^ var1) != 1434938500) {
            int var10000 = (-1437292162 ^ var1) + 1149476268;
        }

        return this.resizeStartWidth;
    }

    public float getResizeStartHeight() {
        int var1 = Cls_763.id_2974(1949313046);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -776836765;
        if ((var2 ^ var1) != -776836765) {
            int var10000 = (Integer.rotateLeft(-1518190219 ^ var1, 7) - 253987942) * -1518190219;
            var10000 = (int)(7435706077973637967L ^ var1 ^ 2585210334570177456L);
        }

        return this.resizeStartHeight;
    }

    public void setResizeStartWidth(float var1) {
        int var2 = -1076485901;
        var2 = Integer.rotateLeft(var2 * 679742621, 10) ^ 1598726465;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 14);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 2020053236;
        if ((var3 ^ var2) != 2020053236) {
            int var10000 = (-944656377 ^ var2) + -1281406290;
        }

        this.resizeStartWidth = var1;
    }

    public boolean isDragging() {
        int var1 = -647475395;
        var1 = Integer.rotateLeft(var1 * 1360014109, 3) ^ -450531399;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 19693219;
        if ((var2 ^ var1) != 19693219) {
            int var10000 = (-666619490 ^ var1) + 1927998149;
        }

        return this.dragging;
    }

    private static Collection ic6oxgke7u(LinkedHashMap var0) {
        int var1 = -728641368;
        var1 = Integer.rotateLeft(var1 * 636451935, 20) ^ -747000762;
        int var2 = var1 ^ 1796076145;
        if ((var2 ^ var1) != 1796076145) {
            int var10000 = (-1080286503 ^ var1) + -1322587067;
        }

        return var0.values();
    }

    private static float psn40u1f(Cls_369 var0) {
        int var1 = -1872239452;
        var1 = Integer.rotateLeft(var1 * 1440765979, 16) ^ -2045359508;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ -21958938;
        if ((var2 ^ var1) != -21958938) {
            int var10000 = (1859586626 ^ var1) - -1821437666;
        }

        return var0.getScaledWidth();
    }

    private static int h7uzuhy3(Cls_369 var0) {
        int var1 = Cls_763.id_2974(-825692804);
        int var2 = var1 ^ 314789286;
        if ((var2 ^ var1) != 314789286) {
            int var10000 = (Integer.rotateRight(-603217702 ^ var1, 14) + -1446635103) * -603217701;
        }

        return var0.normaliseX();
    }

    public void setX(float var1) {
        int var2 = -94449662;
        var2 = Integer.rotateLeft(var2 * -1491475307, 3) ^ -625070834;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 2);
        int var3 = var2 ^ 1537532658;
        if ((var3 ^ var2) != 1537532658) {
            int var10000 = (-1577438480 ^ var2) + -327235601;
        }

        this.x = var1;
    }

    private static int dqwzkw7fuw(Cls_369 var0) {
        int var1 = 1493034998;
        var1 = Integer.rotateLeft(var1 * 2105569929, 27) ^ -356445896;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 635610171;
        if ((var2 ^ var1) != 635610171) {
            int var10000 = (2099200973 ^ var1) - -1216028812;
        }

        return var0.normaliseY();
    }

    private static int jfg3ellx(int var0, int var1) {
        int var2 = Cls_763.id_2974(-375633030);
        var2 = Integer.rotateLeft(var1 ^ var2, 19);
        int var3 = var2 ^ -1134334040;
        if ((var3 ^ var2) != -1134334040) {
            int var10000 = (Integer.rotateRight(1442784466 ^ var2, 13) + 1849889961) * 1442784467;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean zi289kdbtz() {
        int var0 = 2056047628;
        var0 = Integer.rotateLeft(var0 * 459315987, 25) ^ 143974134;
        int var1 = var0 ^ -1723067897;
        if ((var1 ^ var0) != -1723067897) {
            int var10000 = (-473899509 ^ var0) - -1694798928;
        }

        return Cls_834.id_0021();
    }

    public void setStartY(float var1) {
        int var2 = Cls_763.id_2974(-851020979);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 1542410092;
        if ((var3 ^ var2) != 1542410092) {
            int var10000 = Integer.rotateLeft(-1767293919 ^ var2, 5) + 1121707834;
            var10000 = (int)(6060598373182139215L ^ var2 ^ -2789835820696533530L);
        }

        this.startY = var1;
    }

    public void setStartX(float var1) {
        int var2 = 1173455508;
        var2 = Integer.rotateLeft(var2 * -984826169, 19) ^ -1806538270;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 7);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 22);
        int var3 = var2 ^ 1196639876;
        if ((var3 ^ var2) != 1196639876) {
            int var10000 = (44221456 ^ var2) - 1163758690;
        }

        this.startX = var1;
    }

    public void setWidth(float var1) {
        int var2 = 1187858294;
        var2 = Integer.rotateLeft(var2 * 1548668581, 22) ^ 1096365207;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -800029215;
        if ((var3 ^ var2) != -800029215) {
            int var10000 = (-1768045929 ^ var2) + 1288733655;
        }

        this.width = var1;
    }

    public void setY(float var1) {
        int var2 = Cls_763.id_2974(1101871147);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 19);
        int var3 = var2 ^ 1513026227;
        if ((var3 ^ var2) != 1513026227) {
            int var10000 = (Integer.rotateLeft(461621912 ^ var2, 6) + 1498621859) * 461621913;
        }

        this.y = var1;
    }

    public void setHeight(float var1) {
        int var2 = -55292379;
        var2 = Integer.rotateLeft(var2 * 600596433, 21) ^ -2044656811;
        int var3 = var2 ^ 2037526653;
        if ((var3 ^ var2) != 2037526653) {
            int var10000 = (-2050589096 ^ var2) - -2040759093;
        }

        this.height = var1;
    }

    private static int lvzk8raxiq(class_1041 var0) {
        int var1 = -1478739641;
        var1 = Integer.rotateLeft(var1 * 419846473, 25) ^ 1694419225;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 665026591;
        if ((var2 ^ var1) != 665026591) {
            int var10000 = (-2139113128 ^ var1) + -1675746956;
        }

        return var0.method_4502();
    }

    private static class_1041 gaunpvga0(class_310 var0) {
        int var1 = 496957465;
        var1 = Integer.rotateLeft(var1 * 240147423, 27) ^ 1349522675;
        int var2 = var1 ^ 325977999;
        if ((var2 ^ var1) != 325977999) {
            int var10000 = (250675094 ^ var1) + -1819270271;
        }

        return var0.method_22683();
    }

    private static void f2z9jbwkqh() {
        int var0 = -1490524377;
        var0 = Integer.rotateLeft(var0 * 1467443891, 27) ^ 1125715469;
        int var1 = var0 ^ 124150859;
        if ((var1 ^ var0) != 124150859) {
            int var10000 = (-1605500052 ^ var0) - -1545754864;
        }

        Cls_834.id_0022();
    }

    private static CallSite nlg0pkvfs6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ wk8a1bns ^ var1.hashCode() ^ var5 + f4w2dujze + var8 * 1392644317) + wk8a1bns) ^ f4w2dujze
                );
            }

            String[] var9 = sofq4edvahjf(new String(var7));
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

    public int normaliseY() {
        int var1 = 707564268;
        var1 = Integer.rotateLeft(var1 * 1194052705, 4) ^ 1209282549;
        int var2 = var1 ^ 1624707898;
        if ((var2 ^ var1) != 1624707898) {
            int var10000 = (1257996758 ^ var1) + -1696794064;
        }

        return (int)(ulhjygs4f3x4o4(mc.field_1729) / mc.method_22683().method_4495());
    }

    public final void onClick(int var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = -1453191644;
        var3 = Integer.rotateLeft(var3 * -1591671221, 25) ^ 2063069889;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 7);
        int var4 = Integer.reverse(Integer.reverse(-731919532 * -181159063 + -1483452728 ^ var3));

        while (true) {
            var5 = ((var4 ^ var3) - -1483452728) * -370899751;
            switch (var5 & 15) {
                case 1:
                    if (var5 == -1603671423) {
                        int var104 = (Integer.rotateLeft(676150365 ^ var3, 8) - -440930690) * 676150365;
                        var104 = (int)(-1513330008090416305L ^ var3 ^ -2760562423118661586L);
                        if (var1 == 0) {
                            var4 = 807495623 * -181159063 + -1483452728 ^ var3 ^ 847251048 ^ 847251048;
                            var104 = (Integer.rotateLeft(1295091132 ^ var3, 12) - 1566363903) * 1295091133;
                            var4 = (int)(58009575 * -181159063 + -1483452728 ^ var3 ^ 1839118143744995756L ^ 1839118143744995756L);
                            var5 += 4;
                        } else {
                            try {
                                if ((-930204458466644163L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = -1638506971 * -181159063 + -1483452728 ^ var3 ^ 1594774446 ^ 1594774446;
                            } catch (UnsupportedOperationException var19) {
                                var4 = -1638506971 * -181159063 + -1483452728 ^ var3;
                            }
                        }
                        continue;
                    }

                    if (var5 == 1165642129) {
                        int var101 = Integer.rotateRight(1647496647 ^ var3, 15) - -393967020;
                        var4 = (int)(-1004102944 * -181159063 + -1483452728 ^ var3 ^ -8802317846858848283L ^ -8802317846858848283L);
                        var101 = (Integer.rotateLeft(-1414552071 ^ var3, 8) + -828196766) * -1414552071;
                        var101 = (int)(7574223085416803151L ^ var3 ^ -1515317126150651925L);
                        var4 = Integer.reverse(Integer.reverse(-731919532 * -181159063 + -1483452728 ^ var3));
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == 68135137) {
                        int var100 = Integer.rotateRight(525321347 ^ var3, 6) + -821662952;

                        try {
                            if ((1137853483279855361L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-731919532 * -181159063 + -1483452728 ^ var3));
                        } catch (NoSuchElementException var10) {
                            var4 = Integer.reverse(Integer.reverse(-731919532 * -181159063 + -1483452728 ^ var3));
                        }

                        var5--;
                        continue;
                    }
                    break;
                case 4:
                    if (var5 == -731919532) {
                        int var96 = Integer.rotateLeft(-1056144500 ^ var3, 11) - 1692503343;
                        if (!dragBlocked) {
                            var4 = (1467911764 * -181159063 + -1483452728 ^ var3) + -1517622915 - -1517622915;
                            var96 = (Integer.rotateRight(-738820294 ^ var3, 13) + -1355348159) * -738820293;
                            var4 = Integer.reverse(Integer.reverse(-1603671423 * -181159063 + -1483452728 ^ var3));
                        } else {
                            var96 = (int)(-591326737489819656L ^ var3 ^ -6656601969230724537L);
                            var4 = 561372392 * -181159063 + -1483452728 ^ var3;
                            var5 += 3;
                        }
                        continue;
                    }

                    if (var5 == -8975996) {
                        int var94 = (Integer.rotateLeft(-557922563 ^ var3, 14) - -42485794) * -557922563;
                        var94 = (int)(2021105507293784911L ^ var3 ^ 3238232280538912201L);
                        var2 = ((java.util.Collection<Cls_369>)ic6oxgke7u(pfjvvp8h7xu5(Cls_133.id_1797()))).stream().anyMatch(Cls_369::isActive);
                        if (!var2) {
                            try {
                                var4 = -164870241 * -181159063 + -1483452728 ^ var3 ^ 1710567221 ^ 1710567221;
                            } catch (IllegalArgumentException var18) {
                                var4 = (int)(-164870241 * -181159063 + -1483452728 ^ var3 ^ -4575155166152288897L ^ -4575155166152288897L);
                            }

                            var5 += 2;
                        } else {
                            try {
                                var4 = -2027903778 * -181159063 + -1483452728 ^ var3;
                            } catch (ArithmeticException var17) {
                                var4 = -2027903778 * -181159063 + -1483452728 ^ var3;
                            }
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var5 == -1638506971) {
                        int var93 = Integer.rotateRight(1694055887 ^ var3, 15) - 1049369420;
                        return;
                    }
                    break;
                case 6:
                    if (var5 == 1634876262) {
                        int var91 = (Integer.rotateLeft(2080984341 ^ var3, 18) - 159249606) * 2080984341;
                        var91 = (int)(-4702915624251888817L ^ var3 ^ 4260549395951964326L);

                        try {
                            var5--;
                            if ((-1983350689175396143L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.reverse(Integer.reverse(-731919532 * -181159063 + -1483452728 ^ var3));
                        } catch (ArithmeticException var8) {
                            var4 = -731919532 * -181159063 + -1483452728 ^ var3 ^ 1198895156 ^ 1198895156;
                        }

                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 871301862) {
                        int var89 = Integer.rotateLeft(-768671839 ^ var3, 13) + 2014221242;
                        var89 = (int)(1196921332098722639L ^ var3 ^ 6793824186347916521L);

                        try {
                            var5--;
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ 9092266960102289211L ^ 9092266960102289211L);
                        } catch (ArithmeticException var7) {
                            var4 = (-731919532 * -181159063 + -1483452728 ^ var3) + 1505027230 - 1505027230;
                        }
                        continue;
                    }

                    int var88 = (Integer.rotateRight(1005470519 ^ var3, 10) - 1178059492) * 1005470519;
                    break;
                case 7:
                    if (var5 == 827625591) {
                        int var85 = (Integer.rotateLeft(363270140 ^ var3, 5) - -1550283073) * 363270141;
                        var4 = (int)(-1718798447 * -181159063 + -1483452728 ^ var3 ^ -7560565171090681411L ^ -7560565171090681411L);
                        var85 = (Integer.rotateLeft(-727018287 ^ var3, 13) + -989485942) * -727018287;
                        var85 = (int)(1592087254230428495L ^ var3 ^ -8599479340004441631L);

                        try {
                            var5++;
                            if ((9336164227992499L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = -731919532 * -181159063 + -1483452728 ^ var3 ^ -145751680 ^ -145751680;
                        } catch (UnsupportedOperationException var12) {
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ -5363340257457015990L ^ -5363340257457015990L);
                        }

                        var5 -= 3;
                        continue;
                    }

                    if (var5 == -2121628857) {
                        int var83 = Integer.rotateRight(300083019 ^ var3, 5) + 785883472;
                        this.dragging = true;
                        this.startX = (int)(this.normaliseX() - this.x);
                        this.startY = (int)(wiiighayla3b29(this) - this.y);
                        this.dragStartX = this.x;
                        this.dragStartY = this.y;
                        this.shiftAxis = 0;
                        var4 = (int)(1556263723 * -181159063 + -1483452728 ^ var3 ^ 4229690316777491641L ^ 4229690316777491641L);
                        var83 = Integer.rotateRight(-882474809 ^ var3, 12) - -1513670828;
                        var4 = Integer.reverse(Integer.reverse(1430408346 * -181159063 + -1483452728 ^ var3));
                        continue;
                    }

                    if (var5 == 58009575) {
                        int var81 = Integer.rotateRight(-205769074 ^ var3, 17) - -2010629523;
                        if (this.isHovering()) {
                            var4 = (int)(-8975996 * -181159063 + -1483452728 ^ var3 ^ -3431185237257008260L ^ -3431185237257008260L);
                        } else {
                            var4 = 1822632301 * -181159063 + -1483452728 ^ var3;
                            var81 = Integer.rotateRight(-1591244978 ^ var3, 7) - -2010709587;
                            var4 = (int)(1430408346 * -181159063 + -1483452728 ^ var3 ^ 6906585578399935553L ^ 6906585578399935553L);
                            var5 -= 3;
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var5 == 1510864264) {
                        int var79 = Integer.rotateLeft(1682116324 ^ var3, 15) - 679242967;
                        var4 = (int)(-1187000514 * -181159063 + -1483452728 ^ var3 ^ -1702595958711098057L ^ -1702595958711098057L);
                        var79 = (Integer.rotateRight(228217279 ^ var3, 4) - -1441954468) * 228217279;

                        try {
                            var5 += 3;
                            if ((1306633146402082175L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (-731919532 * -181159063 + -1483452728 ^ var3) + 717229043 - 717229043;
                        } catch (ArithmeticException var11) {
                            var4 = -731919532 * -181159063 + -1483452728 ^ var3;
                        }

                        var5 += 5;
                        continue;
                    }

                    if (var5 == 561372392) {
                        int var78 = (Integer.rotateRight(616301747 ^ var3, 7) + 1998729448) * 616301747;
                        return;
                    }

                    int var76 = (Integer.rotateRight(-86789517 ^ var3, 18) + 1677736744) * -86789517;
                    if (var5 == 1062910216) {
                        var76 = (Integer.rotateRight(-1043153666 ^ var3, 11) - 2095219197) * -1043153665;

                        try {
                            var5 -= 4;
                            if ((3214252509813026033L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = (-731919532 * -181159063 + -1483452728 ^ var3) + -1194017773 - -1194017773;
                        } catch (ArithmeticException var13) {
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ -7490007391079921410L ^ -7490007391079921410L);
                        }

                        var5 += 3;
                        continue;
                    }
                    break;
                case 9:
                    if (var5 == -1993801783) {
                        int var73 = (Integer.rotateLeft(1211033017 ^ var3, 12) + -1039437662) * 1211033017;
                        var73 = (int)(-8458802969132602545L ^ var3 ^ 7672026113685108969L);
                        var73 = (int)(5292447786678878526L ^ var3 ^ -1800993260360220876L);
                        var4 = -731919532 * -181159063 + -1483452728 ^ var3 ^ -786860268 ^ -786860268;
                        var5 += 4;
                        continue;
                    }
                    break;
                case 10:
                    if (var5 == 1430408346) {
                        int var72 = (Integer.rotateRight(1365230718 ^ var3, 13) - -554276227) * 1365230719;
                        return;
                    }
                    break;
                case 12:
                    if (var5 == 708434300) {
                        int var69 = (Integer.rotateLeft(-541120716 ^ var3, 14) - 478371463) * -541120715;
                        this.resizing = true;
                        this.resizeStartMouseX = jmxa2tdw7jcx5(this);
                        this.resizeStartMouseY = this.normaliseY();
                        this.resizeStartScale = this.scale;
                        this.resizeStartWidth = this.getScaledWidth();
                        this.resizeStartHeight = this.getScaledHeight();
                        var4 = 740924499 * -181159063 + -1483452728 ^ var3 ^ 908867874 ^ 908867874;
                        var69 = Integer.rotateLeft(139519041 ^ var3, 4) + 103367450;
                        var69 = (int)(-3827414836206834865L ^ var3 ^ 7604472119274518549L);
                        var4 = (-1638506971 * -181159063 + -1483452728 ^ var3) + -1036791579 - -1036791579;
                        var5 += 2;
                        continue;
                    }
                    break;
                case 13:
                    if (var5 == -1947581507) {
                        int var67 = Integer.rotateRight(-147916818 ^ var3, 17) - -217209587;
                        var4 = -1378760203 * -181159063 + -1483452728 ^ var3;
                        var67 = (Integer.rotateRight(-490028649 ^ var3, 15) - 2062225540) * -490028649;
                        var4 = -731919532 * -181159063 + -1483452728 ^ var3;
                        var5 -= 3;
                        continue;
                    }
                    break;
                case 14:
                    if (var5 == -859497682) {
                        int var65 = Integer.rotateLeft(1181886061 ^ var3, 11) - -1942993298;
                        var65 = (int)(-8880948587327591601L ^ var3 ^ -1310403343105350576L);

                        try {
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ -6187115399116237540L ^ -6187115399116237540L);
                        } catch (ArithmeticException var9) {
                            var4 = -731919532 * -181159063 + -1483452728 ^ var3 ^ -1182530848 ^ -1182530848;
                        }

                        var5 += 3;
                        continue;
                    }

                    if (var5 == 1180995566) {
                        int var62 = Integer.rotateLeft(1080302177 ^ var3, 11) + -797126406;
                        var62 = (int)(-9018822895864583345L ^ var3 ^ -7653723418256693124L);
                        var4 = -731919532 * -181159063 + -1483452728 ^ var3 ^ 233598907 ^ 233598907;
                        var62 = Integer.rotateRight(378593639 ^ var3, 5) - -1075254604;
                        var5 -= 5;
                        continue;
                    }

                    int var58 = (Integer.rotateLeft(199877716 ^ var3, 4) - 1974486375) * 199877717;
                    if (var5 == -2027903778) {
                        var58 = (Integer.rotateRight(-112522466 ^ var3, 18) - 880015325) * -112522465;
                        if (var2) {
                            try {
                                var5 += 3;
                                if ((187658150206071977L ^ var3 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var4 = (int)(-1638506971 * -181159063 + -1483452728 ^ var3 ^ -3577319329752131692L ^ -3577319329752131692L);
                            } catch (UnsupportedOperationException var16) {
                                var4 = -1638506971 * -181159063 + -1483452728 ^ var3 ^ 1452307453 ^ 1452307453;
                            }
                        } else {
                            var4 = (int)(-354629362 * -181159063 + -1483452728 ^ var3 ^ -2580086828574524642L ^ -2580086828574524642L);
                            var58 = (Integer.rotateLeft(-109252708 ^ var3, 18) - 981377823) * -109252707;
                            var4 = -2121628857 * -181159063 + -1483452728 ^ var3;
                            var5 += 4;
                        }
                        continue;
                    }

                    if (var5 == -292442658) {
                        var58 = Integer.rotateRight(-1993800989 ^ var3, 4) + -1605044040;

                        try {
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ 6080959629341115584L ^ 6080959629341115584L);
                        } catch (NoSuchElementException var14) {
                            var4 = (int)(-731919532 * -181159063 + -1483452728 ^ var3 ^ -6298092686471360499L ^ -6298092686471360499L);
                        }

                        var5--;
                        continue;
                    }
                    break;
                case 15:
                    if (var5 == -1854162673) {
                        int var55 = (Integer.rotateRight(-2004888290 ^ var3, 4) - -1948750371) * -2004888289;
                        var4 = (int)(1437981643 * -181159063 + -1483452728 ^ var3 ^ 5921375765577759837L ^ 5921375765577759837L);
                        var55 = Integer.rotateRight(2025160966 ^ var3, 18) - -1571275019;
                        var55 = (int)(5112911033081063652L ^ var3 ^ -7526287649822269384L);
                        var4 = (-731919532 * -181159063 + -1483452728 ^ var3) + 1066443562 - 1066443562;
                        continue;
                    }

                    if (var5 == -164870241) {
                        int var10000 = (Integer.rotateRight(-1292157286 ^ var3, 9) + -1328925727) * -1292157285;
                        if (this.isResizeHovering()) {
                            try {
                                if ((-7898895663055942203L ^ var3 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var4 = (708434300 * -181159063 + -1483452728 ^ var3) + 8830661 - 8830661;
                            } catch (ArithmeticException var6) {
                                var4 = (int)(708434300 * -181159063 + -1483452728 ^ var3 ^ -2357708796080095861L ^ -2357708796080095861L);
                            }

                            var5 += 5;
                        } else {
                            try {
                                var5 += 4;
                                if ((1128034763948215905L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = (int)(-2027903778 * -181159063 + -1483452728 ^ var3 ^ 1295805157877160895L ^ 1295805157877160895L);
                            } catch (NoSuchElementException var15) {
                                var4 = (int)(-2027903778 * -181159063 + -1483452728 ^ var3 ^ 8115097233301551555L ^ 8115097233301551555L);
                            }

                            var5 -= 4;
                        }
                        continue;
                    }
            }

            int var99 = Integer.rotateRight(-1495318193 ^ var3, 7) - 963020748;
            var4 = (-731919532 * -181159063 + -1483452728 ^ var3) + -247630930 - -247630930;
        }
    }

    public boolean isResizing() {
        int var1 = Cls_763.id_2974(-879323875);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -13997424;
        if ((var2 ^ var1) != -13997424) {
            int var10000 = Integer.rotateLeft(884801421 ^ var1, 9) - 1732284750;
            var10000 = (int)(-716545473680970929L ^ var1 ^ 6778061587652035021L);
        }

        return this.resizing;
    }

    public int normaliseX() {
        int var1 = Cls_763.id_2974(-489121515);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1534388919;
        if ((var2 ^ var1) != 1534388919) {
            int var10000 = Integer.rotateRight(-1179880542 ^ var1, 10) + -2143313959;
        }

        return (int)(mc.field_1729.method_1603() / mc.method_22683().method_4495());
    }

    public final void onDraw() {
        if (this.resizing) {
            float var1 = Math.max(20.0F, this.resizeStartWidth / Math.max(0.01F, this.resizeStartScale));
            float var2 = Math.max(20.0F, this.resizeStartHeight / Math.max(0.01F, this.resizeStartScale));
            float var3 = (this.normaliseX() - this.resizeStartMouseX) / var1;
            float var4 = (this.normaliseY() - this.resizeStartMouseY) / var2;
            float var5 = Math.abs(var3) > Math.abs(var4) ? var3 : var4;
            this.setScale(this.roundToStep(this.resizeStartScale + var5, 0.02F));
            this.clampToScreen();
        } else if (this.dragging) {
            float var6 = this.normaliseX() - this.startX;
            float var7 = this.normaliseY() - this.startY;
            if (this.isShiftPressed()) {
                if (this.shiftAxis == 0) {
                    float var8 = Math.abs(var6 - this.dragStartX);
                    float var9 = Math.abs(var7 - this.dragStartY);
                    if (Math.max(var8, var9) > 2.0F) {
                        this.shiftAxis = var8 >= var9 ? 1 : 2;
                    }
                }

                if (this.shiftAxis == 1) {
                    var7 = this.dragStartY;
                } else if (this.shiftAxis == 2) {
                    var6 = this.dragStartX;
                }
            } else {
                this.shiftAxis = 0;
            }

            this.x = this.roundToHalf(Cls_798.id_1903(this.x, var6, 0.15F));
            this.y = this.roundToHalf(Cls_798.id_1903(this.y, var7, 0.15F));
            this.clampToScreen();
        }
    }

    public final void onRelease(int var1) {
        int var3 = 1516601573;
        var3 = Integer.rotateLeft(var3 * 889450927, 21) ^ 1880357428;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 21);
        int var4 = var3 ^ 1439405452;
        if ((var4 ^ var3) != 1439405452) {
            int var10000 = (263066985 ^ var3) - -1875444139;
        }

        if (var1 == 0) {
            boolean var2 = this.dragging || this.resizing;
            this.dragging = false;
            this.resizing = false;
            this.shiftAxis = 0;
            if (var2) {
                r62vrnaydwl().id_1798();
            }
        }
    }

    public boolean isHovering() {
        int var1 = -2049375775;
        var1 = Integer.rotateLeft(var1 * 545336183, 9) ^ -317456458;
        int var2 = var1 ^ -2078819923;
        if ((var2 ^ var1) != -2078819923) {
            int var10000 = (30324812 ^ var1) - 1036560542;
        }

        return this.normaliseX() > Math.min(this.x, this.x + psn40u1f(this))
            && h7uzuhy3(this) < x0k7zc7mujphl4z(this.x, this.x + this.getScaledWidth())
            && this.normaliseY() > Math.min(this.y, this.y + this.getScaledHeight())
            && this.normaliseY() < Math.max(this.y, this.y + this.getScaledHeight());
    }

    private static CallSite bcnby9jp1m(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -545512842;
            var15 = Integer.rotateLeft(var15 * 1895633301, 21) ^ 1643930474;
            var15 = Integer.rotateLeft(var4 ^ var15, 24);
            var15 = (var6 != null ? System.identityHashCode(var6) : 0) ^ var15;
            int var16 = var15 ^ 764669178;
            if ((var16 ^ var15) != 764669178) {
                int var10000 = (-219165044 ^ var15) - 1246134218;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ds58rqbi9zjz ^ var1.hashCode()) + var5 + kvtwvl5j4q0o + var8 ^ ds58rqbi9zjz, 24) + kvtwvl5j4q0o
                );
            }

            String[] var9 = kigehkegaqbjh(new String(var7));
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

    private float roundToStep(float var1, float var2) {
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = -380786647;
        var4 = Integer.rotateLeft(var4 * -2090694805, 16) ^ -1085452331;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 16);
        var4 = Float.floatToIntBits(var1) ^ var4;
        int var5 = var4 ^ -766550615;

        while (true) {
            switch (var5 ^ var4) {
                case -2078728913:
                    int var58 = (Integer.rotateRight(-971598274 ^ var4, 11) - 18469053) * -971598273;
                    var5 = (int)(var4 ^ 312057452 ^ 2475826961133373355L ^ 2475826961133373355L);
                    var58 = (Integer.rotateRight(-433263330 ^ var4, 15) - -473016867) * -433263329;
                    var58 = (int)(507980358332563433L ^ var4 ^ -7524571456689822776L);
                    var5 = (int)(var4 ^ -766550615 ^ 5359915954130118050L ^ 5359915954130118050L);
                    var6 += 5;
                    break;
                case -1570888095:
                    int var56 = (Integer.rotateRight(-71110469 ^ var4, 18) + -2131180064) * -71110469;
                    var5 = (var4 ^ -640591398) + -1224602502 - -1224602502;
                    var56 = Integer.rotateRight(-39404093 ^ var4, 18) + -1148282408;

                    try {
                        var6 -= 4;
                        if ((-3432650219164097719L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = (var4 ^ -766550615) + 176772510 - 176772510;
                    } catch (IllegalStateException var9) {
                        var5 = var4 ^ -766550615;
                    }

                    var6 += 3;
                    break;
                case -1496573690:
                    int var54 = Integer.rotateRight(1512350722 ^ var4, 14) + -288523399;
                    var5 = (var4 ^ -567725899) + 2049269733 - 2049269733;
                    var54 = (Integer.rotateLeft(-523164936 ^ var4, 15) + 1035000643) * -523164935;

                    try {
                        var6 -= 4;
                        var5 = (var4 ^ -766550615) + -1798113607 - -1798113607;
                    } catch (IllegalArgumentException var8) {
                        var5 = var4 ^ -766550615 ^ -695110226 ^ -695110226;
                    }

                    var6 -= 5;
                    break;
                case -1176241950:
                    int var53 = (Integer.rotateRight(584339166 ^ var4, 7) - 1007889437) * 584339167;
                    throw null;
                case -1152860013:
                    int var50 = Integer.rotateRight(-866016505 ^ var4, 12) - -1003463404;
                    var50 = (int)(-6577919430784292152L ^ var4 ^ -1210692735259450180L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ 1144567412));
                    var50 = (int)(1737181148453855241L ^ var4 ^ -7536443563577074202L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -766550615));
                    break;
                case -987790053:
                    int var47 = Integer.rotateRight(903413030 ^ var4, 9) - -1985722667;
                    var47 = (int)(8637814309340711837L ^ var4 ^ -6790833780574829970L);
                    var5 = var4 ^ 1653036990 ^ -638603049 ^ -638603049;
                    var47 = (int)(-4578080180261754906L ^ var4 ^ 3880151006023658815L);
                    var5 = (int)(var4 ^ -766550615 ^ 382204879436317030L ^ 382204879436317030L);
                    var6 += 4;
                    break;
                case -766550615:
                    int var43 = Integer.rotateLeft(-81833812 ^ var4, 18) - 1831363599;
                    if (!Cls_834.id_0025()) {
                        var5 = var4 ^ 1241551886 ^ -1749751839 ^ -1749751839;
                        var43 = Integer.rotateRight(1975242 ^ var4, 3) + 134476977;
                        var5 = var4 ^ 440328705;
                        var6 += 2;
                    } else {
                        var5 = (int)(var4 ^ -307057546 ^ 6897091605525732251L ^ 6897091605525732251L);
                        var43 = (Integer.rotateLeft(1468132625 ^ var4, 13) + -1659284406) * 1468132625;
                        var43 = (int)(-7695733481320158385L ^ var4 ^ 8874487214193018807L);
                        var5 = Integer.reverse(Integer.reverse(var4 ^ -1176241950));
                        var6 += 2;
                    }
                    break;
                case -483138296:
                    int var41 = (Integer.rotateRight(894279327 ^ var4, 9) - 2026099836) * 894279327;
                    var5 = (var4 ^ 560894764) + 30816983 - 30816983;
                    var41 = (Integer.rotateLeft(-1798662148 ^ var4, 5) - 149292735) * -1798662147;

                    try {
                        if ((-295041185302630921L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = var4 ^ -766550615;
                    } catch (IllegalStateException var7) {
                        var5 = (int)(var4 ^ -766550615 ^ 6148657605148666281L ^ 6148657605148666281L);
                    }

                    var6 -= 5;
                    break;
                case -431043059:
                    int var40 = (Integer.rotateLeft(-967838768 ^ var4, 11) + 135013739) * -967838767;

                    try {
                        var6 -= 2;
                        if ((-7732857543615595883L ^ var4 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var5 = var4 ^ -766550615;
                    } catch (IllegalStateException var12) {
                        var5 = var4 ^ -766550615;
                    }

                    var6 += 2;
                    break;
                case 98563718:
                    return var3;
                case 152212092:
                    int var35 = (Integer.rotateRight(-813661121 ^ var4, 12) - 619553500) * -813661121;
                    var5 = var4 ^ 102525064 ^ 380163225 ^ 380163225;
                    var35 = Integer.rotateLeft(1705937509 ^ var4, 15) - 1417699702;
                    var35 = (int)(-6405204608983700657L ^ var4 ^ -5350132208856669207L);
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -1408740356));
                    var35 = Integer.rotateLeft(-1024142263 ^ var4, 11) + -1610394606;
                    var35 = (int)(19837887672806223L ^ var4 ^ 691446691260902749L);
                    var5 = (var4 ^ -766550615) + 1925687652 - 1925687652;
                    var6++;
                    break;
                case 386466192:
                    int var32 = (Integer.rotateLeft(596362233 ^ var4, 7) + 1380604514) * 596362233;
                    var32 = (int)(-2217620652253975729L ^ var4 ^ 2808138516124954531L);
                    var5 = (int)(var4 ^ -2134749881 ^ -2805388478136063446L ^ -2805388478136063446L);
                    var32 = (Integer.rotateRight(-243836237 ^ var4, 17) + 1104255720) * -243836237;

                    try {
                        var6++;
                        var5 = (var4 ^ -766550615) + -511323171 - -511323171;
                    } catch (UnsupportedOperationException var11) {
                        var5 = var4 ^ -766550615;
                    }

                    var6 += 2;
                    break;
                case 440328705:
                    int var30 = (Integer.rotateLeft(729713717 ^ var4, 8) - 1219533222) * 729713717;
                    var30 = (int)(-1599866349200020657L ^ var4 ^ -5088923430469206455L);
                    var3 = Math.round(var1 / var2) * var2;
                    var5 = (var4 ^ 98563718) + 1954776917 - 1954776917;
                    var6 += 5;
                    break;
                case 1657018767:
                    int var28 = (Integer.rotateLeft(-635889704 ^ var4, 14) + 1835500131) * -635889703;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -2141642973));
                    var28 = (Integer.rotateLeft(174049244 ^ var4, 4) - 1173803743) * 174049245;

                    try {
                        var6 -= 3;
                        if ((-4233167074215614241L ^ var4 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var5 = var4 ^ -766550615 ^ -2004937078 ^ -2004937078;
                    } catch (NoSuchElementException var10) {
                        var5 = var4 ^ -766550615;
                    }

                    var6 -= 3;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(2125567159 ^ var4, 18) - 1541316964) * 2125567159;
                    var5 = Integer.reverse(Integer.reverse(var4 ^ -766550615));
            }
        }
    }

    private float roundToHalf(float var1) {
        int var2 = 1409617581;
        var2 = Integer.rotateLeft(var2 * 92514915, 16) ^ 1504685961;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 6);
        int var3 = var2 ^ -1391124882;
        if ((var3 ^ var2) != -1391124882) {
            int var10000 = (-116387645 ^ var2) + -1379245052;
        }

        return Math.round(var1 * 2.0F) / 2.0F;
    }

    public boolean isResizeHovering() {
        int var4 = Cls_763.id_2974(-1521668679);
        var4 = System.identityHashCode(this) ^ var4;
        int var5 = var4 ^ 1620403799;
        if ((var5 ^ var4) != 1620403799) {
            int var10000 = Integer.rotateRight(-975680530 ^ var4, 11) - -108080883;
        }

        if (!(pkwa56kw5akd8(this) <= 0.0F) && !(this.getScaledHeight() <= 0.0F)) {
            float var1 = this.getResizeHandleSize();
            float var2 = this.x + s00u4cyod0a(this) - var1;
            float var3 = this.y + this.getScaledHeight() - var1;
            return this.normaliseX() >= var2 && q5qydajp151(this) <= var2 + var1 && dqwzkw7fuw(this) >= var3 && this.normaliseY() <= var3 + var1;
        } else {
            return false;
        }
    }

    private void clampToScreen() {
        float var1 = 0.0F;
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = 711395975;
        var4 = Integer.rotateLeft(var4 * -192408675, 25) ^ 779094518;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 13);
        int var5 = (int)(65024152 + var4 ^ -4644366964545549717L ^ -4644366964545549717L);

        while (true) {
            var6 = var5 - var4;
            switch (var6 & 15) {
                case 0:
                    if (var6 == 1773678048) {
                        int var128 = Integer.rotateRight(13713775 ^ var4, 3) - 498371500;
                        var5 = 677567032 + var4 ^ -851322702 ^ -851322702;
                        var128 = Integer.rotateRight(557021507 ^ var4, 7) + 161042008;
                        var5 = 65024152 + var4 + 2102853149 - 2102853149;
                        var128 = (Integer.rotateLeft(2096226388 ^ var4, 18) - 631753063) * 2096226389;
                        var6 += 5;
                        continue;
                    }

                    if (var6 == -428299920) {
                        int var122 = Integer.rotateLeft(619755145 ^ var4, 7) + 2105784786;
                        var122 = (int)(-1854892934481777841L ^ var4 ^ -3740095342071750315L);
                        if (!(this.x + k7p0psifm251gf(this) > var2 - var1)) {
                            var122 = (int)(-953862162510520010L ^ var4 ^ -7231178960614569897L);
                            var5 = -52372211 + var4;
                            var122 = (int)(7116680427536703716L ^ var4 ^ -920438385629239210L);
                            var5 = -1138235204 + var4 ^ -658661045 ^ -658661045;
                            var6--;
                        } else {
                            var5 = Integer.reverse(Integer.reverse(958592331 + var4));
                            var122 = Integer.rotateLeft(-1555311327 ^ var4, 7) + -896766406;
                            var122 = (int)(7059809251737529167L ^ var4 ^ 813043881199889955L);
                            var5 = 771398217 + var4 + -1844687761 - -1844687761;
                        }
                        continue;
                    }

                    int var120 = (Integer.rotateLeft(2022407772 ^ var4, 18) - -1656624033) * 2022407773;
                    break;
                case 1:
                    if (var6 == -78248703) {
                        int var119 = (Integer.rotateRight(-1371555117 ^ var4, 8) + 504708808) * -1371555117;
                        return;
                    }
                    break;
                case 2:
                    if (var6 == -1912445742) {
                        int var117 = (Integer.rotateLeft(1903106108 ^ var4, 17) - -1060008321) * 1903106109;
                        var5 = Integer.reverse(Integer.reverse(-1887496495 + var4));
                        var117 = Integer.rotateRight(1594318442 ^ var4, 14) + -2042491375;

                        try {
                            if ((7383359242277247975L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = 65024152 + var4 ^ 737321798 ^ 737321798;
                        } catch (IllegalArgumentException var9) {
                            var5 = 65024152 + var4 + -1245098530 - -1245098530;
                        }

                        var6++;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == 364067812) {
                        int var113 = (Integer.rotateLeft(-2134291204 ^ var4, 3) - -1665273409) * -2134291203;
                        var5 = 1904427351 + var4;
                        var113 = Integer.rotateRight(-1410378326 ^ var4, 8) + -698810671;
                        var113 = (int)(-2395555568825777034L ^ var4 ^ 8124155556879011923L);
                        var5 = 168592368 + var4 ^ -1266111822 ^ -1266111822;
                        var113 = (int)(-8404116258472706838L ^ var4 ^ -3106170928100099220L);
                        var5 = (int)(65024152 + var4 ^ -8842547349648342327L ^ -8842547349648342327L);
                        continue;
                    }

                    if (var6 == 510673668) {
                        int var112 = Integer.rotateRight(1690022531 ^ var4, 15) + 924335384;

                        try {
                            var6 += 2;
                            if ((1886189765899001225L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = 65024152 + var4;
                        } catch (UnsupportedOperationException var12) {
                            var5 = (int)(65024152 + var4 ^ 6068865222465885008L ^ 6068865222465885008L);
                        }
                        continue;
                    }

                    int var105 = Integer.rotateLeft(-233975739 ^ var4, 17) - 1409931158;
                    var105 = (int)(3512665288901716815L ^ var4 ^ 108230539516431535L);
                    if (var6 == -142349260) {
                        var105 = (Integer.rotateRight(-229684142 ^ var4, 17) + 1542970665) * -229684141;
                        var5 = -1509991480 + var4 + 1390906096 - 1390906096;
                        var105 = (Integer.rotateLeft(-990600107 ^ var4, 11) - -570587770) * -990600107;
                        var105 = (int)(452060255058455375L ^ var4 ^ -1612144518139109027L);
                        var5 = 252269642 + var4 ^ 1221914724 ^ 1221914724;
                        var105 = Integer.rotateLeft(-1591448951 ^ var4, 7) + -2017032750;
                        var105 = (int)(7176139334302886735L ^ var4 ^ 8365580456300210940L);
                        var5 = 65024152 + var4 + 851244119 - 851244119;
                        var6 -= 5;
                        continue;
                    }
                    break;
                case 5:
                    if (var6 == -2081067403) {
                        int var102 = Integer.rotateLeft(1296247077 ^ var4, 12) - 1602198198;
                        var102 = (int)(-8074524119081358513L ^ var4 ^ -918590175524113870L);
                        if (this.y < var1) {
                            var5 = (int)(1184490825 + var4 ^ 2008087753418385297L ^ 2008087753418385297L);
                            var102 = (Integer.rotateRight(-203661769 ^ var4, 17) - -1945303068) * -203661769;
                            var6 -= 2;
                        } else {
                            try {
                                var6 += 3;
                                if ((2120225783741745095L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = (int)(-212675556 + var4 ^ -5682212489704437043L ^ -5682212489704437043L);
                            } catch (NoSuchElementException var20) {
                                var5 = -212675556 + var4 ^ 605168031 ^ 605168031;
                            }

                            var6 += 2;
                        }
                        continue;
                    }

                    if (var6 == 18573381) {
                        int var100 = (Integer.rotateLeft(-1854293635 ^ var4, 5) - -1575283362) * -1854293635;
                        var100 = (int)(6037945289733892943L ^ var4 ^ -3174893588836709817L);
                        f2z9jbwkqh();
                        throw null;
                    }
                    break;
                case 7:
                    if (var6 == 1668268311) {
                        int var97 = Integer.rotateRight(171795042 ^ var4, 4) + 1103923481;
                        var5 = 1372596727 + var4;
                        var97 = Integer.rotateLeft(-1105135895 ^ var4, 10) + 173770098;
                        var97 = (int)(8976334675527396175L ^ var4 ^ 5537319890311533813L);

                        try {
                            var6 -= 2;
                            if ((-51067545724633231L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = 65024152 + var4;
                        } catch (NoSuchElementException var10) {
                            var5 = Integer.reverse(Integer.reverse(65024152 + var4));
                        }
                        continue;
                    }

                    if (var6 == 116951415) {
                        int var96 = (Integer.rotateRight(-231374221 ^ var4, 17) + 1490578216) * -231374221;

                        try {
                            var6--;
                            if ((9146986139037676463L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)(65024152 + var4 ^ -932160513134847721L ^ -932160513134847721L);
                        } catch (IllegalStateException var8) {
                            var5 = (int)(65024152 + var4 ^ 480903699846230672L ^ 480903699846230672L);
                        }
                        continue;
                    }
                    break;
                case 8:
                    if (var6 == -938394936) {
                        int var95 = Integer.rotateRight(2101787015 ^ var4, 18) - 804132500;
                        var5 = Integer.reverse(Integer.reverse(65024152 + var4));
                        var6 += 2;
                        continue;
                    }

                    if (var6 == 65024152) {
                        int var93 = (Integer.rotateLeft(1509336341 ^ var4, 14) - -381969210) * 1509336341;
                        var93 = (int)(-7258664432319534257L ^ var4 ^ -1504058127082284199L);
                        if (zi289kdbtz()) {
                            try {
                                if ((-894523362651166113L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = (int)(239232296 + var4 ^ 4663244873938866384L ^ 4663244873938866384L);
                            } catch (IllegalArgumentException var19) {
                                var5 = Integer.reverse(Integer.reverse(239232296 + var4));
                            }

                            var6--;
                        } else {
                            try {
                                var6 -= 2;
                                var5 = (int)(18573381 + var4 ^ -8748899202089048649L ^ -8748899202089048649L);
                            } catch (NoSuchElementException var18) {
                                var5 = 18573381 + var4 ^ -112285952 ^ -112285952;
                            }
                        }
                        continue;
                    }

                    int var90 = (Integer.rotateLeft(864083793 ^ var4, 9) + 1090038282) * 864083793;
                    var90 = (int)(-1066665452394714289L ^ var4 ^ 2281217359722598325L);
                    if (var6 == 239232296) {
                        var90 = (Integer.rotateLeft(-776083308 ^ var4, 13) - 1784465703) * -776083307;
                        var1 = Float.intBitsToFloat(876922212 + 201013916);
                        var2 = mc.method_22683().method_4486();
                        var3 = lvzk8raxiq(gaunpvga0(mc));
                        if (!(this.x < var1)) {
                            try {
                                if ((-974114763998455691L ^ var4 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var5 = -2081067403 + var4 ^ -9743313 ^ -9743313;
                            } catch (IllegalArgumentException var17) {
                                var5 = -2081067403 + var4 ^ -945596572 ^ -945596572;
                            }

                            var6 -= 4;
                        } else {
                            try {
                                if ((-1830413848050949655L ^ var4 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var5 = (int)(-1066863399 + var4 ^ -7723494768225031455L ^ -7723494768225031455L);
                            } catch (UnsupportedOperationException var16) {
                                var5 = -1066863399 + var4;
                            }

                            var6 += 3;
                        }
                        continue;
                    }
                    break;
                case 9:
                    if (var6 == 771398217) {
                        int var88 = Integer.rotateLeft(767150597 ^ var4, 8) - -1914890794;
                        var88 = (int)(-1221772681551746225L ^ var4 ^ 3819196632469631943L);
                        this.x = var2 - this.getScaledWidth() - var1;

                        try {
                            var6++;
                            if ((-8371841035750247595L ^ var4 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var5 = Integer.reverse(Integer.reverse(-1138235204 + var4));
                        } catch (UnsupportedOperationException var15) {
                            var5 = Integer.reverse(Integer.reverse(-1138235204 + var4));
                        }

                        var6++;
                        continue;
                    }

                    if (var6 == -1066863399) {
                        int var85 = (Integer.rotateLeft(-969830339 ^ var4, 11) - 73275038) * -969830339;
                        var85 = (int)(325171768489995087L ^ var4 ^ -9119645096965724969L);
                        this.x = var1;
                        var5 = 1832277831 + var4 + -1059949231 - -1059949231;
                        var85 = (Integer.rotateLeft(313764440 ^ var4, 5) + 1210007523) * 313764441;
                        var5 = -2081067403 + var4 ^ -1000752767 ^ -1000752767;
                        var6--;
                        continue;
                    }

                    int var79 = Integer.rotateRight(1074702086 ^ var4, 11) - -970729227;
                    if (var6 == 1184490825) {
                        var79 = Integer.rotateRight(120869547 ^ var4, 3) + -474766864;
                        this.y = var1;
                        var5 = -428299920 + var4 ^ 1944639233 ^ 1944639233;
                        var79 = (Integer.rotateRight(-1891467789 ^ var4, 4) + 1567285160) * -1891467789;
                        var6 -= 5;
                        continue;
                    }

                    if (var6 == -1047103335) {
                        Cls_763.id_6411(-1203192448, var4);
                        var79 = (int)(2774151646711282709L ^ var4 ^ 8431356595527344430L);
                        var5 = 1550973659 + var4;
                        var79 = (Integer.rotateLeft(1550988245 ^ var4, 14) - 909239814) * 1550988245;
                        var79 = (int)(-7007427399762252977L ^ var4 ^ -4134160309466656688L);

                        try {
                            var6 -= 2;
                            if ((8733214080469228205L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = 65024152 + var4;
                        } catch (IllegalStateException var11) {
                            var5 = (int)(65024152 + var4 ^ -670447575878833119L ^ -670447575878833119L);
                        }

                        var6 -= 3;
                        continue;
                    }
                    break;
                case 10:
                    if (var6 == -1610733286) {
                        int var77 = (Integer.rotateRight(-619869482 ^ var4, 14) - -1962840283) * -619869481;
                        var5 = Integer.reverse(Integer.reverse(1470865581 + var4));
                        var77 = (Integer.rotateRight(19084310 ^ var4, 3) - 664858085) * 19084311;

                        try {
                            var6 += 5;
                            if ((-8686976106816221275L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = 65024152 + var4 ^ -1768398629 ^ -1768398629;
                        } catch (IllegalStateException var13) {
                            var5 = 65024152 + var4 + -311128163 - -311128163;
                        }

                        var6 -= 4;
                        continue;
                    }
                    break;
                case 12:
                    if (var6 == -212675556) {
                        int var73 = (Integer.rotateLeft(1417603509 ^ var4, 13) - 1069280294) * 1417603509;
                        var73 = (int)(-7580605422661997745L ^ var4 ^ 8241731466547462217L);
                        if (!(this.x + k7p0psifm251gf(this) > var2 - var1)) {
                            var5 = -1138235204 + var4 + -40947856 - -40947856;
                            Cls_763.id_6411(2082850432, var4);
                            var73 = (int)(-2156451017887417323L ^ var4 ^ -9006581161651312140L);
                            var6 -= 4;
                        } else {
                            var5 = Integer.reverse(Integer.reverse(771398217 + var4));
                            var73 = (Integer.rotateLeft(-1631842692 ^ var4, 6) - 1025728575) * -1631842691;
                            var6 += 2;
                        }
                        continue;
                    }

                    if (var6 == -1138235204) {
                        int var71 = (Integer.rotateLeft(645038296 ^ var4, 7) + -1405404829) * 645038297;
                        if (!(this.y + this.getScaledHeight() > var3 - var1)) {
                            try {
                                var5 = -78248703 + var4 + -62931153 - -62931153;
                            } catch (NoSuchElementException var14) {
                                var5 = Integer.reverse(Integer.reverse(-78248703 + var4));
                            }

                            var6 -= 5;
                        } else {
                            var5 = 741344199 + var4;
                            var71 = (Integer.rotateRight(161463582 ^ var4, 4) - 783648221) * 161463583;
                            var5 = -1771195364 + var4 ^ 1123477706 ^ 1123477706;
                            var6 -= 4;
                        }
                        continue;
                    }

                    int var67 = (Integer.rotateLeft(1015525117 ^ var4, 10) - 1489752030) * 1015525117;
                    var67 = (int)(-129196189008204977L ^ var4 ^ -220532233281711685L);
                    if (var6 == -1771195364) {
                        var67 = Integer.rotateLeft(-1653410971 ^ var4, 6) - 357111926;
                        var67 = (int)(6899617262338370383L ^ var4 ^ 5170276520680821329L);
                        this.y = var3 - this.getScaledHeight() - var1;
                        var5 = -78248703 + var4;
                        var6 -= 3;
                        continue;
                    }
                    break;
                case 13:
                    if (var6 == 1946305245) {
                        int var66 = Integer.rotateRight(127091466 ^ var4, 3) + -281887375;
                        var5 = 65024152 + var4 + 1715626309 - 1715626309;
                        continue;
                    }
                    break;
                case 14:
                    if (var6 == 145460558) {
                        int var63 = (Integer.rotateRight(1457927711 ^ var4, 13) - -1975636740) * 1457927711;
                        var63 = (int)(4396947950644621437L ^ var4 ^ -3690101038282582053L);
                        var5 = 4327381 + var4 ^ -1159483236 ^ -1159483236;
                        var63 = (int)(8215534978876346904L ^ var4 ^ 2189562794961488343L);
                        var5 = (int)(65024152 + var4 ^ 748705424603194573L ^ 748705424603194573L);
                        continue;
                    }
                    break;
                case 15:
                    if (var6 == 386703471) {
                        int var10000 = Integer.rotateLeft(222006728 ^ var4, 4) + -1634481549;

                        try {
                            if ((-2067805827468630243L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = 65024152 + var4 + -1415233596 - -1415233596;
                        } catch (ArithmeticException var7) {
                            var5 = (int)(65024152 + var4 ^ 3478291635599263043L ^ 3478291635599263043L);
                        }

                        var6--;
                        continue;
                    }
            }

            int var121 = Integer.rotateRight(1328608142 ^ var4, 12) - -1689576083;
            var5 = 65024152 + var4 ^ -729728631 ^ -729728631;
        }
    }

    private boolean isShiftPressed() {
        return Cls_119.id_0080(340) || Cls_119.id_0080(344);
    }

    public float getScaledHeight() {
        int var1 = -1859643412;
        var1 = Integer.rotateLeft(var1 * 1870273001, 28) ^ 837587815;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 2030652695;
        if ((var2 ^ var1) != 2030652695) {
            int var10000 = (-400467205 ^ var1) - -1142294210;
        }

        return this.height * this.scale;
    }

    public float getScaledWidth() {
        int var1 = Cls_763.id_2974(-1066109155);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1097252424;
        if ((var2 ^ var1) != 1097252424) {
            int var10000 = (Integer.rotateLeft(-2129475243 ^ var1, 3) - -1515978618) * -2129475243;
            var10000 = (int)(4873008493857401679L ^ var1 ^ 3720117440667527825L);
        }

        return this.width * this.scale;
    }

    public float getDragStartX() {
        int var1 = 1357115357;
        var1 = Integer.rotateLeft(var1 * 722759227, 13) ^ -16526937;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1712524229;
        if ((var2 ^ var1) != 1712524229) {
            int var10000 = (921756696 ^ var1) + 1690194466;
        }

        return this.dragStartX;
    }

    public float getDragStartY() {
        int var1 = Cls_763.id_2974(-862087045);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -828593283;
        if ((var2 ^ var1) != -828593283) {
            int var10000 = Integer.rotateRight(33633030 ^ var1, 3) - 1115868405;
        }

        return this.dragStartY;
    }

    public float getInitialXVal() {
        int var1 = -1810163336;
        var1 = Integer.rotateLeft(var1 * -90172725, 26) ^ -475420350;
        int var2 = var1 ^ -1168395776;
        if ((var2 ^ var1) != -1168395776) {
            int var10000 = (775990136 ^ var1) - 1574093635;
        }

        return this.initialXVal;
    }

    public float getInitialYVal() {
        int var1 = -200270777;
        var1 = Integer.rotateLeft(var1 * -1893569003, 18) ^ 1705897533;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 3);
        int var2 = var1 ^ -1320669039;
        if ((var2 ^ var1) != -1320669039) {
            int var10000 = (1163406550 ^ var1) + 1439351867;
        }

        return this.initialYVal;
    }

    public int getShiftAxis() {
        return this.shiftAxis;
    }

    public void setInitialXVal(float var1) {
        int var2 = -898670844;
        var2 = Integer.rotateLeft(var2 * 1889767025, 23) ^ -584081448;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -917639113;
        if ((var3 ^ var2) != -917639113) {
            int var10000 = (52604723 ^ var2) + 617675295;
        }

        this.initialXVal = var1;
    }

    public void setDragStartX(float var1) {
        int var2 = -1589601215;
        var2 = Integer.rotateLeft(var2 * -389553225, 8) ^ 591310303;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1550683695;
        if ((var3 ^ var2) != 1550683695) {
            int var10000 = (-47377810 ^ var2) - 275051199;
        }

        this.dragStartX = var1;
    }

    private static LinkedHashMap pfjvvp8h7xu5(Cls_133 var0) {
        int var1 = Cls_763.id_2974(-2002655452);
        int var2 = var1 ^ -419318669;
        if ((var2 ^ var1) != -419318669) {
            int var10000 = (Integer.rotateRight(1872778071 ^ var1, 16) - -2000177468) * 1872778071;
        }

        return var0.id_2692();
    }

    private static Cls_133 r62vrnaydwl() {
        int var0 = Cls_763.id_2974(-1982072724);
        int var1 = var0 ^ 1122030646;
        if ((var1 ^ var0) != 1122030646) {
            int var10000 = (Integer.rotateRight(-885314470 ^ var0, 12) + -1601700319) * -885314469;
        }

        return Cls_133.id_1797();
    }

    private static int q5qydajp151(Cls_369 var0) {
        int var1 = 1184161622;
        var1 = Integer.rotateLeft(var1 * -1947429661, 15) ^ -1534241212;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 19);
        int var2 = var1 ^ -92335197;
        if ((var2 ^ var1) != -92335197) {
            int var10000 = (-1125397259 ^ var1) + 1357569238;
        }

        return var0.normaliseX();
    }

    public void setDragStartY(float var1) {
        int var2 = -801571229;
        var2 = Integer.rotateLeft(var2 * 1584174003, 14) ^ 522510005;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 1359152458;
        if ((var3 ^ var2) != 1359152458) {
            int var10000 = (-2126775511 ^ var2) - -251799388;
        }

        this.dragStartY = var1;
    }

    public void setDragging(boolean var1) {
        int var2 = 1408878231;
        var2 = Integer.rotateLeft(var2 * -1024909985, 28) ^ -1179569552;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 2092217592;
        if ((var3 ^ var2) != 2092217592) {
            int var10000 = (793604719 ^ var2) - 383249319;
        }

        this.dragging = var1;
    }

    private static int wiiighayla3b29(Cls_369 var0) {
        int var1 = -489708002;
        var1 = Integer.rotateLeft(var1 * -688114907, 25) ^ -46006248;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
        int var2 = var1 ^ 821354565;
        if ((var2 ^ var1) != 821354565) {
            int var10000 = (-767867301 ^ var1) + 567359587;
        }

        return var0.normaliseY();
    }

    private static float x0k7zc7mujphl4z(float var0, float var1) {
        int var2 = -1424567213;
        var2 = Integer.rotateLeft(var2 * -180715931, 9) ^ -805048754;
        int var3 = var2 ^ 990235088;
        if ((var3 ^ var2) != 990235088) {
            int var10000 = (-1877795453 ^ var2) - 1330559671;
        }

        return Math.max(var0, var1);
    }

    private static void ma16umsakzvf() {
        int var0 = -1939244432;
        var0 = Integer.rotateLeft(var0 * -442966651, 8) ^ -781755109;
        int var1 = var0 ^ -1191002562;
        if ((var1 ^ var0) != -1191002562) {
            int var10000 = (896255054 ^ var0) - -1102808284;
        }

        Cls_834.id_0022();
    }

    public void setResizing(boolean var1) {
        int var2 = 1424533633;
        var2 = Integer.rotateLeft(var2 * -2128082243, 14) ^ 2819510;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 7);
        int var3 = var2 ^ 1093611616;
        if ((var3 ^ var2) != 1093611616) {
            int var10000 = (365402337 ^ var2) - -324119104;
        }

        this.resizing = var1;
    }

    public void setInitialYVal(float var1) {
        int var2 = 1883317697;
        var2 = Integer.rotateLeft(var2 * -238988349, 16) ^ 110823754;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ 246271716;
        if ((var3 ^ var2) != 246271716) {
            int var10000 = (2129455909 ^ var2) + 1203250072;
        }

        this.initialYVal = var1;
    }

    private static float pkwa56kw5akd8(Cls_369 var0) {
        int var1 = Cls_763.id_2974(-513267658);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 29616475;
        if ((var2 ^ var1) != 29616475) {
            int var10000 = Integer.rotateLeft(-525614739 ^ var1, 15) - 959056750;
            var10000 = (int)(2457117461763648335L ^ var1 ^ 2580706734942841315L);
        }

        return var0.getScaledWidth();
    }

    private static float izlmnlih22x(int var0) {
        int var1 = -585634691;
        var1 = Integer.rotateLeft(var1 * -2065163971, 24) ^ -66609757;
        int var2 = var1 ^ -1031802444;
        if ((var2 ^ var1) != -1031802444) {
            int var10000 = (526917065 ^ var1) - 484615893;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float k7p0psifm251gf(Cls_369 var0) {
        int var1 = -700005557;
        var1 = Integer.rotateLeft(var1 * -700530151, 25) ^ 1496735527;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2046709938;
        if ((var2 ^ var1) != -2046709938) {
            int var10000 = (1346857989 ^ var1) + -207025060;
        }

        return var0.getScaledWidth();
    }

    private static double ulhjygs4f3x4o4(class_312 var0) {
        int var1 = -1368140966;
        var1 = Integer.rotateLeft(var1 * -725720891, 25) ^ 2089957526;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1043169080;
        if ((var2 ^ var1) != 1043169080) {
            int var10000 = (-1872843678 ^ var1) + 2054392581;
        }

        return var0.method_1604();
    }

    private static String[] kigehkegaqbjh(String var0) {
        int var5 = 988503217;
        var5 = Integer.rotateLeft(var5 * 1256507919, 22) ^ 1755626641;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 21);
        int var6 = var5 ^ 1098283934;
        if ((var6 ^ var5) != 1098283934) {
            int var10000 = (2073896751 ^ var5) - -1458134116;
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

    private static String[] sofq4edvahjf(String var0) {
        return var0.split("\u0002\u0012", -1);
    }

    public void setShiftAxis(int var1) {
        this.shiftAxis = var1;
    }

    private static int jmxa2tdw7jcx5(Cls_369 var0) {
        int var1 = Cls_763.id_2974(-811253111);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 16);
        int var2 = var1 ^ -648057578;
        if ((var2 ^ var1) != -648057578) {
            int var10000 = (Integer.rotateRight(385494943 ^ var1, 5) - -861314180) * 385494943;
        }

        return var0.normaliseX();
    }

    private static float s00u4cyod0a(Cls_369 var0) {
        int var1 = Cls_763.id_2974(-947384873);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1889935992;
        if ((var2 ^ var1) != 1889935992) {
            int var10000 = Integer.rotateRight(-1221709905 ^ var1, 9) - 854943084;
        }

        return var0.getScaledWidth();
    }
}
