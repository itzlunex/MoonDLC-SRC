package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_3532;

public class Cls_517 extends Cls_395 implements Cls_412 {
    private float id_5954;
    private float id_8511;
    private boolean id_0520;
    private boolean id_8512;
    private boolean id_7371;
    private double id_7057;
    private static final int id_5409 = 607550346;
    private static final int id_8513 = 1787203082;
    private static final int vwimc3tm2 = -606678193;
    private static final int c4ln5p640zk = 1996680462;

    public Cls_517(float var1, float var2, boolean var3, boolean var4, boolean var5) {
        this.id_5954 = var1;
        this.id_8511 = var2;
        this.id_0520 = var3;
        this.id_8512 = var4;
        this.id_7371 = var5;
        this.id_7057 = Double.longBitsToDouble(11946535241305623L ^ 4609788795249360164L);
    }



    private static CallSite id_8514(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 168282901;
            var15 = Integer.rotateLeft(var15 * -41772245, 13) ^ -1233301357;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 3);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1010465621;
            if ((var16 ^ var15) != -1010465621) {
                int var10000 = (-910012482 ^ var15) - -1738111345;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_5409 ^ var1.hashCode() ^ var5 + id_8513 ^ var8 * 721045323 ^ id_5409, 8) ^ id_8513);
            }

            String[] var9 = id_8515(new String(var7));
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

    public void id_8516(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        float var11 = 0.0F;
        double var12 = 0.0;
        double var14 = 0.0;
        int var18 = 0;
        int var16 = 35224248;
        var16 = Integer.rotateLeft(var16 * -1951540649, 11) ^ 2064274926;
        var16 = System.identityHashCode(this) ^ var16;
        var16 = Float.floatToIntBits(var1) ^ var16;
        int var17 = var16 ^ 1869685482 ^ -840452568 ^ -840452568;

        while (true) {
            var18 = var17 ^ var16;
            switch (var18 & 15) {
                case 0:
                    if (var18 == 1561023824) {
                        int var159 = (Integer.rotateLeft(1670944572 ^ var16, 15) - 332918655) * 1670944573;
                        var17 = var16 ^ 1640464855;
                        var159 = (Integer.rotateRight(-1049623309 ^ var16, 11) + 1894660264) * -1049623309;
                        var17 = (var16 ^ 584488518) + -624767716 - -624767716;
                        var159 = (Integer.rotateLeft(1647504349 ^ var16, 15) - -393728258) * 1647504349;
                        var159 = (int)(-6881423401578861745L ^ var16 ^ 8552479840836054225L);
                        var17 = var16 ^ 1869685482 ^ 58860787 ^ 58860787;
                        var18 += 3;
                        continue;
                    }

                    if (var18 == 408594448) {
                        int var154 = (Integer.rotateLeft(-855613667 ^ var16, 12) - -680975426) * -855613667;
                        var154 = (int)(1131231576832928591L ^ var16 ^ 2247440362517410484L);
                        var17 = (var16 ^ -1565968263) + -332331769 - -332331769;
                        var154 = (Integer.rotateRight(-1226020198 ^ var16, 9) + 721324001) * -1226020197;
                        var154 = (int)(-4422652673820337331L ^ var16 ^ -3110205376457594642L);
                        var17 = var16 ^ -1945445403 ^ 1087448692 ^ 1087448692;
                        var154 = (int)(5309988503582015822L ^ var16 ^ 4729595892938260144L);
                        var17 = var16 ^ 1869685482;
                        continue;
                    }

                    if (var18 == -771240848) {
                        int var153 = Integer.rotateRight(-2035991262 ^ var16, 3) + 1382024793;
                        var11 = Float.intBitsToFloat(id_8517(2119000931) ^ 2034676350);
                        var17 = (int)(var16 ^ -125952098 ^ 6398926829139889816L ^ 6398926829139889816L);
                        continue;
                    }
                    break;
                case 1:
                    if (var18 == -548110623) {
                        int var149 = Integer.rotateRight(-869327225 ^ var16, 12) - -1106095724;
                        var17 = var16 ^ -1272615223 ^ -718172957 ^ -718172957;
                        var149 = Integer.rotateRight(1477337510 ^ var16, 14) - -1373932971;
                        var17 = var16 ^ 1869685482;
                        continue;
                    }

                    if (var18 == -1958625199) {
                        int var148 = Integer.rotateRight(2047592707 ^ var16, 18) + -875891048;
                        return;
                    }

                    if (var18 == 1819016369) {
                        int var145 = (Integer.rotateLeft(1690819025 ^ var16, 15) + 949026698) * 1690819025;
                        var145 = (int)(-6452119034974114993L ^ var16 ^ 1344468637229572411L);
                        var17 = var16 ^ -11335206 ^ 1611772109 ^ 1611772109;
                        var145 = (Integer.rotateLeft(2142223632 ^ var16, 18) + 2057667627) * 2142223633;

                        try {
                            var18 -= 5;
                            if ((-6928546577633923413L ^ var16 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var17 = var16 ^ 1869685482;
                        } catch (IllegalArgumentException var20) {
                            var17 = Integer.reverse(Integer.reverse(var16 ^ 1869685482));
                        }
                        continue;
                    }

                    if (var18 == -565117567) {
                        int var143 = Integer.rotateLeft(1828412745 ^ var16, 16) + 919464722;
                        var143 = (int)(-5887907357600191665L ^ var16 ^ 1988483383943557442L);
                        var7 = 0.0F;
                        var8 = 0.0F;
                        var9 = Float.intBitsToFloat(1448729434 - -690365605);
                        var10 = Float.intBitsToFloat(Integer.reverse(148374656) ^ -1096803568);

                        try {
                            var18 -= 5;
                            if ((-1004154225554568501L ^ var16 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var17 = var16 ^ -375824227 ^ 637141641 ^ 637141641;
                        } catch (IllegalStateException var22) {
                            var17 = (var16 ^ -375824227) + -873246421 - -873246421;
                        }

                        var18--;
                        continue;
                    }
                    break;
                case 2:
                    if (var18 == -1438247950) {
                        int var142 = (Integer.rotateRight(-965522018 ^ var16, 11) - 206832989) * -965522017;

                        try {
                            var18++;
                            var17 = (int)(var16 ^ 1869685482 ^ 517833216724819672L ^ 517833216724819672L);
                        } catch (IllegalArgumentException var21) {
                            var17 = (var16 ^ 1869685482) + -2077834812 - -2077834812;
                        }

                        var18 += 4;
                        continue;
                    }
                    break;
                case 3:
                    if (var18 == -602666205) {
                        int var140 = Integer.rotateRight(-243245393 ^ var16, 17) - 1122571884;
                        if (var10 != 0.0F) {
                            try {
                                var18 += 3;
                                var17 = (var16 ^ 1710785944) + 1604078453 - 1604078453;
                            } catch (IllegalStateException var30) {
                                var17 = (var16 ^ 1710785944) + 404306024 - 404306024;
                            }
                        } else {
                            var140 = (int)(2623635746144270700L ^ var16 ^ -1085871810056035069L);
                            var17 = var16 ^ -159392469 ^ -1810694755 ^ -1810694755;
                            var18++;
                        }
                        continue;
                    }

                    if (var18 == -492783709) {
                        int var137 = (Integer.rotateLeft(550462257 ^ var16, 7) + -42294742) * 550462257;
                        var137 = (int)(-2126317996957439153L ^ var16 ^ 7451349731943934250L);
                        var17 = var16 ^ 1398387579 ^ 1339065823 ^ 1339065823;
                        var137 = (Integer.rotateLeft(614624788 ^ var16, 7) - 1946743719) * 614624789;

                        try {
                            var18 -= 3;
                            var17 = Integer.reverse(Integer.reverse(var16 ^ 1869685482));
                        } catch (UnsupportedOperationException var19) {
                            var17 = (int)(var16 ^ 1869685482 ^ 9160281631789468877L ^ 9160281631789468877L);
                        }
                        continue;
                    }

                    int var136 = Integer.rotateRight(-824792509 ^ var16, 12) + 274480472;
                    break;
                case 4:
                    if (var18 == 1242857700) {
                        int var135 = Integer.rotateRight(-1344461394 ^ var16, 8) - 1344614221;
                        var11++;

                        try {
                            var18++;
                            if ((-9185207475407549863L ^ var16 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var17 = Integer.reverse(Integer.reverse(var16 ^ -125952098));
                        } catch (IllegalStateException var32) {
                            var17 = var16 ^ -125952098;
                        }

                        var18 += 3;
                        continue;
                    }
                    break;
                case 6:
                    if (var18 == -1304798970) {
                        int var132 = (Integer.rotateLeft(1496943344 ^ var16, 14) + -766152117) * 1496943345;
                        var17 = (var16 ^ -1154557539) + 1062643729 - 1062643729;
                        var132 = Integer.rotateRight(1623614946 ^ var16, 15) + -1134299751;
                        var17 = Integer.reverse(Integer.reverse(var16 ^ 1869685482));
                        var132 = Integer.rotateRight(1265575142 ^ var16, 12) - 651368213;
                        var18 += 4;
                        continue;
                    }
                    break;
                case 7:
                    if (var18 == -605568921) {
                        int var130 = Integer.rotateLeft(-355526619 ^ var16, 16) - 1936821174;
                        var130 = (int)(2917688348469685071L ^ var16 ^ -7980234391240966870L);
                        var17 = Integer.reverse(Integer.reverse(var16 ^ 1869685482));
                        var18 -= 4;
                        continue;
                    }

                    if (var18 == 1443280615) {
                        int var128 = (Integer.rotateRight(-293055273 ^ var16, 16) - -421534396) * -293055273;
                        var17 = var16 ^ 1869685482 ^ 493051397 ^ 493051397;
                        var128 = Integer.rotateRight(730448107 ^ var16, 8) + 1242299312;
                        var18 += 4;
                        continue;
                    }

                    int var127 = (Integer.rotateRight(-546085965 ^ var16, 14) + 324448744) * -546085965;
                    break;
                case 8:
                    if (var18 == 1710785944) {
                        int var125 = (Integer.rotateRight(-1139785961 ^ var16, 10) - -900381948) * -1139785961;
                        var12 = class_3532.method_15338(Math.toDegrees(Cls_557.id_2209(var1, var10, var11)));
                        var14 = Math.abs(var5 - var12);
                        if (var14 < var9) {
                            var17 = (var16 ^ -1087325279) + -987109419 - -987109419;
                            var125 = (Integer.rotateLeft(-1136083140 ^ var16, 10) - -785594497) * -1136083139;
                            var17 = var16 ^ 545077096 ^ 1531323230 ^ 1531323230;
                        } else {
                            try {
                                if ((-256408143048268543L ^ var16 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var17 = (var16 ^ -159392469) + -1123123278 - -1123123278;
                            } catch (NoSuchElementException var34) {
                                var17 = (int)(var16 ^ -159392469 ^ 1384904755025074685L ^ 1384904755025074685L);
                            }

                            var18 -= 2;
                        }
                        continue;
                    }

                    if (var18 == -645862680) {
                        int var124 = Integer.rotateRight(2000425039 ^ var16, 17) - 1956878540;
                        var10++;

                        try {
                            var17 = var16 ^ -375824227;
                        } catch (UnsupportedOperationException var29) {
                            var17 = var16 ^ -375824227 ^ -1794184229 ^ -1794184229;
                        }
                        continue;
                    }

                    if (var18 == 1763601560) {
                        int var120 = (Integer.rotateRight(831834207 ^ var16, 9) - 90301116) * 831834207;
                        var17 = (var16 ^ 1465443429) + 793467393 - 793467393;
                        var120 = (Integer.rotateLeft(-1114733608 ^ var16, 10) + -123759005) * -1114733607;
                        var17 = Integer.reverse(Integer.reverse(var16 ^ -1559230952));
                        var120 = Integer.rotateLeft(-1693079839 ^ var16, 6) + -872622982;
                        var120 = (int)(6460141932140358479L ^ var16 ^ -1384712736956932449L);
                        var17 = (var16 ^ 1869685482) + -885369074 - -885369074;
                        continue;
                    }

                    if (var18 == 545077096) {
                        int var118 = (Integer.rotateLeft(778352285 ^ var16, 8) - -1567638466) * 778352285;
                        var118 = (int)(-1380889159600379057L ^ var16 ^ -3733339942630689667L);
                        var9 = (float)var14;
                        var7 = var10;
                        var8 = var11;

                        try {
                            var18--;
                            if ((8323656391446249593L ^ var16 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var17 = (var16 ^ 1242857700) + -2135390261 - -2135390261;
                        } catch (IllegalStateException var33) {
                            var17 = var16 ^ 1242857700;
                        }

                        var18 += 4;
                        continue;
                    }
                    break;
                case 10:
                    if (var18 == 1869685482) {
                        int var117 = (Integer.rotateRight(-969393197 ^ var16, 11) + 86826440) * -969393197;
                        var3 = this.id_0506();
                        var4 = this.id_0507();
                        var5 = id_8518(id_8519(Cls_557.id_2209(var2, var3, var4)));
                        if (var3 != 0.0F) {
                            try {
                                var18 -= 3;
                                if ((1007636766104442089L ^ var16 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var17 = Integer.reverse(Integer.reverse(var16 ^ -565117567));
                            } catch (ArithmeticException var27) {
                                var17 = (int)(var16 ^ -565117567 ^ -2894463483232134094L ^ -2894463483232134094L);
                            }

                            var18 += 2;
                        } else {
                            try {
                                var18++;
                                if ((-2074613922127576373L ^ var16 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var17 = var16 ^ 1217866351 ^ 843847011 ^ 843847011;
                            } catch (NoSuchElementException var26) {
                                var17 = var16 ^ 1217866351 ^ -1662314589 ^ -1662314589;
                            }
                        }
                        continue;
                    }

                    if (var18 == 277373034) {
                        int var113 = Integer.rotateRight(-360899997 ^ var16, 16) + 1770246456;
                        var17 = Integer.reverse(Integer.reverse(var16 ^ 1080370321));
                        var113 = Integer.rotateLeft(1313709824 ^ var16, 12) + 2143543355;
                        var113 = (int)(-985082158653990656L ^ var16 ^ 7821953236933691769L);
                        var17 = (var16 ^ 50186198) + 236653239 - 236653239;
                        var113 = (int)(7289494420225410055L ^ var16 ^ 318427120615909251L);
                        var17 = var16 ^ 1869685482 ^ 21042871 ^ 21042871;
                        var18++;
                        continue;
                    }

                    int var112 = Integer.rotateRight(896922535 ^ var16, 9) - 2108039284;
                    break;
                case 11:
                    if (var18 == -159392469) {
                        int var111 = (Integer.rotateRight(-2033376038 ^ var16, 3) + 1463096737) * -2033376037;
                        var11++;

                        try {
                            var18 += 2;
                            if ((-2936771301682540161L ^ var16 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var17 = var16 ^ -125952098 ^ -2042253431 ^ -2042253431;
                        } catch (IllegalStateException var31) {
                            var17 = var16 ^ -125952098 ^ 1064410367 ^ 1064410367;
                        }
                        continue;
                    }
                    break;
                case 12:
                    if (var18 == 1738258412) {
                        int var106 = (Integer.rotateRight(616930614 ^ var16, 7) - 2018224325) * 616930615;
                        var17 = Integer.reverse(Integer.reverse(var16 ^ -259116326));
                        var106 = (Integer.rotateLeft(298934109 ^ var16, 5) - 750267262) * 298934109;
                        var106 = (int)(-3214460313724982449L ^ var16 ^ 2283469159536266006L);
                        var17 = var16 ^ 1495185342 ^ -1442323845 ^ -1442323845;
                        var106 = Integer.rotateLeft(-2016139903 ^ var16, 3) + 1997416922;
                        var106 = (int)(5000838076479892303L ^ var16 ^ -1582871120561232100L);
                        var17 = (var16 ^ 1869685482) + -1819203021 - -1819203021;
                        continue;
                    }
                    break;
                case 13:
                    if (var18 == 1067410717) {
                        int var105 = (Integer.rotateRight(-1562650118 ^ var16, 7) + -1124268927) * -1562650117;
                        if (var11 != 0.0F) {
                            try {
                                var18 += 2;
                                var17 = Integer.reverse(Integer.reverse(var16 ^ 1710785944));
                            } catch (IllegalArgumentException var24) {
                                var17 = (int)(var16 ^ 1710785944 ^ -8039961394426943854L ^ -8039961394426943854L);
                            }
                        } else {
                            try {
                                if ((6376296897249540963L ^ var16 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var17 = (var16 ^ -602666205) + 260819851 - 260819851;
                            } catch (IllegalArgumentException var23) {
                                var17 = (int)(var16 ^ -602666205 ^ -5419789638421467693L ^ -5419789638421467693L);
                            }

                            var18 += 3;
                        }
                        continue;
                    }

                    if (var18 == -375824227) {
                        int var102 = (Integer.rotateLeft(-1154534571 ^ var16, 10) - -1357588858) * -1154534571;
                        var102 = (int)(8763333520603278159L ^ var16 ^ -4062102715428675862L);
                        if (var10 <= 1.0F) {
                            var102 = (int)(1763494266231119199L ^ var16 ^ -7200445488764969693L);
                            var17 = var16 ^ -771240848 ^ 1169012497 ^ 1169012497;
                            var18 -= 2;
                        } else {
                            try {
                                var18 += 2;
                                if ((9012065962602630767L ^ var16 | 1L) == 0L) {
                                    throw new ArithmeticException();
                                }

                                var17 = var16 ^ -2130756706;
                            } catch (ArithmeticException var28) {
                                var17 = (var16 ^ -2130756706) + 1515772826 - 1515772826;
                            }
                        }
                        continue;
                    }
                    break;
                case 14:
                    if (var18 == -125952098) {
                        int var98 = (Integer.rotateLeft(305416472 ^ var16, 5) + 951220515) * 305416473;
                        if (!(var11 <= 1.0F)) {
                            var17 = (int)(var16 ^ -645862680 ^ -6287443462986460886L ^ -6287443462986460886L);
                            var98 = Integer.rotateRight(977319119 ^ var16, 10) - 305366092;
                            var18 -= 5;
                        } else {
                            var17 = (int)(var16 ^ -1746281015 ^ -2760383926415921845L ^ -2760383926415921845L);
                            var98 = Integer.rotateLeft(1974119433 ^ var16, 17) + 1141404754;
                            var98 = (int)(-5253446542297863345L ^ var16 ^ -497503610364967967L);
                            var17 = (var16 ^ 1067410717) + -81719599 - -81719599;
                        }
                        continue;
                    }

                    if (var18 == -2130756706) {
                        int var95 = Integer.rotateLeft(1668284396 ^ var16, 15) - 250453199;
                        this.id_0511(var7);
                        this.id_0512(var8);
                        var95 = (int)(-8689814131498859112L ^ var16 ^ -3072084839594810594L);
                        var17 = (int)(var16 ^ -2054030561 ^ -8445662822132628931L ^ -8445662822132628931L);
                        var95 = (int)(-7716838443542963064L ^ var16 ^ 7914130377520088065L);
                        var17 = Integer.reverse(Integer.reverse(var16 ^ -1958625199));
                        var18 -= 4;
                        continue;
                    }

                    int var94 = Integer.rotateLeft(2017351556 ^ var16, 18) - -1813366729;
                    break;
                case 15:
                    if (var18 == 1217866351) {
                        int var91 = Integer.rotateRight(1003988586 ^ var16, 10) + 1132119569;
                        if (var4 != 0.0F) {
                            try {
                                var18 -= 5;
                                if ((-5057417665107886169L ^ var16 | 1L) == 0L) {
                                    throw new NoSuchElementException();
                                }

                                var17 = var16 ^ -565117567;
                            } catch (NoSuchElementException var25) {
                                var17 = (int)(var16 ^ -565117567 ^ -7593913794915947450L ^ -7593913794915947450L);
                            }

                            var18 -= 3;
                        } else {
                            var91 = (int)(1845682372793601376L ^ var16 ^ -6783158175971959061L);
                            var17 = (var16 ^ 1384931631) + 62381156 - 62381156;
                            var91 = (int)(7141090701268519785L ^ var16 ^ 9016337686418779109L);
                            var17 = Integer.reverse(Integer.reverse(var16 ^ -1958625199));
                            var18--;
                        }
                        continue;
                    }

                    if (var18 == -773440673) {
                        int var87 = (Integer.rotateLeft(-1888518120 ^ var16, 4) + 1658724899) * -1888518119;
                        var17 = Integer.reverse(Integer.reverse(var16 ^ -2147123673));
                        var87 = Integer.rotateLeft(1268482693 ^ var16, 12) - 741502294;
                        var87 = (int)(-8563264047014417585L ^ var16 ^ -6629154503029899389L);
                        var17 = (var16 ^ -276108882) + 353058227 - 353058227;
                        var87 = Integer.rotateRight(-505730902 ^ var16, 15) + 1575455697;
                        var17 = (var16 ^ 1869685482) + -275712839 - -275712839;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(-891089963 ^ var16, 12) - -1780740602) * -891089963;
                    var10000 = (int)(599442641936247631L ^ var16 ^ -5287081814073426574L);
            }

            int var151 = (Integer.rotateLeft(-1461108559 ^ var16, 8) + 2023519402) * -1461108559;
            var151 = (int)(7663981476632128335L ^ var16 ^ 2335260555251120486L);
            var17 = Integer.reverse(Integer.reverse(var16 ^ 1869685482));
        }
    }

    public void id_4860(float var1) {
        int var4 = 0;
        int var2 = -751675241;
        var2 = Integer.rotateLeft(var2 * -1407809967, 16) ^ 2109297388;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = Integer.reverse(Integer.reverse((var2 ^ 1479169731 ^ 1841880846) + 1841880846));

        while (true) {
            var4 = var3 - 1841880846 ^ 1841880846 ^ var2;
            switch (var4 & 7) {
                case 0:
                    if (var4 == 2052722408) {
                        Cls_317.Cls_832(-1320393888, var2);
                        int var71 = (int)(3421357863363836949L ^ var2 ^ -3980563977505737945L);
                        var71 = (int)(1033199975468709387L ^ var2 ^ -5855150993079946884L);
                        var3 = (var2 ^ 1479169731 ^ 1841880846) + 1841880846;
                        continue;
                    }

                    if (var4 == 603576264) {
                        int var69 = (Integer.rotateRight(813557143 ^ var2, 9) - -476287868) * 813557143;
                        id_8214(this, var1, mc.field_1724.method_36454());
                        var3 = (var2 ^ 1090397869 ^ 1841880846) + 1841880846 + 1651107592 - 1651107592;
                        var69 = (Integer.rotateRight(-960852037 ^ var2, 11) + 351602400) * -960852037;
                        var4 += 2;
                        continue;
                    }

                    int var66 = (Integer.rotateLeft(143528177 ^ var2, 4) + 227650666) * 143528177;
                    var66 = (int)(-3874011795394598065L ^ var2 ^ -9157925693798467160L);
                    break;
                case 1:
                    if (var4 == -1277272823) {
                        int var62 = (Integer.rotateRight(-1935272110 ^ var2, 4) + 209351209) * -1935272109;
                        var3 = (int)((var2 ^ 1210473569 ^ 1841880846) + 1841880846 ^ 431129004266267131L ^ 431129004266267131L);
                        var62 = Integer.rotateRight(912346626 ^ var2, 9) + -1708781191;
                        var62 = (int)(1209532820801877520L ^ var2 ^ -4462314515844330429L);
                        var3 = (var2 ^ -316391092 ^ 1841880846) + 1841880846 + -1037571419 - -1037571419;
                        var62 = (int)(6052581291309152087L ^ var2 ^ -3437537464379962833L);
                        var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ -1845486615246550243L ^ -1845486615246550243L);
                        var4 -= 4;
                        continue;
                    }
                    break;
                case 2:
                    if (var4 == 1280358522) {
                        int var59 = Integer.rotateLeft(923646756 ^ var2, 9) - -1358477161;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1479169731 ^ 1841880846) + 1841880846));
                        var59 = Integer.rotateLeft(-1955400403 ^ var2, 4) - -414625874;
                        var59 = (int)(5314347685243054927L ^ var2 ^ 5426981699440950865L);
                        var4 -= 5;
                        continue;
                    }
                    break;
                case 3:
                    if (var4 == 1479169731) {
                        int var55 = Integer.rotateRight(-975089497 ^ var2, 11) - -89758860;
                        if (mc.field_1724 != null) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 603576264 ^ 1841880846) + 1841880846));
                            var55 = Integer.rotateLeft(1240638413 ^ var2, 12) - -121670386;
                            var55 = (int)(-8412708778816509105L ^ var2 ^ -1832820899880322223L);
                            var4 -= 5;
                        } else {
                            var3 = (var2 ^ 1090397869 ^ 1841880846) + 1841880846;
                            var55 = (Integer.rotateRight(-1757018822 ^ var2, 5) + 1440235841) * -1757018821;
                            var4 += 3;
                        }
                        continue;
                    }
                    break;
                case 5:
                    if (var4 == 1579565597) {
                        int var52 = (Integer.rotateRight(779027514 ^ var2, 8) + -1546706367) * 779027515;
                        var3 = (int)((var2 ^ 1157537396 ^ 1841880846) + 1841880846 ^ -227470426415193213L ^ -227470426415193213L);
                        var52 = Integer.rotateLeft(-1467836312 ^ var2, 8) + 1814959059;
                        var3 = (var2 ^ -917497384 ^ 1841880846) + 1841880846 ^ 154265257 ^ 154265257;
                        var52 = Integer.rotateRight(-711329681 ^ var2, 13) - -503139156;
                        var3 = (var2 ^ 1479169731 ^ 1841880846) + 1841880846;
                        continue;
                    }

                    if (var4 == 1090397869) {
                        int var50 = (Integer.rotateLeft(-1495979331 ^ var2, 7) - 942525470) * -1495979331;
                        var50 = (int)(7234897012352936783L ^ var2 ^ -833021782604028642L);
                        return;
                    }

                    int var41 = Integer.rotateLeft(-1638208924 ^ var2, 6) - 828375383;
                    if (var4 == -679815027) {
                        var41 = (Integer.rotateLeft(551088861 ^ var2, 7) - -22870018) * 551088861;
                        var41 = (int)(-2131789355795813553L ^ var2 ^ 4949600138939623685L);
                        var3 = Integer.reverse(Integer.reverse((var2 ^ -1987288157 ^ 1841880846) + 1841880846));
                        var41 = Integer.rotateRight(1832124651 ^ var2, 16) + 1034533808;
                        var3 = (var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ 1078151607 ^ 1078151607;
                        var41 = Integer.rotateLeft(263663393 ^ var2, 4) + -343124934;
                        var41 = (int)(-3673387963123438769L ^ var2 ^ -51647247255324710L);
                        var4 += 2;
                        continue;
                    }

                    if (var4 == 1589608437) {
                        var41 = Integer.rotateLeft(1204540941 ^ var2, 11) - -1240692018;
                        var41 = (int)(-8828893446261118129L ^ var2 ^ 941396470579898147L);
                        var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ 1012181308938448956L ^ 1012181308938448956L);
                        var41 = Integer.rotateRight(-462126998 ^ var2, 15) + -1367790575;
                        continue;
                    }
                    break;
                case 6:
                    if (var4 == 621638870) {
                        int var38 = Integer.rotateRight(705321039 ^ var2, 8) - 463360204;
                        var3 = (var2 ^ -1415132473 ^ 1841880846) + 1841880846 ^ 360331362 ^ 360331362;
                        var38 = Integer.rotateRight(1722389134 ^ var2, 15) - 1927700077;
                        var3 = (var2 ^ -852741240 ^ 1841880846) + 1841880846 ^ -51526939 ^ -51526939;
                        var38 = (Integer.rotateLeft(264361912 ^ var2, 4) + -321470845) * 264361913;
                        var3 = (var2 ^ 1479169731 ^ 1841880846) + 1841880846 + -962313394 - -962313394;
                        var4 -= 5;
                        continue;
                    }

                    if (var4 == 537580766) {
                        int var35 = (Integer.rotateLeft(-154133867 ^ var2, 17) - -409938106) * -154133867;
                        var35 = (int)(3774778072005667663L ^ var2 ^ -7773068808381938412L);
                        var35 = (int)(3871077881150857275L ^ var2 ^ 6112980151133390496L);
                        var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ -5790956782950064868L ^ -5790956782950064868L);
                        var4++;
                        continue;
                    }

                    if (var4 == -923978162) {
                        int var32 = (Integer.rotateLeft(994986165 ^ var2, 10) - 853044518) * 994986165;
                        var32 = (int)(-433217991676204209L ^ var2 ^ 3485930260044209704L);
                        var3 = (int)((var2 ^ -472853998 ^ 1841880846) + 1841880846 ^ -246881170803558025L ^ -246881170803558025L);
                        var32 = (Integer.rotateRight(-565861422 ^ var2, 14) + -288590423) * -565861421;
                        var3 = Integer.reverse(Integer.reverse((var2 ^ 1479169731 ^ 1841880846) + 1841880846));
                        continue;
                    }
                    break;
                case 7:
                    if (var4 == 1734854055) {
                        int var31 = Integer.rotateLeft(-150063096 ^ var2, 17) + -283744205;

                        try {
                            var4 += 5;
                            if ((3049730249750158857L ^ var2 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var3 = (var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ -901972544 ^ -901972544;
                        } catch (UnsupportedOperationException var6) {
                            var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ 4922217625874885655L ^ 4922217625874885655L);
                        }

                        var4 += 2;
                        continue;
                    }

                    if (var4 == -1641779833) {
                        int var29 = (Integer.rotateLeft(499980337 ^ var2, 6) + -1607234262) * 499980337;
                        var29 = (int)(-2341953117885240497L ^ var2 ^ -7968975392172666066L);

                        try {
                            if ((2419760575433939105L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ 4136814000663744193L ^ 4136814000663744193L);
                        } catch (IllegalArgumentException var5) {
                            var3 = Integer.reverse(Integer.reverse((var2 ^ 1479169731 ^ 1841880846) + 1841880846));
                        }

                        var4 -= 4;
                        continue;
                    }

                    int var10000 = Integer.rotateLeft(-200506328 ^ var2, 17) + -1847484397;
            }

            Cls_317.Cls_832(-690226208, var2);
            int var68 = (int)(5254718186133814293L ^ var2 ^ -449741869647315960L);
            var3 = (int)((var2 ^ 1479169731 ^ 1841880846) + 1841880846 ^ -3627776786646896752L ^ -3627776786646896752L);
        }
    }

    public void id_0494(boolean var1) {
        int var2 = Cls_317.id_5757(-329552270);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 27);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -408831625;
        if ((var3 ^ var2) != -408831625) {
            int var10000 = Integer.rotateLeft(200988421 ^ var2, 4) - 2008918230;
            var10000 = (int)(-3942768191669474481L ^ var2 ^ 1081008059028356929L);
        }

        this.id_7371 = var1;
    }

    public void id_0511(float var1) {
        int var2 = Cls_317.id_5757(-443672922);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 3);
        var2 = Integer.rotateLeft(Float.floatToIntBits(var1) ^ var2, 18);
        int var3 = var2 ^ -564062457;
        if ((var3 ^ var2) != -564062457) {
            int var10000 = Integer.rotateLeft(1005519265 ^ var2, 10) + 1179570618;
            var10000 = (int)(-478032900213380273L ^ var2 ^ -6753003492782612630L);
        }

        this.id_5954 = var1;
    }

    public void id_0512(float var1) {
        int var2 = 1351001853;
        var2 = Integer.rotateLeft(var2 * -1465134221, 6) ^ -155834999;
        int var3 = var2 ^ -395792076;
        if ((var3 ^ var2) != -395792076) {
            int var10000 = (-1192355895 ^ var2) - 477855300;
        }

        this.id_8511 = var1;
    }

    public void id_2188(boolean var1) {
        int var2 = -1649079894;
        var2 = Integer.rotateLeft(var2 * -1649910581, 8) ^ -564200994;
        var2 = Integer.rotateLeft((var1 ? 1 : 0) ^ var2, 23);
        int var3 = var2 ^ 262254015;
        if ((var3 ^ var2) != 262254015) {
            int var10000 = (-1844141035 ^ var2) + -724701092;
        }

        this.id_0520 = var1;
    }

    public void id_1547(boolean var1) {
        int var2 = Cls_317.id_5757(596049224);
        var2 = (var1 ? 1 : 0) ^ var2;
        int var3 = var2 ^ -2092194752;
        if ((var3 ^ var2) != -2092194752) {
            int var10000 = Integer.rotateLeft(-1597155064 ^ var2, 7) + 2101045043;
        }

        this.id_8512 = var1;
    }

    private static CallSite qhgmzdkw5bj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vwimc3tm2 ^ var1.hashCode() ^ var5 + c4ln5p640zk + var8 * 251203129) + vwimc3tm2) ^ c4ln5p640zk
                );
            }

            String[] var9 = s8vhjbe2(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void id_6993(double var1) {
        int var3 = -1117346757;
        var3 = Integer.rotateLeft(var3 * 1586494187, 24) ^ 900857269;
        var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 13);
        var3 = (int)Double.doubleToLongBits(var1) ^ var3;
        int var4 = var3 ^ 143151465;
        if ((var4 ^ var3) != 143151465) {
            int var10000 = (-1242630830 ^ var3) + -1659679500;
        }

        this.id_7057 = var1;
    }

    public float id_0506() {
        int var1 = 505545693;
        var1 = Integer.rotateLeft(var1 * 1515839869, 8) ^ -1725654643;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1429528618;
        if ((var2 ^ var1) != -1429528618) {
            int var10000 = (-1259791349 ^ var1) - 993798208;
        }

        return this.id_5954;
    }

    public float id_0507() {
        int var1 = -1374691442;
        var1 = Integer.rotateLeft(var1 * -873620123, 13) ^ 1637719934;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1065214035;
        if ((var2 ^ var1) != -1065214035) {
            int var10000 = (1854783523 ^ var1) - 1217820913;
        }

        return this.id_8511;
    }

    private static double id_8519(double var0) {
        int var2 = 608198518;
        var2 = Integer.rotateLeft(var2 * -732443873, 8) ^ -1641010958;
        var2 = Integer.rotateLeft((int)Double.doubleToLongBits(var0) ^ var2, 28);
        int var3 = var2 ^ 935515197;
        if ((var3 ^ var2) != 935515197) {
            int var10000 = (327322443 ^ var2) + -674060293;
        }

        return Math.toDegrees(var0);
    }

    private static double id_8518(double var0) {
        int var2 = 625160743;
        var2 = Integer.rotateLeft(var2 * -735928727, 19) ^ -1885667293;
        var2 = (int)Double.doubleToLongBits(var0) ^ var2;
        int var3 = var2 ^ -1251162306;
        if ((var3 ^ var2) != -1251162306) {
            int var10000 = (-1875905255 ^ var2) - -1713070112;
        }

        return class_3532.method_15338(var0);
    }

    public double id_6997() {
        int var1 = -624039858;
        var1 = Integer.rotateLeft(var1 * -764222583, 5) ^ -1406421116;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 57216710;
        if ((var2 ^ var1) != 57216710) {
            int var10000 = (-643504504 ^ var1) - 1707195433;
        }

        return this.id_7057;
    }

    private static int id_8517(int var0) {
        int var1 = Cls_317.id_5757(-1491766639);
        int var2 = var1 ^ 232872230;
        if ((var2 ^ var1) != 232872230) {
            int var10000 = (Integer.rotateRight(-1426838601 ^ var1, 8) - -1209079196) * -1426838601;
        }

        return Integer.reverse(var0);
    }

    public boolean id_8520() {
        int var1 = -927331992;
        var1 = Integer.rotateLeft(var1 * 1025171465, 19) ^ 58039617;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 26);
        int var2 = var1 ^ 1222580816;
        if ((var2 ^ var1) != 1222580816) {
            int var10000 = (-2140859592 ^ var1) - -2113992650;
        }

        return this.id_0520;
    }

    public boolean id_5386() {
        int var1 = Cls_317.id_5757(1006230471);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2024609924;
        if ((var2 ^ var1) != -2024609924) {
            int var10000 = (Integer.rotateRight(-1129628485 ^ var1, 10) + -585500192) * -1129628485;
        }

        return this.id_8512;
    }

    public boolean id_3370() {
        int var1 = Cls_317.id_5757(-427121349);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 21);
        int var2 = var1 ^ 343313975;
        if ((var2 ^ var1) != 343313975) {
            int var10000 = Integer.rotateLeft(-218354932 ^ var1, 17) - 1894176175;
        }

        return this.id_7371;
    }

    private static String[] id_8515(String var0) {
        int var5 = -1131301689;
        var5 = Integer.rotateLeft(var5 * 903540823, 16) ^ 2029623224;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 2127545540;
        if ((var6 ^ var5) != 2127545540) {
            int var10000 = (-1033998333 ^ var5) + -30075766;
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

    private static String[] s8vhjbe2(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static void id_8214(Cls_517 var0, float var1, float var2) {
        int var3 = -1606895860;
        var3 = Integer.rotateLeft(var3 * 1422034197, 7) ^ -2064083592;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ -1692673828;
        if ((var4 ^ var3) != -1692673828) {
            int var10000 = (992178128 ^ var3) - -1562611315;
        }

        var0.id_8516(var1, var2);
    }
}
