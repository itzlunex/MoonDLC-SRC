package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class Cls_772 implements Cls_412 {
    public static final Cls_772 id_4832 = new Cls_772(0.0F, 0.0F);
    private float id_9937;
    private float id_11160;
    private static final int Cls_088 = -2134186995;
    private static final int id_5722 = 1036521192;
    private static final int ushktrr02 = 857789477;
    private static final int eb01oujn = 1050869390;

    public Cls_772(float var1, float var2) {
        this.id_9937 = var1;
        this.id_11160 = var2;
    }



    public void id_7742(float var1) {
        int var2 = 1318497715;
        var2 = Integer.rotateLeft(var2 * 1195197165, 26) ^ 1076996544;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 5);
        int var3 = var2 ^ -1165248530;
        if ((var3 ^ var2) != -1165248530) {
            int var10000 = (-199419299 ^ var2) + 1000343910;
        }

        this.id_9937 = var1;
    }

    public void id_2410(float var1) {
        int var2 = Cls_139.id_2769(36008736);
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 799751596;
        if ((var3 ^ var2) != 799751596) {
            int var10000 = Integer.rotateLeft(764300940 ^ var2, 8) - -2003230161;
        }

        this.id_11160 = var1;
    }

    private static CallSite bpao0wues2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ ushktrr02 ^ var1.hashCode() ^ var5 + eb01oujn + var8 * -250324731) + ushktrr02) ^ eb01oujn
                );
            }

            String[] var9 = xuasee0w4j(new String(var7));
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

    private static String[] xuasee0w4j(String var0) {
        return var0.split("\u0001\u001e", -1);
    }

    public float id_0036() {
        int var1 = Cls_139.id_2769(-1751425967);
        int var2 = var1 ^ -263207625;
        if ((var2 ^ var1) != -263207625) {
            int var10000 = Integer.rotateRight(1741986150 ^ var1, 15) - -1759759723;
        }

        return this.id_9937;
    }

    public class_243 id_9718() {
        int var3 = 0;
        int var1 = -1532632761;
        var1 = Integer.rotateLeft(var1 * 663372213, 6) ^ -506205626;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 12);
        int var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 + -1347723231 - -1347723231;

        while (true) {
            switch (var2 - 2129609656 ^ 2129609656 ^ var1) {
                case -2109961512:
                    int var48 = (Integer.rotateRight(-1690568461 ^ var1, 6) + -794770264) * -1690568461;

                    try {
                        var3 -= 3;
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1956937039 ^ 2129609656) + 2129609656));
                    } catch (UnsupportedOperationException var6) {
                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1956937039 ^ 2129609656) + 2129609656));
                    }

                    var3 += 5;
                    break;
                case -2071854104:
                    int var45 = (Integer.rotateLeft(672165340 ^ var1, 8) - -564466465) * 672165341;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 2055850045 ^ 2129609656) + 2129609656));
                    var45 = (Integer.rotateRight(1979049426 ^ var1, 17) + 1294234537) * 1979049427;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 + 2123747410 - 2123747410;
                    var45 = Integer.rotateRight(-619388242 ^ var1, 14) - -1947921843;
                    break;
                case -1333666641:
                    int var44 = Integer.rotateRight(-1050386586 ^ var1, 11) - 1870998677;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ -1350055240 ^ -1350055240;
                    var3 += 3;
                    break;
                case -1311296601:
                    int var42 = (Integer.rotateLeft(-991814767 ^ var1, 11) + -608242230) * -991814767;
                    var42 = (int)(455063313371687759L ^ var1 ^ -7626701820492406416L);

                    try {
                        var3 -= 2;
                        if ((1384203485519084069L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 + 1962004073 - 1962004073;
                    } catch (IllegalArgumentException var7) {
                        var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656;
                    }

                    var3++;
                    break;
                case -1165385669:
                    int var40 = Integer.rotateLeft(608408193 ^ var1, 7) + 1754029274;
                    var40 = (int)(-1805595196779074737L ^ var1 ^ -8932745712429932493L);
                    return id_11161(mc.field_1724, this.id_11160, this.id_9937);
                case -901830456:
                    int var36 = Integer.rotateRight(158937475 ^ var1, 4) + 705338904;
                    var2 = (var1 ^ 1898428003 ^ 2129609656) + 2129609656 ^ 1481805792 ^ 1481805792;
                    var36 = Integer.rotateLeft(-164767703 ^ var1, 17) + -739587022;
                    var36 = (int)(3791879240208935759L ^ var1 ^ 1249893045054850287L);
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1696160887 ^ 2129609656) + 2129609656));
                    var36 = (Integer.rotateRight(1082217435 ^ var1, 11) + -737753408) * 1082217435;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656;
                    var3 -= 2;
                    break;
                case -815195254:
                    int var32 = (Integer.rotateRight(-847654058 ^ var1, 12) - -434227547) * -847654057;
                    var2 = Integer.reverse(Integer.reverse((var1 ^ 1856844294 ^ 2129609656) + 2129609656));
                    var32 = Integer.rotateRight(-469733278 ^ var1, 15) + -1603585255;
                    var32 = (int)(180649709904134542L ^ var1 ^ 7681095365729954002L);
                    var2 = (int)((var1 ^ 499853297 ^ 2129609656) + 2129609656 ^ 5194510080786248715L ^ 5194510080786248715L);
                    var32 = (int)(-3955377289819124500L ^ var1 ^ -6345673107830849562L);
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ 1569290383 ^ 1569290383;
                    var3 += 2;
                    break;
                case -371107754:
                    int var30 = Integer.rotateRight(535567971 ^ var1, 6) + -504017608;
                    var2 = (var1 ^ -612490316 ^ 2129609656) + 2129609656;
                    var30 = Integer.rotateLeft(-527548088 ^ var1, 15) + 899122931;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 + 427395205 - 427395205;
                    break;
                case -260945798:
                    int var29 = Integer.rotateRight(-805951710 ^ var1, 12) + 858545241;

                    try {
                        var3++;
                        if ((6262307930560040575L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = Integer.reverse(Integer.reverse((var1 ^ 1956937039 ^ 2129609656) + 2129609656));
                    } catch (IllegalStateException var5) {
                        var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 + -1576021171 - -1576021171;
                    }

                    var3 += 3;
                    break;
                case 166518508:
                    int var28 = Integer.rotateRight(79283079 ^ var1, 3) - -1763947372;

                    try {
                        var3 -= 3;
                        if ((-479724497987434415L ^ var1 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ 1425993036 ^ 1425993036;
                    } catch (IllegalStateException var4) {
                        var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ 1522143626 ^ 1522143626;
                    }
                    break;
                case 523892548:
                    int var26 = (Integer.rotateRight(1696613755 ^ var1, 15) + 1128663328) * 1696613755;
                    var2 = (var1 ^ 1284460067 ^ 2129609656) + 2129609656 ^ 1591001730 ^ 1591001730;
                    var26 = (Integer.rotateRight(-1477314466 ^ var1, 7) - 1521136285) * -1477314465;
                    var2 = (int)((var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ 3733290520194842664L ^ 3733290520194842664L);
                    var3 += 2;
                    break;
                case 554639707:
                    int var23 = Integer.rotateLeft(92942601 ^ var1, 3) + -1340502190;
                    var23 = (int)(-4091345215110714545L ^ var1 ^ -4388613688413117536L);
                    var2 = (int)((var1 ^ -697204023 ^ 2129609656) + 2129609656 ^ -3991009703967953378L ^ -3991009703967953378L);
                    var23 = Integer.rotateLeft(-411254208 ^ var1, 15) + 209265915;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ -167546898 ^ -167546898;
                    var3 += 2;
                    break;
                case 1628966401:
                    int var22 = Integer.rotateRight(-15103313 ^ var1, 18) - -394958228;
                    Cls_834.id_0022();
                    throw null;
                case 1956937039:
                    int var20 = (Integer.rotateLeft(1711290204 ^ var1, 15) - 1583633247) * 1711290205;
                    if (Cls_834.id_0021()) {
                        var2 = (var1 ^ -1295901452 ^ 2129609656) + 2129609656;
                        var20 = Integer.rotateLeft(1793306028 ^ var1, 16) - -168843505;
                        var2 = (var1 ^ -1165385669 ^ 2129609656) + 2129609656 + -749721340 - -749721340;
                    } else {
                        try {
                            var3 += 2;
                            var2 = (var1 ^ 1628966401 ^ 2129609656) + 2129609656;
                        } catch (ArithmeticException var8) {
                            var2 = (var1 ^ 1628966401 ^ 2129609656) + 2129609656 + 886947368 - 886947368;
                        }

                        var3++;
                    }
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-225805698 ^ var1, 17) - 1663202429) * -225805697;
                    var2 = (var1 ^ 1956937039 ^ 2129609656) + 2129609656 ^ -80355086 ^ -80355086;
            }
        }
    }

    public float id_0029() {
        int var1 = Cls_139.id_2769(970215159);
        int var2 = var1 ^ -824622762;
        if ((var2 ^ var1) != -824622762) {
            int var10000 = Integer.rotateLeft(-150138975 ^ var1, 17) + -286096454;
            var10000 = (int)(3872991896617151311L ^ var1 ^ -4735390859720538450L);
        }

        return this.id_11160;
    }

    private static int id_11162(float var0, float var1) {
        int var2 = -774034494;
        var2 = Integer.rotateLeft(var2 * 550114813, 20) ^ -1051826387;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -220613088;
        if ((var3 ^ var2) != -220613088) {
            int var10000 = (587505122 ^ var2) + -52223475;
        }

        return Float.compare(var0, var1);
    }

    private static int id_11163(int var0, int var1) {
        int var2 = Cls_139.id_2769(-843000298);
        var2 = Integer.rotateRight(var0 ^ var2, 29);
        var2 = Integer.rotateRight(var1 ^ var2, 25);
        int var3 = var2 ^ 1894358993;
        if ((var3 ^ var2) != 1894358993) {
            int var10000 = Integer.rotateRight(-1121367609 ^ var2, 10) - -329413036;
        }

        return Integer.rotateLeft(var0, var1);
    }

    public int id_5679() {
        int var3 = 1024410310;
        var3 = Integer.rotateLeft(var3 * 592247577, 27) ^ 512220983;
        var3 = System.identityHashCode(this) ^ var3;
        int var4 = var3 ^ 414735630;
        if ((var4 ^ var3) != 414735630) {
            int var10000 = (632758216 ^ var3) + -953055651;
        }

        int var1 = id_11163(-2123509925 ^ -1167208613, 8);
        int var2 = 1;
        var2 = var2 * (-1960745484 ^ -1960745521) + Float.floatToIntBits(this.id_0036());
        return var2 * (-78164600 ^ -78164557) + Float.floatToIntBits(this.id_0029());
    }

    private static float id_8765(Cls_772 var0) {
        int var1 = Cls_139.id_2769(-388478028);
        int var2 = var1 ^ 337741255;
        if ((var2 ^ var1) != 337741255) {
            int var10000 = (Integer.rotateRight(-50737549 ^ var1, 18) + -1499619544) * -50737549;
        }

        return var0.id_0029();
    }

    private static String[] id_4785(String var0) {
        int var5 = -649411954;
        var5 = Integer.rotateLeft(var5 * -458713201, 22) ^ 2074031501;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 12);
        int var6 = var5 ^ -1944923802;
        if ((var6 ^ var5) != -1944923802) {
            int var10000 = (1431835624 ^ var5) - -1782624341;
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

    public void id_10739(float var1, float var2) {
        int var3 = 691313230;
        var3 = Integer.rotateLeft(var3 * -1757475511, 18) ^ -1836366118;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Float.floatToIntBits(var2) ^ var3;
        int var4 = var3 ^ -525961656;
        if ((var4 ^ var3) != -525961656) {
            int var10000 = (-913118202 ^ var3) - 638194241;
        }

        this.id_9937 += var1;
        this.id_11160 += var2;
    }

    private static float id_4069(float var0, float var1) {
        int var2 = 247417146;
        var2 = Integer.rotateLeft(var2 * 648335393, 21) ^ -1136101301;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 10);
        int var3 = var2 ^ 1980667556;
        if ((var3 ^ var2) != 1980667556) {
            int var10000 = (2024923038 ^ var2) - -103368621;
        }

        return Cls_478.Cls_010(var0, var1);
    }

    private static void id_11164() {
        int var0 = -59359526;
        var0 = Integer.rotateLeft(var0 * -1890205937, 10) ^ 2054173169;
        int var1 = var0 ^ -2040311622;
        if ((var1 ^ var0) != -2040311622) {
            int var10000 = (2048224864 ^ var0) - 1943636755;
        }

        Cls_834.id_0022();
    }

    private static class_243 id_11161(class_746 var0, float var1, float var2) {
        int var3 = Cls_139.id_2769(1697183229);
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 22);
        int var4 = var3 ^ -198920605;
        if ((var4 ^ var3) != -198920605) {
            int var10000 = (Integer.rotateRight(-1861467234 ^ var3, 5) - -1797664931) * -1861467233;
        }

        return var0.method_5631(var1, var2);
    }

    private static float id_11165(Cls_772 var0) {
        int var1 = -1414339916;
        var1 = Integer.rotateLeft(var1 * 610430803, 27) ^ -359094908;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 24);
        int var2 = var1 ^ 275611562;
        if ((var2 ^ var1) != 275611562) {
            int var10000 = (-1142973154 ^ var1) - -588560388;
        }

        return var0.id_0029();
    }

    private static float id_8502(Cls_772 var0) {
        int var1 = Cls_139.id_2769(1337342444);
        int var2 = var1 ^ -944111211;
        if ((var2 ^ var1) != -944111211) {
            int var10000 = (Integer.rotateLeft(-2012465031 ^ var1, 4) + 2111337954) * -2012465031;
            var10000 = (int)(5385907423851899727L ^ var1 ^ -3316756977098868564L);
        }

        return var0.id_0029();
    }

    private static float id_11166(Cls_772 var0) {
        int var1 = 240770493;
        var1 = Integer.rotateLeft(var1 * -412677613, 24) ^ -1782133038;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -998508808;
        if ((var2 ^ var1) != -998508808) {
            int var10000 = (-903730363 ^ var1) - -1190019408;
        }

        return var0.id_0036();
    }

    public Cls_772 id_11167(Cls_772 var1) {
        int var4 = Cls_139.id_2769(-1294381530);
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 19);
        int var5 = var4 ^ 702301131;
        if ((var5 ^ var4) != 702301131) {
            int var10000 = Integer.rotateLeft(-1694167571 ^ var4, 6) - -906342674;
            var10000 = (int)(6464815904530426703L ^ var4 ^ -4985340639039643970L);
        }

        float var2 = id_4069(this.id_9937, var1.id_9937);
        float var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
        return new Cls_772(var2, var3);
    }

    public float id_11168(Cls_772 var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        int var6 = 0;
        int var4 = -765314265;
        var4 = Integer.rotateLeft(var4 * -764962709, 19) ^ 655858851;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 14);
        int var5 = Integer.reverse(Integer.reverse((var4 ^ -1726926505 ^ -1612853680) + -1612853680));

        while (true) {
            var6 = var5 - -1612853680 ^ -1612853680 ^ var4;
            switch (var6 & 7) {
                case 2:
                    if (var6 == 1612646306) {
                        int var67 = Integer.rotateRight(1629968422 ^ var4, 15) - -937341995;
                        id_11164();
                        throw null;
                    }

                    if (var6 == 1947057850) {
                        int var64 = Integer.rotateRight(812141859 ^ var4, 9) + -520161672;
                        var5 = (int)((var4 ^ -962018712 ^ -1612853680) + -1612853680 ^ 4306317291423526784L ^ 4306317291423526784L);
                        var64 = (Integer.rotateRight(-1914836110 ^ var4, 4) + 842867209) * -1914836109;
                        var5 = (int)((var4 ^ 1940008482 ^ -1612853680) + -1612853680 ^ -3124462427756429776L ^ -3124462427756429776L);
                        var64 = (Integer.rotateRight(-1902548301 ^ var4, 4) + 1223789288) * -1902548301;
                        var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        var6--;
                        continue;
                    }

                    if (var6 == 464517794) {
                        int var63 = Integer.rotateLeft(-343815608 ^ var4, 16) + -1995104781;

                        try {
                            var5 = Integer.reverse(Integer.reverse((var4 ^ -1726926505 ^ -1612853680) + -1612853680));
                        } catch (NoSuchElementException var9) {
                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        }

                        var6 += 5;
                        continue;
                    }

                    if (var6 == -2056594446) {
                        int var60 = (Integer.rotateRight(-890834573 ^ var4, 12) + -1772823512) * -890834573;
                        var5 = Integer.reverse(Integer.reverse((var4 ^ 1447295208 ^ -1612853680) + -1612853680));
                        var60 = Integer.rotateLeft(660061924 ^ var4, 7) - -939672361;
                        var5 = (var4 ^ 1404838429 ^ -1612853680) + -1612853680;
                        var60 = (Integer.rotateRight(1369959423 ^ var4, 13) - -407686372) * 1369959423;
                        var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        continue;
                    }

                    if (var6 == 693910354) {
                        int var57 = Integer.rotateLeft(1505800032 ^ var4, 14) + -491594789;
                        var5 = (var4 ^ -102745036 ^ -1612853680) + -1612853680 + 1585091257 - 1585091257;
                        var57 = (Integer.rotateLeft(127030737 ^ var4, 3) + -283769974) * 127030737;
                        var57 = (int)(-4242113857283888305L ^ var4 ^ 768007884926101392L);

                        try {
                            var6 += 3;
                            if ((-8524194372670648485L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        } catch (ArithmeticException var7) {
                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        }

                        var6 += 2;
                        continue;
                    }

                    int var54 = Integer.rotateRight(1879164623 ^ var4, 17) - -1802194356;
                    break;
                case 3:
                    if (var6 == 285574259) {
                        int var53 = (Integer.rotateRight(-1899045866 ^ var4, 4) - 1332364773) * -1899045865;
                        var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680;
                        var6 += 2;
                        continue;
                    }
                    break;
                case 4:
                    if (var6 == 20891220) {
                        int var51 = (Integer.rotateLeft(1866591485 ^ var4, 16) - 2103005662) * 1866591485;
                        var51 = (int)(-5912308492737909937L ^ var4 ^ 8714609427421394487L);

                        try {
                            var6 += 3;
                            if ((-7390169244649894709L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)((var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ -4786229480915392599L ^ -4786229480915392599L);
                        } catch (IllegalStateException var10) {
                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ 418950348 ^ 418950348;
                        }

                        var6 += 4;
                        continue;
                    }

                    if (var6 == 1161539636) {
                        int var49 = (Integer.rotateLeft(289697592 ^ var4, 5) + 463935235) * 289697593;
                        var5 = (var4 ^ -714555778 ^ -1612853680) + -1612853680 ^ -27247153 ^ -27247153;
                        var49 = (Integer.rotateRight(-2143564590 ^ var4, 3) + -1952748375) * -2143564589;

                        try {
                            var6 += 4;
                            if ((5758290773365343443L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (int)((var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ 8134745617071317493L ^ 8134745617071317493L);
                        } catch (IllegalStateException var12) {
                            var5 = (int)((var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ -7077441033524439615L ^ -7077441033524439615L);
                        }
                        continue;
                    }
                    break;
                case 6:
                    if (var6 == -1348122946) {
                        int var47 = Integer.rotateLeft(-1891650611 ^ var4, 4) - 1561617678;
                        var47 = (int)(5588155629934275407L ^ var4 ^ -4138663909093984565L);

                        try {
                            if ((-968611832968948329L ^ var4 | 1L) == 0L) {
                                throw new ArithmeticException();
                            }

                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ -604035917 ^ -604035917;
                        } catch (ArithmeticException var11) {
                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680 + -121399665 - -121399665;
                        }

                        var6 -= 3;
                        continue;
                    }

                    if (var6 == 2065985686) {
                        int var46 = (Integer.rotateRight(-1540090377 ^ var4, 7) - -424916956) * -1540090377;
                        var2 = Cls_478.Cls_010(this.id_9937, var1.id_9937);
                        var3 = Cls_478.Cls_010(this.id_11160, var1.id_11160);
                        return id_11169(var2) + Math.abs(var3);
                    }

                    int var45 = Integer.rotateLeft(-1833041848 ^ var4, 5) + -916477965;
                    break;
                case 7:
                    if (var6 == -1726926505) {
                        int var43 = (Integer.rotateLeft(888783384 ^ var4, 9) + 1855725603) * 888783385;
                        if (Cls_834.id_0021()) {
                            try {
                                var6 -= 4;
                                var5 = (var4 ^ 2065985686 ^ -1612853680) + -1612853680 + -1297902797 - -1297902797;
                            } catch (NoSuchElementException var13) {
                                var5 = Integer.reverse(Integer.reverse((var4 ^ 2065985686 ^ -1612853680) + -1612853680));
                            }

                            var6++;
                        } else {
                            var43 = (int)(-2645462758162025487L ^ var4 ^ 2753474841419193155L);
                            var5 = (var4 ^ 1612646306 ^ -1612853680) + -1612853680 ^ 1430646782 ^ 1430646782;
                            var6 -= 2;
                        }
                        continue;
                    }

                    if (var6 == 1815681807) {
                        int var41 = Integer.rotateLeft(2057065517 ^ var4, 18) - -582233938;
                        var41 = (int)(-5174923974507435185L ^ var4 ^ 671180492937682316L);

                        try {
                            if ((6017309309413287451L ^ var4 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680 + -1877297801 - -1877297801;
                        } catch (IllegalStateException var8) {
                            var5 = Integer.reverse(Integer.reverse((var4 ^ -1726926505 ^ -1612853680) + -1612853680));
                        }

                        var6 += 4;
                        continue;
                    }

                    int var10000 = (Integer.rotateLeft(1472492285 ^ var4, 13) - -1524134946) * 1472492285;
                    var10000 = (int)(-7676705796946334897L ^ var4 ^ 4967614537449113404L);
                    if (var6 == 1247434143) {
                        var10000 = (Integer.rotateRight(1740030327 ^ var4, 15) - -1820390236) * 1740030327;
                        var10000 = (int)(8565001594980328727L ^ var4 ^ 167845235396264040L);
                        var5 = (var4 ^ 1541107436 ^ -1612853680) + -1612853680 ^ 1451592340 ^ 1451592340;
                        var10000 = (int)(-1777658065856504935L ^ var4 ^ 549550979584123769L);
                        var5 = (int)((var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ 8989088179017170651L ^ 8989088179017170651L);
                        var6--;
                        continue;
                    }
            }

            int var55 = Integer.rotateLeft(662395717 ^ var4, 7) - -867324778;
            var55 = (int)(-1888708672292066481L ^ var4 ^ 1693497608350754370L);
            var5 = (var4 ^ -1726926505 ^ -1612853680) + -1612853680 ^ -1485963238 ^ -1485963238;
        }
    }

    public boolean id_11170(Object var1) {
        try {
            int var3 = 1589043695;
            var3 = Integer.rotateLeft(var3 * 460090295, 6) ^ 861784942;
            var3 = Integer.rotateLeft(System.identityHashCode(this) ^ var3, 25);
            var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
            int var4 = var3 ^ -307409719;
            if ((var4 ^ var3) != -307409719) {
                int var10000 = (-1290031834 ^ var3) + 216367753;
            }

            if ((846 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (var1 == this) {
            return true;
        }

        if (var1 instanceof Cls_772 var2) {
            if (!var2.id_6738(this)) {
                return false;
            } else {
                return id_11162(this.id_0036(), id_11171(var2)) != 0 ? false : Float.compare(id_11165(this), id_8502(var2)) == 0;
            }
        } else {
            return false;
        }
    }

    protected boolean id_6738(Object var1) {
        int var2 = -1061249774;
        var2 = Integer.rotateLeft(var2 * -61057185, 14) ^ 70579717;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1319338343;
        if ((var3 ^ var2) != 1319338343) {
            int var10000 = (-1910694795 ^ var2) + 456434317;
        }

        return var1 instanceof Cls_772;
    }

    private static float id_11169(float var0) {
        int var1 = Cls_139.id_2769(1999475477);
        var1 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var1, 4);
        int var2 = var1 ^ -1317748058;
        if ((var2 ^ var1) != -1317748058) {
            int var10000 = (Integer.rotateRight(-967224909 ^ var1, 11) + 154043368) * -967224909;
        }

        return Math.abs(var0);
    }

    private static float id_11171(Cls_772 var0) {
        int var1 = 1250369162;
        var1 = Integer.rotateLeft(var1 * 2051130493, 15) ^ -141392186;
        int var2 = var1 ^ -891926487;
        if ((var2 ^ var1) != -891926487) {
            int var10000 = (-2142153053 ^ var1) + 363904691;
        }

        return var0.id_0036();
    }

    private static CallSite id_11172(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -568927431;
            var15 = Integer.rotateLeft(var15 * -1124157043, 11) ^ 1398849087;
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 20);
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -525839701;
            if ((var16 ^ var15) != -525839701) {
                int var10000 = (1052674450 ^ var15) - -1471363830;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_088 ^ var1.hashCode() ^ var5 + id_5722 + var8 * -1816620467) + Cls_088) ^ id_5722);
            }

            String[] var9 = id_4785(new String(var7));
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

    public String id_11173() {
        int var1 = 1644517597;
        var1 = Integer.rotateLeft(var1 * -573498409, 4) ^ -2045276601;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -895642188;
        if ((var2 ^ var1) != -895642188) {
            int var10000 = (-1466380951 ^ var1) - 1145478620;
        }

        return "Rotation(yaw=" + id_11166(this) + ", pitch=" + id_8765(this) + ")";
    }
}
