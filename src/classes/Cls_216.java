package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1819;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_636;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public class Cls_216 implements Cls_412 {
    private static final float id_4422 = 0.94F;
    private static final float id_4423 = 0.9F;
    private static final float id_1631 = 0.96F;
    private static final long id_4424 = 1000000000L;
    private static final long id_4425 = 50000000L;
    private static final long id_4426 = 1200L;
    private static final int id_4427 = 8;
    private static final int id_4428 = 2;
    private int id_4429;
    private float Cls_585 = Float.intBitsToFloat(Integer.rotateLeft(1594491394 ^ -1429873110, 10));
    private boolean id_4430;
    private long id_4431;
    private long id_4432;
    private long id_4433 = 0L;
    private long id_3687 = 0L;
    private boolean id_4434 = true;
    private static final int Cls_150 = 1596549491;
    private static final int id_4435 = 747516319;
    private static final int toan7sd = -726304232;
    private static final int znb2j7o8ghgea = -76007084;



    private static boolean id_4436() {
        int var0 = -1937140104;
        var0 = Integer.rotateLeft(var0 * -1851357573, 8) ^ -1194151763;
        int var1 = var0 ^ 1156863101;
        if ((var1 ^ var0) != 1156863101) {
            int var10000 = (-931282427 ^ var0) + -136604136;
        }

        return Cls_834.id_0021();
    }

    private static boolean id_4140(Cls_216 var0, class_746 var1) {
        int var2 = 2146715174;
        var2 = Integer.rotateLeft(var2 * 29347273, 14) ^ -937373774;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1910320645;
        if ((var3 ^ var2) != 1910320645) {
            int var10000 = (237594659 ^ var2) + 1102041947;
        }

        return var0.id_1439(var1);
    }

    private static String[] id_4437(String var0) {
        int var5 = -1906054677;
        var5 = Integer.rotateLeft(var5 * 911196747, 6) ^ 218006547;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 1646871541;
        if ((var6 ^ var5) != 1646871541) {
            int var10000 = (-330651106 ^ var5) + 773497506;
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

    public boolean id_4438(class_746 var1, boolean var2, boolean var3, boolean var4, boolean var5) {
        try {
            int var9 = -1754428833;
            var9 = Integer.rotateLeft(var9 * 2056817961, 13) ^ 1729433233;
            var9 = System.identityHashCode(this) ^ var9;
            var9 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var9, 25);
            int var10 = var9 ^ 1073447664;
            if ((var10 ^ var9) != 1073447664) {
                int var10000 = (-1466562385 ^ var9) + 871697945;
            }

            if ((291 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var11) {
            throw null;
        }

        if (var1 == null) {
            return false;
        }

        if (var2) {
            return System.nanoTime() >= this.id_4431;
        }

        boolean var6 = id_2373.id_4439();
        boolean var7 = id_4440(var1) || var6 && !HitMarkerModule(var1) || CriticalsModule.nfI() != null && CriticalsModule.nfI().id_0007() && CriticalsModule.nfI().nU();
        float var8 = !var5 && !var7 ? this.id_4441(var3, var4, var5) : Float.intBitsToFloat(Integer.reverse(-1679543690) ^ 1361723839);
        if (var1.method_7261(Float.intBitsToFloat(Integer.rotateLeft(-271484645 ^ -282232549, 6))) < var8) {
            this.id_4433 = 0L;
            return false;
        }

        if (!var5 && !this.id_4434 && !var7) {
            if (this.id_4433 == 0L) {
                this.id_4433 = id_4442();
                this.id_3687 = (long)(
                    (
                            Double.longBitsToDouble(3343344173517590130L ^ 7958407891665505906L)
                                + id_4443() * Double.longBitsToDouble(1413669318283733289L ^ 6030421886291913001L)
                        )
                        * Double.longBitsToDouble(-4238705062675921143L ^ -8934124938872404215L)
                );
            }

            return System.nanoTime() - this.id_4433 >= this.id_3687;
        } else {
            this.id_4433 = 0L;
            return true;
        }
    }

    public float id_4444(class_746 var1, boolean var2, boolean var3, boolean var4, boolean var5) {
        if (var2) {
            return Math.max(0.0F, (float)(this.id_4431 - System.nanoTime()) / 5.0E7F);
        }

        if (var1 == null) {
            return 1.0F / 0.0F;
        }

        double var6 = var1.method_45325(class_5134.field_23723);
        if (var6 <= 0.0) {
            return 1.0F / 0.0F;
        }

        float var8 = (float)(20.0 / var6);
        float var9 = var1.method_7261(0.5F);
        float var10 = this.id_4441(var3, var4, var5);
        return Math.max(0.0F, (var10 - var9) * var8);
    }

    public void id_4445(class_746 var1) {
        int var4 = 0;
        int var2 = 1562697362;
        var2 = Integer.rotateLeft(var2 * 155823665, 18) ^ -1132513894;
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 28);
        int var3 = var2 ^ -1793935648;

        while (true) {
            switch (var3 ^ var2) {
                case -1793935651:
                    int var53 = Integer.rotateLeft(795876685 ^ var2, 8) - -1024382066;
                    var53 = (int)(-1314290846952789169L ^ var2 ^ -7237140452724935084L);
                    this.id_4430 = false;
                    this.id_4432 = 0L;
                    AuraModule.id_4446 = false;
                    return;
                case -1793935650:
                    int var51 = (Integer.rotateLeft(1704551856 ^ var2, 15) + 1374744459) * 1704551857;
                    var1.method_5728(true);
                    var51 = (int)(-435045034834915206L ^ var2 ^ 3225076579588791869L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935651));
                    var4 += 5;
                    break;
                case -1793935649:
                    int var49 = (Integer.rotateRight(-1440709061 ^ var2, 8) + -1639063456) * -1440709061;
                    if (this.id_4430) {
                        var3 = var2 ^ -2020842951;
                        var49 = (Integer.rotateLeft(-479417416 ^ var2, 15) + -1903793533) * -479417415;
                        var3 = (var2 ^ -1793935650) + -1309705473 - -1309705473;
                        var4++;
                    } else {
                        try {
                            if ((-7181970333796868343L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = var2 ^ -1793935651 ^ -1562611095 ^ -1562611095;
                        } catch (IllegalArgumentException var12) {
                            var3 = var2 ^ -1793935651 ^ 790982652 ^ 790982652;
                        }

                        var4++;
                    }
                    break;
                case -1793935648:
                    int var45 = (Integer.rotateLeft(-831261635 ^ var2, 12) - 73937566) * -831261635;
                    var45 = (int)(919114755675056975L ^ var2 ^ 5291873710619866195L);
                    if (var1 == null) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1594249985));
                        var45 = Integer.rotateLeft(1031434117 ^ var2, 10) - 1982931030;
                        var45 = (int)(-15549602009388209L ^ var2 ^ 9079400997238362688L);
                        var3 = var2 ^ -1793935651 ^ -911921626 ^ -911921626;
                        var4 += 4;
                    } else {
                        try {
                            var4 += 3;
                            if ((-4188330648747703255L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = (int)(var2 ^ -1793935649 ^ -7542658531487511067L ^ -7542658531487511067L);
                        } catch (ArithmeticException var11) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935649));
                        }

                        var4++;
                    }
                    break;
                case -1793935647:
                    int var43 = Integer.rotateRight(-827391093 ^ var2, 12) + 193924368;
                    var3 = var2 ^ -1060834052;
                    var43 = Integer.rotateLeft(-1550291348 ^ var2, 7) - -741147057;

                    try {
                        var4 -= 3;
                        if ((7104224053428186899L ^ var2 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var3 = var2 ^ -1793935648;
                    } catch (IllegalStateException var10) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935648));
                    }
                    break;
                case -1793935646:
                    int var41 = (Integer.rotateLeft(-607296740 ^ var2, 14) - -1573085281) * -607296739;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 552842475));
                    var41 = Integer.rotateRight(233876487 ^ var2, 4) - -1266519020;
                    var3 = (var2 ^ -1793935648) + 1932044642 - 1932044642;
                    break;
                case -1793935645:
                    int var40 = (Integer.rotateLeft(725897136 ^ var2, 8) + 1101219211) * 725897137;

                    try {
                        var4 -= 3;
                        var3 = (int)(var2 ^ -1793935648 ^ -467704694540840958L ^ -467704694540840958L);
                    } catch (NoSuchElementException var9) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935648));
                    }

                    var4 -= 2;
                    break;
                case -1793935644:
                    int var38 = Integer.rotateLeft(1635906465 ^ var2, 15) + -753262662;
                    var38 = (int)(-6686898096450507953L ^ var2 ^ 5064441929437604791L);
                    var3 = var2 ^ -1793935648;
                    break;
                case -1793935643:
                    int var36 = (Integer.rotateLeft(1309018132 ^ var2, 12) - 1998100903) * 1309018133;
                    var3 = var2 ^ 475515489 ^ 1372400022 ^ 1372400022;
                    var36 = Integer.rotateRight(-275345437 ^ var2, 16) + 127470520;

                    try {
                        var4 -= 5;
                        var3 = (var2 ^ -1793935648) + -887117205 - -887117205;
                    } catch (IllegalArgumentException var8) {
                        var3 = var2 ^ -1793935648;
                    }

                    var4 += 5;
                    break;
                case -1793935642:
                    int var35 = (Integer.rotateRight(2132044286 ^ var2, 18) - 1742107901) * 2132044287;

                    try {
                        var4 += 5;
                        var3 = var2 ^ -1793935648;
                    } catch (NoSuchElementException var7) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935648));
                    }

                    var4 += 5;
                    break;
                case -1793935641:
                    int var33 = (Integer.rotateRight(1638310586 ^ var2, 15) + -678734911) * 1638310587;
                    var3 = (var2 ^ -1643045492) + 1714067149 - 1714067149;
                    var33 = (Integer.rotateRight(1268778806 ^ var2, 12) - 750681797) * 1268778807;

                    try {
                        var4 += 5;
                        if ((-4767361584797932073L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = (var2 ^ -1793935648) + 1873204871 - 1873204871;
                    } catch (NoSuchElementException var6) {
                        var3 = var2 ^ -1793935648 ^ -577363447 ^ -577363447;
                    }
                    break;
                case -1793935640:
                    int var32 = (Integer.rotateRight(2082570655 ^ var2, 18) - 208425340) * 2082570655;

                    try {
                        if ((4032745480797700443L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 ^ -1793935648 ^ -545269714 ^ -545269714;
                    } catch (UnsupportedOperationException var5) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ -1793935648));
                    }

                    var4 += 4;
                    break;
                case -1793935639:
                    int var28 = Integer.rotateRight(-1477026225 ^ var2, 7) - 1530071756;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 351287691));
                    var28 = Integer.rotateRight(936802662 ^ var2, 9) - -950644075;
                    var28 = (int)(845146606817927203L ^ var2 ^ -2465674929033332060L);
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1441747003));
                    var28 = (int)(-2118721352267553182L ^ var2 ^ 7583890999087360224L);
                    var3 = (var2 ^ -1793935648) + 1943953383 - 1943953383;
                    var4 -= 4;
                    break;
                case -1793935638:
                    int var25 = Integer.rotateRight(-1296362461 ^ var2, 9) + -1459286152;
                    var3 = (int)(var2 ^ -882342536 ^ 6762812254383016853L ^ 6762812254383016853L);
                    var25 = Integer.rotateRight(1694784938 ^ var2, 15) + 1071970001;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1355294495));
                    var25 = (Integer.rotateLeft(832645848 ^ var2, 9) + 115461987) * 832645849;
                    var3 = var2 ^ -1793935648;
                    break;
                default:
                    int var10000 = Integer.rotateRight(759087310 ^ var2, 8) - 2130114605;
                    var3 = var2 ^ -1793935648 ^ -1914823868 ^ -1914823868;
            }
        }
    }

    public boolean id_4447(
        class_746 var1,
        class_1309 var2,
        class_238 var3,
        float var4,
        float var5,
        double var6,
        boolean var8,
        Cls_307 var9,
        Cls_830 var10,
        boolean var11,
        boolean var12,
        boolean var13,
        boolean var14,
        boolean var15,
        boolean var16,
        Runnable var17,
        boolean var18,
        boolean var19,
        boolean var20,
        boolean var21,
        float var22,
        float var23
    ) {
        if (var1 != null && var2 != null && var2.method_5805()) {
            this.id_2993(var1, var9, var10);
            if (var12 && id_2373.id_4448()) {
                this.id_4445(var1);
                return false;
            }

            class_238 var24 = var3 != null ? var3.method_1014(var2.method_5871()) : var2.method_5829().method_1014(var2.method_5871());
            if (id_4449.id_0578(var1, var24) > var6) {
                this.id_4445(var1);
                return false;
            }

            boolean var25 = this.id_4450(var1, var9, var16, var21);
            if (var10 != Cls_830.id_4451 && var25 && !this.id_1439(var1)) {
                boolean var26 = var1.method_5624() || this.id_4452();
                this.id_4453(var1, var26);
                if (var26 && var10 == Cls_830.id_4454) {
                    return false;
                }
            }

            if (!this.id_4438(var1, var18, var19, var20, var21)) {
                if (!var25 && !this.id_1439(var1)) {
                    this.id_4445(var1);
                }

                return false;
            } else if (!var14) {
                if (!var25 && !this.id_1439(var1)) {
                    this.id_4445(var1);
                }

                return false;
            } else {
                boolean var28 = var8 && !var13;
                if (!id_4449.id_4455(var1, var24, var4, var5, var6, var28)) {
                    if (!var25 && !this.id_1439(var1)) {
                        this.id_4445(var1);
                    }

                    return false;
                } else {
                    boolean var27 = var15 && var9 != Cls_307.id_4456 && this.id_4457(var1);
                    if (var27) {
                        var1.method_6043();
                        return false;
                    }

                    if (!this.id_1091(var1, var2, var6, var9, var21)) {
                        if (!var25 && !this.id_1439(var1)) {
                            this.id_4445(var1);
                        }

                        return false;
                    } else {
                        if (var17 != null) {
                            var17.run();
                        }

                        this.id_4458(var1, var2, var11);
                        this.id_4433 = 0L;
                        if (var18) {
                            this.id_4459(var22, var23, var19, var21);
                        } else {
                            this.Cls_585 = this.id_4460();
                        }

                        AuraModule.id_4446 = false;
                        this.id_4432 = 0L;
                        if (this.id_4430) {
                            this.id_4430 = false;
                        }

                        return true;
                    }
                }
            }
        } else {
            this.id_4445(var1);
            return false;
        }
    }

    public void id_4461() {
        int var1 = 1271032105;
        var1 = Integer.rotateLeft(var1 * 1024145459, 10) ^ -1802309205;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 396510916;
        if ((var2 ^ var1) != 396510916) {
            int var10000 = (1549807597 ^ var1) + 55513791;
        }

        this.id_4434 = true;
        this.id_4433 = 0L;
    }

    private boolean id_1439(class_746 var1) {
        boolean var2 = false;
        int var5 = 0;
        int var3 = -17145153;
        var3 = Integer.rotateLeft(var3 * 1484109027, 15) ^ 1979170319;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 6);
        int var4 = 1685042358 + var3 ^ 371741965 ^ 371741965;

        while (true) {
            var5 = var4 - var3;
            if (var5 == -1347994210) {
                int var10000 = Integer.rotateLeft(1827819757 ^ var3, 16) - 901082094;
                var10000 = (int)(-5890428142625690801L ^ var3 ^ 58690943615299920L);
                var4 = 2098172931 + var3 ^ 1637319405 ^ 1637319405;
                var10000 = (Integer.rotateRight(-1135639045 ^ var3, 10) + -771827552) * -1135639045;
                var4 = Integer.reverse(Integer.reverse(1685042358 + var3));
                var10000 = Integer.rotateLeft(-1803346139 ^ var3, 5) - 4089014;
                var10000 = (int)(6210940078426221391L ^ var3 ^ -6971428074710040142L);
                var5 += 3;
            } else if (var5 != 1108605337) {
                int var64 = Integer.rotateRight(-2008268882 ^ var3, 4) - -2053548723;
                if (var5 != 586490279) {
                    if (var5 != -452782211) {
                        if (var5 != -1143298989) {
                            var64 = Integer.rotateRight(-602607409 ^ var3, 14) - -1427716020;
                            if (var5 != 732233184) {
                                if (var5 != -1299211559) {
                                    if (var5 != -236071291) {
                                        var64 = (Integer.rotateRight(-1257519917 ^ var3, 9) + -255167288) * -1257519917;
                                        if (var5 != 316150727) {
                                            if (var5 != -2015754033) {
                                                if (var5 == 2141668519) {
                                                    return var2;
                                                }

                                                var64 = Integer.rotateRight(1318438222 ^ var3, 12) - -2004843603;
                                                if (var5 != -947196006) {
                                                    if (var5 != 1522120205) {
                                                        if (var5 != -183842979) {
                                                            var64 = Integer.rotateLeft(-556353939 ^ var3, 14) - 6141550;
                                                            var64 = (int)(2045786863277763407L ^ var3 ^ -3616246352318982887L);
                                                            if (var5 != 1090225596) {
                                                                if (var5 != -1989045091) {
                                                                    if (var5 != 703754468) {
                                                                        if (var5 != 61071348) {
                                                                            if (var5 != 141360446) {
                                                                                if (var5 != 1685042358) {
                                                                                    if (var5 != -537688055) {
                                                                                        if (var5 != -161817591) {
                                                                                            if (var5 != -273039412) {
                                                                                                var64 = Integer.rotateRight(-797677877 ^ var3, 13) + 1115034064;
                                                                                                var64 = (
                                                                                                        Integer.rotateLeft(-2007802799 ^ var3, 4) + -2039100150
                                                                                                    )
                                                                                                    * -2007802799;
                                                                                                var64 = (int)(
                                                                                                    5395860374905219919L ^ var3 ^ 1848871795495090194L
                                                                                                );
                                                                                                var4 = 1685042358 + var3;
                                                                                            } else {
                                                                                                var64 = (Integer.rotateRight(107033691 ^ var3, 3) + -903678400)
                                                                                                    * 107033691;
                                                                                                var2 = true;

                                                                                                try {
                                                                                                    var4 = 2141668519 + var3 ^ -231114012 ^ -231114012;
                                                                                                } catch (NoSuchElementException var16) {
                                                                                                    var4 = 2141668519 + var3 + -1581977004 - -1581977004;
                                                                                                }

                                                                                                var5 += 2;
                                                                                            }
                                                                                        } else {
                                                                                            var64 = Integer.rotateRight(317238254 ^ var3, 5) - 1317695757;
                                                                                            if (var1.method_24828()) {
                                                                                                var4 = 153258793 + var3;
                                                                                                var64 = (
                                                                                                        Integer.rotateRight(-791284554 ^ var3, 13) - 1313227077
                                                                                                    )
                                                                                                    * -791284553;
                                                                                                var4 = 141360446 + var3;
                                                                                            } else {
                                                                                                try {
                                                                                                    if ((1231509917605388371L ^ var3 | 1L) == 0L) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }

                                                                                                    var4 = -236071291 + var3;
                                                                                                } catch (UnsupportedOperationException var17) {
                                                                                                    var4 = -236071291 + var3 ^ 2014586637 ^ 2014586637;
                                                                                                }

                                                                                                var5 -= 4;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var64 = (Integer.rotateLeft(-666778187 ^ var3, 14) - 877957158)
                                                                                            * -666778187;
                                                                                        var64 = (int)(1942014096854805327L ^ var3 ^ 3053584695816722487L);
                                                                                        var4 = Integer.reverse(Integer.reverse(1349542382 + var3));
                                                                                        var64 = (Integer.rotateRight(-454657673 ^ var3, 15) - -1136241500)
                                                                                            * -454657673;

                                                                                        try {
                                                                                            var5 -= 2;
                                                                                            if ((-7955155331100472297L ^ var3 | 1L) == 0L) {
                                                                                                throw new NoSuchElementException();
                                                                                            }

                                                                                            var4 = 1685042358 + var3 + 1691922368 - 1691922368;
                                                                                        } catch (NoSuchElementException var7) {
                                                                                            var4 = 1685042358 + var3 + -814439968 - -814439968;
                                                                                        }

                                                                                        var5 -= 2;
                                                                                    }
                                                                                } else {
                                                                                    var64 = (Integer.rotateLeft(1550697016 ^ var3, 14) + 900211715)
                                                                                        * 1550697017;
                                                                                    if (AuraModule.id_4446) {
                                                                                        var4 = 265224753 + var3 + 2010771328 - 2010771328;
                                                                                        var64 = (Integer.rotateLeft(-2059440003 ^ var3, 3) - 655113822)
                                                                                            * -2059440003;
                                                                                        var64 = (int)(5156021515536624463L ^ var3 ^ 4751441755335369418L);
                                                                                        var4 = 1522120205 + var3 ^ -337207148 ^ -337207148;
                                                                                        var5--;
                                                                                    } else {
                                                                                        var4 = (int)(
                                                                                            586490279 + var3 ^ 140353774663190397L ^ 140353774663190397L
                                                                                        );
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var64 = (Integer.rotateLeft(52588344 ^ var3, 3) + 1703483139) * 52588345;
                                                                                this.id_4445(var1);
                                                                                var2 = false;

                                                                                try {
                                                                                    var5 -= 4;
                                                                                    if ((1889677465408972449L ^ var3 | 1L) == 0L) {
                                                                                        throw new NoSuchElementException();
                                                                                    }

                                                                                    var4 = 2141668519 + var3 + 203040052 - 203040052;
                                                                                } catch (NoSuchElementException var9) {
                                                                                    var4 = 2141668519 + var3 ^ 1573639464 ^ 1573639464;
                                                                                }

                                                                                var5 += 3;
                                                                            }
                                                                        } else {
                                                                            var64 = Integer.rotateRight(386671046 ^ var3, 5) - -824854987;
                                                                            var64 = (int)(-2000400091431599936L ^ var3 ^ -5756014096723581525L);
                                                                            var4 = 1253500554 + var3 ^ 1780393227 ^ 1780393227;
                                                                            var64 = (int)(4076104127364829246L ^ var3 ^ -8410495836854952717L);
                                                                            var4 = (int)(1685042358 + var3 ^ -749559878931104279L ^ -749559878931104279L);
                                                                            var5 -= 4;
                                                                        }
                                                                    } else {
                                                                        var64 = (Integer.rotateLeft(-2075804323 ^ var3, 3) - 147819902) * -2075804323;
                                                                        var64 = (int)(5113577205608541007L ^ var3 ^ -2616447235042762689L);
                                                                        this.id_4445(var1);
                                                                        var2 = false;

                                                                        try {
                                                                            var4 = 2141668519 + var3;
                                                                        } catch (IllegalArgumentException var11) {
                                                                            var4 = (int)(2141668519 + var3 ^ 6895185638764030412L ^ 6895185638764030412L);
                                                                        }

                                                                        var5 += 2;
                                                                    }
                                                                } else {
                                                                    var64 = (Integer.rotateLeft(-2141337995 ^ var3, 3) - -1883723930) * -2141337995;
                                                                    var64 = (int)(4823188385052289871L ^ var3 ^ 3305786274949441551L);
                                                                    var4 = (int)(1685042358 + var3 ^ 3508367940041372038L ^ 3508367940041372038L);
                                                                    var5--;
                                                                }
                                                            } else {
                                                                var64 = Integer.rotateLeft(1960246496 ^ var3, 17) + 711343707;
                                                                var64 = (int)(-8391693947846748902L ^ var3 ^ -8011550609963304252L);
                                                                var4 = Integer.reverse(Integer.reverse(-781988728 + var3));
                                                                var64 = (int)(3304767140666599573L ^ var3 ^ 3825866235582477928L);
                                                                var4 = 1685042358 + var3 ^ 1241923360 ^ 1241923360;
                                                                var5 -= 4;
                                                            }
                                                        } else {
                                                            var64 = Integer.rotateRight(-557777078 ^ var3, 14) + -37975759;
                                                            var4 = -2087795329 + var3 ^ 1509587737 ^ 1509587737;
                                                            var64 = Integer.rotateLeft(-1784139096 ^ var3, 5) + 599507347;
                                                            var4 = 1685042358 + var3 + 441149383 - 441149383;
                                                        }
                                                    } else {
                                                        var64 = Integer.rotateLeft(-54614043 ^ var3, 18) - -1619790858;
                                                        var64 = (int)(4470959354057911119L ^ var3 ^ -1242849348694715959L);
                                                        if (var1 == null) {
                                                            try {
                                                                var5--;
                                                                if ((4158780709591980055L ^ var3 | 1L) == 0L) {
                                                                    throw new ArithmeticException();
                                                                }

                                                                var4 = Integer.reverse(Integer.reverse(141360446 + var3));
                                                            } catch (ArithmeticException var14) {
                                                                var4 = 141360446 + var3 + -699664580 - -699664580;
                                                            }

                                                            var5--;
                                                        } else {
                                                            var64 = (int)(5204932341016176252L ^ var3 ^ -5064710236487598682L);
                                                            var4 = 47500705 + var3 ^ 1431914850 ^ 1431914850;
                                                            var64 = (int)(3107001924513751331L ^ var3 ^ 7990259310496185325L);
                                                            var4 = -161817591 + var3 ^ 1373774805 ^ 1373774805;
                                                            var5 -= 3;
                                                        }
                                                    }
                                                } else {
                                                    var64 = Integer.rotateRight(-1453578718 ^ var3, 8) + -2038022823;
                                                    var4 = 1152045061 + var3;
                                                    var64 = (Integer.rotateLeft(2045257593 ^ var3, 18) + -948279582) * 2045257593;
                                                    var64 = (int)(-4946490314894021809L ^ var3 ^ -1155029155961054364L);
                                                    var4 = 1685042358 + var3;
                                                    var5 -= 3;
                                                }
                                            } else {
                                                var64 = Integer.rotateRight(-1031424625 ^ var3, 11) - -1836147828;
                                                var4 = 1918787713 + var3 ^ 1612872752 ^ 1612872752;
                                                var64 = Integer.rotateRight(-951423897 ^ var3, 11) - 643874740;
                                                var4 = (int)(1685042358 + var3 ^ -8793435145364544430L ^ -8793435145364544430L);
                                            }
                                        } else {
                                            var64 = (Integer.rotateLeft(-1372857039 ^ var3, 8) + 464349226) * -1372857039;
                                            var64 = (int)(7825412323578014543L ^ var3 ^ 1974972585061479651L);
                                            var4 = Integer.reverse(Integer.reverse(1523536073 + var3));
                                            var64 = (Integer.rotateLeft(1813119353 ^ var3, 16) + 445369570) * 1813119353;
                                            var64 = (int)(-5863494007575483569L ^ var3 ^ -6631406302843572080L);
                                            var4 = 1063233927 + var3;
                                            var64 = (Integer.rotateLeft(551758040 ^ var3, 7) + -2125469) * 551758041;
                                            var4 = (int)(1685042358 + var3 ^ 4015751040133177188L ^ 4015751040133177188L);
                                            var5++;
                                        }
                                    } else {
                                        var64 = (Integer.rotateRight(-2106268737 ^ var3, 3) - -796576932) * -2106268737;
                                        if (System.currentTimeMillis() <= this.id_4432) {
                                            try {
                                                var5--;
                                                if ((-4016729181583854625L ^ var3 | 1L) == 0L) {
                                                    throw new UnsupportedOperationException();
                                                }

                                                var4 = (int)(-273039412 + var3 ^ -4140884159460396921L ^ -4140884159460396921L);
                                            } catch (UnsupportedOperationException var15) {
                                                var4 = -273039412 + var3;
                                            }

                                            var5 += 3;
                                        } else {
                                            var64 = (int)(5515864967048020247L ^ var3 ^ 7970781338524005577L);
                                            var4 = 1138569825 + var3 ^ -808937166 ^ -808937166;
                                            var64 = (int)(4828099430451566742L ^ var3 ^ 5243531483356539856L);
                                            var4 = 703754468 + var3;
                                            var5--;
                                        }
                                    }
                                } else {
                                    var64 = Integer.rotateLeft(2018429321 ^ var3, 18) + -1779956014;
                                    var64 = (int)(-4972985865063830705L ^ var3 ^ 3609779249796929577L);
                                    var64 = (int)(3423824284834056387L ^ var3 ^ 4712789911141479126L);
                                    var4 = (int)(-2128627957 + var3 ^ 5704783551269777082L ^ 5704783551269777082L);
                                    var64 = (int)(-1636816604574478272L ^ var3 ^ 5368325333997485888L);
                                    var4 = 1685042358 + var3 + 1128848023 - 1128848023;
                                    var5 -= 4;
                                }
                            } else {
                                var64 = Integer.rotateRight(100664366 ^ var3, 3) - -1101127475;
                                if (var1 == null) {
                                    try {
                                        var5 += 5;
                                        if ((-7469305802025173615L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = 141360446 + var3 + 1369055860 - 1369055860;
                                    } catch (ArithmeticException var13) {
                                        var4 = (int)(141360446 + var3 ^ 2650127528738412788L ^ 2650127528738412788L);
                                    }

                                    var5 += 3;
                                } else {
                                    try {
                                        var5 += 3;
                                        if ((-3033878193901164115L ^ var3 | 1L) == 0L) {
                                            throw new ArithmeticException();
                                        }

                                        var4 = Integer.reverse(Integer.reverse(-161817591 + var3));
                                    } catch (ArithmeticException var12) {
                                        var4 = -161817591 + var3 ^ 171806832 ^ 171806832;
                                    }

                                    var5 += 5;
                                }
                            }
                        } else {
                            var64 = Integer.rotateRight(1164910595 ^ var3, 11) + 1825734552;

                            try {
                                var5 -= 5;
                                if ((9208937672248842375L ^ var3 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var4 = 1685042358 + var3;
                            } catch (NoSuchElementException var8) {
                                var4 = Integer.reverse(Integer.reverse(1685042358 + var3));
                            }

                            var5++;
                        }
                    } else {
                        var64 = (Integer.rotateLeft(1141251408 ^ var3, 11) + 1092299755) * 1141251409;
                        var4 = 633209884 + var3;
                        var64 = (Integer.rotateLeft(463262001 ^ var3, 6) + 1549464618) * 463262001;
                        var64 = (int)(-2797158628365898929L ^ var3 ^ 245590328151121805L);

                        try {
                            var5 -= 4;
                            var4 = 1685042358 + var3 + 1677652142 - 1677652142;
                        } catch (ArithmeticException var6) {
                            var4 = (int)(1685042358 + var3 ^ -3262105750178792527L ^ -3262105750178792527L);
                        }
                    }
                } else {
                    var64 = Integer.rotateRight(-1025421401 ^ var3, 11) - -1650047884;
                    var2 = false;

                    try {
                        var5 -= 2;
                        if ((-6496073832733397355L ^ var3 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var4 = Integer.reverse(Integer.reverse(2141668519 + var3));
                    } catch (IllegalArgumentException var10) {
                        var4 = 2141668519 + var3 ^ -658661501 ^ -658661501;
                    }
                }
            } else {
                int var122 = (Integer.rotateLeft(-1706674635 ^ var3, 6) - -1294061658) * -1706674635;
                var122 = (int)(6409915330450484047L ^ var3 ^ -3647771549710607304L);
                var4 = Integer.reverse(Integer.reverse(1685042358 + var3));
                var5 += 5;
            }
        }
    }

    private float id_4462() {
        float var1 = 0.0F;
        int var4 = 0;
        int var2 = 1934951423;
        var2 = Integer.rotateLeft(var2 * -1355510737, 16) ^ -1487455977;
        int var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + 1668263004 - 1668263004;

        while (true) {
            var4 = Integer.rotateRight(var3, 5) ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 423895016) {
                        int var59 = (Integer.rotateRight(921257407 ^ var2, 9) - -1432546980) * 921257407;
                        var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) ^ -505421168 ^ -505421168;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 1697272504) {
                        int var58 = Integer.rotateLeft(-1034780340 ^ var2, 11) - -1940174993;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 1:
                    if (var4 == 1009680897) {
                        int var54 = (Integer.rotateRight(38643286 ^ var2, 3) - 1271186341) * 38643287;
                        var3 = Integer.rotateLeft(var2 ^ -1709152517, 5) + -144646585 - -144646585;
                        var54 = (Integer.rotateRight(-5031050 ^ var2, 18) - -82718075) * -5031049;

                        try {
                            var4 += 4;
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1712210938, 5)));
                        } catch (IllegalArgumentException var7) {
                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + -1421539348 - -1421539348;
                        }
                        continue;
                    }

                    if (var4 == 88341601) {
                        int var50 = (Integer.rotateLeft(-1976724039 ^ var2, 4) + -1075658590) * -1976724039;
                        var50 = (int)(5232966730817792847L ^ var2 ^ -8468874950810714897L);
                        var50 = (int)(-1887361724955681060L ^ var2 ^ -9190362491138447796L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -978060109, 5)));
                        var50 = (int)(-8682252037844604431L ^ var2 ^ 2232552910569644757L);
                        var3 = (int)(Integer.rotateLeft(var2 ^ -1712210938, 5) ^ 7961266375873962170L ^ 7961266375873962170L);
                        var4 += 2;
                        continue;
                    }

                    int var49 = Integer.rotateLeft(-2120918264 ^ var2, 3) + -1250712269;
                    break;
                case 2:
                    if (var4 == 412220834) {
                        int var48 = Integer.rotateRight(1513816942 ^ var2, 14) - -243070579;
                        var1 = id_4463(this);
                        return id_4464(Float.intBitsToFloat(id_4465(1970373531 ^ 1097958291, 27)) / var1, 1.0F, Float.intBitsToFloat(-2118103243 ^ -1048555723));
                    }

                    if (var4 == -1957016718) {
                        int var46 = Integer.rotateRight(-511937273 ^ var2, 15) - 1383058196;
                        var3 = (int)(Integer.rotateLeft(var2 ^ -729070279, 5) ^ 2147502887457734951L ^ 2147502887457734951L);
                        var46 = (Integer.rotateRight(307170327 ^ var2, 5) - 1005590020) * 307170327;

                        try {
                            var4 -= 2;
                            if ((4965974661532098335L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + -651063534 - -651063534;
                        } catch (IllegalStateException var5) {
                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + 580824929 - 580824929;
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == -708092174) {
                        int var44 = (Integer.rotateLeft(626820149 ^ var2, 7) - -1970167386) * 626820149;
                        var44 = (int)(-1734402591974692017L ^ var2 ^ -6241844935076060659L);

                        try {
                            var4 -= 3;
                            if ((6079143392052693385L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1712210938, 5)));
                        } catch (IllegalArgumentException var9) {
                            var3 = (int)(Integer.rotateLeft(var2 ^ -1712210938, 5) ^ 289526522023426659L ^ 289526522023426659L);
                        }

                        var4++;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1848249331) {
                        int var43 = (Integer.rotateLeft(1103263572 ^ var2, 11) - -85323161) * 1103263573;

                        try {
                            var4 -= 5;
                            if ((-4709298667256967535L ^ var2 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + -1989504833 - -1989504833;
                        } catch (ArithmeticException var10) {
                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) ^ 602294024 ^ 602294024;
                        }

                        var4 -= 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var4 == 1789015124) {
                        int var41 = Integer.rotateRight(1229578990 ^ var2, 12) - -464512499;
                        var3 = Integer.rotateLeft(var2 ^ 1189306483, 5);
                        var41 = Integer.rotateRight(-1150641718 ^ var2, 10) + -1236910415;
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1712210938, 5)));
                        var4--;
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 962280293) {
                        int var40 = Integer.rotateRight(1855206407 ^ var2, 16) - 1750068244;

                        try {
                            var4--;
                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) ^ -1386238688 ^ -1386238688;
                        } catch (NoSuchElementException var8) {
                            var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1712210938, 5)));
                        }
                        continue;
                    }

                    if (var4 == -1540964995) {
                        int var38 = Integer.rotateRight(-720920786 ^ var2, 13) - -800463411;
                        var3 = (int)(Integer.rotateLeft(var2 ^ 1651168287, 5) ^ 7847388701175617876L ^ 7847388701175617876L);
                        id_4466.id_3580(-1220793248, var2);
                        var38 = (int)(2957551972930714645L ^ var2 ^ 6251614375880032199L);

                        try {
                            var4 += 3;
                            if ((-3545887375155470069L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5);
                        } catch (IllegalStateException var6) {
                            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) ^ -1139232565 ^ -1139232565;
                        }

                        var4 -= 2;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == -240436594) {
                        int var37 = (Integer.rotateLeft(-1517306348 ^ var2, 7) - 281387943) * -1517306347;
                        var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) ^ 122349670 ^ 122349670;
                        var4 += 4;
                        continue;
                    }

                    if (var4 == -1712210938) {
                        int var36 = (Integer.rotateRight(-974277826 ^ var2, 11) - -64597059) * -974277825;
                        if (!Cls_834.id_0021()) {
                            try {
                                if ((-2266911316983015123L ^ var2 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var3 = Integer.rotateLeft(var2 ^ 1697272504, 5) ^ -1450553850 ^ -1450553850;
                            } catch (IllegalArgumentException var12) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ 1697272504, 5) ^ 5260039400129499053L ^ 5260039400129499053L);
                            }

                            var4 += 5;
                        } else {
                            try {
                                var4 += 5;
                                var3 = (int)(Integer.rotateLeft(var2 ^ 412220834, 5) ^ 665669858766360337L ^ 665669858766360337L);
                            } catch (ArithmeticException var11) {
                                var3 = (int)(Integer.rotateLeft(var2 ^ 412220834, 5) ^ -6200156574487017755L ^ -6200156574487017755L);
                            }
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == -292480193) {
                        int var10000 = (Integer.rotateLeft(521033429 ^ var2, 6) - -954588410) * 521033429;
                        var10000 = (int)(-2468824819721508017L ^ var2 ^ 909871273188267688L);
                        var3 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var2 ^ -1831638700, 5)));
                        var10000 = (Integer.rotateLeft(293704468 ^ var2, 5) - 588148391) * 293704469;
                        var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + 704482483 - 704482483;
                        continue;
                    }
            }

            int var56 = (Integer.rotateLeft(-1782626283 ^ var2, 5) - 646404550) * -1782626283;
            var56 = (int)(6272922916138314575L ^ var2 ^ 3539973455572698058L);
            var3 = Integer.rotateLeft(var2 ^ -1712210938, 5) + -183407827 - -183407827;
        }
    }

    private int id_4467(class_746 var1) {
        if (id_4449.id_4468(var1)) {
            return 0;
        }

        boolean var2 = !var1.method_24828();
        double var3 = var1.method_18798().field_1351;
        if (!var2) {
            boolean var5 = mc.field_1690 != null && mc.field_1690.field_1903.method_1434();
            if (!var5) {
                return -1;
            }

            var3 = 0.42;
        }

        float var7 = var1.field_6017;

        for (int var6 = 1; var6 <= 8; var6++) {
            var3 = (var3 - 0.08) * 0.98;
            if (var3 < 0.0) {
                var7 += (float)(-var3);
                if (var7 > 0.0F) {
                    return var6;
                }
            }
        }

        return -1;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void id_4458(class_746 var1, class_1309 var2, boolean var3) {
        try {
            int var10 = 1649691724;
            var10 = Integer.rotateLeft(var10 * -1279537811, 5) ^ 2125220207;
            var10 = Integer.rotateRight(System.identityHashCode(this) ^ var10, 5);
            var10 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var10, 20);
            int var11 = var10 ^ -1437252357;
            if ((var11 ^ var10) != -1437252357) {
                int var10000 = (-939456329 ^ var10) + 980638886;
            }

            if ((738 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var16) {
            throw null;
        }

        if (!id_4436()) {
            Cls_834.id_0022();
        }

        int var4 = var1.method_31548().field_7545;
        int var5 = -1;
        int var6 = -1;
        int var7 = -1;
        if (var3 && id_4469(this, var2)) {
            var5 = id_4470(this, var1);
            if (var5 == -1) {
                var6 = this.id_3287(var1);
                if (var6 != -1) {
                    var7 = id_0432.id_4471();
                    if (var7 != -1) {
                        id_0432.id_4472(var6, var7);
                        var5 = var7;
                    }
                }
            }
        }

        boolean var8 = var5 != -1 && var5 != var4;
        if (var8) {
            var1.method_31548().field_7545 = var5;
        }

        boolean var14 = false /* VF: Semaphore variable */;

        try {
            var14 = true;
            id_3002(mc.field_1761, var1, var2);
            var1.method_6104(class_1268.field_5808);
            var14 = false;
        } finally {
            if (var14) {
                if (var8) {
                    id_4473(var1).field_7545 = var4;
                    id_0432.id_2281(var4);
                    if (var6 != -1 && var7 != -1) {
                        id_0432.id_4472(var6, var7);
                    }
                }
            }
        }

        if (var8) {
            var1.method_31548().field_7545 = var4;
            id_0432.id_2281(var4);
            if (var6 != -1 && var7 != -1) {
                id_0432.id_4472(var6, var7);
            }
        }

        this.id_4434 = false;
        this.id_4429++;
    }

    private static float id_4474(float var0, float var1) {
        int var2 = id_4466.id_4475(-955643230);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var0) ^ var2, 24);
        int var3 = var2 ^ -946403685;
        if ((var3 ^ var2) != -946403685) {
            int var10000 = (Integer.rotateLeft(10292281 ^ var2, 3) + 392305186) * 10292281;
            var10000 = (int)(-4454163367714297009L ^ var2 ^ -5082168031028172402L);
        }

        return Math.min(var0, var1);
    }

    private boolean id_0571(class_746 var1, class_1309 var2, double var3) {
        int var21 = id_4466.id_4475(423494413);
        var21 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var21;
        var21 = (int)Double.doubleToLongBits(var3) ^ var21;
        int var22 = var21 ^ -2133094311;
        if ((var22 ^ var21) != -2133094311) {
            int var10000 = (Integer.rotateLeft(-1713007788 ^ var21, 6) - -1490389401) * -1713007787;
        }

        if (var1 != null && var2 != null) {
            double var5 = id_4476(var1, var2.method_5829().method_1014(id_4477(var2)));
            if (var5 >= var3 - Double.longBitsToDouble(7279773369134147854L ^ 6540845674522929422L)) {
                class_243 var7 = var1.method_18798();
                class_243 var8 = var2.method_18798();
                double var9 = var2.method_23317() - id_4478(var1);
                double var11 = var2.method_23321() - var1.method_23321();
                double var13 = Math.hypot(var9, var11);
                if (var13 > Double.longBitsToDouble(-4269443849261896173L ^ -313609774323667650L)) {
                    double var15 = var8.field_1352 - var7.field_1352;
                    double var17 = var8.field_1350 - var7.field_1350;
                    double var19 = (var15 * var9 + var17 * var11) / var13;
                    return var19 > Double.longBitsToDouble(6394763755697890076L ^ 7428505448022801030L);
                }
            }

            return false;
        } else {
            int var25 = 0;
            if (Cls_834.id_0661() == 0) {
                var25 = 0 ^ 14092;
            }

            return var25 != 0;
        }
    }

    private static class_1799 id_4479(class_1657 var0) {
        int var1 = 77493438;
        var1 = Integer.rotateLeft(var1 * -1407543245, 22) ^ 445123877;
        int var2 = var1 ^ 1802392370;
        if ((var2 ^ var1) != 1802392370) {
            int var10000 = (1878009740 ^ var1) - -1158116758;
        }

        return var0.method_6030();
    }

    private static double id_4443() {
        int var0 = 53318724;
        var0 = Integer.rotateLeft(var0 * -1575034325, 6) ^ -1796235474;
        int var1 = var0 ^ 648275949;
        if ((var1 ^ var0) != 648275949) {
            int var10000 = (630092713 ^ var0) + 817823825;
        }

        return Math.random();
    }

    private static CallSite i6682yol4bg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ toan7sd ^ var1.hashCode()) + var5 + znb2j7o8ghgea + var8 ^ toan7sd, 5) + znb2j7o8ghgea
                );
            }

            String[] var9 = o702elfe(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static boolean LogoutSpotModule(class_1657 var0) {
        int var1 = id_4466.id_4475(107787131);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -827110343;
        if ((var2 ^ var1) != -827110343) {
            int var10000 = Integer.rotateRight(-924844222 ^ var1, 12) + 1467844665;
        }

        return var0.method_6115();
    }

    private void id_4480(class_746 var1) {
        int var4 = 0;
        int var2 = -496935437;
        var2 = Integer.rotateLeft(var2 * -1064276683, 21) ^ -1691947101;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751);

        while (true) {
            var4 = Integer.reverse(var3) ^ var2 ^ 306252751;
            if (var4 > -188547777) {
                if (var4 > 697956839) {
                    if (var4 > 1323494377) {
                        if (var4 == 1338680422) {
                            int var48 = (Integer.rotateRight(-697446178 ^ var2, 13) - -72750563) * -697446177;
                            var3 = (int)(Integer.reverse(var2 ^ 94757212 ^ 306252751) ^ 1764482085752553278L ^ 1764482085752553278L);
                            var48 = Integer.rotateRight(-869409434 ^ var2, 12) - -1108644203;
                            var48 = (int)(-1496063762259382579L ^ var2 ^ 3363730219788434344L);
                            var3 = (int)(Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ 831888404634105726L ^ 831888404634105726L);
                            continue;
                        }

                        if (var4 == 1883908886) {
                            int var47 = Integer.rotateRight(-566537593 ^ var2, 14) - -309551724;
                            id_0372();

                            try {
                                var4 -= 2;
                                if ((1123241278861111421L ^ var2 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var3 = Integer.reverse(var2 ^ 88465013 ^ 306252751);
                            } catch (ArithmeticException var12) {
                                var3 = (int)(Integer.reverse(var2 ^ 88465013 ^ 306252751) ^ -1192366776411429649L ^ -1192366776411429649L);
                            }
                            continue;
                        }

                        if (var4 == 1885359823) {
                            int var10000 = Integer.rotateLeft(-1353858548 ^ var2, 8) - 1053302447;
                            var3 = (int)(Integer.reverse(var2 ^ -1661039638 ^ 306252751) ^ -5390537134296124502L ^ -5390537134296124502L);
                            var10000 = Integer.rotateLeft(1996004324 ^ var2, 17) - 1819836375;

                            try {
                                var4 += 2;
                                if ((-8355444973681966555L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ -703273005 ^ -703273005;
                            } catch (IllegalStateException var5) {
                                var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) + -1029401388 - -1029401388;
                            }

                            var4 -= 5;
                            continue;
                        }
                    } else {
                        if (var4 == 1134444811) {
                            int var56 = Integer.rotateRight(1629477254 ^ var2, 15) - -952568203;
                            var1.method_5728(false);
                            if (mc.field_1690 == null) {
                                var3 = Integer.reverse(var2 ^ -188547777 ^ 306252751) ^ -1353113498 ^ -1353113498;
                                var4 += 3;
                            } else {
                                var3 = Integer.reverse(var2 ^ -1967709227 ^ 306252751);
                                var4 -= 3;
                            }
                            continue;
                        }

                        if (var4 == 1277437830) {
                            int var54 = (Integer.rotateLeft(-1991504464 ^ var2, 4) + -1533851765) * -1991504463;
                            var54 = (int)(7834872174289950421L ^ var2 ^ -2304049732213967705L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -964109137 ^ 306252751)));
                            var4--;
                            continue;
                        }

                        if (var4 == 1323494377) {
                            int var51 = Integer.rotateLeft(600748777 ^ var2, 7) + 1516587378;
                            var51 = (int)(-2198850820536734897L ^ var2 ^ -4262512898846724311L);
                            var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -140409024 ^ 306252751)));
                            var51 = (Integer.rotateRight(-1071626053 ^ var2, 11) + 1212575200) * -1071626053;

                            try {
                                var4 += 4;
                                var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) + 136293280 - 136293280;
                            } catch (IllegalStateException var6) {
                                var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -964109137 ^ 306252751)));
                            }

                            var4 += 5;
                            continue;
                        }
                    }
                } else if (var4 > 88465013) {
                    if (var4 == 500979306) {
                        int var61 = (Integer.rotateLeft(-2090096931 ^ var2, 3) - -295250946) * -2090096931;
                        var61 = (int)(4744833441245489999L ^ var2 ^ -1391468136397984157L);

                        try {
                            var4--;
                            var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) + 1662485140 - 1662485140;
                        } catch (IllegalStateException var9) {
                            var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751);
                        }

                        var4--;
                        continue;
                    }

                    if (var4 == 542095904) {
                        int var60 = (Integer.rotateRight(-850055173 ^ var2, 12) + -508662112) * -850055173;
                        return;
                    }

                    int var57 = Integer.rotateLeft(1043264360 ^ var2, 10) + -1945298733;
                    if (var4 == 697956839) {
                        var57 = Integer.rotateLeft(-986102428 ^ var2, 11) - -431159721;
                        var57 = (int)(1159607532529582797L ^ var2 ^ 8980338348862049790L);
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ 1034175988 ^ 1034175988;
                        continue;
                    }
                } else {
                    if (var4 == 84295826) {
                        int var67 = (Integer.rotateLeft(349605488 ^ var2, 5) + -1973887285) * 349605489;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -848223575 ^ 306252751)));
                        var67 = Integer.rotateLeft(-2012529015 ^ var2, 4) + 2109354450;
                        var67 = (int)(5384493932934916943L ^ var2 ^ -2587173837464848222L);
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) + -1101270400 - -1101270400;
                        continue;
                    }

                    if (var4 == 88465013) {
                        int var63 = Integer.rotateLeft(-926617179 ^ var2, 12) - 1412882998;
                        var63 = (int)(753895094739069775L ^ var2 ^ 4773959753472260413L);
                        if (var1 != null) {
                            var3 = Integer.reverse(var2 ^ 1134444811 ^ 306252751);
                            var63 = (Integer.rotateLeft(-780713063 ^ var2, 13) + 1640943298) * -780713063;
                            var63 = (int)(1424806146431314767L ^ var2 ^ 2754095320596580954L);
                            var4--;
                        } else {
                            try {
                                var4 += 5;
                                if ((-2469479085266668305L ^ var2 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var3 = Integer.reverse(var2 ^ -188547777 ^ 306252751);
                            } catch (IllegalStateException var10) {
                                var3 = Integer.reverse(var2 ^ -188547777 ^ 306252751) + 2095834233 - 2095834233;
                            }

                            var4++;
                        }
                        continue;
                    }
                }
            } else if (var4 > -964109137) {
                if (var4 > -605372933) {
                    if (var4 == -570518139) {
                        int var73 = Integer.rotateLeft(-960227487 ^ var2, 11) + 370963450;
                        var73 = (int)(321648228859964239L ^ var2 ^ -8086068982484196036L);
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 365510874 ^ 306252751)));
                        var73 = (Integer.rotateRight(1720796895 ^ var2, 15) - 1878340668) * 1720796895;

                        try {
                            var4 -= 4;
                            if ((2597065519920023003L ^ var2 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var3 = (int)(Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ -8797742347248532410L ^ -8797742347248532410L);
                        } catch (IllegalStateException var7) {
                            var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751);
                        }

                        var4 += 5;
                        continue;
                    }

                    if (var4 == -248382462) {
                        int var71 = (Integer.rotateLeft(36877844 ^ var2, 3) - 1216457639) * 36877845;
                        mc.field_1690.field_1867.method_23481(false);
                        var3 = Integer.reverse(var2 ^ 945958357 ^ 306252751) + 1467132518 - 1467132518;
                        var71 = Integer.rotateRight(986693571 ^ var2, 10) + 595974104;
                        var3 = Integer.reverse(var2 ^ 542095904 ^ 306252751) + 1216146645 - 1216146645;
                        var4 += 3;
                        continue;
                    }

                    if (var4 == -188547777) {
                        int var70 = (Integer.rotateLeft(-483730408 ^ var2, 15) + -2037496285) * -483730407;
                        return;
                    }
                } else {
                    if (var4 == -885364368) {
                        int var82 = Integer.rotateRight(-2053274297 ^ var2, 3) - 846250708;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ 1232154781 ^ 306252751)));
                        var82 = Integer.rotateRight(-1627226262 ^ var2, 6) + 1168837905;
                        var82 = (int)(-9199911160331763685L ^ var2 ^ 5648985354075680119L);
                        var3 = Integer.reverse(var2 ^ 1590898060 ^ 306252751);
                        var82 = (int)(-2145539578717799752L ^ var2 ^ -338613005172971102L);
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) + -1471401353 - -1471401353;
                        var4++;
                        continue;
                    }

                    if (var4 == -705673364) {
                        int var79 = (Integer.rotateRight(-20598949 ^ var2, 18) + -565322944) * -20598949;
                        var3 = Integer.reverse(Integer.reverse(Integer.reverse(var2 ^ -1187035863 ^ 306252751)));
                        var79 = (Integer.rotateLeft(-1367799907 ^ var2, 8) - 621120318) * -1367799907;
                        var79 = (int)(7839546081696607055L ^ var2 ^ -5895067763768462266L);
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ -1697962529 ^ -1697962529;
                        var4 -= 3;
                        continue;
                    }

                    if (var4 == -605372933) {
                        int var76 = Integer.rotateLeft(2062261645 ^ var2, 18) - -421153970;
                        var76 = (int)(-5163038666128037041L ^ var2 ^ -7345226843781800605L);
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ -1891775069 ^ -1891775069;
                        var76 = Integer.rotateLeft(1746632608 ^ var2, 16) + -1615719525;
                        var4 += 4;
                        continue;
                    }
                }
            } else if (var4 > -1952779555) {
                if (var4 == -1683122480) {
                    int var92 = (Integer.rotateRight(1637221979 ^ var2, 15) + -712481728) * 1637221979;
                    var3 = Integer.reverse(var2 ^ 136358594 ^ 306252751) + -252684038 - -252684038;
                    var92 = Integer.rotateRight(-1133857873 ^ var2, 10) - -716611220;
                    var3 = (int)(Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ 3588517948965352318L ^ 3588517948965352318L);
                    var4 += 5;
                    continue;
                }

                if (var4 == -1128604685) {
                    int var90 = Integer.rotateLeft(-978913372 ^ var2, 11) - -208298985;
                    var3 = (int)(Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ 1844905542028231959L ^ 1844905542028231959L);
                    var90 = Integer.rotateLeft(-952223604 ^ var2, 11) - 619083823;
                    var4--;
                    continue;
                }

                int var86 = Integer.rotateLeft(355867685 ^ var2, 5) - -1779759178;
                var86 = (int)(-2917010841812014257L ^ var2 ^ -7403773638937673000L);
                if (var4 == -964109137) {
                    var86 = (Integer.rotateRight(1294374999 ^ var2, 12) - 1544163780) * 1294374999;
                    if (Cls_834.id_0021()) {
                        var3 = Integer.reverse(var2 ^ 88465013 ^ 306252751) + -2061556163 - -2061556163;
                    } else {
                        var86 = (int)(-8959547466398791267L ^ var2 ^ 7739953464139885187L);
                        var3 = (int)(Integer.reverse(var2 ^ 1883908886 ^ 306252751) ^ -4316054224819599367L ^ -4316054224819599367L);
                        var4 += 5;
                    }
                    continue;
                }
            } else {
                if (var4 == -1967709227) {
                    int var97 = (Integer.rotateLeft(-333705635 ^ var2, 16) - -1681695618) * -333705635;
                    var97 = (int)(3363802306537909071L ^ var2 ^ -4778175056180547444L);
                    if (mc.field_1690.field_1867 != null) {
                        try {
                            var4 += 3;
                            if ((8883092394197646617L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = Integer.reverse(var2 ^ -248382462 ^ 306252751);
                        } catch (UnsupportedOperationException var11) {
                            var3 = Integer.reverse(var2 ^ -248382462 ^ 306252751) ^ -220999183 ^ -220999183;
                        }

                        var4 += 2;
                    } else {
                        var3 = (int)(Integer.reverse(var2 ^ 542095904 ^ 306252751) ^ 1932495382965252452L ^ 1932495382965252452L);
                        var97 = (Integer.rotateRight(1703784946 ^ var2, 15) + 1350970249) * 1703784947;
                        var4 += 3;
                    }
                    continue;
                }

                if (var4 == -1952779555) {
                    int var96 = Integer.rotateLeft(-1499849812 ^ var2, 7) - 822540559;

                    try {
                        var4++;
                        if ((7860472190247475785L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751);
                    } catch (NoSuchElementException var8) {
                        var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751);
                    }

                    var4 -= 4;
                    continue;
                }

                int var94 = Integer.rotateRight(-1835983697 ^ var2, 5) - -1007675284;
            }

            int var95 = (Integer.rotateRight(355162746 ^ var2, 5) + -1801612287) * 355162747;
            var3 = Integer.reverse(var2 ^ -964109137 ^ 306252751) ^ -347560514 ^ -347560514;
        }
    }

    private boolean id_1091(class_746 var1, class_1309 var2, double var3, Cls_307 var5, boolean var6) {
        int var10 = -80486161;
        var10 = Integer.rotateLeft(var10 * 1334262237, 20) ^ -1277002315;
        var10 = System.identityHashCode(this) ^ var10;
        var10 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var10, 13);
        int var11 = var10 ^ 341873374;
        if ((var11 ^ var10) != 341873374) {
            int var10000 = (-279743951 ^ var10) + 1743920586;
        }

        if (var1.method_6047().method_31574(class_1802.field_49814)) {
            return true;
        }

        if (var5 == Cls_307.id_4456) {
            return true;
        }

        CriticalsModule var7 = id_4481();
        if (var7 != null && id_4482(var7) && id_4483(var7)) {
            return true;
        }

        if (!id_4449.id_4484(var1)) {
            return true;
        }

        boolean var8 = id_4449.id_4468(var1);
        if (var5 == Cls_307.id_4485) {
            return var8;
        }

        if (var5 != Cls_307.id_4486) {
            return true;
        }

        if (var8) {
            return true;
        }

        if (!id_4487(var1)) {
            return false;
        }

        boolean var9 = mc.field_1690 != null && id_4488(mc.field_1690.field_1903);
        return !var9;
    }

    private static CallSite id_4489(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1132882272;
            var15 = Integer.rotateLeft(var15 * 964033415, 17) ^ -1116996101;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateLeft((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 19);
            int var16 = var15 ^ 231816438;
            if ((var16 ^ var15) != 231816438) {
                int var10000 = (1314346390 ^ var15) - -1542826801;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_150 ^ var1.hashCode()) + var5 + id_4435 + var8 ^ Cls_150, 15) + id_4435);
            }

            String[] var9 = id_4437(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    public boolean id_0493() {
        int var1 = -887980316;
        var1 = Integer.rotateLeft(var1 * 42628087, 3) ^ -147561840;
        int var2 = var1 ^ -2095442601;
        if ((var2 ^ var1) != -2095442601) {
            int var10000 = (1208511411 ^ var1) - 1493168471;
        }

        return this.id_1439(mc.field_1724);
    }

    private boolean id_4490(class_1309 var1) {
        int var7 = -1568970430;
        var7 = Integer.rotateLeft(var7 * 1467599675, 28) ^ 824163014;
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 17);
        var7 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var7;
        int var8 = var7 ^ -403754287;
        if ((var8 ^ var7) != -403754287) {
            int var10000 = (1167350675 ^ var7) + -1150175851;
        }

        if (!(var1 instanceof class_1657 var2)) {
            int var12 = 0;
            if (Cls_834.id_0661() == 0) {
                var12 = 0 ^ '\uf8fd';
            }

            return var12 != 0;
        } else {
            class_1799 var3 = var2.method_6079();
            class_1799 var4 = id_4491(var2);
            boolean var5 = var3.method_7909() instanceof class_1819 || var4.method_7909() instanceof class_1819;
            if (!var5) {
                return false;
            }

            if (var2.method_6039()) {
                return true;
            }

            if (!LogoutSpotModule(var2)) {
                return false;
            }

            class_1799 var6 = id_4479(var2);
            return id_4492(var6) instanceof class_1819 || var6.method_7960() && (var3.method_7909() instanceof class_1819 || Cls_464(var4) instanceof class_1819);
        }
    }

    private void id_4453(class_746 var1, boolean var2) {
        int var3 = 1317616102;
        var3 = Integer.rotateLeft(var3 * 530818327, 13) ^ -1171994611;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ -1747857874;
        if ((var4 ^ var3) != -1747857874) {
            int var10000 = (-648480824 ^ var3) - -1384849966;
        }

        this.id_4430 |= var2;
        this.id_4432 = System.currentTimeMillis() + (-1568429099034276003L ^ -1568429099034276883L);
        AuraModule.id_4446 = true;
        this.id_4480(var1);
    }

    private void id_2993(class_746 var1, Cls_307 var2, Cls_830 var3) {
        int var6 = 0;
        int var4 = -244485535;
        var4 = Integer.rotateLeft(var4 * -1320297975, 11) ^ -48097916;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 18);
        var4 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var4, 2);
        int var5 = (int)(var4 - -1267923677 ^ -109357641851900091L ^ -109357641851900091L);

        while (true) {
            var6 = var4 - var5;
            switch (var6 & 15) {
                case 0:
                    if (var6 == -1515142720) {
                        int var101 = Integer.rotateRight(1635647270 ^ var4, 15) - -761297707;
                        var5 = var4 - -1425002344;
                        var101 = (Integer.rotateRight(-463581865 ^ var4, 15) - -1412891452) * -463581865;
                        var5 = var4 - -466219402 + 81272731 - 81272731;
                        var101 = (Integer.rotateRight(-1116289765 ^ var4, 10) + -171999872) * -1116289765;
                        var5 = var4 - -1267923677 + 229520039 - 229520039;
                        var6 += 4;
                        continue;
                    }

                    if (var6 == -2011138592) {
                        int var100 = Integer.rotateRight(-1012122105 ^ var4, 11) - -1237769708;
                        id_4493(this, var1);
                        return;
                    }

                    int var98 = Integer.rotateRight(-867857969 ^ var4, 12) - -1060548788;
                    break;
                case 1:
                    if (var6 == -22291615) {
                        int var94 = (Integer.rotateLeft(943828977 ^ var4, 10) + -732828310) * 943828977;
                        var94 = (int)(-363945168533656753L ^ var4 ^ -78668845019539401L);
                        var5 = var4 - -784229746;
                        var94 = Integer.rotateRight(-1202019985 ^ var4, 10) - 1465330604;
                        var5 = var4 - -1410522927 + -1899890727 - -1899890727;
                        var94 = (Integer.rotateLeft(1639752828 ^ var4, 15) - -634025409) * 1639752829;
                        var5 = var4 - -1267923677;
                        continue;
                    }

                    if (var6 == 41012977) {
                        int var91 = Integer.rotateLeft(-1076391291 ^ var4, 10) - 1064852822;
                        var91 = (int)(9035694989028682575L ^ var4 ^ -8934997512243554533L);
                        var5 = var4 - 855073396;
                        var91 = (Integer.rotateRight(1434038450 ^ var4, 13) + 1578763465) * 1434038451;
                        var5 = var4 - -1267923677 ^ 599898195 ^ 599898195;
                        var6 -= 5;
                        continue;
                    }

                    int var89 = (Integer.rotateLeft(2053463025 ^ var4, 18) + -693911190) * 2053463025;
                    var89 = (int)(-5127359393547621553L ^ var4 ^ 1650713411890764926L);
                    break;
                case 3:
                    if (var6 == 1291878019) {
                        int var87 = (Integer.rotateLeft(1997301585 ^ var4, 17) + 1860051466) * 1997301585;
                        var87 = (int)(-5350617840907654321L ^ var4 ^ 8045824882756863660L);
                        return;
                    }

                    if (var6 == 947404243) {
                        int var85 = Integer.rotateLeft(-1723262164 ^ var4, 6) - -1808275057;
                        var5 = (int)(var4 - 968626738 ^ 6555491682911006539L ^ 6555491682911006539L);
                        var85 = (Integer.rotateLeft(-715121840 ^ var4, 13) + -620696085) * -715121839;
                        var5 = var4 - -1267923677;
                        continue;
                    }

                    int var77 = (Integer.rotateLeft(944246301 ^ var4, 10) - -719891266) * 944246301;
                    var77 = (int)(-361800760082240689L ^ var4 ^ -4814203853199615964L);
                    if (var6 == -151358525) {
                        var77 = (Integer.rotateRight(-1786520198 ^ var4, 5) + 525693185) * -1786520197;
                        if (var2 != Cls_307.id_4456) {
                            var5 = Integer.reverse(Integer.reverse(var4 - -1841688465));
                            var77 = Integer.rotateLeft(-721001559 ^ var4, 13) + -802967374;
                            var77 = (int)(1708216194887379791L ^ var4 ^ 7374788538278707896L);
                            var5 = var4 - 1193183180;
                            var6 -= 2;
                        } else {
                            try {
                                var6 += 2;
                                if ((1769270944646809153L ^ var4 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var5 = var4 - 1968378187 ^ -422896379 ^ -422896379;
                            } catch (NoSuchElementException var12) {
                                var5 = Integer.reverse(Integer.reverse(var4 - 1968378187));
                            }

                            var6 += 4;
                        }
                        continue;
                    }

                    if (var6 == -1267923677) {
                        var77 = (Integer.rotateRight(1415713114 ^ var4, 13) + 1010678049) * 1415713115;
                        if (var3 == Cls_830.id_4451) {
                            var5 = var4 - 941332942;
                            var77 = (Integer.rotateLeft(-1668326379 ^ var4, 6) - -105265722) * -1668326379;
                            var77 = (int)(6790850067425454927L ^ var4 ^ 1810591198662431146L);
                            var5 = var4 - 1968378187 + -1691871910 - -1691871910;
                        } else {
                            var5 = Integer.reverse(Integer.reverse(var4 - -151358525));
                            var6 -= 4;
                        }
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == -1923243724) {
                        int var74 = (Integer.rotateLeft(-1621046384 ^ var4, 6) + 1360414123) * -1621046383;
                        var5 = var4 - -1878572049;
                        var74 = (Integer.rotateRight(1439414450 ^ var4, 13) + 1745419465) * 1439414451;
                        var74 = (int)(6331967684882771980L ^ var4 ^ -6093482640982211986L);
                        var5 = var4 - -1267923677;
                        var6 += 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == -1238646026) {
                        int var73 = Integer.rotateLeft(1267273228 ^ var4, 12) - 704008879;
                        if (!id_4140(this, var1)) {
                            var5 = var4 - 1291878019 + -927276853 - -927276853;
                            var6 += 3;
                        } else {
                            try {
                                var5 = var4 - -1937099384 + 1374431798 - 1374431798;
                            } catch (IllegalArgumentException var11) {
                                var5 = var4 - -1937099384;
                            }
                        }
                        continue;
                    }
                    break;
                case 7:
                    if (var6 == -1527330201) {
                        int var71 = (Integer.rotateRight(1304280946 ^ var4, 12) + 1851248137) * 1304280947;
                        var5 = (int)(var4 - -1409877231 ^ -4488542625199070481L ^ -4488542625199070481L);
                        id_4466.id_3580(52885440, var4);
                        var71 = (int)(-7128760082673009643L ^ var4 ^ -2197138525067110414L);

                        try {
                            var6--;
                            if ((-1149806138701090239L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = var4 - -1267923677 + -2087162552 - -2087162552;
                        } catch (IllegalArgumentException var10) {
                            var5 = var4 - -1267923677 ^ -559588588 ^ -559588588;
                        }

                        var6++;
                        continue;
                    }

                    if (var6 == 1671493319) {
                        int var68 = (Integer.rotateLeft(876710301 ^ var4, 9) - 1481460030) * 876710301;
                        var68 = (int)(-652133952222074033L ^ var4 ^ -5606837387616829385L);
                        var5 = var4 - -628070039 + -955471563 - -955471563;
                        var68 = Integer.rotateRight(-1831117626 ^ var4, 5) - -856827083;
                        var5 = (int)(var4 - -1267923677 ^ -5252197222932729589L ^ -5252197222932729589L);
                        var6 -= 4;
                        continue;
                    }
                    break;
                case 8:
                    if (var6 == -1095951960) {
                        id_4466.id_3580(-2057082592, var4);
                        int var67 = (int)(1969217188519377941L ^ var4 ^ -2575440893766165639L);

                        try {
                            var6 -= 5;
                            if ((-1040790679568983271L ^ var4 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var5 = (int)(var4 - -1267923677 ^ -6180910558030968171L ^ -6180910558030968171L);
                        } catch (IllegalArgumentException var8) {
                            var5 = var4 - -1267923677;
                        }
                        continue;
                    }

                    if (var6 == -1937099384) {
                        int var65 = Integer.rotateLeft(2065707745 ^ var4, 18) + -314324870;
                        var65 = (int)(-5074821360718124209L ^ var4 ^ -4267016498474066188L);
                        id_4493(this, var1);
                        return;
                    }

                    int var64 = Integer.rotateRight(-1226511482 ^ var4, 9) - 706094197;
                    break;
                case 9:
                    if (var6 == 1266018969) {
                        int var62 = (Integer.rotateRight(-1018485774 ^ var4, 11) + -1435043447) * -1018485773;
                        var5 = Integer.reverse(Integer.reverse(var4 - -1539742229));
                        var62 = (Integer.rotateRight(177893046 ^ var4, 4) - 1292961605) * 177893047;

                        try {
                            var6--;
                            var5 = var4 - -1267923677 + 1045303155 - 1045303155;
                        } catch (ArithmeticException var9) {
                            var5 = (int)(var4 - -1267923677 ^ 5174069860963625980L ^ 5174069860963625980L);
                        }
                        continue;
                    }
                    break;
                case 11:
                    if (var6 == 1968378187) {
                        int var61 = Integer.rotateLeft(108496804 ^ var4, 3) - -858321897;
                        this.id_4445(var1);
                        return;
                    }

                    if (var6 == 345885899) {
                        int var59 = Integer.rotateRight(1051726727 ^ var4, 10) - -1682965356;
                        var5 = Integer.reverse(Integer.reverse(var4 - -1267923677));
                        var59 = (Integer.rotateLeft(1683677368 ^ var4, 15) + 727635331) * 1683677369;
                        var6 += 4;
                        continue;
                    }

                    if (var6 == -749215813) {
                        int var56 = (Integer.rotateRight(1568949207 ^ var4, 14) - 1466029636) * 1568949207;
                        var5 = var4 - 114730516 + 1384583722 - 1384583722;
                        var56 = (Integer.rotateLeft(-1780648016 ^ var4, 5) + 707730827) * -1780648015;
                        var5 = var4 - 719667499 + 1280891306 - 1280891306;
                        var56 = (Integer.rotateRight(-1412382345 ^ var4, 8) - -760935260) * -1412382345;
                        var5 = (int)(var4 - -1267923677 ^ 5577621141686941444L ^ 5577621141686941444L);
                        var6 += 5;
                        continue;
                    }
                    break;
                case 12:
                    if (var6 == 1193183180) {
                        id_4466.id_3580(342110016, var4);
                        int var53 = (int)(-8479338043826078699L ^ var4 ^ 5801254413142899063L);
                        if (var1.method_6047().method_31574(class_1802.field_49814)) {
                            var5 = var4 - 1968378187;
                            var53 = Integer.rotateRight(574812238 ^ var4, 7) - 712554669;
                        } else {
                            var5 = var4 - -831125209 + 2114360105 - 2114360105;
                            var53 = Integer.rotateRight(-1806306621 ^ var4, 5) + -87685928;
                            var5 = Integer.reverse(Integer.reverse(var4 - -1238646026));
                            var6 -= 4;
                        }
                        continue;
                    }
                    break;
                case 13:
                    if (var6 == -216156371) {
                        int var50 = (Integer.rotateLeft(-1655075503 ^ var4, 6) + 305511434) * -1655075503;
                        var50 = (int)(6911657000561863503L ^ var4 ^ -4924542044070145529L);
                        var50 = (int)(1448204822303511191L ^ var4 ^ -2285266323979532829L);
                        var5 = var4 - -1267923677;
                        var6 -= 2;
                        continue;
                    }
                    break;
                case 15:
                    if (var6 == 930751183) {
                        int var10000 = Integer.rotateRight(-2063959314 ^ var4, 3) - 515015181;
                        var5 = var4 - -2110634995 + -1536049897 - -1536049897;
                        var10000 = Integer.rotateRight(1291645195 ^ var4, 12) + 1459539856;

                        try {
                            var6 -= 4;
                            var5 = (int)(var4 - -1267923677 ^ -5503399938796185505L ^ -5503399938796185505L);
                        } catch (ArithmeticException var7) {
                            var5 = var4 - -1267923677;
                        }

                        var6 -= 5;
                        continue;
                    }
            }

            int var99 = Integer.rotateLeft(921730340 ^ var4, 9) - -1417886057;
            var5 = (int)(var4 - -1267923677 ^ 2774943056733186790L ^ 2774943056733186790L);
        }
    }

    private boolean id_4452() {
        return mc.field_1690 != null && mc.field_1690.field_1867.method_1434();
    }

    private float id_4441(boolean var1, boolean var2, boolean var3) {
        try {
            int var5 = -169739532;
            var5 = Integer.rotateLeft(var5 * 1397847671, 12) ^ 2077449498;
            var5 = System.identityHashCode(this) ^ var5;
            var5 = (var2 ? 1 : 0) ^ var5;
            int var6 = var5 ^ -1263773918;
            if ((var6 ^ var5) != -1263773918) {
                int var10000 = (1095609814 ^ var5) - -1761176822;
            }

            if ((645 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (var3) {
            return 1.0F;
        }

        float var4 = 1.0F;
        if (var2) {
            var4 = Float.intBitsToFloat(Integer.reverse(391522813) ^ -2132002044)
                + (float)(Math.random() * Double.longBitsToDouble(-4260379908355481660L ^ -324629320527863868L));
        }

        return Math.min(var4, 1.0F);
    }

    private float id_4460() {
        int var1 = id_4466.id_4475(-1123010000);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ -403777626;
        if ((var2 ^ var1) != -403777626) {
            int var10000 = (Integer.rotateRight(1526656406 ^ var1, 14) - 154952805) * 1526656407;
        }

        return 1.0F;
    }

    private float id_4494() {
        int var2 = -1017866706;
        var2 = Integer.rotateLeft(var2 * 160715755, 21) ^ -2129057771;
        int var3 = var2 ^ 921934187;
        if ((var3 ^ var2) != 921934187) {
            int var10000 = (-173600955 ^ var2) + 301954038;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        float var1 = Float.intBitsToFloat(-220480014 ^ -1283736078);
        if (Moondlc.getInstance().getTpsHandler() != null) {
            var1 = Moondlc.getInstance().getTpsHandler().id_4495();
        }

        return Float.isFinite(var1) && var1 > 0.0F ? var1 : Float.intBitsToFloat(68027402 - -1032977398);
    }

    private void id_4459(float var1, float var2, boolean var3, boolean var4) {
        int var10 = 1133690918;
        var10 = Integer.rotateLeft(var10 * -746112085, 8) ^ 342592717;
        var10 = Float.floatToIntBits(var1) ^ var10;
        var10 = Integer.rotateRight((var3 ? 1 : 0) ^ var10, 21);
        int var11 = var10 ^ 590692951;
        if ((var11 ^ var10) != 590692951) {
            int var10000 = (1621590641 ^ var10) - -816844494;
        }

        float var5 = Math.max(1.0F, id_4474(var1, var2));
        float var6 = Math.max(var5, id_4496(var1, var2));
        float var7 = var4 ? var6 : var5 + (float)(Math.random() * (var6 - var5));
        long var8 = (long)(id_4497(Integer.rotateLeft(-945656976 ^ -1757497434, 7)) / var7);
        if (var3) {
            var8 = Math.max(-1560336639256432858L ^ -1560336639276015706L, (long)((float)var8 * this.id_4462()));
        }

        this.id_4431 = id_4498() + var8;
    }

    private boolean id_4450(class_746 var1, Cls_307 var2, boolean var3, boolean var4) {
        int var7 = 953623731;
        var7 = Integer.rotateLeft(var7 * -1328249571, 12) ^ -1229676466;
        var7 = System.identityHashCode(this) ^ var7;
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 20);
        int var8 = var7 ^ 1905265041;
        if ((var8 ^ var7) != 1905265041) {
            int var10000 = (1229401378 ^ var7) - -1488487461;
        }

        if (var2 == Cls_307.id_4456 || var1.method_6047().method_31574(class_1802.field_49814)) {
            return false;
        }

        if (this.id_4499(var1)) {
            return false;
        }

        if (AuraModule.id_4446 && !var1.method_24828()) {
            return true;
        }

        if (!var1.method_24828() && var1.field_6017 > 0.0F) {
            return true;
        }

        if (!var3) {
            return !var1.method_24828() && var1.method_18798().field_1351 < 0.0;
        }

        int var5 = this.id_4467(var1);
        int var6 = var4 ? 1 : 2;
        return var5 >= 0 && var5 <= var6;
    }

    private boolean id_4457(class_746 var1) {
        int var2 = id_4466.id_4475(1724747848);
        int var3 = var2 ^ -1807174538;
        if ((var3 ^ var2) != -1807174538) {
            int var10000 = (Integer.rotateRight(-226155458 ^ var2, 17) - 1652359869) * -226155457;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.method_24828()
                && !var1.method_6101()
                && !var1.method_5799()
                && !var1.method_5771()
                && !var1.method_5765()
                && !var1.method_31549().field_7479;
        }
    }

    private int id_3287(class_746 var1) {
        int var7 = 2038510973;
        var7 = Integer.rotateLeft(var7 * 621536313, 5) ^ -1895676714;
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 ^ 1836668283;
        if ((var8 ^ var7) != 1836668283) {
            int var10000 = (351821830 ^ var7) - -379283488;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        int var2 = -1;
        int var3 = -1;

        for (int var4 = Integer.rotateLeft(-1914315684 ^ -840573858, 2); var4 < (Integer.reverse(1817917948) ^ 1067244050); var4++) {
            class_1799 var5 = var1.method_31548().method_5438(var4);
            if (var5.method_7909() instanceof class_1743) {
                int var6 = this.id_4500(var5);
                if (var6 > var3) {
                    var3 = var6;
                    var2 = var4;
                }
            }
        }

        return var2;
    }

    private int id_4500(class_1799 var1) {
        int var2 = 0;
        int var5 = 0;
        int var3 = 369726681;
        var3 = Integer.rotateLeft(var3 * -1046536899, 21) ^ -1236099480;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 9);
        int var4 = Integer.reverse(Integer.reverse(-12306517 + var3));

        while (true) {
            var5 = var4 - var3;
            if (var5 == -362980886) {
                id_4466.id_3580(1536911136, var3);
                int var10000 = (int)(-4202950707629097963L ^ var3 ^ -4593053526828243319L);
                var4 = (int)(-12306517 + var3 ^ -2866163445107741975L ^ -2866163445107741975L);
            } else if (var5 != 1713184929) {
                if (var5 != 1304529681) {
                    if (var5 != 47203118) {
                        switch (var5) {
                            case -2081396446:
                                int var143 = Integer.rotateLeft(2021647240 ^ var3, 18) + -1680200525;
                                if (!(var1.method_7909() instanceof class_1743)) {
                                    var143 = (int)(-3190384092454737044L ^ var3 ^ 600189212582349475L);
                                    var4 = -496947914 + var3;
                                    var5 -= 4;
                                } else {
                                    var4 = 1050789522 + var3 + 374088021 - 374088021;
                                    var143 = (Integer.rotateRight(1229952447 ^ var3, 12) - -452935332) * 1229952447;
                                }
                                break;
                            case -1943083505:
                                int var142 = Integer.rotateRight(-1669668793 ^ var3, 6) - -146880556;
                                var2 = 4;

                                try {
                                    var5 -= 3;
                                    if ((-5088045586234304257L ^ var3 | 1L) == 0L) {
                                        throw new IllegalStateException();
                                    }

                                    var4 = 77847119 + var3 ^ 1945623199 ^ 1945623199;
                                } catch (IllegalStateException var18) {
                                    var4 = 77847119 + var3 ^ 1502794520 ^ 1502794520;
                                }

                                var5 -= 3;
                                break;
                            case -1267504067:
                                int var141 = Integer.rotateRight(-2007750941 ^ var3, 4) + -2037492552;
                                if (var1.method_31574(class_1802.field_8475)) {
                                    try {
                                        var5 += 2;
                                        var4 = -1943083505 + var3 + -1261633112 - -1261633112;
                                    } catch (NoSuchElementException var15) {
                                        var4 = -1943083505 + var3;
                                    }
                                } else {
                                    var4 = (int)(-121558818 + var3 ^ -1115240904554450674L ^ -1115240904554450674L);
                                    var5 -= 3;
                                }
                                break;
                            case -1033452878:
                                id_4466.id_3580(-1316300704, var3);
                                int var140 = (int)(3440083645896490005L ^ var3 ^ -4701139917885017430L);

                                try {
                                    var4 = -12306517 + var3;
                                } catch (NoSuchElementException var10) {
                                    var4 = -12306517 + var3 ^ 995346803 ^ 995346803;
                                }

                                var5 -= 3;
                                break;
                            case -899978396:
                                int var139 = (Integer.rotateRight(1231240883 ^ var3, 12) + -412993816) * 1231240883;
                                var2 = -1;

                                try {
                                    var5 -= 5;
                                    var4 = 77847119 + var3 + -976619765 - -976619765;
                                } catch (NoSuchElementException var16) {
                                    var4 = 77847119 + var3;
                                }

                                var5 -= 5;
                                break;
                            case -727667469:
                                int var136 = (Integer.rotateRight(-2128930945 ^ var3, 3) - -1499105380) * -2128930945;
                                var4 = -2105347858 + var3 + 786719317 - 786719317;
                                var136 = (Integer.rotateLeft(794555289 ^ var3, 8) + -1065345342) * 794555289;
                                var136 = (int)(-1303407657522762929L ^ var3 ^ 5059938329810204163L);
                                var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                var5 -= 2;
                                break;
                            case -726783025:
                                int var134 = (Integer.rotateRight(-641671534 ^ var3, 14) + 1656263401) * -641671533;
                                var2 = 0;
                                var4 = (int)(970656391 + var3 ^ -4271770514687250315L ^ -4271770514687250315L);
                                var134 = (Integer.rotateLeft(-402032836 ^ var3, 16) - 495128447) * -402032835;
                                var4 = 77847119 + var3 ^ 1741687330 ^ 1741687330;
                                break;
                            case -585678009:
                                int var131 = Integer.rotateLeft(-1185800408 ^ var3, 10) + 1968137491;
                                if (!var1.method_31574(class_1802.field_8825)) {
                                    var4 = (int)(1105510259 + var3 ^ -1285669242321547830L ^ -1285669242321547830L);
                                    var131 = Integer.rotateLeft(-2139649084 ^ var3, 3) - -1831367689;
                                    var5 -= 5;
                                } else {
                                    var4 = 2091784227 + var3 + -1122411887 - -1122411887;
                                    var131 = Integer.rotateRight(-1155091358 ^ var3, 10) + -1374849255;
                                    var4 = (int)(80217429 + var3 ^ 6609658561107067756L ^ 6609658561107067756L);
                                    var5--;
                                }
                                break;
                            case -564489790:
                                int var130 = (Integer.rotateLeft(-1727208644 ^ var3, 6) - -1930615937) * -1727208643;

                                try {
                                    var5 += 5;
                                    if ((5455267522483702601L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = (int)(-12306517 + var3 ^ 2137076814718382540L ^ 2137076814718382540L);
                                } catch (UnsupportedOperationException var9) {
                                    var4 = (int)(-12306517 + var3 ^ 3281823729819538701L ^ 3281823729819538701L);
                                }

                                var5 -= 5;
                                break;
                            case -496947914:
                                int var128 = Integer.rotateRight(-535396437 ^ var3, 15) + 655824112;
                                var2 = -1;
                                var4 = (int)(-1356164570 + var3 ^ 8417592008406602844L ^ 8417592008406602844L);
                                var128 = (Integer.rotateRight(-1767699429 ^ var3, 5) + 1109137024) * -1767699429;
                                var4 = (int)(77847119 + var3 ^ 8973588459571869780L ^ 8973588459571869780L);
                                break;
                            case -451852920:
                                int var127 = Integer.rotateRight(294791914 ^ var3, 5) + 621859217;
                                var2 = -1330058094 - -1330058100;

                                try {
                                    var5 += 3;
                                    if ((-8910158740865122463L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = Integer.reverse(Integer.reverse(77847119 + var3));
                                } catch (UnsupportedOperationException var13) {
                                    var4 = 77847119 + var3;
                                }

                                var5 += 3;
                                break;
                            case -441589824:
                                int var124 = (Integer.rotateLeft(-1820220872 ^ var3, 5) + -519027709) * -1820220871;
                                var4 = 2037221458 + var3;
                                var124 = (Integer.rotateLeft(-341840072 ^ var3, 16) + -1933863165) * -341840071;
                                var124 = (int)(7031916998277152779L ^ var3 ^ 4319343595408682749L);
                                var4 = -12306517 + var3;
                                var5 -= 4;
                                break;
                            case -385373049:
                                int var120 = (Integer.rotateLeft(490344532 ^ var3, 6) - -1905944217) * 490344533;
                                var4 = Integer.reverse(Integer.reverse(-1507004942 + var3));
                                var120 = (Integer.rotateLeft(-1885960911 ^ var3, 4) + 1737998378) * -1885960911;
                                var120 = (int)(5558615171289901903L ^ var3 ^ -6095477947186464871L);
                                var4 = -12306517 + var3;
                                var120 = (Integer.rotateRight(1499258898 ^ var3, 14) + -694369943) * 1499258899;
                                break;
                            case -121558818:
                                int var117 = (Integer.rotateLeft(-2094825479 ^ var3, 3) + -441835934) * -2094825479;
                                var117 = (int)(4724788124500421455L ^ var3 ^ 6843363782248967922L);
                                if (!var1.method_31574(class_1802.field_8062)) {
                                    try {
                                        var5 += 2;
                                        var4 = -585678009 + var3 ^ 505461838 ^ 505461838;
                                    } catch (NoSuchElementException var17) {
                                        var4 = -585678009 + var3;
                                    }

                                    var5 -= 3;
                                } else {
                                    var4 = Integer.reverse(Integer.reverse(-2072977744 + var3));
                                    var117 = (Integer.rotateLeft(1981736764 ^ var3, 17) - 1377542015) * 1981736765;
                                    var4 = 759060736 + var3 + -465388594 - -465388594;
                                    var5 -= 5;
                                }
                                break;
                            case -12306517:
                                int var114 = (Integer.rotateRight(192943763 ^ var3, 4) + 1759533832) * 192943763;
                                if (var1 == null) {
                                    var4 = Integer.reverse(Integer.reverse(-1824506143 + var3));
                                    var114 = Integer.rotateRight(514393294 ^ var3, 6) - -1160432595;
                                    var4 = Integer.reverse(Integer.reverse(-899978396 + var3));
                                } else {
                                    var4 = 1102344529 + var3;
                                    var114 = Integer.rotateLeft(-417504404 ^ var3, 15) - 15509839;
                                    var4 = (int)(-2081396446 + var3 ^ 6905564917014222960L ^ 6905564917014222960L);
                                    var5 -= 2;
                                }
                                break;
                            case 77847119:
                                return var2;
                            case 80217429:
                                int var112 = Integer.rotateLeft(1576130637 ^ var3, 14) - 1688653966;
                                var112 = (int)(-6970597574162715825L ^ var3 ^ 1265655643750568791L);
                                var2 = 2;

                                try {
                                    var5 += 4;
                                    if ((6953928391689029951L ^ var3 | 1L) == 0L) {
                                        throw new IllegalArgumentException();
                                    }

                                    var4 = 77847119 + var3 + 1891960839 - 1891960839;
                                } catch (IllegalArgumentException var14) {
                                    var4 = 77847119 + var3;
                                }
                                break;
                            case 255356810:
                                id_4466.id_3580(-1829920352, var3);
                                int var110 = (int)(926290277399428117L ^ var3 ^ 5567067232519697508L);
                                var4 = Integer.reverse(Integer.reverse(1660559591 + var3));
                                var110 = Integer.rotateLeft(821775432 ^ var3, 9) + -221520909;
                                var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                var5--;
                                break;
                            case 369443645:
                                int var107 = (Integer.rotateRight(1433052979 ^ var3, 13) + 1548213864) * 1433052979;
                                var4 = 797748326 + var3;
                                var107 = (Integer.rotateLeft(-165700835 ^ var3, 17) - -768514114) * -165700835;
                                var107 = (int)(3795748473166687055L ^ var3 ^ -7552392426640784245L);

                                try {
                                    var5 -= 2;
                                    if ((6345843300078463797L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = -12306517 + var3 + 703644328 - 703644328;
                                } catch (UnsupportedOperationException var6) {
                                    var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                }

                                var5 += 5;
                                break;
                            case 501559669:
                                int var105 = Integer.rotateLeft(1454182920 ^ var3, 13) + -2091725261;
                                var105 = (int)(-1663860163742638361L ^ var3 ^ 8254690023252196352L);
                                var4 = (int)(-12306517 + var3 ^ 7025408696100703387L ^ 7025408696100703387L);
                                break;
                            case 759060736:
                                int var103 = (Integer.rotateLeft(-1759294179 ^ var3, 5) - 1369699774) * -1759294179;
                                var103 = (int)(6165959092093643599L ^ var3 ^ 4265052995579348722L);
                                var2 = 3;
                                var4 = (int)(77847119 + var3 ^ -3748844734336941157L ^ -3748844734336941157L);
                                var5++;
                                break;
                            case 840888344:
                                int var102 = (Integer.rotateRight(-921574114 ^ var3, 12) - 1569218013) * -921574113;

                                try {
                                    var5 += 3;
                                    if ((-3705523336418736675L ^ var3 | 1L) == 0L) {
                                        throw new NoSuchElementException();
                                    }

                                    var4 = -12306517 + var3;
                                } catch (NoSuchElementException var11) {
                                    var4 = -12306517 + var3 + -1561314413 - -1561314413;
                                }

                                var5 -= 4;
                                break;
                            case 1050789522:
                                int var100 = Integer.rotateRight(-221313145 ^ var3, 17) - 1802471572;
                                if (var1.method_31574(class_1802.field_22025)) {
                                    var4 = -1615219082 + var3 + 252483775 - 252483775;
                                    var100 = Integer.rotateLeft(-1555364284 ^ var3, 7) - -898408073;
                                    var4 = Integer.reverse(Integer.reverse(-451852920 + var3));
                                    var5 -= 2;
                                } else {
                                    var4 = 2047074371 + var3;
                                    var5 -= 5;
                                }
                                break;
                            case 1105510259:
                                int var98 = (Integer.rotateRight(-1269719201 ^ var3, 9) - -633345092) * -1269719201;
                                if (var1.method_31574(class_1802.field_8406)) {
                                    var4 = (int)(47203118 + var3 ^ 1703281652161605655L ^ 1703281652161605655L);
                                    var98 = (Integer.rotateRight(992334291 ^ var3, 10) + 770836424) * 992334291;
                                    var5 -= 3;
                                } else {
                                    var4 = Integer.reverse(Integer.reverse(-726783025 + var3));
                                    var5 -= 3;
                                }
                                break;
                            case 1323676257:
                                int var95 = (Integer.rotateRight(1988703871 ^ var3, 17) - 1593522332) * 1988703871;
                                var95 = (int)(-4483867931474151138L ^ var3 ^ -3544854227570774435L);
                                var4 = -1164727565 + var3 ^ -540784159 ^ -540784159;
                                var95 = (int)(2021631723000420855L ^ var3 ^ 8349203669145195981L);
                                var4 = (int)(-12306517 + var3 ^ -3264773261550404444L ^ -3264773261550404444L);
                                var5++;
                                break;
                            case 1403740646:
                                int var92 = (Integer.rotateRight(-1454051137 ^ var3, 8) - -2052667812) * -1454051137;
                                var92 = (int)(1817154501500299881L ^ var3 ^ 6176875357203177406L);
                                var4 = (int)(-1018411086 + var3 ^ 222809705312425193L ^ 222809705312425193L);
                                var92 = (int)(8465495309394268147L ^ var3 ^ 807187698510022439L);
                                var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                break;
                            case 1508991527:
                                int var88 = (Integer.rotateRight(1230950802 ^ var3, 12) + -421986327) * 1230950803;
                                var4 = -1489888959 + var3 + -234392330 - -234392330;
                                var88 = (Integer.rotateLeft(1801730641 ^ var3, 16) + 92319498) * 1801730641;
                                var88 = (int)(-6208611844038005937L ^ var3 ^ -3051044599084024196L);
                                var4 = 1755795376 + var3 ^ -336449175 ^ -336449175;
                                var88 = (Integer.rotateRight(131261466 ^ var3, 3) + -152617375) * 131261467;
                                var4 = -12306517 + var3;
                                var5++;
                                break;
                            case 1542236587:
                                int var86 = Integer.rotateLeft(1821006053 ^ var3, 16) - 689857270;
                                var86 = (int)(-5892688704172659889L ^ var3 ^ 1207108848594776480L);
                                var2 = 5;

                                try {
                                    if ((3299933162835946699L ^ var3 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var4 = 77847119 + var3;
                                } catch (UnsupportedOperationException var20) {
                                    var4 = Integer.reverse(Integer.reverse(77847119 + var3));
                                }
                                break;
                            case 1571630216:
                                int var84 = (Integer.rotateLeft(1887232732 ^ var3, 17) - -1552082977) * 1887232733;
                                var4 = Integer.reverse(Integer.reverse(-1851489556 + var3));
                                var84 = Integer.rotateRight(982886383 ^ var3, 10) - 477951276;
                                var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                var5 -= 3;
                                break;
                            case 1959621225:
                                int var81 = (Integer.rotateRight(329334558 ^ var3, 5) - 1692681181) * 329334559;
                                if (!(var1.method_7909() instanceof class_1743)) {
                                    var81 = (int)(-2295903933312811762L ^ var3 ^ 7089277539251285399L);
                                    var4 = -1595060115 + var3 + -2107212000 - -2107212000;
                                    var81 = (int)(-8747641044591074823L ^ var3 ^ -5128885599153643291L);
                                    var4 = Integer.reverse(Integer.reverse(-496947914 + var3));
                                    var5++;
                                } else {
                                    try {
                                        var5 += 5;
                                        var4 = 1050789522 + var3 ^ 978235049 ^ 978235049;
                                    } catch (IllegalArgumentException var19) {
                                        var4 = 1050789522 + var3;
                                    }

                                    var5++;
                                }
                                break;
                            case 2047074371:
                                int var78 = Integer.rotateLeft(-1263281011 ^ var3, 9) - -433761202;
                                var78 = (int)(8503203672360282959L ^ var3 ^ 1734030004997145043L);
                                if (var1.method_31574(class_1802.field_8556)) {
                                    var4 = Integer.reverse(Integer.reverse(1542236587 + var3));
                                    var78 = (Integer.rotateLeft(-1658624232 ^ var3, 6) + 195500835) * -1658624231;
                                    var5 -= 2;
                                } else {
                                    try {
                                        var5 += 3;
                                        if ((2140813290106087723L ^ var3 | 1L) == 0L) {
                                            throw new IllegalStateException();
                                        }

                                        var4 = -1267504067 + var3;
                                    } catch (IllegalStateException var12) {
                                        var4 = -1267504067 + var3;
                                    }

                                    var5--;
                                }
                                break;
                            case 2111479567:
                                int var77 = (Integer.rotateRight(-227395173 ^ var3, 17) + 1613928704) * -227395173;

                                try {
                                    var5--;
                                    if ((-2972179848549041707L ^ var3 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var4 = Integer.reverse(Integer.reverse(-12306517 + var3));
                                } catch (ArithmeticException var8) {
                                    var4 = -12306517 + var3 ^ 438633535 ^ 438633535;
                                }

                                var5 += 2;
                                break;
                            default:
                                int var76 = Integer.rotateLeft(-1098089844 ^ var3, 10) - 392197679;
                                var4 = -12306517 + var3 + 1369425394 - 1369425394;
                        }
                    } else {
                        int var146 = Integer.rotateRight(-91863318 ^ var3, 18) + 1520448913;
                        var2 = 1;
                        var146 = (int)(5037444611909748241L ^ var3 ^ -3517744929025219072L);
                        var4 = Integer.reverse(Integer.reverse(77847119 + var3));
                    }
                } else {
                    int var148 = (Integer.rotateRight(384158802 ^ var3, 5) + -902734551) * 384158803;
                    var4 = -111035684 + var3 + 822447986 - 822447986;
                    var148 = Integer.rotateLeft(456457065 ^ var3, 6) + 1338511602;
                    var148 = (int)(-2772434700666082481L ^ var3 ^ 6329953424728661725L);

                    try {
                        var4 = -12306517 + var3 ^ 1543126007 ^ 1543126007;
                    } catch (IllegalArgumentException var7) {
                        var4 = (int)(-12306517 + var3 ^ -3921457156275722498L ^ -3921457156275722498L);
                    }

                    var5 -= 2;
                }
            } else {
                int var151 = Integer.rotateRight(2043037090 ^ var3, 18) + -1017115175;
                var4 = -12306517 + var3 + -907176672 - -907176672;
                var151 = Integer.rotateRight(-1912139922 ^ var3, 4) - 926449037;
            }
        }
    }

    private int id_1900(class_746 var1) {
        int var7 = id_4466.id_4475(1780001712);
        var7 = Integer.rotateRight(System.identityHashCode(this) ^ var7, 2);
        var7 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var7, 8);
        int var8 = var7 ^ 182696078;
        if ((var8 ^ var7) != 182696078) {
            int var10000 = (Integer.rotateRight(1627067198 ^ var7, 15) - -1027279939) * 1627067199;
        }

        int var2 = -1;
        int var3 = -1;

        for (int var4 = 0; var4 < 727550720 - 727550711; var4++) {
            class_1799 var5 = var1.method_31548().method_5438(var4);
            if (var5.method_7909() instanceof class_1743) {
                int var6 = this.id_4500(var5);
                if (var6 > var3) {
                    var3 = var6;
                    var2 = var4;
                }
            }
        }

        return var2;
    }

    private boolean id_4499(class_746 var1) {
        try {
            int var2 = 1137451292;
            var2 = Integer.rotateLeft(var2 * 691209467, 19) ^ -1807584378;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 19);
            int var3 = var2 ^ 1707390079;
            if ((var3 ^ var2) != 1707390079) {
                int var10000 = (638096739 ^ var2) - 1100586228;
            }

            if ((194 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        return var1.method_6101()
            || var1.method_5799()
            || var1.method_5771()
            || var1.method_5765()
            || var1.method_31549().field_7479
            || var1.method_6128()
            || var1.method_6059(class_1294.field_5919)
            || var1.method_6059(class_1294.field_5902)
            || var1.method_6059(class_1294.field_5906);
    }

    public void id_4501() {
        int var3 = 0;
        int var1 = -886025385;
        var1 = Integer.rotateLeft(var1 * -761646451, 8) ^ -1577199154;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 - 1478872551;

        while (true) {
            switch (var1 - var2) {
                case -2067764903:
                    int var50 = Integer.rotateLeft(2068244781 ^ var1, 18) - -235676754;
                    var50 = (int)(-5047331147662169265L ^ var1 ^ 8309285460958043705L);

                    try {
                        var3 += 5;
                        if ((2764223884181680503L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (int)(var1 - 1478872551 ^ 3456356806280814934L ^ 3456356806280814934L);
                    } catch (IllegalArgumentException var5) {
                        var2 = var1 - 1478872551 ^ 1082425877 ^ 1082425877;
                    }

                    var3 -= 4;
                    break;
                case -1828664118:
                    int var47 = (Integer.rotateRight(-539562598 ^ var1, 14) + 526673121) * -539562597;
                    var2 = var1 - 271691892 ^ 967211675 ^ 967211675;
                    var47 = (Integer.rotateLeft(-393422864 ^ var1, 16) + 762037579) * -393422863;
                    var47 = (int)(-8685104354151176253L ^ var1 ^ 7081566877668909857L);
                    var2 = (int)(var1 - 1478872551 ^ -4838249769218120906L ^ -4838249769218120906L);
                    var3 += 4;
                    break;
                case -1758673665:
                    int var45 = Integer.rotateRight(-706194650 ^ var1, 13) - -343953195;
                    var2 = var1 - 1478872551 + -1991507515 - -1991507515;
                    var45 = (Integer.rotateRight(389119327 ^ var1, 5) - -748958276) * 389119327;
                    var3--;
                    break;
                case -1416541107:
                    int var41 = Integer.rotateLeft(-603069368 ^ var1, 14) + -1442036749;
                    var2 = var1 - 1058203568 ^ -216020451 ^ -216020451;
                    var41 = Integer.rotateLeft(-2099065715 ^ var1, 3) - -573283250;
                    var41 = (int)(4634312525286271823L ^ var1 ^ 4039873014210833777L);
                    var2 = var1 - 1478872551;
                    var41 = (Integer.rotateRight(528881491 ^ var1, 6) + -711298488) * 528881491;
                    var3 += 2;
                    break;
                case -373768139:
                    int var38 = (Integer.rotateLeft(795781565 ^ var1, 8) - -1027330786) * 795781565;
                    var38 = (int)(-1307161544838812849L ^ var1 ^ -977136970679945623L);
                    var2 = var1 - -1824712109;
                    var38 = Integer.rotateRight(-682727929 ^ var1, 13) - 383515156;
                    var2 = var1 - 1478872551 ^ -1878582387 ^ -1878582387;
                    var3 -= 5;
                    break;
                case -51254491:
                    int var36 = (Integer.rotateLeft(312919132 ^ var1, 5) - 1183802975) * 312919133;
                    var2 = (int)(var1 - -2063392473 ^ -5138387574829622639L ^ -5138387574829622639L);
                    var36 = Integer.rotateLeft(961074572 ^ var1, 10) - -198214865;
                    var2 = Integer.reverse(Integer.reverse(var1 - 1478872551));
                    var3 += 5;
                    break;
                case -11086458:
                    int var33 = (Integer.rotateLeft(958145084 ^ var1, 10) - -289028993) * 958145085;
                    var2 = var1 - 677861152;
                    var33 = (Integer.rotateRight(-189460042 ^ var1, 17) - -1505049531) * -189460041;
                    var2 = (int)(var1 - -1088219683 ^ -6403210490309130205L ^ -6403210490309130205L);
                    var33 = Integer.rotateRight(-1330532953 ^ var1, 9) - 1776395892;
                    var2 = var1 - 1478872551 + -1701691971 - -1701691971;
                    break;
                case 510047659:
                    int var31 = (Integer.rotateRight(-1301494665 ^ var1, 9) - -1618384476) * -1301494665;
                    var2 = Integer.reverse(Integer.reverse(var1 - -347663452));
                    var31 = (Integer.rotateRight(-452654530 ^ var1, 15) - -1074144067) * -452654529;

                    try {
                        var3 += 3;
                        var2 = var1 - 1478872551 + 1530940997 - 1530940997;
                    } catch (UnsupportedOperationException var6) {
                        var2 = (int)(var1 - 1478872551 ^ 3659604627503769893L ^ 3659604627503769893L);
                    }

                    var3 += 3;
                    break;
                case 665632363:
                    int var30 = (Integer.rotateRight(-1278888385 ^ var1, 9) - -917589796) * -1278888385;

                    try {
                        var3 += 4;
                        if ((-1608702436426840929L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = var1 - 1478872551 + 1758464975 - 1758464975;
                    } catch (IllegalStateException var4) {
                        var2 = var1 - 1478872551 + -1109939721 - -1109939721;
                    }
                    break;
                case 939102376:
                    int var26 = Integer.rotateRight(-812522206 ^ var1, 12) + 654859865;
                    var2 = var1 - 1163473042 + 1849319125 - 1849319125;
                    var26 = Integer.rotateLeft(428005677 ^ var1, 6) - 456518574;
                    var26 = (int)(-2652489269249774769L ^ var1 ^ 1391756433316912049L);
                    var2 = var1 - -171294288 ^ -1664313082 ^ -1664313082;
                    var26 = (Integer.rotateRight(-628905830 ^ var1, 14) + 2052000225) * -628905829;
                    var2 = Integer.reverse(Integer.reverse(var1 - 1478872551));
                    var3 += 2;
                    break;
                case 1024514715:
                    int var25 = Integer.rotateLeft(-790178836 ^ var1, 13) - 1347504335;
                    Cls_834.id_0022();

                    try {
                        var3 += 2;
                        var2 = var1 - 1570971563 ^ 1761243251 ^ 1761243251;
                    } catch (ArithmeticException var7) {
                        var2 = (int)(var1 - 1570971563 ^ 1620077943862083426L ^ 1620077943862083426L);
                    }

                    var3 += 2;
                    break;
                case 1478872551:
                    int var23 = (Integer.rotateRight(-1025927173 ^ var1, 11) + -1665726816) * -1025927173;
                    if (!Cls_834.id_0021()) {
                        var23 = (int)(7856983232880585253L ^ var1 ^ -4301403099686406206L);
                        var2 = (int)(var1 - 1024514715 ^ 6636765226484578722L ^ 6636765226484578722L);
                        var3 += 2;
                    } else {
                        var2 = Integer.reverse(Integer.reverse(var1 - 1570971563));
                        var3 += 4;
                    }
                    break;
                case 1505196883:
                    int var21 = Integer.rotateLeft(-1814388480 ^ var1, 5) + -338223557;
                    var2 = Integer.reverse(Integer.reverse(var1 - 1478872551));
                    var21 = (Integer.rotateRight(1805539607 ^ var1, 16) - 210397444) * 1805539607;
                    var3 -= 5;
                    break;
                case 1570971563:
                    int var20 = (Integer.rotateLeft(-877541932 ^ var1, 12) - -1360751641) * -877541931;
                    this.id_4429 = 0;
                    this.id_4434 = true;
                    this.id_4431 = 0L;
                    this.Cls_585 = Float.intBitsToFloat(Integer.reverse(-83793137) ^ -811195640);
                    this.id_4430 = false;
                    this.id_4432 = 0L;
                    AuraModule.id_4446 = false;
                    return;
                default:
                    int var10000 = Integer.rotateLeft(-776295639 ^ var1, 13) + 1777883442;
                    var10000 = (int)(1371351670660066127L ^ var1 ^ -623604399931290687L);
                    var2 = Integer.reverse(Integer.reverse(var1 - 1478872551));
            }
        }
    }

    public void id_4502() {
        int var3 = 0;
        int var1 = 1126133572;
        var1 = Integer.rotateLeft(var1 * 885244319, 21) ^ 2147102283;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 18);
        int var2 = Integer.reverse(Integer.reverse(-1306745927 * 22225307 + 695848652 ^ var1));

        while (true) {
            switch (((var2 ^ var1) - 695848652) * -1030726509) {
                case -2028433670:
                    int var45 = Integer.rotateLeft(-1149042111 ^ var1, 10) + -1187322598;
                    var45 = (int)(8732950801692289871L ^ var1 ^ -6518816312159281230L);

                    try {
                        var3 += 4;
                        if ((-7130959013005378867L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + -1976304510 - -1976304510;
                    } catch (UnsupportedOperationException var4) {
                        var2 = -1306745927 * 22225307 + 695848652 ^ var1 ^ 47369213 ^ 47369213;
                    }

                    var3 -= 3;
                    break;
                case -2026153249:
                    int var43 = (Integer.rotateLeft(-1492687308 ^ var1, 7) - 1044578183) * -1492687307;
                    var43 = (int)(589122842472093915L ^ var1 ^ 379984139556863368L);
                    var2 = -1306745927 * 22225307 + 695848652 ^ var1;
                    var3--;
                    break;
                case -1306745927:
                    int var41 = (Integer.rotateRight(666646291 ^ var1, 7) + -735556984) * 666646291;
                    if (Cls_834.id_0021()) {
                        var2 = Integer.reverse(Integer.reverse(2027088505 * 22225307 + 695848652 ^ var1));
                        var41 = (Integer.rotateRight(-1664537730 ^ var1, 6) - 12182397) * -1664537729;
                    } else {
                        var2 = 942606211 * 22225307 + 695848652 ^ var1;
                        var3 -= 4;
                    }
                    break;
                case -245684260:
                    int var39 = (Integer.rotateLeft(1365556500 ^ var1, 13) - -544176985) * 1365556501;
                    var39 = (int)(-1842650604682037932L ^ var1 ^ -3214566028276244214L);
                    var2 = -1306745927 * 22225307 + 695848652 ^ var1 ^ -1476169554 ^ -1476169554;
                    var3 -= 2;
                    break;
                case 313396241:
                    int var36 = (Integer.rotateRight(-1347056582 ^ var1, 8) + 1264163393) * -1347056581;
                    var2 = -1306745927 * 22225307 + 695848652 ^ var1 ^ 837009851 ^ 837009851;
                    var36 = Integer.rotateLeft(1001396865 ^ var1, 10) + 1051776218;
                    var36 = (int)(-503641488096957617L ^ var1 ^ -7779824207823085612L);
                    break;
                case 942606211:
                    int var34 = Integer.rotateRight(317039695 ^ var1, 5) - 1311540428;
                    Cls_834.id_0022();
                    var2 = -765614289 * 22225307 + 695848652 ^ var1;
                    var34 = Integer.rotateRight(2035518050 ^ var1, 18) + -1250205415;
                    var2 = Integer.reverse(Integer.reverse(2027088505 * 22225307 + 695848652 ^ var1));
                    var3 += 3;
                    break;
                case 987683035:
                    int var31 = Integer.rotateLeft(1216625513 ^ var1, 12) + -866070286;
                    var31 = (int)(-8487432259055064241L ^ var1 ^ -2893418612126074436L);
                    var2 = (int)(1690564296 * 22225307 + 695848652 ^ var1 ^ 7828769666182441630L ^ 7828769666182441630L);
                    var31 = (Integer.rotateRight(-1200591970 ^ var1, 10) - 1509599069) * -1200591969;
                    var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + -220825480 - -220825480;
                    var3 += 4;
                    break;
                case 1009217204:
                    int var28 = Integer.rotateLeft(235758949 ^ var1, 4) - -1208162698;
                    var28 = (int)(-3693009589934691505L ^ var1 ^ 7764349906046170286L);
                    var2 = 260246782 * 22225307 + 695848652 ^ var1 ^ -960819486 ^ -960819486;
                    var28 = (Integer.rotateLeft(-1173893776 ^ var1, 10) + -1957724213) * -1173893775;
                    var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + -1083093027 - -1083093027;
                    break;
                case 1278063893:
                    int var23 = Integer.rotateLeft(1856591521 ^ var1, 16) + 1793006778;
                    var23 = (int)(-6044964725247906993L ^ var1 ^ 885101475237787110L);
                    var2 = (int)(1513874021 * 22225307 + 695848652 ^ var1 ^ 7235915411857195551L ^ 7235915411857195551L);
                    var23 = Integer.rotateRight(632204166 ^ var1, 7) - -1803262859;
                    var2 = Integer.reverse(Integer.reverse(-1306745927 * 22225307 + 695848652 ^ var1));
                    var23 = Integer.rotateLeft(-946436055 ^ var1, 11) + 798497842;
                    var23 = (int)(370462937360689999L ^ var1 ^ -5667635982586239079L);
                    var3 -= 2;
                    break;
                case 1420954380:
                    int var21 = (Integer.rotateRight(307643038 ^ var1, 5) - 1020244061) * 307643039;
                    var2 = Integer.reverse(Integer.reverse(-2105070666 * 22225307 + 695848652 ^ var1));
                    var21 = (Integer.rotateRight(-2095081958 ^ var1, 3) + -449786783) * -2095081957;

                    try {
                        var3--;
                        var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + 550177023 - 550177023;
                    } catch (IllegalStateException var5) {
                        var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + -1179767498 - -1179767498;
                    }

                    var3 -= 3;
                    break;
                case 1421720551:
                    int var19 = (Integer.rotateRight(-268398889 ^ var1, 17) - 342813508) * -268398889;
                    var2 = (-1091288801 * 22225307 + 695848652 ^ var1) + -1621819550 - -1621819550;
                    var19 = Integer.rotateRight(1233011975 ^ var1, 12) - -358089964;
                    var2 = Integer.reverse(Integer.reverse(-1306745927 * 22225307 + 695848652 ^ var1));
                    var3 -= 3;
                    break;
                case 1535606508:
                    int var16 = Integer.rotateRight(-297791709 ^ var1, 16) + -568363912;
                    var2 = -138044797 * 22225307 + 695848652 ^ var1 ^ 1995539806 ^ 1995539806;
                    var16 = Integer.rotateLeft(-1841496924 ^ var1, 5) - -1178585321;
                    var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + -478776869 - -478776869;
                    var16 = (Integer.rotateRight(-1627517773 ^ var1, 6) + 1159801064) * -1627517773;
                    var3 += 5;
                    break;
                case 2027088505:
                    int var15 = Integer.rotateLeft(-1905083444 ^ var1, 4) - 1145199855;
                    this.id_4429 = 0;
                    this.id_4434 = true;
                    this.id_4431 = 0L;
                    this.Cls_585 = this.id_4460();
                    this.id_4430 = false;
                    this.id_4432 = 0L;
                    AuraModule.id_4446 = false;
                    return;
                default:
                    int var10000 = (Integer.rotateRight(1709203250 ^ var1, 15) + 1518937673) * 1709203251;
                    var2 = (-1306745927 * 22225307 + 695848652 ^ var1) + 743219911 - 743219911;
            }
        }
    }

    private static class_1792 id_4492(class_1799 var0) {
        int var1 = -766205687;
        var1 = Integer.rotateLeft(var1 * 2115260505, 3) ^ 163108220;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -2041962705;
        if ((var2 ^ var1) != -2041962705) {
            int var10000 = (1411300902 ^ var1) + -1412301744;
        }

        return var0.method_7909();
    }

    private static boolean HitMarkerModule(class_746 var0) {
        int var1 = -1985709319;
        var1 = Integer.rotateLeft(var1 * -1264743623, 10) ^ -154115869;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ -1534375977;
        if ((var2 ^ var1) != -1534375977) {
            int var10000 = (758070574 ^ var1) - -1090778581;
        }

        return var0.method_24828();
    }

    private static int id_4465(int var0, int var1) {
        int var2 = -691510208;
        var2 = Integer.rotateLeft(var2 * 1638582299, 19) ^ -678587238;
        var2 = var1 ^ var2;
        int var3 = var2 ^ 1362707117;
        if ((var3 ^ var2) != 1362707117) {
            int var10000 = (-2014238995 ^ var2) + 236295164;
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static boolean id_4487(class_746 var0) {
        int var1 = id_4466.id_4475(-1390658968);
        int var2 = var1 ^ -1315569487;
        if ((var2 ^ var1) != -1315569487) {
            int var10000 = (Integer.rotateLeft(478821081 ^ var1, 6) + 2031796098) * 478821081;
            var10000 = (int)(-2434031890952033457L ^ var1 ^ -3118598593494642272L);
        }

        return var0.method_24828();
    }

    private static double id_4478(class_746 var0) {
        int var1 = -1736712815;
        var1 = Integer.rotateLeft(var1 * -2046793123, 3) ^ 500324554;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1199574117;
        if ((var2 ^ var1) != -1199574117) {
            int var10000 = (537144842 ^ var1) - -823975314;
        }

        return var0.method_23317();
    }

    private static float id_4464(float var0, float var1, float var2) {
        int var3 = id_4466.id_4475(-1990330118);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 1102538873;
        if ((var4 ^ var3) != 1102538873) {
            int var10000 = Integer.rotateRight(-924151677 ^ var3, 12) + 1489313560;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] o702elfe(String var0) {
        return var0.split("\u0007\u0015", -1);
    }

    private static float id_4496(float var0, float var1) {
        int var2 = 1434728834;
        var2 = Integer.rotateLeft(var2 * 1151142427, 24) ^ -877619274;
        var2 = Float.floatToIntBits(var0) ^ var2;
        int var3 = var2 ^ -2051115232;
        if ((var3 ^ var2) != -2051115232) {
            int var10000 = (-801485150 ^ var2) + -539377413;
        }

        return Math.max(var0, var1);
    }

    private static boolean id_4482(CriticalsModule var0) {
        int var1 = id_4466.id_4475(-1691318675);
        int var2 = var1 ^ 1534275347;
        if ((var2 ^ var1) != 1534275347) {
            int var10000 = (Integer.rotateRight(-1069307522 ^ var1, 11) - 1284449661) * -1069307521;
        }

        return var0.id_0007();
    }

    private static boolean id_4483(CriticalsModule var0) {
        int var1 = -1614494054;
        var1 = Integer.rotateLeft(var1 * 1069796235, 28) ^ -492912371;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 5);
        int var2 = var1 ^ 288320983;
        if ((var2 ^ var1) != 288320983) {
            int var10000 = (-1897157811 ^ var1) - -1815932860;
        }

        return var0.nU();
    }

    private static double id_4476(class_746 var0, class_238 var1) {
        int var2 = id_4466.id_4475(-149487727);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 921269652;
        if ((var3 ^ var2) != 921269652) {
            int var10000 = Integer.rotateLeft(-1040217595 ^ var2, 11) - -2108729898;
            var10000 = (int)(237886178925538127L ^ var2 ^ -5404175404385064117L);
        }

        return id_4449.id_0578(var0, var1);
    }

    private static class_1792 Cls_464(class_1799 var0) {
        int var1 = 1239793536;
        var1 = Integer.rotateLeft(var1 * 848905329, 20) ^ -1240111883;
        int var2 = var1 ^ 1605657970;
        if ((var2 ^ var1) != 1605657970) {
            int var10000 = (374463218 ^ var1) - -1689020265;
        }

        return var0.method_7909();
    }

    private static void id_0372() {
        int var0 = 1924372714;
        var0 = Integer.rotateLeft(var0 * -1474014625, 10) ^ -1109619932;
        int var1 = var0 ^ -1557026855;
        if ((var1 ^ var0) != -1557026855) {
            int var10000 = (-779993293 ^ var0) - -1209725846;
        }

        Cls_834.id_0022();
    }

    private static boolean id_4469(Cls_216 var0, class_1309 var1) {
        int var2 = 72718405;
        var2 = Integer.rotateLeft(var2 * -2002749503, 20) ^ 961285339;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 11);
        int var3 = var2 ^ 182400034;
        if ((var3 ^ var2) != 182400034) {
            int var10000 = (243969127 ^ var2) + 691262068;
        }

        return var0.id_4490(var1);
    }

    private static CriticalsModule id_4481() {
        int var0 = id_4466.id_4475(-854164027);
        int var1 = var0 ^ 1362495882;
        if ((var1 ^ var0) != 1362495882) {
            int var10000 = Integer.rotateRight(-1675594673 ^ var0, 6) - -330582836;
        }

        return CriticalsModule.nfI();
    }

    private static long id_4442() {
        int var0 = 2125528723;
        var0 = Integer.rotateLeft(var0 * 1818838011, 26) ^ -1136194815;
        int var1 = var0 ^ 1730184133;
        if ((var1 ^ var0) != 1730184133) {
            int var10000 = (428899670 ^ var0) + -216452202;
        }

        return System.nanoTime();
    }

    private static float id_4497(int var0) {
        int var1 = 593223062;
        var1 = Integer.rotateLeft(var1 * -621791961, 15) ^ -386245551;
        var1 = Integer.rotateRight(var0 ^ var1, 13);
        int var2 = var1 ^ 1116064133;
        if ((var2 ^ var1) != 1116064133) {
            int var10000 = (1641944083 ^ var1) - -1912226964;
        }

        return Float.intBitsToFloat(var0);
    }

    private static boolean id_4440(class_746 var0) {
        int var1 = -1494518448;
        var1 = Integer.rotateLeft(var1 * 25681803, 10) ^ -580539032;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 10);
        int var2 = var1 ^ 819269099;
        if ((var2 ^ var1) != 819269099) {
            int var10000 = (-1774290757 ^ var1) + -541258939;
        }

        return id_4449.id_4468(var0);
    }

    private static class_1799 id_4491(class_1657 var0) {
        int var1 = -2079944553;
        var1 = Integer.rotateLeft(var1 * -1686482333, 10) ^ 778967398;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 11);
        int var2 = var1 ^ -1503777332;
        if ((var2 ^ var1) != -1503777332) {
            int var10000 = (576240987 ^ var1) + 1671354645;
        }

        return var0.method_6047();
    }

    public float id_4503() {
        int var1 = -2088871830;
        var1 = Integer.rotateLeft(var1 * -613156955, 14) ^ -283525709;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 254146628;
        if ((var2 ^ var1) != 254146628) {
            int var10000 = (-1940152274 ^ var1) + -538374602;
        }

        return this.Cls_585;
    }

    private static void id_3002(class_636 var0, class_1657 var1, class_1297 var2) {
        int var3 = id_4466.id_4475(1034221584);
        int var4 = var3 ^ -1231737909;
        if ((var4 ^ var3) != -1231737909) {
            int var10000 = (Integer.rotateRight(-1959668773 ^ var3, 4) + -546945344) * -1959668773;
        }

        var0.method_2918(var1, var2);
    }

    private static void id_4493(Cls_216 var0, class_746 var1) {
        int var2 = -1922478812;
        var2 = Integer.rotateLeft(var2 * 1377045065, 24) ^ 370549076;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1227203973;
        if ((var3 ^ var2) != 1227203973) {
            int var10000 = (-1001592671 ^ var2) - -1290004310;
        }

        var0.id_4480(var1);
    }

    private static float id_4463(Cls_216 var0) {
        int var1 = -817924144;
        var1 = Integer.rotateLeft(var1 * -1047182039, 24) ^ -1855289577;
        int var2 = var1 ^ 482778137;
        if ((var2 ^ var1) != 482778137) {
            int var10000 = (-738595895 ^ var1) + 186706201;
        }

        return var0.id_4494();
    }

    private static int id_4470(Cls_216 var0, class_746 var1) {
        int var2 = -1164414986;
        var2 = Integer.rotateLeft(var2 * -720409561, 24) ^ -587300834;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ 227158806;
        if ((var3 ^ var2) != 227158806) {
            int var10000 = (-1223539488 ^ var2) + 626155444;
        }

        return var0.id_1900(var1);
    }

    private static boolean id_4488(class_304 var0) {
        int var1 = 474664529;
        var1 = Integer.rotateLeft(var1 * 520257207, 21) ^ -1311164495;
        int var2 = var1 ^ 578090348;
        if ((var2 ^ var1) != 578090348) {
            int var10000 = (1044265789 ^ var1) + 33964558;
        }

        return var0.method_1434();
    }

    public int id_2379() {
        int var1 = -1170826917;
        var1 = Integer.rotateLeft(var1 * 327381881, 3) ^ 1315260860;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -952361822;
        if ((var2 ^ var1) != -952361822) {
            int var10000 = (2097841657 ^ var1) + -1506706870;
        }

        return this.id_4429;
    }

    private static class_1661 id_4473(class_746 var0) {
        int var1 = 1321385898;
        var1 = Integer.rotateLeft(var1 * 282311207, 3) ^ -1377823170;
        int var2 = var1 ^ -807762288;
        if ((var2 ^ var1) != -807762288) {
            int var10000 = (-2129118918 ^ var1) + 1888756603;
        }

        return var0.method_31548();
    }

    private static float id_4477(class_1309 var0) {
        int var1 = 821749459;
        var1 = Integer.rotateLeft(var1 * -771823697, 19) ^ -1012920031;
        int var2 = var1 ^ -2065002229;
        if ((var2 ^ var1) != -2065002229) {
            int var10000 = (-1273989160 ^ var1) + -1414602539;
        }

        return var0.method_5871();
    }

    private static long id_4498() {
        int var0 = -2102965213;
        var0 = Integer.rotateLeft(var0 * 1261142267, 3) ^ 1444914791;
        int var1 = var0 ^ 1459167110;
        if ((var1 ^ var0) != 1459167110) {
            int var10000 = (-732015707 ^ var0) + -1275698436;
        }

        return System.nanoTime();
    }
}
