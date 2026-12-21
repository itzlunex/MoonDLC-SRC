package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SplittableRandom;
import net.minecraft.class_3532;

public final class Cls_638 {
    private static final Cls_147 id_9632 = Cls_147.defaultConfig();
    private static final Cls_147 id_9633 = Cls_147.defaultConfig();
    private static final Cls_147 id_9634 = Cls_147.defaultConfig();
    private final SplittableRandom id_6454 = new SplittableRandom();
    private final Cls_147 id_0564;
    private final Cls_460 id_9635;
    private final Cls_460 id_1794;
    private float id_9636;
    private boolean id_7379;
    private float id_9637;
    private float id_8333;
    private static final int id_9638 = -443816348;
    private static final int id_9639 = 731400844;
    private static final int id_3126 = -1901359261;
    private static final int id_9640 = -1002593684;
    private static final int opd89dga = 1917304559;
    private static final int lyibzju9mmeq5 = -139207691;

    public Cls_638(Cls_440 var1) {
        this.id_0564 = id_9641(Objects.requireNonNull(var1, "profile"));
        this.id_9635 = new Cls_460(this.id_0564.noiseSources());
        this.id_1794 = new Cls_460(this.id_0564.noiseSources());
        this.id_0426();
    }



    public float Cls_461(float var1) {
        float var2 = 0.0F;
        int var5 = 0;
        int var3 = 1789627932;
        var3 = Integer.rotateLeft(var3 * 1164555403, 20) ^ 481466676;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = (int)(Integer.rotateLeft(var3 ^ -1632323389, 6) ^ 142883210490671882L ^ 142883210490671882L);

        while (true) {
            var5 = Integer.rotateRight(var4, 6) ^ var3;
            switch (var5 & 7) {
                case 0:
                    if (var5 == 1779834896) {
                        int var54 = (Integer.rotateRight(1705083507 ^ var3, 15) + 1391225640) * 1705083507;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1632323389, 6)));
                        var54 = Integer.rotateRight(1035559883 ^ var3, 10) + 2110829776;
                        continue;
                    }

                    if (var5 == -1754738088) {
                        int var53 = Integer.rotateLeft(1745995492 ^ var3, 16) - -1635470121;

                        try {
                            var5 += 3;
                            if ((1205795358740432717L ^ var3 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6) ^ -402447 ^ -402447;
                        } catch (ArithmeticException var7) {
                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
                        }
                        continue;
                    }
                    break;
                case 2:
                    if (var5 == -325691806) {
                        int var49 = Integer.rotateLeft(592646792 ^ var3, 7) + 1265425843;
                        var4 = Integer.rotateLeft(var3 ^ 155961616, 6) + -1457560319 - -1457560319;
                        var49 = Integer.rotateRight(358760839 ^ var3, 5) - -1690071404;
                        var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
                        var49 = (Integer.rotateRight(-77700870 ^ var3, 18) + 1959484801) * -77700869;
                        var5 -= 2;
                        continue;
                    }

                    if (var5 == -2076575230) {
                        int var48 = Integer.rotateRight(1681991206 ^ var3, 15) - 675364309;

                        try {
                            if ((7602502423383651133L ^ var3 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
                        } catch (UnsupportedOperationException var9) {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1632323389, 6)));
                        }

                        var5 += 2;
                        continue;
                    }
                    break;
                case 3:
                    if (var5 == -1632323389) {
                        int var47 = Integer.rotateLeft(2010762248 ^ var3, 17) + -2017635277;
                        if (!Cls_834.id_0021()) {
                            try {
                                var5 -= 5;
                                var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 96676750, 6)));
                            } catch (NoSuchElementException var12) {
                                var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ 96676750, 6)));
                            }

                            var5 += 2;
                        } else {
                            try {
                                var5 -= 3;
                                var4 = Integer.rotateLeft(var3 ^ 1344387357, 6) + 496317813 - 496317813;
                            } catch (IllegalStateException var11) {
                                var4 = Integer.rotateLeft(var3 ^ 1344387357, 6) + -1904984280 - -1904984280;
                            }

                            var5 -= 3;
                        }
                        continue;
                    }

                    if (var5 == 1081765307) {
                        return var2;
                    }
                    break;
                case 4:
                    if (var5 == 1525603948) {
                        int var46 = (Integer.rotateRight(-1551827430 ^ var3, 7) + -788765599) * -1551827429;

                        try {
                            if ((-5571850581978304479L ^ var3 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6) + -988379620 - -988379620;
                        } catch (IllegalArgumentException var8) {
                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
                        }
                        continue;
                    }

                    if (var5 == -375782420) {
                        int var44 = (Integer.rotateLeft(1200438169 ^ var3, 11) + -1367877950) * 1200438169;
                        var44 = (int)(-8845186610856924337L ^ var3 ^ -3010512202437711954L);

                        try {
                            if ((-6407299316052716907L ^ var3 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var4 = (int)(Integer.rotateLeft(var3 ^ -1632323389, 6) ^ 6453880655680287468L ^ 6453880655680287468L);
                        } catch (NoSuchElementException var10) {
                            var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1632323389, 6)));
                        }
                        continue;
                    }

                    int var43 = (Integer.rotateRight(-1165603553 ^ var3, 10) - -1700727300) * -1165603553;
                    break;
                case 5:
                    if (var5 == 1344387357) {
                        int var41 = (Integer.rotateRight(426198270 ^ var3, 6) - 400488957) * 426198271;
                        var2 = var1 * this.id_0564.wristPitchCoupling() * class_3532.method_15374(this.id_9636);
                        var41 = (int)(346418327004116414L ^ var3 ^ -8199694601945373620L);
                        var4 = (int)(Integer.rotateLeft(var3 ^ 1081765307, 6) ^ -3221323850808169652L ^ -3221323850808169652L);
                        continue;
                    }

                    if (var5 == -1625069203) {
                        int var39 = Integer.rotateLeft(-1425596152 ^ var3, 8) + -1170563277;
                        var4 = Integer.rotateLeft(var3 ^ -1382575029, 6);
                        var39 = (Integer.rotateRight(81040731 ^ var3, 3) + -1709460160) * 81040731;
                        var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
                        continue;
                    }

                    int var34 = (Integer.rotateLeft(1648333913 ^ var3, 15) + -368011774) * 1648333913;
                    var34 = (int)(-6877776854085473457L ^ var3 ^ -8522918146339181365L);
                    if (var5 == -1067857883) {
                        var34 = (Integer.rotateRight(617232894 ^ var3, 7) - 2027595005) * 617232895;
                        var4 = Integer.rotateLeft(var3 ^ -59281024, 6);
                        var34 = (Integer.rotateRight(-628198894 ^ var3, 14) + 2073915241) * -628198893;
                        var4 = Integer.rotateLeft(var3 ^ 1973822909, 6);
                        var34 = Integer.rotateLeft(-1087044632 ^ var3, 10) + 734599251;
                        var4 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var3 ^ -1632323389, 6)));
                        var5 += 5;
                        continue;
                    }
                    break;
                case 6:
                    if (var5 == 1936109158) {
                        int var30 = (Integer.rotateLeft(-1770095243 ^ var3, 5) - 1034866790) * -1770095243;
                        var30 = (int)(6110491101294291791L ^ var3 ^ 6620435600694117448L);
                        var30 = (int)(1490006915586106427L ^ var3 ^ -2325365427861879670L);
                        var4 = Integer.rotateLeft(var3 ^ -581118997, 6) ^ 1106644829 ^ 1106644829;
                        var30 = (int)(-6357189773103394908L ^ var3 ^ -8189140158639054244L);
                        var4 = Integer.rotateLeft(var3 ^ -1632323389, 6) ^ -2021291245 ^ -2021291245;
                        var5 -= 4;
                        continue;
                    }

                    if (var5 == 96676750) {
                        int var29 = Integer.rotateRight(-343249757 ^ var3, 16) + -1977563400;
                        Cls_834.id_0022();
                        var4 = Integer.rotateLeft(var3 ^ 1344387357, 6) ^ 2105615893 ^ 2105615893;
                        continue;
                    }
                    break;
                case 7:
                    if (var5 == -1938936881) {
                        int var10000 = (Integer.rotateRight(-1479876333 ^ var3, 7) + 1441718408) * -1479876333;

                        try {
                            var5 -= 5;
                            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6) + 294172569 - 294172569;
                        } catch (IllegalArgumentException var6) {
                            var4 = (int)(Integer.rotateLeft(var3 ^ -1632323389, 6) ^ -4396700751867274444L ^ -4396700751867274444L);
                        }

                        var5++;
                        continue;
                    }
            }

            int var52 = (Integer.rotateRight(80900343 ^ var3, 3) - -1713812188) * 80900343;
            var4 = Integer.rotateLeft(var3 ^ -1632323389, 6);
        }
    }

    private static float id_2111(Cls_638 var0, float var1, float var2) {
        int var3 = 153485337;
        var3 = Integer.rotateLeft(var3 * -1693078887, 17) ^ 1493929307;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 23);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 2052644053;
        if ((var4 ^ var3) != 2052644053) {
            int var10000 = (1937693900 ^ var3) - -1264800809;
        }

        return var0.id_9642(var1, var2);
    }

    private static String[] id_5398(String var0) {
        int var1 = -1630166700;
        var1 = Integer.rotateLeft(var1 * 1662382025, 17) ^ 1247067643;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -1934264862;
        if ((var2 ^ var1) != -1934264862) {
            int var10000 = (308335798 ^ var1) - -883943200;
        }

        return var0.split("\b\u001e", -1);
    }

    public float id_0412(Cls_325 var1) {
        try {
            int var8 = 561188632;
            var8 = Integer.rotateLeft(var8 * 353713325, 25) ^ 2143192065;
            var8 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var8, 8);
            int var9 = var8 ^ 821431993;
            if ((var9 ^ var8) != 821431993) {
                int var10000 = (293929377 ^ var8) + 2108758020;
            }

            if ((977 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var10) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        Cls_460 var2 = this.id_9643(var1);
        id_5792(this, var2);
        if (this.id_6454.nextDouble() < this.id_0564.additionalNoiseRefreshChance()) {
            this.id_6232(var2);
        }

        float var3 = 0.0F;

        for (float var7 : var2.id_7901) {
            var3 += var7;
        }

        return id_9644(var3 / var2.id_7901.length, Float.intBitsToFloat(-179122401 + -903008031), 1.0F);
    }

    public float id_0411(float var1, boolean var2) {
        if (!var2 && Float.isFinite(var1)) {
            if (var1 > this.id_0564.subMovementThreshold() && !this.id_7379 && this.id_6454.nextDouble() < this.id_0564.subMovementProbability()) {
                this.id_7379 = true;
                this.id_9637 = 0.0F;
                this.id_8333 = this.id_0564.ballisticMinimum() + (float)this.id_6454.nextDouble() * this.id_0564.ballisticRange();
            }

            if (!this.id_7379) {
                return 1.0F;
            }

            this.id_9637 = this.id_9637 + this.id_0564.subMovementProgressPerTick();
            if (this.id_9637 < 1.0F) {
                return this.id_8333;
            }

            if (this.id_9637 < 1.75F) {
                return this.id_0564.correctionMinimum() + (float)this.id_6454.nextDouble() * this.id_0564.correctionRange();
            }

            this.Cls_058();
            return 1.0F;
        } else {
            this.Cls_058();
            return 1.0F;
        }
    }

    public float id_0415(Cls_325 var1, boolean var2) {
        int var6 = 1745971982;
        var6 = Integer.rotateLeft(var6 * -1136459063, 28) ^ -1467942517;
        var6 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var6;
        var6 = (var2 ? 1 : 0) ^ var6;
        int var7 = var6 ^ 1481322113;
        if ((var7 ^ var6) != 1481322113) {
            int var10000 = (811222415 ^ var6) + 2006919543;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Cls_460 var3 = this.id_9643(var1);
        if (var3.AntiBotModule <= 0) {
            float var4 = var1 == Cls_325.id_0414 ? Float.intBitsToFloat(-1535080506 - 1696882384) : 1.0F;
            float var5 = 1.0F + (id_8554(this, this.id_0564.minimumGain(), this.id_0564.maximumGain()) - 1.0F) * var4;
            var3.id_0646 = var5;
            var3.AntiBotModule = this.id_6454.nextInt(this.id_0564.minimumGainDuration(), id_9645(this.id_0564) + 1);
        }

        var3.AntiBotModule--;
        float var8 = this.id_0564.gainAdjustmentPerTick();
        var3.id_7902 = var3.id_7902 + class_3532.method_15363(var3.id_0646 - var3.id_7902, -var8, var8);
        if (!var2) {
            return var3.id_7902;
        }

        float var9 = (var3.id_7902 - 1.0F) * this.id_0564.precisionGainCompression();
        return 1.0F + id_9646(var9, -id_9647(this.id_0564), id_9648(this.id_0564));
    }

    private void id_9649(Cls_460 var1, float var2) {
        int var3 = 0;
        int var6 = 0;
        int var4 = -1424775551;
        var4 = Integer.rotateLeft(var4 * 591159909, 28) ^ 1337993205;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 4);
        var4 = Float.floatToIntBits(var2) ^ var4;
        int var5 = (int)(-372527035 + var4 ^ -9070503061653184346L ^ -9070503061653184346L);

        while (true) {
            var6 = var5 - var4;
            if (var6 == 1372359927) {
                int var10000 = Integer.rotateLeft(1932968033 ^ var4, 17) + -134288646;
                var10000 = (int)(-5655273889986188465L ^ var4 ^ 2434339747053227737L);
                var5 = (int)(-503215650 + var4 ^ -8605971273185150159L ^ -8605971273185150159L);
                var10000 = (Integer.rotateLeft(-1705961999 ^ var4, 6) + -1271969942) * -1705961999;
                var10000 = (int)(6405169580566965071L ^ var4 ^ -8437349753419129834L);
                var10000 = (int)(771049479131440548L ^ var4 ^ 6892138493912266935L);
                var5 = (int)(757019057 + var4 ^ -6656014157116918194L ^ -6656014157116918194L);
                var10000 = (int)(-1301865265070405281L ^ var4 ^ 5588976680608232972L);
                var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                var6 += 3;
            } else if (var6 != -2108097428) {
                if (var6 != -349510649) {
                    if (var6 != 2119852808) {
                        if (var6 != -372527035) {
                            if (var6 != 204318764) {
                                if (var6 != -1255430345) {
                                    if (var6 != 1614810553) {
                                        if (var6 != -318896688) {
                                            if (var6 != -536677147) {
                                                if (var6 != -332988508) {
                                                    if (var6 != -2070056280) {
                                                        if (var6 != -1224258100) {
                                                            if (var6 != 620780986) {
                                                                int var60 = Integer.rotateRight(-516811549 ^ var4, 15) + 1231955640;
                                                                if (var6 != -134489835) {
                                                                    if (var6 != 761071254) {
                                                                        if (var6 == -453819395) {
                                                                            var60 = Integer.rotateRight(-1212437501 ^ var4, 9) + 1142387608;
                                                                            var1.id_7902 = 1.0F;
                                                                            var1.id_0646 = 1.0F
                                                                                + (id_2111(this, this.id_0564.minimumGain(), this.id_0564.maximumGain()) - 1.0F) * var2;
                                                                            var1.AntiBotModule = this.id_6454
                                                                                .nextInt(this.id_0564.minimumGainDuration(), this.id_0564.maximumGainDuration() + 1);
                                                                            return;
                                                                        }

                                                                        if (var6 != 1512573574) {
                                                                            if (var6 != -625975903) {
                                                                                if (var6 != 1556181144) {
                                                                                    var60 = Integer.rotateRight(-335065049 ^ var4, 16) - -1723837452;
                                                                                    var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                                                                                } else {
                                                                                    var60 = Integer.rotateLeft(1891729196 ^ var4, 17) - -1412692593;

                                                                                    try {
                                                                                        var6--;
                                                                                        if ((3185778704699640109L ^ var4 | 1L) == 0L) {
                                                                                            throw new ArithmeticException();
                                                                                        }

                                                                                        var5 = -372527035 + var4;
                                                                                    } catch (ArithmeticException var9) {
                                                                                        var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var60 = Integer.rotateLeft(-455106483 ^ var4, 15) - -1150154610;
                                                                                var60 = (int)(2768885220770114383L ^ var4 ^ -2193108870069886709L);
                                                                                var1.id_7901[var3] = this.id_3853();
                                                                                var3++;

                                                                                try {
                                                                                    var6 -= 3;
                                                                                    var5 = (int)(
                                                                                        1614810553 + var4 ^ -481103243745020157L ^ -481103243745020157L
                                                                                    );
                                                                                } catch (NoSuchElementException var17) {
                                                                                    var5 = Integer.reverse(Integer.reverse(1614810553 + var4));
                                                                                }
                                                                            }
                                                                        } else {
                                                                            var60 = Integer.rotateRight(147265159 ^ var4, 4) - 343497108;
                                                                            var5 = 1227481680 + var4 + -898236437 - -898236437;
                                                                            var60 = (Integer.rotateLeft(-1372036455 ^ var4, 8) + 489787330) * -1372036455;
                                                                            var60 = (int)(7821288708297255759L ^ var4 ^ 7221666150948107460L);
                                                                            var60 = (int)(-43995970840293424L ^ var4 ^ -7008909731544280298L);
                                                                            var5 = (int)(856255216 + var4 ^ -7703099789291956029L ^ -7703099789291956029L);
                                                                            var60 = (int)(-3063941034036828453L ^ var4 ^ -7005043245989230812L);
                                                                            var5 = -372527035 + var4 ^ 885022634 ^ 885022634;
                                                                        }
                                                                    } else {
                                                                        var60 = Integer.rotateRight(-1575313465 ^ var4, 7) - -1516832684;
                                                                        var60 = (int)(-7466534723229484102L ^ var4 ^ -1655704940303966958L);
                                                                        var5 = Integer.reverse(Integer.reverse(-857215189 + var4));
                                                                        var60 = (int)(3240371610480633874L ^ var4 ^ -4255988126309944287L);
                                                                        var5 = -372527035 + var4 ^ 1884380658 ^ 1884380658;
                                                                        var6 += 3;
                                                                    }
                                                                } else {
                                                                    var60 = (Integer.rotateRight(680620603 ^ var4, 8) + -302353312) * 680620603;
                                                                    var5 = -837868498 + var4 ^ -1112129810 ^ -1112129810;
                                                                    var60 = (Integer.rotateLeft(510084945 ^ var4, 6) + -1293991414) * 510084945;
                                                                    var60 = (int)(-2533862564592030897L ^ var4 ^ 3434138864329430138L);
                                                                    var5 = -372527035 + var4 ^ 631121429 ^ 631121429;
                                                                    var6 += 3;
                                                                }
                                                            } else {
                                                                int var77 = Integer.rotateRight(-607849205 ^ var4, 14) + -1590211696;
                                                                var5 = Integer.reverse(Integer.reverse(1097695007 + var4));
                                                                var77 = (Integer.rotateLeft(1093824057 ^ var4, 11) + -377948126) * 1093824057;
                                                                var77 = (int)(-8970959333641360561L ^ var4 ^ 9041120400405736144L);
                                                                var5 = -337616112 + var4 + -1700377858 - -1700377858;
                                                                var77 = Integer.rotateRight(1661432451 ^ var4, 15) + 38042904;
                                                                var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                                                                var6++;
                                                            }
                                                        } else {
                                                            int var81 = (Integer.rotateRight(1625470130 ^ var4, 15) + -1076789047) * 1625470131;
                                                            var5 = -416091873 + var4 + 786205681 - 786205681;
                                                            var81 = Integer.rotateRight(364574311 ^ var4, 5) - -1509853772;
                                                            var5 = 976743871 + var4 + -1028906535 - -1028906535;
                                                            var81 = (Integer.rotateRight(-326491170 ^ var4, 16) - -1458047203) * -326491169;
                                                            var5 = -372527035 + var4 + -1927177170 - -1927177170;
                                                            var6--;
                                                        }
                                                    } else {
                                                        int var84 = Integer.rotateRight(1385431627 ^ var4, 13) + 71951952;
                                                        var5 = (int)(-354918155 + var4 ^ -5026162757733786502L ^ -5026162757733786502L);
                                                        var84 = (Integer.rotateRight(749496503 ^ var4, 8) - 1832799588) * 749496503;
                                                        var5 = -372527035 + var4 ^ -388472727 ^ -388472727;
                                                        var84 = (Integer.rotateRight(1272143447 ^ var4, 12) - 854985668) * 1272143447;
                                                    }
                                                } else {
                                                    int var87 = Integer.rotateRight(286976134 ^ var4, 5) - 379570037;
                                                    var5 = -372527035 + var4 ^ -65348133 ^ -65348133;
                                                }
                                            } else {
                                                int var88 = Integer.rotateLeft(-1910479999 ^ var4, 4) + 977906650;
                                                var88 = (int)(5517698701488089935L ^ var4 ^ 7352270540141835508L);

                                                try {
                                                    var6 += 3;
                                                    if ((7027637988139617737L ^ var4 | 1L) == 0L) {
                                                        throw new NoSuchElementException();
                                                    }

                                                    var5 = -372527035 + var4;
                                                } catch (NoSuchElementException var11) {
                                                    var5 = -372527035 + var4;
                                                }
                                            }
                                        } else {
                                            int var90 = (Integer.rotateRight(144199127 ^ var4, 4) - 248450116) * 144199127;
                                            var5 = -345295039 + var4;
                                            var90 = (Integer.rotateLeft(915814417 ^ var4, 9) + -1601279670) * 915814417;
                                            var90 = (int)(-854392912902558897L ^ var4 ^ -3375303772254747240L);

                                            try {
                                                var6 -= 4;
                                                if ((8797867554503209159L ^ var4 | 1L) == 0L) {
                                                    throw new NoSuchElementException();
                                                }

                                                var5 = -372527035 + var4 ^ 901360848 ^ 901360848;
                                            } catch (NoSuchElementException var10) {
                                                var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                                            }

                                            var6 += 5;
                                        }
                                    } else {
                                        int var93 = Integer.rotateLeft(1650759301 ^ var4, 15) - -292824746;
                                        var93 = (int)(-6857231019031598257L ^ var4 ^ -8358536759940158339L);
                                        if (var3 >= var1.id_7901.length) {
                                            try {
                                                var6 += 2;
                                                if ((3367280019764471799L ^ var4 | 1L) == 0L) {
                                                    throw new NoSuchElementException();
                                                }

                                                var5 = (int)(-453819395 + var4 ^ 1457847019544427742L ^ 1457847019544427742L);
                                            } catch (NoSuchElementException var12) {
                                                var5 = -453819395 + var4 ^ 1384275949 ^ 1384275949;
                                            }

                                            var6 += 3;
                                        } else {
                                            var5 = 1196714436 + var4;
                                            var93 = (Integer.rotateLeft(-1711439116 ^ var4, 6) - -1441760569) * -1711439115;
                                            var5 = -1255430345 + var4;
                                            var6 -= 2;
                                        }
                                    }
                                } else {
                                    int var96 = Integer.rotateRight(1254288331 ^ var4, 12) + 301477072;
                                    var1.id_7901[var3] = this.id_3853();
                                    var3++;

                                    try {
                                        var6++;
                                        if ((2037934102764009181L ^ var4 | 1L) == 0L) {
                                            throw new UnsupportedOperationException();
                                        }

                                        var5 = 1614810553 + var4;
                                    } catch (UnsupportedOperationException var16) {
                                        var5 = Integer.reverse(Integer.reverse(1614810553 + var4));
                                    }

                                    var6 += 3;
                                }
                            } else {
                                int var97 = (Integer.rotateRight(1896730547 ^ var4, 17) + -1257650712) * 1896730547;
                                Cls_834.id_0022();
                                var5 = Integer.reverse(Integer.reverse(1290913592 + var4));
                                var97 = Integer.rotateLeft(153413317 ^ var4, 4) - 534090006;
                                var97 = (int)(-3776751006846227633L ^ var4 ^ 7818393101574617853L);
                                var5 = -2108097428 + var4 ^ 1522388582 ^ 1522388582;
                                var6 -= 3;
                            }
                        } else {
                            int var100 = (Integer.rotateLeft(2064483513 ^ var4, 18) + -352276062) * 2064483513;
                            var100 = (int)(-5062280709048833201L ^ var4 ^ -6307147129672900945L);
                            if (!Cls_834.id_0021()) {
                                try {
                                    var6 += 3;
                                    if ((8188813031084156737L ^ var4 | 1L) == 0L) {
                                        throw new ArithmeticException();
                                    }

                                    var5 = 204318764 + var4 ^ 1593249621 ^ 1593249621;
                                } catch (ArithmeticException var15) {
                                    var5 = Integer.reverse(Integer.reverse(204318764 + var4));
                                }

                                var6 -= 2;
                            } else {
                                try {
                                    var6--;
                                    if ((-6648089355316288103L ^ var4 | 1L) == 0L) {
                                        throw new UnsupportedOperationException();
                                    }

                                    var5 = (int)(-2108097428 + var4 ^ 7579190793317987234L ^ 7579190793317987234L);
                                } catch (UnsupportedOperationException var14) {
                                    var5 = (int)(-2108097428 + var4 ^ 7244698480629865320L ^ 7244698480629865320L);
                                }
                            }
                        }
                    } else {
                        int var102 = (Integer.rotateRight(2115292507 ^ var4, 18) + 1222802752) * 2115292507;

                        try {
                            var6 -= 2;
                            if ((1873639334667306159L ^ var4 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var5 = (int)(-372527035 + var4 ^ -2721629389617082429L ^ -2721629389617082429L);
                        } catch (NoSuchElementException var7) {
                            var5 = Integer.reverse(Integer.reverse(-372527035 + var4));
                        }

                        var6 += 4;
                    }
                } else {
                    int var103 = Integer.rotateLeft(-1464041012 ^ var4, 8) - 1932613359;
                    var5 = Integer.reverse(Integer.reverse(657754951 + var4));
                    var103 = Integer.rotateRight(865175427 ^ var4, 9) + 1123878936;

                    try {
                        var6--;
                        var5 = (int)(-372527035 + var4 ^ 6500583242651663782L ^ 6500583242651663782L);
                    } catch (UnsupportedOperationException var8) {
                        var5 = -372527035 + var4;
                    }

                    var6 += 4;
                }
            } else {
                int var105 = (Integer.rotateRight(1945165399 ^ var4, 17) - 243829700) * 1945165399;
                var3 = 0;

                try {
                    var6++;
                    if ((5512556957757788201L ^ var4 | 1L) == 0L) {
                        throw new IllegalStateException();
                    }

                    var5 = 1614810553 + var4 ^ -676774844 ^ -676774844;
                } catch (IllegalStateException var13) {
                    var5 = Integer.reverse(Integer.reverse(1614810553 + var4));
                }
            }
        }
    }

    public void id_0404() {
        if (this.id_6454.nextDouble() < this.id_0564.wristUpdateChance()) {
            this.id_9636 = class_3532.method_15363(
                this.id_9636 + this.id_9642(-this.id_0564.wristAngleChange(), this.id_0564.wristAngleChange()), -this.id_0564.wristLimit(), this.id_0564.wristLimit()
            );
        }
    }

    private void id_6232(Cls_460 var1) {
        try {
            int var2 = -1510426760;
            var2 = Integer.rotateLeft(var2 * 853794241, 18) ^ 937010978;
            var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
            int var3 = var2 ^ 978444808;
            if ((var3 ^ var2) != 978444808) {
                int var10000 = (-1616292496 ^ var2) - -1318260457;
            }

            if ((499 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var4) {
            throw null;
        }

        var1.id_7901[this.id_6454.nextInt(var1.id_7901.length)] = id_9650(this);
    }

    private Cls_460 id_9643(Cls_325 var1) {
        int var2 = -1128070794;
        var2 = Integer.rotateLeft(var2 * 1101355381, 25) ^ 954201448;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ -1612592504;
        if ((var3 ^ var2) != -1612592504) {
            int var10000 = (589483006 ^ var2) + 330703776;
        }

        return Objects.requireNonNull(var1, "axis") == Cls_325.id_0413 ? this.id_9635 : this.id_1794;
    }

    private void Cls_058() {
        try {
            int var1 = 91889677;
            var1 = Integer.rotateLeft(var1 * -1136118135, 10) ^ 1591458048;
            int var2 = var1 ^ 1023565896;
            if ((var2 ^ var1) != 1023565896) {
                int var10000 = (947404869 ^ var1) - -69036063;
            }

            if ((513 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }

    private float id_3853() {
        int var3 = 0;
        int var1 = 143250409;
        var1 = Integer.rotateLeft(var1 * -691365331, 17) ^ -368780151;
        int var2 = Integer.rotateLeft(var1 ^ 922665500, 20) ^ 12248748 ^ 12248748;

        while (true) {
            var3 = Integer.rotateRight(var2, 20) ^ var1;
            switch (var3 & 7) {
                case 0:
                    if (var3 == -1708875776) {
                        int var69 = Integer.rotateRight(118934823 ^ var1, 3) - -534743308;
                        var2 = (int)(Integer.rotateLeft(var1 ^ 538617258, 20) ^ 3250021266151169941L ^ 3250021266151169941L);
                        var69 = Integer.rotateRight(1072731983 ^ var1, 10) - -1031802420;
                        var2 = Integer.rotateLeft(var1 ^ 922665500, 20) ^ 1647082993 ^ 1647082993;
                        var3 += 2;
                        continue;
                    }
                    break;
                case 1:
                    if (var3 == 948497865) {
                        int var67 = Integer.rotateRight(1210296070 ^ var1, 12) - -1062283019;
                        Cls_834.id_0022();

                        try {
                            if ((-3836228170969941133L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ -834067199, 20) + 1204387 - 1204387;
                        } catch (NoSuchElementException var9) {
                            var2 = Integer.rotateLeft(var1 ^ -834067199, 20) + -1465754764 - -1465754764;
                        }
                        continue;
                    }

                    if (var3 == -235452871) {
                        int var64 = (Integer.rotateLeft(-1336025315 ^ var1, 9) - 1606132670) * -1336025315;
                        var64 = (int)(8281962622678788943L ^ var1 ^ 2247440362517383183L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ -1812376695, 20) ^ -7727559483125503965L ^ -7727559483125503965L);
                        var64 = Integer.rotateRight(-824777938 ^ var1, 12) - 274932173;

                        try {
                            var3++;
                            if ((-5791760026313061679L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + 763449288 - 763449288;
                        } catch (UnsupportedOperationException var5) {
                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + 1198895846 - 1198895846;
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == -834067199) {
                        int var63 = Integer.rotateRight(80591246 ^ var1, 3) - -1723394195;
                        return (float)(this.id_6454.nextDouble() * Double.longBitsToDouble(-8658867328347054332L ^ -4047181309919666428L) - 1.0);
                    }
                case 2:
                case 5:
                case 6:
                default:
                    break;
                case 3:
                    if (var3 > -1004889949) {
                        if (var3 == -293249133) {
                            int var57 = (Integer.rotateLeft(814145360 ^ var1, 9) + -458053141) * 814145361;

                            try {
                                if ((-5682340688190605149L ^ var1 | 1L) == 0L) {
                                    throw new IllegalStateException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + -892456544 - -892456544;
                            } catch (IllegalStateException var4) {
                                var2 = Integer.rotateLeft(var1 ^ 922665500, 20) ^ 938982572 ^ 938982572;
                            }

                            var3 += 5;
                            continue;
                        }

                        if (var3 == 1277773123) {
                            int var52 = (Integer.rotateLeft(1884869785 ^ var1, 17) + -1625334334) * 1884869785;
                            var52 = (int)(-5554492344946594993L ^ var1 ^ 592367499458693125L);
                            var2 = Integer.rotateLeft(var1 ^ 1278000868, 20);
                            var52 = Integer.rotateLeft(778943745 ^ var1, 8) + -1549303206;
                            var52 = (int)(-1378361811864851633L ^ var1 ^ -2663735031130196881L);
                            var2 = (int)(Integer.rotateLeft(var1 ^ 1593699300, 20) ^ -882013874685702265L ^ -882013874685702265L);
                            var52 = Integer.rotateRight(-1450201718 ^ var1, 8) + -1933335823;
                            var2 = (int)(Integer.rotateLeft(var1 ^ 922665500, 20) ^ 3181201209426607750L ^ 3181201209426607750L);
                            var3--;
                            continue;
                        }

                        int var51 = Integer.rotateRight(-791662129 ^ var1, 13) - 1301522252;
                    } else {
                        if (var3 == -1736014685) {
                            int var60 = (Integer.rotateRight(-616227465 ^ var1, 14) - -1849937756) * -616227465;
                            var2 = Integer.rotateLeft(var1 ^ 1207277954, 20) + 1912223846 - 1912223846;
                            var60 = Integer.rotateRight(1707717763 ^ var1, 15) + 1472887576;
                            var60 = (int)(-7442094776078589734L ^ var1 ^ 4685576106341997729L);
                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + -38988917 - -38988917;
                            var3 += 5;
                            continue;
                        }

                        if (var3 == -1004889949) {
                            int var58 = (Integer.rotateLeft(-23280976 ^ var1, 18) + -648465781) * -23280975;
                            var2 = Integer.rotateLeft(var1 ^ 988501714, 20) ^ 1680197777 ^ 1680197777;
                            var58 = Integer.rotateRight(-1911871410 ^ var1, 4) - 934772909;
                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + 584303326 - 584303326;
                            var3--;
                            continue;
                        }
                    }
                    break;
                case 4:
                    if (var3 > -1048715972) {
                        if (var3 == -86214900) {
                            int var42 = Integer.rotateRight(1076864995 ^ var1, 11) + -903679048;
                            var2 = Integer.rotateLeft(var1 ^ 1077708592, 20) + 1747063543 - 1747063543;
                            var42 = Integer.rotateLeft(-796092663 ^ var1, 13) + 1164175698;
                            var42 = (int)(1314551037408111439L ^ var1 ^ -8135608578385278547L);

                            try {
                                var3++;
                                if ((-5067770957927261263L ^ var1 | 1L) == 0L) {
                                    throw new UnsupportedOperationException();
                                }

                                var2 = Integer.rotateLeft(var1 ^ 922665500, 20) ^ -627402493 ^ -627402493;
                            } catch (UnsupportedOperationException var8) {
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 922665500, 20)));
                            }

                            var3++;
                            continue;
                        }

                        if (var3 == 922665500) {
                            int var37 = (Integer.rotateRight(501413298 ^ var1, 6) + -1562812471) * 501413299;
                            if (Cls_834.id_0021()) {
                                var37 = (int)(3352974892420703131L ^ var1 ^ -5999784643219296063L);
                                var2 = Integer.rotateLeft(var1 ^ -1345020011, 20);
                                var37 = (int)(-6620941919037801862L ^ var1 ^ -7080214728473909782L);
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ -834067199, 20)));
                            } else {
                                var2 = Integer.rotateLeft(var1 ^ -1581388217, 20) + -1515417271 - -1515417271;
                                var37 = (Integer.rotateLeft(1809024345 ^ var1, 16) + 318424322) * 1809024345;
                                var37 = (int)(-6241659899393807537L ^ var1 ^ -6072959949049626861L);
                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 948497865, 20)));
                                var3++;
                            }
                            continue;
                        }

                        int var36 = Integer.rotateLeft(248115716 ^ var1, 4) - -825102921;
                    } else {
                        if (var3 == -1324394364) {
                            int var46 = (Integer.rotateLeft(976512533 ^ var1, 10) - 280361926) * 976512533;
                            var46 = (int)(-538523030631683249L ^ var1 ^ 7863429097848331484L);
                            var2 = Integer.rotateLeft(var1 ^ 1570337299, 20) ^ 107466809 ^ 107466809;
                            var46 = Integer.rotateLeft(-83723031 ^ var1, 18) + 1772797810;
                            var46 = (int)(4157054264706132815L ^ var1 ^ 6402011018766704304L);
                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + 331491932 - 331491932;
                            var46 = (Integer.rotateRight(125783346 ^ var1, 3) + -322439095) * 125783347;
                            var3 += 5;
                            continue;
                        }

                        if (var3 == -1048715972) {
                            int var45 = (Integer.rotateRight(1895114363 ^ var1, 17) + -1307752416) * 1895114363;

                            try {
                                var3 += 2;
                                if ((5747283332573472363L ^ var1 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var2 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var1 ^ 922665500, 20)));
                            } catch (NoSuchElementException var7) {
                                var2 = Integer.rotateLeft(var1 ^ 922665500, 20) + 1863932016 - 1863932016;
                            }

                            var3 += 3;
                            continue;
                        }
                    }
                    break;
                case 7:
                    if (var3 == -1654116353) {
                        int var35 = (Integer.rotateLeft(-556499652 ^ var1, 14) - 1624447) * -556499651;

                        try {
                            var3 += 3;
                            if ((-1660279210974498035L ^ var1 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var2 = (int)(Integer.rotateLeft(var1 ^ 922665500, 20) ^ -2443559970618206131L ^ -2443559970618206131L);
                        } catch (UnsupportedOperationException var6) {
                            var2 = Integer.rotateLeft(var1 ^ 922665500, 20);
                        }

                        var3 += 3;
                        continue;
                    }

                    if (var3 == -2027807897) {
                        int var10000 = (Integer.rotateLeft(1492205309 ^ var1, 14) - -913031202) * 1492205309;
                        var10000 = (int)(-7330856613452649649L ^ var1 ^ -2526375242495387306L);
                        var10000 = (int)(-2648414013068626551L ^ var1 ^ 2272511806263270316L);
                        var2 = (int)(Integer.rotateLeft(var1 ^ 922665500, 20) ^ -5147496115447955019L ^ -5147496115447955019L);
                        continue;
                    }
            }

            int var68 = Integer.rotateRight(-1763404922 ^ var1, 5) - 1242266741;
            var2 = Integer.rotateLeft(var1 ^ 922665500, 20);
        }
    }

    private float id_9642(float var1, float var2) {
        int var3 = -1853296345;
        var3 = Integer.rotateLeft(var3 * 23466081, 10) ^ -248858943;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var3, 5);
        int var4 = var3 ^ -927636912;
        if ((var4 ^ var3) != -927636912) {
            int var10000 = (1497207671 ^ var3) - -284404442;
        }

        return var1 + (float)id_9651(this.id_6454) * (var2 - var1);
    }

    private static void id_5792(Cls_638 var0, Cls_460 var1) {
        int var2 = -1539777945;
        var2 = Integer.rotateLeft(var2 * -877229545, 23) ^ 1510770214;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 25);
        int var3 = var2 ^ -1262966557;
        if ((var3 ^ var2) != -1262966557) {
            int var10000 = (276853380 ^ var2) - -2013394064;
        }

        var0.id_6232(var1);
    }

    private static String id_9652(String var0, int var1, int var2, int var3) {
        int var6 = 1079903131;
        var6 = Integer.rotateLeft(var6 * 1393460453, 21) ^ 357773873;
        var6 = Integer.rotateLeft(var2 ^ var6, 9);
        int var7 = var6 ^ -583607229;
        if ((var7 ^ var6) != -583607229) {
            int var10000 = (-1654071336 ^ var6) + -1453045288;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 2066837189) + var5 ^ id_9638, 11) ^ var2 + id_9639);
        }

        return new String(var4);
    }

    private static float id_9650(Cls_638 var0) {
        int var1 = -553839260;
        var1 = Integer.rotateLeft(var1 * 1475968353, 13) ^ -619812698;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 9);
        int var2 = var1 ^ 1886886654;
        if ((var2 ^ var1) != 1886886654) {
            int var10000 = (-1366650982 ^ var1) + 1063374721;
        }

        return var0.id_3853();
    }

    private static Cls_147 id_9641(Cls_440 var0) {
        int var1 = -873477785;
        var1 = Integer.rotateLeft(var1 * -710338969, 25) ^ -934350295;
        int var2 = var1 ^ -961916060;
        if ((var2 ^ var1) != -961916060) {
            int var10000 = (222665219 ^ var1) - 1603079235;
        }

        if (Cls_834.id_0025()) {
            throw null;
        }

        return switch (var0.ordinal()) {
            case 0 -> id_9632;
            case 1 -> id_9633;
            case 2 -> id_9634;
            default -> throw new MatchException(null, null);
        };
    }

    private static float id_9653(Cls_638 var0, float var1, float var2) {
        int var3 = -2135287929;
        var3 = Integer.rotateLeft(var3 * 1645075143, 6) ^ -294908159;
        var3 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 27);
        int var4 = var3 ^ -148305052;
        if ((var4 ^ var3) != -148305052) {
            int var10000 = (2006129891 ^ var3) + -78725768;
        }

        return var0.id_9642(var1, var2);
    }

    private static float id_8554(Cls_638 var0, float var1, float var2) {
        int var3 = -1844528751;
        var3 = Integer.rotateLeft(var3 * -742776949, 7) ^ -187284333;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 3);
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ -55648377;
        if ((var4 ^ var3) != -55648377) {
            int var10000 = (1856005654 ^ var3) + 1564294281;
        }

        return var0.id_9642(var1, var2);
    }

    private static float id_9647(Cls_147 var0) {
        int var1 = 893090997;
        var1 = Integer.rotateLeft(var1 * -894670057, 11) ^ -225285979;
        int var2 = var1 ^ -1586439322;
        if ((var2 ^ var1) != -1586439322) {
            int var10000 = (-1806981165 ^ var1) + -1812601324;
        }

        return var0.maximumPrecisionGainDeviation();
    }

    private static float id_9648(Cls_147 var0) {
        int var1 = Cls_112.id_2289(-1376665583);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 17);
        int var2 = var1 ^ 581115819;
        if ((var2 ^ var1) != 581115819) {
            int var10000 = (Integer.rotateRight(-1890394182 ^ var1, 4) + 1600566977) * -1890394181;
        }

        return var0.maximumPrecisionGainDeviation();
    }

    private static float id_9654(Cls_147 var0) {
        int var1 = -1234482279;
        var1 = Integer.rotateLeft(var1 * -445933771, 24) ^ -1705064848;
        int var2 = var1 ^ 218698579;
        if ((var2 ^ var1) != 218698579) {
            int var10000 = (-1151182646 ^ var1) - -1985104918;
        }

        return var0.wristLimit();
    }

    private static int id_9645(Cls_147 var0) {
        int var1 = 420164090;
        var1 = Integer.rotateLeft(var1 * -664376423, 21) ^ -511252677;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -2140153445;
        if ((var2 ^ var1) != -2140153445) {
            int var10000 = (-1721440159 ^ var1) - -1284418330;
        }

        return var0.maximumGainDuration();
    }

    private static double id_9651(SplittableRandom var0) {
        int var1 = Cls_112.id_2289(1916261202);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 4);
        int var2 = var1 ^ -1398928606;
        if ((var2 ^ var1) != -1398928606) {
            int var10000 = (Integer.rotateLeft(-559294352 ^ var1, 14) + -85011253) * -559294351;
        }

        return var0.nextDouble();
    }

    private static float id_9644(float var0, float var1, float var2) {
        int var3 = 345141792;
        var3 = Integer.rotateLeft(var3 * -1515196587, 6) ^ -1201057672;
        var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 6);
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 5);
        int var4 = var3 ^ 2045621869;
        if ((var4 ^ var3) != 2045621869) {
            int var10000 = (1837089869 ^ var3) + 401698140;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static String[] gkkgvyhm5(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float id_9646(float var0, float var1, float var2) {
        int var3 = 1033015807;
        var3 = Integer.rotateLeft(var3 * -382602125, 8) ^ 862609629;
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 14);
        int var4 = var3 ^ 799000898;
        if ((var4 ^ var3) != 799000898) {
            int var10000 = (302864573 ^ var3) - 581219739;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static CallSite id_9655(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1070081153;
            var15 = Integer.rotateLeft(var15 * -1172629485, 20) ^ 824873992;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 11);
            int var16 = var15 ^ 1896538921;
            if ((var16 ^ var15) != 1896538921) {
                int var10000 = (1321387944 ^ var15) - -818550887;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_3126 ^ var1.hashCode() ^ var5 + id_9640 ^ var8 * -1320198767 ^ id_3126, 4) ^ id_9640);
            }

            String[] var9 = id_5398(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite gpjiy13e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ opd89dga ^ var1.hashCode() ^ var5 + lyibzju9mmeq5 + var8 * 534201807) + opd89dga) ^ lyibzju9mmeq5
                );
            }

            String[] var9 = gkkgvyhm5(new String(var7));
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

    public void id_0426() {
        int var1 = -1491181975;
        var1 = Integer.rotateLeft(var1 * 2067056349, 27) ^ 1281338021;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 12);
        int var2 = var1 ^ 214696077;
        if ((var2 ^ var1) != 214696077) {
            int var10000 = (-1412276508 ^ var1) - -1685904077;
        }

        this.id_9649(this.id_9635, 1.0F);
        this.id_9649(this.id_1794, Float.intBitsToFloat(1001391158 + 61613248));
        this.id_9636 = id_9653(this, -this.id_0564.wristLimit(), id_9654(this.id_0564));
        this.id_7379 = false;
        this.id_9637 = 0.0F;
        this.id_8333 = 1.0F;
    }
}
