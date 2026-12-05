package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;

@ModuleInfo(name = "XRay", category = ModuleCategory.Cls_213, desc = "Allows you to see ores through walls")
public class XRayModule extends ModuleBase {
    private static XRayModule id_10452;
    private final Cls_350 Cls_711 = new Cls_350(this, "Blocks");
    private final Cls_214 id_10453 = new Cls_214(this, "Cave Air").id_0305(true);
    private final Cls_366 id_3436 = new Cls_366(this, "Refresh")
        .id_0154(Float.intBitsToFloat(583402838 + 548666026))
        .id_0155(Float.intBitsToFloat(Integer.reverse(-1034111704) ^ 1362197059))
        .id_0156(Float.intBitsToFloat(1886384521 ^ 857076105))
        .id_0157(Float.intBitsToFloat(-2083618951 ^ -944472199));
    private long id_10454;
    private boolean id_7693;
    private final Cls_255<Cls_832> Cls_119 = this::id_10455;
    private static final int id_10456 = 217340925;
    private static final int id_9464 = -1270234396;
    private static final int id_0170 = 666407653;
    private static final int id_10457 = -99397901;
    private static final int puvicef2me = 855733800;
    private static final int u0v2nsb2w = 159577919;

    public XRayModule() {
        id_10452 = this;
        Cls_350 var10000 = this.Cls_711;
        class_2248[] var10001 = new class_2248[197504102 + -197504081];
        var10001[0] = class_2246.field_10442;
        var10001[1] = class_2246.field_29029;
        var10001[2] = class_2246.field_22109;
        var10001[3] = class_2246.field_10013;
        var10001[4] = class_2246.field_29220;
        var10001[5] = class_2246.field_10571;
        var10001[378044883 ^ 378044885] = class_2246.field_29026;
        var10001[27636880 ^ 27636887] = class_2246.field_10212;
        var10001[-349715150 + 349715158] = class_2246.field_29027;
        var10001[Integer.reverse(1766736759) ^ -289246561] = class_2246.field_10090;
        var10001[1448557375 + -1448557365] = class_2246.field_29028;
        var10001[Integer.rotateLeft(-2039369 ^ -1478434377, 5)] = class_2246.field_10080;
        var10001[Integer.reverse(-887603135) ^ -2113791777] = class_2246.field_29030;
        var10001[931388519 + -931388506] = class_2246.field_10418;
        var10001[Integer.reverse(-1789667313) ^ -266614105] = class_2246.field_29219;
        var10001[-437166533 - -437166548] = class_2246.field_27120;
        var10001[Integer.reverse(525228498) ^ 1268413160] = class_2246.field_29221;
        var10001[1185437572 - 1185437555] = class_2246.field_10260;
        var10001[420169546 + -420169528] = class_2246.field_10034;
        var10001[1680969206 - 1680969187] = class_2246.field_10443;
        var10001[-706743330 + 706743350] = class_2246.field_10380;
        var10000.id_3436(var10001);
    }



    @Override
    public void nt() {
        try {
            int var1 = 738604810;
            var1 = Integer.rotateLeft(var1 * -1061701677, 23) ^ 137538689;
            var1 = System.identityHashCode(this) ^ var1;
            int var2 = var1 ^ -1308045887;
            if ((var2 ^ var1) != -1308045887) {
                int var10000 = (-1643185461 ^ var1) - -1997599971;
            }

            if ((870 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_7693 = true;
        this.id_10454 = 0L;
    }

    @Override
    public void nc() {
        int var3 = 0;
        int var1 = -1521312427;
        var1 = Integer.rotateLeft(var1 * 863427949, 11) ^ -1243735361;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 27);
        int var2 = (var1 ^ 2102498901) + -932490915 - -932490915;

        while (true) {
            var3 = var2 ^ var1;
            switch (var3 & 7) {
                case 1:
                    if (var3 == -1611382471) {
                        int var66 = (Integer.rotateRight(1014498943 ^ var1, 10) - 1457940636) * 1014498943;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 1565310252));
                        var66 = Integer.rotateRight(-105658261 ^ var1, 18) + 1092805680;

                        try {
                            var3 -= 2;
                            var2 = (var1 ^ 2102498901) + 368920198 - 368920198;
                        } catch (IllegalArgumentException var7) {
                            var2 = (var1 ^ 2102498901) + 64711551 - 64711551;
                        }
                        continue;
                    }

                    if (var3 == -854810175) {
                        int var65 = Integer.rotateLeft(358571560 ^ var1, 5) + -1695939053;
                        Cls_834.id_0022();
                        throw null;
                    }
                    break;
                case 2:
                    if (var3 == -579251958) {
                        int var60 = (Integer.rotateLeft(1957941053 ^ var1, 17) - 639874974) * 1957941053;
                        var60 = (int)(-5331873830533797041L ^ var1 ^ 4571297770240524755L);
                        var2 = (int)(var1 ^ 1651200805 ^ 8643002878861656199L ^ 8643002878861656199L);
                        var60 = (Integer.rotateRight(-2049564450 ^ var1, 3) - 961255965) * -2049564449;
                        var60 = (int)(7017587312988252928L ^ var1 ^ 686017551941463831L);
                        var2 = var1 ^ 2102498901;
                        var3--;
                        continue;
                    }
                    break;
                case 3:
                    if (var3 == -1214442845) {
                        int var58 = (Integer.rotateRight(-289905677 ^ var1, 16) + -323896920) * -289905677;
                        var2 = var1 ^ 2102498901;
                        var58 = Integer.rotateLeft(-1502341500 ^ var1, 7) - 745298231;
                        var3 += 4;
                        continue;
                    }
                    break;
                case 5:
                    if (var3 == -2130217611) {
                        int var55 = (Integer.rotateRight(-567313669 ^ var1, 14) + -333610080) * -567313669;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 1175460026));
                        var55 = Integer.rotateRight(-912933206 ^ var1, 12) + 1837086161;
                        var55 = (int)(7731290570729943565L ^ var1 ^ -2094319043342402745L);
                        var2 = var1 ^ 2102498901 ^ -2068805668 ^ -2068805668;
                        var3 += 4;
                        continue;
                    }

                    if (var3 == -126539355) {
                        int var53 = Integer.rotateLeft(1028798880 ^ var1, 10) + 1901238683;
                        var53 = (int)(8225130125263577156L ^ var1 ^ -1298536608077756006L);
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 2102498901));
                        var3 -= 2;
                        continue;
                    }

                    if (var3 == 1517833013) {
                        int var50 = Integer.rotateLeft(509281992 ^ var1, 6) + -1318882957;
                        var2 = (var1 ^ 1734339149) + -938073205 - -938073205;
                        var50 = (Integer.rotateRight(-1601110633 ^ var1, 7) - 1978422404) * -1601110633;
                        var2 = Integer.reverse(Integer.reverse(var1 ^ 2102498901));
                        var50 = (Integer.rotateRight(883852314 ^ var1, 9) + 1702862433) * 883852315;
                        var3++;
                        continue;
                    }

                    if (var3 == 1040360973) {
                        int var49 = Integer.rotateRight(456748835 ^ var1, 6) + 1347556472;
                        this.id_7693 = true;
                        this.id_10458();
                        return;
                    }

                    if (var3 == 2102498901) {
                        int var46 = Integer.rotateLeft(820582728 ^ var1, 9) + -258494733;
                        if (id_10459()) {
                            try {
                                var3 -= 2;
                                if ((7525152506439689783L ^ var1 | 1L) == 0L) {
                                    throw new IllegalArgumentException();
                                }

                                var2 = Integer.reverse(Integer.reverse(var1 ^ 1040360973));
                            } catch (IllegalArgumentException var8) {
                                var2 = Integer.reverse(Integer.reverse(var1 ^ 1040360973));
                            }

                            var3 += 4;
                        } else {
                            var46 = (int)(6993239836832173335L ^ var1 ^ 601250684541169608L);
                            var2 = Integer.reverse(Integer.reverse(var1 ^ -1168076392));
                            var46 = (int)(-8184783236385213285L ^ var1 ^ 7166638694480261378L);
                            var2 = (var1 ^ -854810175) + -240317231 - -240317231;
                            var3 += 4;
                        }
                        continue;
                    }

                    if (var3 == 1943121061) {
                        int var43 = Integer.rotateRight(-995266901 ^ var1, 11) + -715258384;
                        var2 = var1 ^ -340035502;
                        var43 = Integer.rotateLeft(-1401746944 ^ var1, 8) + -431237829;
                        var2 = (int)(var1 ^ -30431971 ^ -4003357599121299747L ^ -4003357599121299747L);
                        var43 = (Integer.rotateRight(1641453243 ^ var1, 15) + -581312544) * 1641453243;
                        var2 = var1 ^ 2102498901;
                        var3 -= 5;
                        continue;
                    }
                    break;
                case 6:
                    if (var3 == 1694193278) {
                        int var40 = (Integer.rotateLeft(-24673551 ^ var1, 18) + -691635606) * -24673551;
                        var40 = (int)(4338423071394556751L ^ var1 ^ -6563852308432955973L);
                        var2 = var1 ^ 1640406120;
                        var40 = (Integer.rotateRight(-715289381 ^ var1, 13) + -625889856) * -715289381;

                        try {
                            var3 += 4;
                            var2 = Integer.reverse(Integer.reverse(var1 ^ 2102498901));
                        } catch (UnsupportedOperationException var5) {
                            var2 = (var1 ^ 2102498901) + 2136279714 - 2136279714;
                        }

                        var3 -= 3;
                        continue;
                    }
                    break;
                case 7:
                    if (var3 == 1599710807) {
                        int var38 = Integer.rotateRight(-2145394749 ^ var1, 3) + -2009483304;
                        var2 = (int)(var1 ^ -781088564 ^ -6124362243857350957L ^ -6124362243857350957L);
                        var38 = (Integer.rotateLeft(-471418212 ^ var1, 15) - -1655818209) * -471418211;
                        var2 = (var1 ^ 2102498901) + 1054956000 - 1054956000;
                        var3 -= 3;
                        continue;
                    }

                    if (var3 == -995490441) {
                        int var35 = (Integer.rotateRight(-380098597 ^ var1, 16) + 1175089856) * -380098597;
                        var2 = var1 ^ -52189999;
                        var35 = (Integer.rotateLeft(1767094393 ^ var1, 16) + -981404190) * 1767094393;
                        var35 = (int)(-6061539141482124465L ^ var1 ^ -3316756977098884589L);

                        try {
                            var3++;
                            if ((-5282239771066847923L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = var1 ^ 2102498901 ^ -1827451314 ^ -1827451314;
                        } catch (NoSuchElementException var6) {
                            var2 = (var1 ^ 2102498901) + -1108502841 - -1108502841;
                        }

                        var3 += 5;
                        continue;
                    }

                    if (var3 == 694996895) {
                        int var10000 = Integer.rotateRight(528403495 ^ var1, 6) - -726116364;

                        try {
                            if ((-5562664961865228749L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(Integer.reverse(var1 ^ 2102498901));
                        } catch (NoSuchElementException var4) {
                            var2 = Integer.reverse(Integer.reverse(var1 ^ 2102498901));
                        }

                        var3 -= 5;
                        continue;
                    }
            }

            int var64 = Integer.rotateRight(1549581378 ^ var1, 14) + 865626937;
            var2 = (int)(var1 ^ 2102498901 ^ -220125633796823740L ^ -220125633796823740L);
        }
    }

    private static String[] eoyaop6avc8fo(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite wvbgdjbs4rtj(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ puvicef2me ^ var1.hashCode() ^ var5 + u0v2nsb2w + var8 * -905956737) + puvicef2me) ^ u0v2nsb2w
                );
            }

            String[] var9 = eoyaop6avc8fo(new String(var7));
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

    public static XRayModule id_10460() {
        int var0 = -374193016;
        var0 = Integer.rotateLeft(var0 * -1419163165, 8) ^ -1062617729;
        int var1 = var0 ^ -1577293632;
        if ((var1 ^ var0) != -1577293632) {
            int var10000 = (1213082696 ^ var0) - 139012447;
        }

        return id_10452;
    }

    public boolean id_8391() {
        return this.id_0007();
    }

    public boolean id_10461(class_2680 var1) {
        if (!this.id_0007() || var1 == null) {
            return true;
        } else {
            return var1.method_26215() ? this.id_10453.id_0179() : this.Cls_711.id_5811(var1.method_26204());
        }
    }

    private static CallSite id_7081(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1140880449;
            var15 = Integer.rotateLeft(var15 * -2025074789, 5) ^ 257076290;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -580492440;
            if ((var16 ^ var15) != -580492440) {
                int var10000 = (-1721362647 ^ var15) + 762550939;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0170 ^ var1.hashCode()) + var5 + id_10457 + var8 ^ id_0170, 19) + id_10457);
            }

            String[] var9 = id_10462(new String(var7));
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

    private void id_10455(Cls_832 var1) {
        int var4 = 0;
        int var2 = 1827432350;
        var2 = Integer.rotateLeft(var2 * -687628307, 12) ^ -1827853681;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 29);
        int var3 = var2 ^ 5593461 ^ 500636640 ^ 500636640;

        while (true) {
            switch (var3 ^ var2) {
                case -2126480080:
                    int var46 = (Integer.rotateRight(-884570221 ^ var2, 12) + -1578628600) * -884570221;
                    var3 = (var2 ^ 5593461) + 1549543733 - 1549543733;
                    var46 = Integer.rotateRight(258057834 ^ var2, 4) + -516897263;
                    var4++;
                    break;
                case -1840342263:
                    Cls_159.id_2986(-1088193152, var2);
                    int var44 = (int)(2383534747781069845L ^ var2 ^ -792015441327427591L);
                    var3 = (var2 ^ -58688355) + 1939047171 - 1939047171;
                    var44 = Integer.rotateLeft(123687976 ^ var2, 3) + -387395565;

                    try {
                        if ((-27716106881240585L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ 5593461;
                    } catch (NoSuchElementException var10) {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 5593461));
                    }

                    var4 -= 2;
                    break;
                case -746358798:
                    int var43 = (Integer.rotateRight(-968507905 ^ var2, 11) - 114270492) * -968507905;
                    if (!((float)(System.currentTimeMillis() - this.id_10454) < this.id_3436.id_0175())) {
                        try {
                            var4 += 4;
                            if ((5729349855590320641L ^ var2 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var3 = (int)(var2 ^ 929279080 ^ 7436637453008858129L ^ 7436637453008858129L);
                        } catch (IllegalArgumentException var12) {
                            var3 = (int)(var2 ^ 929279080 ^ 8146178635892815509L ^ 8146178635892815509L);
                        }

                        var4++;
                    } else {
                        try {
                            var4--;
                            var3 = var2 ^ 511000036 ^ -1171140651 ^ -1171140651;
                        } catch (IllegalStateException var11) {
                            var3 = Integer.reverse(Integer.reverse(var2 ^ 511000036));
                        }

                        var4 -= 2;
                    }
                    break;
                case 5593461:
                    int var39 = Integer.rotateRight(403140995 ^ var2, 6) + -314286568;
                    if (this.id_7693) {
                        var39 = (int)(2645622652621617697L ^ var2 ^ -4980160084355717953L);
                        var3 = var2 ^ 929279080 ^ 1872686201 ^ 1872686201;
                        var4 += 2;
                    } else {
                        var3 = Integer.reverse(Integer.reverse(var2 ^ 108125171));
                        var39 = Integer.rotateLeft(743255689 ^ var2, 8) + 1639334354;
                        var39 = (int)(-1225119062370751665L ^ var2 ^ -281330828251205586L);
                        var3 = (var2 ^ -746358798) + 212351385 - 212351385;
                        var4 -= 5;
                    }
                    break;
                case 22741518:
                    int var38 = (Integer.rotateLeft(66714136 ^ var2, 3) + 2141382691) * 66714137;
                    var3 = (int)(var2 ^ 5593461 ^ 7715696236719898297L ^ 7715696236719898297L);
                    var4 += 2;
                    break;
                case 132442286:
                    int var34 = (Integer.rotateLeft(904486097 ^ var2, 9) + -1952457590) * 904486097;
                    var34 = (int)(-622637027366212785L ^ var2 ^ 1776814201457099622L);
                    var3 = (int)(var2 ^ 301218097 ^ -187840295953295969L ^ -187840295953295969L);
                    var34 = Integer.rotateLeft(1279368557 ^ var2, 12) - 1078964078;
                    var34 = (int)(-8146110881624429745L ^ var2 ^ -7219126054215438281L);

                    try {
                        var4 -= 4;
                        var3 = var2 ^ 5593461;
                    } catch (IllegalStateException var8) {
                        var3 = (var2 ^ 5593461) + -450640313 - -450640313;
                    }

                    var4 -= 5;
                    break;
                case 511000036:
                    int var33 = (Integer.rotateLeft(-2046301700 ^ var2, 3) - 1062401215) * -2046301699;
                    return;
                case 907695941:
                    int var29 = (Integer.rotateRight(690402175 ^ var2, 8) - 875420) * 690402175;
                    var3 = (var2 ^ -1952250208) + 1266528034 - 1266528034;
                    var29 = (Integer.rotateLeft(1351431637 ^ var2, 13) - -982047738) * 1351431637;
                    var29 = (int)(-7908430999236318385L ^ var2 ^ -3845929933314946642L);
                    var3 = (int)(var2 ^ 5593461 ^ 4600403621616973312L ^ 4600403621616973312L);
                    var29 = (Integer.rotateLeft(-1941015504 ^ var2, 4) + 31305995) * -1941015503;
                    var4 += 4;
                    break;
                case 929279080:
                    int var28 = (Integer.rotateLeft(-1932695696 ^ var2, 4) + 289220043) * -1932695695;
                    this.id_10458();
                    return;
                case 1027360029:
                    int var26 = (Integer.rotateLeft(1068158492 ^ var2, 10) - -1173580641) * 1068158493;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ -1467707755));
                    var26 = Integer.rotateRight(1046057286 ^ var2, 10) - -1858718027;

                    try {
                        var4 += 4;
                        if ((-4332918740531435205L ^ var2 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var3 = var2 ^ 5593461 ^ -1328997478 ^ -1328997478;
                    } catch (IllegalArgumentException var6) {
                        var3 = var2 ^ 5593461 ^ 516751115 ^ 516751115;
                    }

                    var4 -= 4;
                    break;
                case 1327100779:
                    int var25 = Integer.rotateRight(837935182 ^ var2, 9) - 279431341;

                    try {
                        var4 -= 3;
                        if ((-4633559486785664929L ^ var2 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var3 = (int)(var2 ^ 5593461 ^ 1104687426984843128L ^ 1104687426984843128L);
                    } catch (ArithmeticException var5) {
                        var3 = var2 ^ 5593461 ^ -433420864 ^ -433420864;
                    }

                    var4 -= 2;
                    break;
                case 1440631551:
                    int var24 = (Integer.rotateRight(1543149522 ^ var2, 14) + 666239401) * 1543149523;

                    try {
                        var4 -= 4;
                        if ((-2570977349551638005L ^ var2 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var3 = var2 ^ 5593461 ^ 832601169 ^ 832601169;
                    } catch (UnsupportedOperationException var7) {
                        var3 = (int)(var2 ^ 5593461 ^ -6497802182682642891L ^ -6497802182682642891L);
                    }
                    break;
                case 1934978919:
                    int var23 = Integer.rotateLeft(-1357604796 ^ var2, 8) - 937168759;
                    var3 = var2 ^ 5593461;
                    var4++;
                    break;
                case 2057082942:
                    int var21 = (Integer.rotateRight(60763867 ^ var2, 3) + 1956924352) * 60763867;
                    var3 = Integer.reverse(Integer.reverse(var2 ^ 1984052550));
                    var21 = Integer.rotateLeft(-1394655960 ^ var2, 8) + -211417325;

                    try {
                        var4 -= 3;
                        if ((9114699173820564189L ^ var2 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var3 = var2 ^ 5593461 ^ -743771999 ^ -743771999;
                    } catch (NoSuchElementException var9) {
                        var3 = (var2 ^ 5593461) + -110128444 - -110128444;
                    }

                    var4 -= 5;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-384339074 ^ var2, 16) - 1043635069) * -384339073;
                    var3 = var2 ^ 5593461;
            }
        }
    }

    private void id_10458() {
        int var3 = 0;
        int var1 = 726986585;
        var1 = Integer.rotateLeft(var1 * 163927127, 10) ^ 590791988;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = -757402713 + var1;

        while (true) {
            switch (var2 - var1) {
                case -2028106860:
                    int var61 = (Integer.rotateRight(603244254 ^ var1, 7) - 1593947165) * 603244255;
                    var2 = 2000527968 + var1;
                    var61 = (Integer.rotateRight(1078922582 ^ var1, 11) - -839893851) * 1078922583;
                    var61 = (int)(7207289728739196083L ^ var1 ^ 2510151062321718747L);
                    var2 = -757402713 + var1 ^ 2009513558 ^ 2009513558;
                    var3 -= 3;
                    break;
                case -1979543378:
                    int var60 = (Integer.rotateRight(-194054017 ^ var1, 17) - -1647462756) * -194054017;

                    try {
                        var3 += 2;
                        if ((6613805872730863489L ^ var1 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var2 = -757402713 + var1 ^ 1286318787 ^ 1286318787;
                    } catch (ArithmeticException var4) {
                        var2 = -757402713 + var1;
                    }

                    var3 -= 4;
                    break;
                case -1923067641:
                    int var57 = (Integer.rotateLeft(-215482339 ^ var1, 17) - 1983226558) * -215482339;
                    var57 = (int)(3574360707402361679L ^ var1 ^ -6831816486261502236L);
                    var2 = -2036373503 + var1 ^ -1619862728 ^ -1619862728;
                    var57 = Integer.rotateRight(1046598986 ^ var1, 10) + -1841925327;

                    try {
                        var3 -= 3;
                        var2 = -757402713 + var1 ^ 1426457591 ^ 1426457591;
                    } catch (UnsupportedOperationException var7) {
                        var2 = -757402713 + var1;
                    }

                    var3 -= 5;
                    break;
                case -1603651648:
                    int var56 = Integer.rotateRight(-1268223509 ^ var1, 9) + -586978640;
                    this.id_7693 = false;
                    this.id_10454 = System.currentTimeMillis();
                    return;
                case -1376287331:
                    int var53 = Integer.rotateLeft(-579231156 ^ var1, 14) - -703052177;
                    var53 = (int)(-8777422952804261442L ^ var1 ^ 6185766416388104625L);
                    var2 = 956382646 + var1;
                    var53 = (int)(7023962612093263897L ^ var1 ^ -4828071759060832475L);
                    var2 = (int)(-757402713 + var1 ^ 6934838284973154050L ^ 6934838284973154050L);
                    var3 -= 2;
                    break;
                case -1272129887:
                    int var49 = (Integer.rotateLeft(272062832 ^ var1, 5) + -82742325) * 272062833;
                    var2 = (int)(-1340233135 + var1 ^ -6112976562920802255L ^ -6112976562920802255L);
                    var49 = Integer.rotateRight(1435915402 ^ var1, 13) + 1636948977;
                    var2 = -757402713 + var1 ^ 2129017014 ^ 2129017014;
                    var49 = Integer.rotateLeft(2136127329 ^ var1, 18) + 1868682234;
                    var49 = (int)(-4764780522162033841L ^ var1 ^ -3474382964056861167L);
                    var3 -= 5;
                    break;
                case -942640275:
                    int var46 = (Integer.rotateRight(1122388530 ^ var1, 11) + 507550537) * 1122388531;
                    var2 = -593533100 + var1 + 525210748 - 525210748;
                    var46 = Integer.rotateLeft(-1676587063 ^ var1, 6) + -361346926;
                    var46 = (int)(6819542699525598031L ^ var1 ^ 4510499175271043222L);

                    try {
                        var3 += 2;
                        if ((-3982911544952548459L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(Integer.reverse(-757402713 + var1));
                    } catch (NoSuchElementException var6) {
                        var2 = -757402713 + var1 ^ 385007389 ^ 385007389;
                    }

                    var3 -= 2;
                    break;
                case -757402713:
                    int var45 = (Integer.rotateRight(-2015466446 ^ var1, 3) + 2018294089) * -2015466445;
                    if (!id_6735()) {
                        try {
                            var3 += 2;
                            if ((8833836353070124469L ^ var1 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var2 = (int)(14723274 + var1 ^ 5366487587556451873L ^ 5366487587556451873L);
                        } catch (IllegalStateException var10) {
                            var2 = 14723274 + var1 ^ -2009956871 ^ -2009956871;
                        }

                        var3 -= 5;
                    } else {
                        try {
                            var3 += 4;
                            if ((-2146620157518865139L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = 1685325762 + var1 ^ -754612273 ^ -754612273;
                        } catch (NoSuchElementException var9) {
                            var2 = 1685325762 + var1 + 2081567942 - 2081567942;
                        }
                    }
                    break;
                case -744256245:
                    int var40 = (Integer.rotateLeft(-1805860647 ^ var1, 5) + -73860734) * -1805860647;
                    var40 = (int)(6264066057918802767L ^ var1 ^ 2357778553387941901L);
                    var2 = -1770199920 + var1 ^ 2022066232 ^ 2022066232;
                    var40 = Integer.rotateRight(769845903 ^ var1, 8) - -1831336308;
                    var40 = (int)(-2311418809573965919L ^ var1 ^ -7143433672997989879L);
                    var2 = 1558796342 + var1;
                    var40 = (int)(-3389657517859245919L ^ var1 ^ -750835346041467846L);
                    var2 = -757402713 + var1;
                    break;
                case -172382237:
                    int var38 = (Integer.rotateRight(1408880062 ^ var1, 13) - 798853437) * 1408880063;
                    var38 = (int)(-1895184926338371044L ^ var1 ^ 2000529974542362292L);
                    var2 = Integer.reverse(Integer.reverse(-757402713 + var1));
                    break;
                case 14723274:
                    int var35 = Integer.rotateRight(-1479387121 ^ var1, 7) - 1456883980;
                    if (mc.field_1769 != null) {
                        var2 = Integer.reverse(Integer.reverse(-520271498 + var1));
                        var35 = Integer.rotateRight(343253546 ^ var1, 5) + 2124169809;
                        var2 = (int)(1200080812 + var1 ^ -9101865491332704651L ^ -9101865491332704651L);
                        var3 += 4;
                    } else {
                        var35 = (int)(6331043938893984538L ^ var1 ^ 4082050060929663593L);
                        var2 = -1603651648 + var1 + -2123004136 - -2123004136;
                        var3 += 5;
                    }
                    break;
                case 490751341:
                    int var34 = (Integer.rotateLeft(-2040043792 ^ var1, 3) + 1256396363) * -2040043791;

                    try {
                        var3 += 3;
                        var2 = -757402713 + var1;
                    } catch (IllegalArgumentException var5) {
                        var2 = Integer.reverse(Integer.reverse(-757402713 + var1));
                    }

                    var3--;
                    break;
                case 1181441091:
                    int var32 = Integer.rotateRight(1809861578 ^ var1, 16) + 344378545;
                    var2 = Integer.reverse(Integer.reverse(1801457781 + var1));
                    var32 = Integer.rotateLeft(1367541548 ^ var1, 13) - -482640497;
                    var2 = -757402713 + var1 ^ 2119529394 ^ 2119529394;
                    break;
                case 1200080812:
                    int var30 = (Integer.rotateLeft(-1692319687 ^ var1, 6) + -849058270) * -1692319687;
                    var30 = (int)(6454764392567597903L ^ var1 ^ 2411821748916395766L);
                    mc.field_1769.method_3279();

                    try {
                        var3 -= 2;
                        if ((-2128482000163341151L ^ var1 | 1L) == 0L) {
                            throw new UnsupportedOperationException();
                        }

                        var2 = -1603651648 + var1;
                    } catch (UnsupportedOperationException var8) {
                        var2 = -1603651648 + var1 + -308879183 - -308879183;
                    }

                    var3 -= 3;
                    break;
                case 1234080515:
                    int var28 = Integer.rotateLeft(1523789124 ^ var1, 14) - 66067063;
                    var2 = (int)(1762071142 + var1 ^ 487342504045555648L ^ 487342504045555648L);
                    var28 = (Integer.rotateRight(-1500387366 ^ var1, 7) + 805876385) * -1500387365;
                    var2 = Integer.reverse(Integer.reverse(-757402713 + var1));
                    var3 += 2;
                    break;
                case 1682188803:
                    int var25 = (Integer.rotateLeft(-369755855 ^ var1, 16) + 1495714858) * -369755855;
                    var25 = (int)(3118556976696847183L ^ var1 ^ 6010197851185478495L);
                    var2 = -1313808512 + var1 ^ 307713074 ^ 307713074;
                    var25 = Integer.rotateRight(1835586766 ^ var1, 16) - 1141859373;
                    var2 = -757402713 + var1 + 1704732250 - 1704732250;
                    break;
                case 1685325762:
                    int var24 = Integer.rotateRight(1052744718 ^ var1, 10) - -1651407635;
                    throw null;
                default:
                    int var10000 = Integer.rotateLeft(1622844832 ^ var1, 15) + -1158173285;
                    var2 = -757402713 + var1;
            }
        }
    }

    private static boolean id_10459() {
        int var0 = Cls_159.id_2988(1419621523);
        int var1 = var0 ^ 1578242742;
        if ((var1 ^ var0) != 1578242742) {
            int var10000 = Integer.rotateLeft(177186341 ^ var0, 4) - 1271053750;
            var10000 = (int)(-4018046392704111793L ^ var0 ^ -1350935739751711317L);
        }

        return Cls_834.id_0021();
    }

    private static String[] id_10462(String var0) {
        int var1 = 1324010304;
        var1 = Integer.rotateLeft(var1 * 1438799423, 12) ^ -160687848;
        int var2 = var1 ^ 674345710;
        if ((var2 ^ var1) != 674345710) {
            int var10000 = (1725659566 ^ var1) - -771184672;
        }

        return var0.split("\b\u001b", -1);
    }

    private static String id_10463(String var0, int var1, int var2, int var3) {
        int var6 = Cls_159.id_2988(2102445666);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var2 ^ var6, 5);
        int var7 = var6 ^ -1203870304;
        if ((var7 ^ var6) != -1203870304) {
            int var10000 = Integer.rotateRight(-982604862 ^ var6, 11) + -322735175;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1561550734) + id_10456 ^ Integer.reverse(var2 + var5 * 365205777), 20) - id_9464);
        }

        return new String(var4);
    }

    private static boolean id_6735() {
        int var0 = Cls_159.id_2988(-1707848412);
        int var1 = var0 ^ -698209158;
        if ((var1 ^ var0) != -698209158) {
            int var10000 = (Integer.rotateRight(1280729438 ^ var0, 12) - 1121151389) * 1280729439;
        }

        return Cls_834.id_0025();
    }
}
