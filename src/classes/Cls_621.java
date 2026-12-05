package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.function.ToDoubleFunction;
import java.util.stream.StreamSupport;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public class Cls_621 implements Cls_412 {
    private class_1309 id_9558;
    private Integer id_9559 = null;
    private static final int id_7333 = -383101889;
    private static final int id_1977 = 2130922863;
    private static final int id_7781 = 1398729483;
    private static final int id_9560 = 835450165;
    private static final int yw9gn1omk = 36343150;
    private static final int lldjpvzdv = 672443109;



    public class_1309 id_7741(Cls_720 var1) {
        int var8 = id_0582.id_9561(-339381212);
        var8 = Integer.rotateLeft(System.identityHashCode(this) ^ var8, 15);
        var8 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var8;
        int var9 = var8 ^ 871285303;
        if ((var9 ^ var8) != 871285303) {
            int var10000 = (Integer.rotateRight(-668223981 ^ var8, 14) + 833137544) * -668223981;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            double var2 = id_9562(mc.field_1724).method_1033() * Double.longBitsToDouble(-4136054241012946799L ^ -8747740259440334703L);
            double var4 = var1.id_4590 + Math.min(Double.longBitsToDouble(-187632563719138937L ^ -4797066782332841593L), var2);
            if (var1.id_9563 && this.id_9559 != null) {
                if (mc.field_1687.method_8469(id_6501(this.id_9559)) instanceof class_1309 var7
                    && var7.method_5805()
                    && id_9564(this, var7, var1)
                    && id_2206(this, var7) <= var4
                    && this.id_3984(var7, var1.id_9565)
                    && (var1.id_9566 || mc.field_1724.method_6057(var7))) {
                    this.id_9558 = var7;
                    return this.id_9558;
                }

                this.id_9559 = null;
            }

            ArrayList<class_1309> var10 = new ArrayList<>(
                StreamSupport.<class_1297>stream(mc.field_1687.method_18112().spliterator(), false)
                    .filter(class_1309.class::isInstance)
                    .map(class_1309.class::cast)
                    .filter(e -> this.id_9567(var1, e))
                    .filter(e -> this.id_9568(var1.id_4590, e))
                    .filter(e -> this.id_7945(var1, e))
                    .filter(e -> id_7450(var1, e))
                    .toList()
            );
            if (var10.isEmpty()) {
                this.id_7698();
                return null;
            }

            var10.sort(this.id_9569(var1.Cls_639));
            this.id_9558 = (class_1309)var10.getFirst();
            if (var1.id_9563) {
                this.id_9559 = this.id_9558.method_5628();
            }

            return this.id_9558;
        } else {
            id_9570(this);
            return null;
        }
    }

    public void id_7698() {
        int var3 = 0;
        int var1 = -943996208;
        var1 = Integer.rotateLeft(var1 * 2147101321, 17) ^ -100885398;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ -2041622187526975769L ^ -2041622187526975769L);

        while (true) {
            switch (Integer.reverse(var2) ^ var1 ^ 1141819007) {
                case -2093739108:
                    int var44 = (Integer.rotateRight(768996754 ^ var1, 8) + -1857659927) * 768996755;
                    var2 = (int)(Integer.reverse(var1 ^ 882542679 ^ 1141819007) ^ -4606479123073029282L ^ -4606479123073029282L);
                    var44 = Integer.rotateRight(-140103418 ^ var1, 17) - 25005813;

                    try {
                        var3 -= 5;
                        if ((6676517954467086981L ^ var1 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ -1872416232675102498L ^ -1872416232675102498L);
                    } catch (IllegalArgumentException var7) {
                        var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007) + -1927384604 - -1927384604;
                    }

                    var3 += 2;
                    break;
                case -1842057521:
                    int var43 = (Integer.rotateRight(1994284026 ^ var1, 17) + 1766507137) * 1994284027;
                    this.id_9558 = null;
                    this.id_9559 = null;
                    return;
                case -1449082314:
                    int var42 = Integer.rotateLeft(-792961396 ^ var1, 13) - 1261244975;

                    try {
                        var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ 383466970 ^ 1141819007)));
                    } catch (IllegalStateException var6) {
                        var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007) + 1045010118 - 1045010118;
                    }

                    var3 -= 2;
                    break;
                case -113028240:
                    int var38 = Integer.rotateRight(-1857852378 ^ var1, 5) - -1685604395;
                    var2 = Integer.reverse(var1 ^ -196968447 ^ 1141819007) ^ -72157009 ^ -72157009;
                    var38 = (Integer.rotateRight(329843127 ^ var1, 5) - 1708446820) * 329843127;
                    var38 = (int)(8747974480869592949L ^ var1 ^ -1904226149722136801L);
                    var2 = Integer.reverse(var1 ^ -836487669 ^ 1141819007) ^ -1358633840 ^ -1358633840;
                    var38 = (int)(-686409548506722422L ^ var1 ^ 4124955413167882531L);
                    var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007);
                    var3 -= 5;
                    break;
                case -76082260:
                    int var35 = (Integer.rotateRight(299835478 ^ var1, 5) - 778209701) * 299835479;
                    var2 = Integer.reverse(var1 ^ 1605845540 ^ 1141819007) ^ 1542969181 ^ 1542969181;
                    var35 = (Integer.rotateLeft(-1892306983 ^ var1, 4) + 1541270146) * -1892306983;
                    var35 = (int)(5586435942208826191L ^ var1 ^ -92179643901593889L);
                    var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007);
                    var3 += 5;
                    break;
                case 383466970:
                    int var33 = Integer.rotateLeft(653547468 ^ var1, 7) - -1141620497;
                    if (Cls_834.id_0021()) {
                        try {
                            var3++;
                            if ((850831984419704133L ^ var1 | 1L) == 0L) {
                                throw new NoSuchElementException();
                            }

                            var2 = Integer.reverse(var1 ^ -1842057521 ^ 1141819007) + -204670398 - -204670398;
                        } catch (NoSuchElementException var8) {
                            var2 = (int)(Integer.reverse(var1 ^ -1842057521 ^ 1141819007) ^ -3795853983878741436L ^ -3795853983878741436L);
                        }

                        var3 += 3;
                    } else {
                        var2 = Integer.reverse(var1 ^ -2050953712 ^ 1141819007) ^ -1351418103 ^ -1351418103;
                        var33 = (Integer.rotateRight(-1112699041 ^ var1, 10) - -60687428) * -1112699041;
                        var2 = Integer.reverse(var1 ^ 1660597413 ^ 1141819007);
                        var3 -= 4;
                    }
                    break;
                case 533312731:
                    int var32 = Integer.rotateLeft(1275049444 ^ var1, 12) - 945071575;

                    try {
                        var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 638019467886196099L ^ 638019467886196099L);
                    } catch (IllegalArgumentException var4) {
                        var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 19110092 ^ 19110092;
                    }

                    var3 -= 2;
                    break;
                case 547153956:
                    int var30 = (Integer.rotateLeft(859156889 ^ var1, 9) + 937304258) * 859156889;
                    var30 = (int)(-1042829998809617585L ^ var1 ^ -4451664083196293409L);

                    try {
                        var3 -= 4;
                        if ((-8210174649842857463L ^ var1 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ -1204048914 ^ -1204048914;
                    } catch (NoSuchElementException var5) {
                        var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007);
                    }

                    var3 += 4;
                    break;
                case 740607068:
                    int var27 = Integer.rotateRight(1414580423 ^ var1, 13) - 975564628;
                    var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 9062626027646679820L ^ 9062626027646679820L);
                    var27 = Integer.rotateLeft(-1687533047 ^ var1, 6) + -700672430;
                    var27 = (int)(6474175377002785615L ^ var1 ^ 3825952031910731360L);
                    break;
                case 1506583111:
                    int var25 = Integer.rotateRight(2136887142 ^ var1, 18) - 1892236437;
                    var25 = (int)(8817279726976511805L ^ var1 ^ 8580760076478667115L);
                    var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 524665982 ^ 524665982;
                    var3 -= 4;
                    break;
                case 1544535649:
                    int var23 = (Integer.rotateRight(-1288264258 ^ var1, 9) - -1208241859) * -1288264257;
                    var2 = Integer.reverse(var1 ^ 123659053 ^ 1141819007);
                    var23 = Integer.rotateLeft(-2024920416 ^ var1, 3) + 1725221019;
                    var2 = Integer.reverse(var1 ^ 383466970 ^ 1141819007);
                    break;
                case 1660597413:
                    int var20 = Integer.rotateRight(-1053455737 ^ var1, 11) - 1775854996;
                    Cls_834.id_0022();
                    var20 = (int)(8513922391544273393L ^ var1 ^ -870269188092640866L);
                    var2 = Integer.reverse(Integer.reverse(Integer.reverse(var1 ^ -1660650826 ^ 1141819007)));
                    var20 = (int)(9151043020983290421L ^ var1 ^ -1208775877386743761L);
                    var2 = Integer.reverse(var1 ^ -1842057521 ^ 1141819007) ^ 1641162260 ^ 1641162260;
                    var3 -= 5;
                    break;
                case 1745136965:
                    int var18 = Integer.rotateRight(-1757548721 ^ var1, 5) - 1423808972;
                    var18 = (int)(6797658857933868996L ^ var1 ^ -5179497544573578883L);
                    var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 2801519953127024723L ^ 2801519953127024723L);
                    var3 += 5;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(797331191 ^ var1, 8) - -979292380) * 797331191;
                    var2 = (int)(Integer.reverse(var1 ^ 383466970 ^ 1141819007) ^ 3600353709623538186L ^ 3600353709623538186L);
            }
        }
    }

    public boolean id_7746(class_1309 var1, Cls_720 var2) {
        int var4 = 64737902;
        var4 = Integer.rotateLeft(var4 * -717962819, 14) ^ -1665649726;
        var4 = Integer.rotateLeft(System.identityHashCode(this) ^ var4, 3);
        var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
        int var5 = var4 ^ 330131153;
        if ((var5 ^ var4) != 330131153) {
            int var10000 = (276214975 ^ var4) + 35220359;
        }

        if (var1 == mc.field_1724) {
            return false;
        }

        if (!id_9571(var1) || var1.method_6032() <= 0.0F) {
            return false;
        }

        if (var1.method_31481()) {
            return false;
        }

        if (var1 == mc.field_1724.method_49694()) {
            return false;
        }

        if (var1 instanceof class_1657 var3) {
            if (id_1424(var3)) {
                return false;
            }

            if (id_9572(var3)) {
                return false;
            }

            if (Cls_277.id_0149().id_0150(var3.method_5477().getString())) {
                return false;
            }

            if (!var2.id_9573) {
                return false;
            }

            if (!var2.id_3160 && var3.method_5767()) {
                return false;
            }

            if (!var2.id_5749 && this.id_9574(var3)) {
                return false;
            }
        } else if (var1 instanceof class_1429) {
            if (!var2.id_4967) {
                return false;
            }
        } else {
            if (!(var1 instanceof class_1308)) {
                if (var1 instanceof class_1531) {
                    return false;
                }

                return false;
            }

            if (!var2.Cls_620) {
                return false;
            }
        }

        return true;
    }

    private static String id_7416(String var0, int var1, int var2, int var3) {
        int var6 = id_0582.id_9561(-2038768524);
        var6 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var6;
        var6 = Integer.rotateLeft(var1 ^ var6, 23);
        int var7 = var6 ^ 520951880;
        if ((var7 ^ var6) != 520951880) {
            int var10000 = (Integer.rotateLeft(-1720204228 ^ var6, 6) - -1713479041) * -1720204227;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1771572838) + var5 ^ id_7333, 11) ^ var2 + id_1977);
        }

        return new String(var4);
    }

    private static double id_4727(class_1309 var0) {
        int var1 = -947038158;
        var1 = Integer.rotateLeft(var1 * 616345851, 20) ^ -1723004243;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 1526978071;
        if ((var2 ^ var1) != 1526978071) {
            int var10000 = (-1668379099 ^ var1) - -886398943;
        }

        return var0.method_6096();
    }

    private static boolean id_1424(class_1657 var0) {
        int var1 = -1025061373;
        var1 = Integer.rotateLeft(var1 * -32111493, 12) ^ 1430597200;
        int var2 = var1 ^ 1434444069;
        if ((var2 ^ var1) != 1434444069) {
            int var10000 = (-1751568602 ^ var1) + 2122056276;
        }

        return var0.method_7325();
    }

    private static Comparator<class_1309> id_9157(ToDoubleFunction<class_1309> var0) {
        int var1 = 1397384012;
        var1 = Integer.rotateLeft(var1 * 997951545, 21) ^ 1717351302;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 7);
        int var2 = var1 ^ -1029622412;
        if ((var2 ^ var1) != -1029622412) {
            int var10000 = (-1846847944 ^ var1) + 1473402297;
        }

        return Comparator.comparingDouble(var0);
    }

    private static double id_1079(long var0) {
        int var2 = id_0582.id_9561(-1572417184);
        int var3 = var2 ^ 341069163;
        if ((var3 ^ var2) != 341069163) {
            int var10000 = Integer.rotateRight(-1240294389 ^ var2, 9) + 278824080;
        }

        return Double.longBitsToDouble(var0);
    }

    private static int id_6501(Integer var0) {
        int var1 = -1575191995;
        var1 = Integer.rotateLeft(var1 * -1446025155, 11) ^ -809888097;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 58749828;
        if ((var2 ^ var1) != 58749828) {
            int var10000 = (-1583609407 ^ var1) - -780473490;
        }

        return var0;
    }

    private static double id_9575(long var0) {
        int var2 = 2143192494;
        var2 = Integer.rotateLeft(var2 * 2067676191, 8) ^ 98913996;
        var2 = Integer.rotateRight((int)var0 ^ var2, 17);
        int var3 = var2 ^ -1233984251;
        if ((var3 ^ var2) != -1233984251) {
            int var10000 = (-909352789 ^ var2) + -967633082;
        }

        return Double.longBitsToDouble(var0);
    }

    private static CallSite my8jcdmu6jc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yw9gn1omk ^ var1.hashCode() ^ var5 + lldjpvzdv + var8 * 355417787) + yw9gn1omk) ^ lldjpvzdv
                );
            }

            String[] var9 = l1ncq5i8h8l58h(new String(var7));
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

    private static String[] l1ncq5i8h8l58h(String var0) {
        return var0.split("\u0002\u0010", -1);
    }

    private boolean id_9567(Cls_720 var1, class_1309 var2) {
        int var3 = -1695252571;
        var3 = Integer.rotateLeft(var3 * -791633763, 5) ^ 723066604;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 4);
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ -175396467;
        if ((var4 ^ var3) != -175396467) {
            int var10000 = (1870648872 ^ var3) - 1519503287;
        }

        return this.id_7746(var2, var1);
    }

    private static CallSite id_9576(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1340019311;
            var15 = Integer.rotateLeft(var15 * -1187537425, 9) ^ 806359293;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 20);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 20);
            int var16 = var15 ^ 1901975429;
            if ((var16 ^ var15) != 1901975429) {
                int var10000 = (-1048757740 ^ var15) + -1650885200;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_7781 ^ var1.hashCode() ^ var5 + id_9560 ^ var8 * -620500691 ^ id_7781, 27) ^ id_9560);
            }

            String[] var9 = id_6379(new String(var7));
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

    private static boolean id_7450(Cls_720 var0, class_1309 var1) {
        int var2 = -654662163;
        var2 = Integer.rotateLeft(var2 * 597994963, 9) ^ 1794155290;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 20);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1382299658;
        if ((var3 ^ var2) != 1382299658) {
            int var10000 = (-1969316377 ^ var2) + 1377046046;
        }

        return var0.id_9566 || mc.field_1724.method_6057(var1);
    }

    private boolean id_7945(Cls_720 var1, class_1309 var2) {
        int var3 = 293040833;
        var3 = Integer.rotateLeft(var3 * 757654315, 6) ^ 26866040;
        var3 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var3;
        int var4 = var3 ^ 261340598;
        if ((var4 ^ var3) != 261340598) {
            int var10000 = (518311799 ^ var3) - -643418681;
        }

        return this.id_3984(var2, var1.id_9565);
    }

    private boolean id_9568(double var1, class_1309 var3) {
        int var4 = 526670314;
        var4 = Integer.rotateLeft(var4 * -1379173783, 3) ^ 321452189;
        var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 29);
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var1) ^ var4, 3);
        int var5 = var4 ^ 1533114852;
        if ((var5 ^ var4) != 1533114852) {
            int var10000 = (1141186574 ^ var4) - -820408095;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return this.id_6158(var3) <= var1;
        }
    }

    private Comparator id_9569(String var1) {
        int var4 = id_0582.id_9561(-1647417320);
        var4 = System.identityHashCode(this) ^ var4;
        var4 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var4, 13);
        int var5 = var4 ^ 552503487;
        if ((var5 ^ var4) != 552503487) {
            int var10000 = Integer.rotateRight(-1121918809 ^ var4, 10) - -346500236;
        }
        return switch (var1) {
            case "Health" -> Comparator.comparingDouble(Cls_621::id_9577).thenComparingDouble(Cls_621::id_3541);
            case "FOV" -> Comparator.comparingDouble(this::id_9578).thenComparingDouble(Cls_621::id_9579);
            case "Armor" -> Comparator.comparingDouble(Cls_621::id_4727).thenComparingDouble(Cls_621::id_6990);
            default -> id_9157(Cls_621::id_1922);
        };
    }

    private static double id_9577(class_1309 var0) {
        int var1 = -659812774;
        var1 = Integer.rotateLeft(var1 * 1906474313, 22) ^ 1515496356;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1855219716;
        if ((var2 ^ var1) != -1855219716) {
            int var10000 = (1237817766 ^ var1) - 871850631;
        }

        return var0.method_6032() + var0.method_6067();
    }

    private static double id_9579(class_1309 var0) {
        int var1 = id_0582.id_9561(-136084927);
        int var2 = var1 ^ -568254508;
        if ((var2 ^ var1) != -568254508) {
            int var10000 = (Integer.rotateLeft(700620181 ^ var1, 8) - 317633606) * 700620181;
            var10000 = (int)(-1481627480089105585L ^ var1 ^ -7340723244154455247L);
        }

        return mc.field_1724.method_5858(var0);
    }

    private static double id_3541(class_1309 var0) {
        int var1 = 492613554;
        var1 = Integer.rotateLeft(var1 * 1002329065, 9) ^ 1897406983;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1462104640;
        if ((var2 ^ var1) != -1462104640) {
            int var10000 = (-1249467790 ^ var1) + 987643690;
        }

        return mc.field_1724.method_5858(var0);
    }

    private static double id_6990(class_1309 var0) {
        try {
            int var1 = -2047620608;
            var1 = Integer.rotateLeft(var1 * 68052463, 20) ^ 1063359617;
            var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 21);
            int var2 = var1 ^ -1672664100;
            if ((var2 ^ var1) != -1672664100) {
                int var10000 = (431940060 ^ var1) + 717892310;
            }

            if ((855 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var3) {
            throw null;
        }

        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var0.method_6032() + var0.method_6067();
        }
    }

    private double id_9578(class_1309 var1) {
        double var5 = 0.0;
        int var9 = 0;
        int var7 = id_0582.id_9561(596641897);
        var7 = System.identityHashCode(this) ^ var7;
        int var8 = var7 - -1885739706 ^ 2112742342 ^ 2112742342;

        while (true) {
            switch (var7 - var8) {
                case -2077373446:
                    int var52 = Integer.rotateRight(-665731381 ^ var7, 14) + 910408144;
                    var8 = Integer.reverse(Integer.reverse(var7 - -1885739706));
                    var52 = (Integer.rotateRight(844904626 ^ var7, 9) + 495484105) * 844904627;
                    break;
                case -1885739706:
                    int var48 = (Integer.rotateRight(-1079038702 ^ var7, 10) + 982783081) * -1079038701;
                    if (!id_9580()) {
                        var48 = (int)(3528290934198502544L ^ var7 ^ -98332658000999361L);
                        var8 = Integer.reverse(Integer.reverse(var7 - 1509468962));
                        var48 = (int)(5160707481194569102L ^ var7 ^ -771856987674959124L);
                        var8 = (int)(var7 - 1844186706 ^ -2132480061583848986L ^ -2132480061583848986L);
                        var9 -= 5;
                    } else {
                        var8 = var7 - -568588130 + -1783213897 - -1783213897;
                        var48 = (Integer.rotateLeft(368606844 ^ var7, 5) - -1384845249) * 368606845;
                    }
                    break;
                case -1307353097:
                    int var47 = Integer.rotateRight(1382222571 ^ var7, 13) + -27528784;
                    var8 = var7 - -1885739706 + -352223103 - -352223103;
                    var9--;
                    break;
                case -1262228850:
                    int var44 = (Integer.rotateLeft(1204976692 ^ var7, 11) - -1227183737) * 1204976693;
                    var8 = var7 - -1885739706 ^ -1679754246 ^ -1679754246;
                    var44 = Integer.rotateLeft(-1346116467 ^ var7, 8) - 1293306958;
                    var44 = (int)(7886166542945413967L ^ var7 ^ 7498637528031393587L);
                    var9 -= 3;
                    break;
                case -568588130:
                    int var42 = (Integer.rotateLeft(-1533524207 ^ var7, 7) + -221365686) * -1533524207;
                    var42 = (int)(7361952916746595151L ^ var7 ^ 3398110067310551428L);
                    throw null;
                case -404555776:
                    int var39 = (Integer.rotateRight(123382174 ^ var7, 3) - -396875427) * 123382175;
                    var8 = var7 - 2064173974 + -727235390 - -727235390;
                    var39 = (Integer.rotateLeft(-110464751 ^ var7, 18) + 943804490) * -110464751;
                    var39 = (int)(4312442023947070287L ^ var7 ^ 4839261948069141088L);
                    var8 = var7 - -1885739706;
                    var9 += 4;
                    break;
                case 901229872:
                    int var38 = (Integer.rotateLeft(-1445917128 ^ var7, 8) + -1800513533) * -1445917127;

                    try {
                        var9 -= 3;
                        var8 = var7 - -1885739706 + 14619873 - 14619873;
                    } catch (UnsupportedOperationException var13) {
                        var8 = var7 - -1885739706;
                    }

                    var9 -= 4;
                    break;
                case 1063584630:
                    int var35 = (Integer.rotateLeft(-1083896871 ^ var7, 10) + 832179842) * -1083896871;
                    var35 = (int)(9067898774073174863L ^ var7 ^ -5280326414632397186L);
                    var35 = (int)(-1365101490570195355L ^ var7 ^ -6653412204610816051L);
                    var8 = var7 - -1885739706 ^ 1366507505 ^ 1366507505;
                    break;
                case 1368700106:
                    int var32 = (Integer.rotateRight(-1264569609 ^ var7, 9) - -473707740) * -1264569609;
                    var8 = (int)(var7 - -1807316613 ^ -237356306370373517L ^ -237356306370373517L);
                    var32 = (Integer.rotateLeft(-823074563 ^ var7, 12) - 327736798) * -823074563;
                    var32 = (int)(883355064126991183L ^ var7 ^ 6985227170511172949L);

                    try {
                        var9 -= 3;
                        var8 = var7 - -1885739706 + 2064661998 - 2064661998;
                    } catch (IllegalArgumentException var10) {
                        var8 = Integer.reverse(Integer.reverse(var7 - -1885739706));
                    }

                    var9 -= 5;
                    break;
                case 1380841601:
                    int var30 = (Integer.rotateRight(-930745665 ^ var7, 12) - 1284899932) * -930745665;
                    var8 = var7 - 436316174 + -1458149219 - -1458149219;
                    var30 = Integer.rotateRight(764007786 ^ var7, 8) + -2012317935;

                    try {
                        var9 -= 3;
                        if ((-1444192073870428433L ^ var7 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var8 = Integer.reverse(Integer.reverse(var7 - -1885739706));
                    } catch (ArithmeticException var12) {
                        var8 = var7 - -1885739706 ^ 1637248370 ^ 1637248370;
                    }
                    break;
                case 1407211193:
                    int var28 = Integer.rotateLeft(-626815036 ^ var7, 14) - 2116814839;
                    var8 = var7 - 2062849651;
                    var28 = (Integer.rotateLeft(93784404 ^ var7, 3) - -1314406297) * 93784405;

                    try {
                        var8 = Integer.reverse(Integer.reverse(var7 - -1885739706));
                    } catch (NoSuchElementException var11) {
                        var8 = var7 - -1885739706 + -1813786308 - -1813786308;
                    }

                    var9++;
                    break;
                case 1702853058:
                    int var24 = Integer.rotateRight(-915753146 ^ var7, 12) - 1749668021;
                    var8 = (int)(var7 - -778742965 ^ -295399219639307805L ^ -295399219639307805L);
                    var24 = (Integer.rotateRight(1197429175 ^ var7, 11) - -1461156764) * 1197429175;
                    var24 = (int)(-6048688532183097053L ^ var7 ^ -8730411714180221492L);
                    var8 = (int)(var7 - -189509677 ^ 6496059071311565870L ^ 6496059071311565870L);
                    var24 = (int)(4239906267188496476L ^ var7 ^ -6493419072135374721L);
                    var8 = Integer.reverse(Integer.reverse(var7 - -1885739706));
                    var9 += 5;
                    break;
                case 1844186706:
                    int var23 = (Integer.rotateRight(-874790570 ^ var7, 12) - -1275459419) * -874790569;
                    class_243 var2 = mc.field_1724.method_33571();
                    class_243 var3 = mc.field_1724.method_5828(1.0F);
                    class_243 var4 = id_9581(Cls_449.id_7808(var1), var2).method_1029();
                    var5 = var3.method_1026(var4);
                    return Math.acos(class_3532.method_15350(var5, id_1079(-6345167391504035386L ^ 1729786740371263942L), 1.0))
                        * id_9582(-1699594828827463096L ^ -6330523554701495376L);
                default:
                    int var10000 = (Integer.rotateLeft(-1535258728 ^ var7, 7) + -275135837) * -1535258727;
                    var8 = var7 - -1885739706 ^ 619186067 ^ 619186067;
            }
        }
    }

    private double id_6158(class_1309 var1) {
        try {
            int var5 = 195961609;
            var5 = Integer.rotateLeft(var5 * -801908609, 16) ^ 1565760382;
            var5 = Integer.rotateLeft(System.identityHashCode(this) ^ var5, 23);
            var5 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var5, 21);
            int var6 = var5 ^ 1428795709;
            if ((var6 ^ var5) != 1428795709) {
                int var10000 = (1585943092 ^ var5) - 318424639;
            }

            if ((237 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var7) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_9583();
        }

        class_243 var2 = mc.field_1724.method_33571();
        class_238 var3 = id_7473(var1);
        class_243 var4 = new class_243(
            class_3532.method_15350(var2.field_1352, var3.field_1323, var3.field_1320),
            id_9584(var2.field_1351, var3.field_1322, var3.field_1325),
            class_3532.method_15350(var2.field_1350, var3.field_1321, var3.field_1324)
        );
        return id_6680(var4.method_1020(var2));
    }

    private static double id_1922(class_1309 var0) {
        int var1 = id_0582.id_9561(2041119966);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 141077087;
        if ((var2 ^ var1) != 141077087) {
            int var10000 = Integer.rotateLeft(1908518529 ^ var1, 17) + -892223270;
            var10000 = (int)(-5516064310476608689L ^ var1 ^ -285834427878552777L);
        }

        return mc.field_1724.method_5858(var0);
    }

    private boolean id_9574(class_1657 var1) {
        int var6 = 1628228941;
        var6 = Integer.rotateLeft(var6 * 725395897, 15) ^ 416916528;
        var6 = System.identityHashCode(this) ^ var6;
        var6 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var6, 20);
        int var7 = var6 ^ -791782276;
        if ((var7 ^ var6) != -791782276) {
            int var10000 = (-1312648911 ^ var6) - 664657984;
        }

        for (class_1304 var5 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
            if (!Cls_375(id_9585(var1, var5))) {
                return false;
            }
        }

        return true;
    }

    private boolean id_3984(class_1309 var1, double var2) {
        try {
            int var4 = -1254971909;
            var4 = Integer.rotateLeft(var4 * -1411924509, 8) ^ -636798608;
            var4 = System.identityHashCode(this) ^ var4;
            var4 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var4;
            int var5 = var4 ^ 364383031;
            if ((var5 ^ var4) != 364383031) {
                int var10000 = (-1601524020 ^ var4) - 1936388636;
            }

            if ((143 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        return var2 >= id_9575(-5165707672564078717L ^ -560354841112680573L)
            ? true
            : id_9586(this, var1) <= id_9587(0.0, var2) * Double.longBitsToDouble(-6568615860320634503L ^ -7262170202935690887L);
    }

    private static boolean id_9580() {
        int var0 = id_0582.id_9561(-155511941);
        int var1 = var0 ^ -1253263052;
        if ((var1 ^ var0) != -1253263052) {
            int var10000 = Integer.rotateRight(1140304463 ^ var0, 11) - 1062944460;
        }

        return Cls_834.id_0025();
    }

    private static void id_9570(Cls_621 var0) {
        int var1 = 1324576840;
        var1 = Integer.rotateLeft(var1 * -738201031, 8) ^ -1774541493;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -1672151239;
        if ((var2 ^ var1) != -1672151239) {
            int var10000 = (-760770703 ^ var1) - 621319978;
        }

        var0.id_7698();
    }

    private static double id_9584(double var0, double var2, double var4) {
        int var6 = 459183059;
        var6 = Integer.rotateLeft(var6 * -1136470189, 6) ^ 1214727978;
        var6 = (int)Double.doubleToLongBits(var4) ^ var6;
        int var7 = var6 ^ 1394819645;
        if ((var7 ^ var6) != 1394819645) {
            int var10000 = (1216205294 ^ var6) + 704650440;
        }

        return class_3532.method_15350(var0, var2, var4);
    }

    private static boolean id_9564(Cls_621 var0, class_1309 var1, Cls_720 var2) {
        int var3 = -266395860;
        var3 = Integer.rotateLeft(var3 * -1343121423, 19) ^ 1861993034;
        var3 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 2);
        int var4 = var3 ^ 1809548576;
        if ((var4 ^ var3) != 1809548576) {
            int var10000 = (-1681614324 ^ var3) + -288097932;
        }

        return var0.id_7746(var1, var2);
    }

    private static class_243 id_9581(class_243 var0, class_243 var1) {
        int var2 = 1687844580;
        var2 = Integer.rotateLeft(var2 * -1858189741, 9) ^ -1896465680;
        var2 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 22);
        int var3 = var2 ^ -744301986;
        if ((var3 ^ var2) != -744301986) {
            int var10000 = (-1221022534 ^ var2) - -1633877335;
        }

        return var0.method_1020(var1);
    }

    private static class_243 id_9562(class_746 var0) {
        int var1 = 161330849;
        var1 = Integer.rotateLeft(var1 * 1540507791, 21) ^ 464939925;
        int var2 = var1 ^ -975432169;
        if ((var2 ^ var1) != -975432169) {
            int var10000 = (-868114250 ^ var1) + -1413925777;
        }

        return var0.method_18798();
    }

    private static double id_6680(class_243 var0) {
        int var1 = id_0582.id_9561(-1676134906);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -926310644;
        if ((var2 ^ var1) != -926310644) {
            int var10000 = Integer.rotateRight(1423026442 ^ var1, 13) + 1237391217;
        }

        return var0.method_1033();
    }

    private static String[] id_6379(String var0) {
        int var5 = 1462375132;
        var5 = Integer.rotateLeft(var5 * 2000845639, 14) ^ 1655713729;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -175661466;
        if ((var6 ^ var5) != -175661466) {
            int var10000 = (-1565684550 ^ var5) - 734904905;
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

    private static class_1799 id_9585(class_1657 var0, class_1304 var1) {
        int var2 = id_0582.id_9561(16531304);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 9);
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 3);
        int var3 = var2 ^ 1206636948;
        if ((var3 ^ var2) != 1206636948) {
            int var10000 = (Integer.rotateLeft(1192750844 ^ var2, 11) - -1606185025) * 1192750845;
        }

        return var0.method_6118(var1);
    }

    private static boolean Cls_375(class_1799 var0) {
        int var1 = 1316051018;
        var1 = Integer.rotateLeft(var1 * -1025515191, 28) ^ -1527528216;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 3);
        int var2 = var1 ^ -651500410;
        if ((var2 ^ var1) != -651500410) {
            int var10000 = (-1755595572 ^ var1) + 341437205;
        }

        return var0.method_7960();
    }

    private static boolean id_9572(class_1657 var0) {
        int var1 = -993646499;
        var1 = Integer.rotateLeft(var1 * -621689537, 6) ^ -1948389511;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -221907250;
        if ((var2 ^ var1) != -221907250) {
            int var10000 = (906223251 ^ var1) + -1614937836;
        }

        return AntiBotModule.id_3137(var0);
    }

    private static double id_9582(long var0) {
        int var2 = id_0582.id_9561(-1919955153);
        var2 = (int)var0 ^ var2;
        int var3 = var2 ^ 540635705;
        if ((var3 ^ var2) != 540635705) {
            int var10000 = (Integer.rotateRight(-1380532970 ^ var2, 8) - 226395365) * -1380532969;
        }

        return Double.longBitsToDouble(var0);
    }

    private static class_238 id_7473(class_1309 var0) {
        int var1 = id_0582.id_9561(-34277049);
        int var2 = var1 ^ 43721239;
        if ((var2 ^ var1) != 43721239) {
            int var10000 = (Integer.rotateLeft(-9446576 ^ var1, 18) + -219599381) * -9446575;
        }

        return var0.method_5829();
    }

    private static double id_9586(Cls_621 var0, class_1309 var1) {
        int var2 = -365848028;
        var2 = Integer.rotateLeft(var2 * 1274387243, 21) ^ 549865155;
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ -1514435992;
        if ((var3 ^ var2) != -1514435992) {
            int var10000 = (1334448204 ^ var2) + 1959993363;
        }

        return var0.id_9578(var1);
    }

    private static void id_9583() {
        int var0 = id_0582.id_9561(-353606265);
        int var1 = var0 ^ 1872891683;
        if ((var1 ^ var0) != 1872891683) {
            int var10000 = Integer.rotateLeft(-2058458460 ^ var0, 3) - 685541655;
        }

        Cls_834.id_0022();
    }

    private static double id_2206(Cls_621 var0, class_1309 var1) {
        int var2 = id_0582.id_9561(1746305108);
        var2 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var2;
        int var3 = var2 ^ 491480826;
        if ((var3 ^ var2) != 491480826) {
            int var10000 = Integer.rotateRight(1969088174 ^ var2, 17) - 985435725;
        }

        return var0.id_6158(var1);
    }

    private static boolean id_9571(class_1309 var0) {
        int var1 = -1725962126;
        var1 = Integer.rotateLeft(var1 * 1527087503, 28) ^ 563896389;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ -694903504;
        if ((var2 ^ var1) != -694903504) {
            int var10000 = (1334539586 ^ var1) - 656664531;
        }

        return var0.method_5805();
    }

    private static double id_9587(double var0, double var2) {
        int var4 = -221660861;
        var4 = Integer.rotateLeft(var4 * -1641384121, 22) ^ -1062157394;
        var4 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var4, 7);
        int var5 = var4 ^ 16132927;
        if ((var5 ^ var4) != 16132927) {
            int var10000 = (-230714756 ^ var4) + -1122127337;
        }

        return Math.max(var0, var2);
    }

    public class_1309 id_9588() {
        int var1 = 375466156;
        var1 = Integer.rotateLeft(var1 * -180740331, 12) ^ -711704547;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ -348286269;
        if ((var2 ^ var1) != -348286269) {
            int var10000 = (-44254609 ^ var1) - 24672795;
        }

        return this.id_9558;
    }
}
