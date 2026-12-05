package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.NoSuchElementException;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_718 implements Cls_288 {
    private static final int id_10611 = 24;
    private static final double id_6806 = 1.0;
    private static final double id_3321 = 1.25;
    private static final double id_1840 = 0.8;
    private static final float id_10612 = 0.6F;
    private final Cls_209 id_10613 = Cls_209.id_4223();
    private final float[] Cls_398 = new float[-2114689872 ^ -2114689882];
    private final float[] id_2030 = new float[1953623053 + -1953623029];
    private final float[] id_10372 = new float[2];
    private float id_9417;
    private float id_2158;
    private float id_8483;
    private float id_4702;
    private float id_1992;
    private float id_10614;
    private boolean id_0342;
    private static final int id_4466 = 283602875;
    private static final int id_5868 = -1055239810;
    private static final int a8uf9kucsl = 728293159;
    private static final int nz8qwk1 = 445414046;



    @Override
    public void Cls_787(class_1309 var1) {
        int var2 = id_2597.id_9449(-1247760597);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 13);
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 4);
        int var3 = var2 ^ -1324027276;
        if ((var3 ^ var2) != -1324027276) {
            int var10000 = (Integer.rotateRight(78929247 ^ var2, 3) - -1774916164) * 78929247;
        }

        id_10615(this);
    }

    @Override
    public void id_0401() {
        int var1 = 272373385;
        var1 = Integer.rotateLeft(var1 * -1794771837, 21) ^ 267811706;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2139205693;
        if ((var2 ^ var1) != -2139205693) {
            int var10000 = (-1874699958 ^ var1) + 398049561;
        }

        this.id_9417 = 0.0F;
        this.id_2158 = 0.0F;
        this.id_8483 = 0.0F;
        this.id_4702 = 0.0F;
        this.id_1992 = 0.0F;
        this.id_10614 = 0.0F;
        this.id_0342 = false;
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null && var3 != null && mc.field_1724 != null) {
            Cls_772 var6 = id_0406.id_3326(var3.method_5829().method_1005());
            Cls_772 var7 = var4 ? this.id_10616(var3, var6) : var6;
            this.id_3768(var6);
            float var8 = id_0406.id_1475(var1.id_0036(), var7.id_0036());
            float var9 = var7.id_0029() - var1.id_0029();
            float var10 = id_10617(var8, var4 ? 86.0F : 42.0F, 0.72F, var4 ? this.id_1992 * 0.6F : 0.0F);
            float var11 = id_10617(var9, var4 ? 58.0F : 28.0F, 0.68F, var4 ? this.id_10614 * 0.6F : 0.0F);
            id_4241.id_1822(this.Cls_398, mc.field_1724, var3, var1, var6, this.id_9417, this.id_2158, this.id_10613.id_0926(), var4);
            float var12 = var10;
            float var13 = var11;
            if (this.id_10613.id_4233(this.Cls_398, this.id_2030, this.id_10372)) {
                float var14 = Cls_450(this.id_10372[0] * 90.0F, var8, 90.0F);
                float var15 = Cls_450(this.id_10372[1] * 45.0F, var9, 60.0F);
                float var16 = this.id_10613.id_2612();
                float var17 = var4 ? (var5 ? 0.68F : 0.25F) : 0.92F;
                float var18 = Math.min(var17, var16);
                var12 = class_3532.method_16439(var18, var10, var14);
                var13 = class_3532.method_16439(var18, var11, var15);
            }

            if (var5 && !var4) {
                float var21 = class_3532.method_15363(3.5F + Math.abs(this.id_1992) * 1.1F, 3.5F, 18.0F);
                float var22 = class_3532.method_15363(2.5F + Math.abs(this.id_10614), 2.5F, 12.0F);
                var12 = class_3532.method_15363(var12, -var21, var21);
                var13 = class_3532.method_15363(var13, -var22, var22);
            }

            var12 = id_10618(var12, var8);
            var13 = id_10618(var13, var9);
            this.id_9417 = var12;
            this.id_2158 = var13;
            return new Cls_772(var1.id_0036() + var12, class_3532.method_15363(var1.id_0029() + var13, -90.0F, 90.0F));
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private static int Cls_771(int var0, int var1) {
        int var2 = id_2597.id_9449(-1537816999);
        var2 = Integer.rotateRight(var0 ^ var2, 6);
        int var3 = var2 ^ 1963836792;
        if ((var3 ^ var2) != 1963836792) {
            int var10000 = Integer.rotateLeft(-782564575 ^ var2, 13) + 1583546426;
            var10000 = (int)(1434868292733168463L ^ var2 ^ -6392715522592896510L);
        }

        return Integer.rotateLeft(var0, var1);
    }

    private static CallSite id_10619(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1763736190;
            var15 = Integer.rotateLeft(var15 * -1317019677, 19) ^ 436686563;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 13);
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 24);
            int var16 = var15 ^ 713679752;
            if ((var16 ^ var15) != 713679752) {
                int var10000 = (-1135188470 ^ var15) + 830850106;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_4466 ^ var1.hashCode()) + var5 + id_5868 + var8 ^ id_4466, 4) + id_5868);
            }

            String[] var9 = id_10620(new String(var7));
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

    private static String[] smvcdvrf8vsui(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public float id_0417() {
        int var1 = id_2597.id_9449(569645581);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 13);
        int var2 = var1 ^ -29657259;
        if ((var2 ^ var1) != -29657259) {
            int var10000 = (Integer.rotateLeft(-540054184 ^ var1, 14) + 511433955) * -540054183;
        }

        return id_10621(
            id_10622(this.id_10613) * Float.intBitsToFloat(-1634612575 - 1602551252),
            Float.intBitsToFloat(id_9633(-1701007102) ^ 866649),
            Float.intBitsToFloat(206800920 ^ 1293125656)
        );
    }

    private void id_3768(Cls_772 var1) {
        if (!this.id_0342) {
            this.id_8483 = var1.id_0036();
            this.id_4702 = var1.id_0029();
            this.id_1992 = 0.0F;
            this.id_10614 = 0.0F;
            this.id_0342 = true;
        } else {
            float var2 = id_0406.id_1475(this.id_8483, var1.id_0036());
            float var3 = var1.id_0029() - this.id_4702;
            this.id_1992 = class_3532.method_16439(0.65F, this.id_1992, class_3532.method_15363(var2, -30.0F, 30.0F));
            this.id_10614 = class_3532.method_16439(0.65F, this.id_10614, class_3532.method_15363(var3, -18.0F, 18.0F));
            this.id_8483 = var1.id_0036();
            this.id_4702 = var1.id_0029();
        }
    }

    @Override
    public float id_0418() {
        int var1 = id_2597.id_9449(-561743709);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 16);
        int var2 = var1 ^ -1524584621;
        if ((var2 ^ var1) != -1524584621) {
            int var10000 = (Integer.rotateLeft(2074400752 ^ var1, 18) + -44841653) * 2074400753;
        }

        return class_3532.method_15363(
            this.id_10613.id_4234() * Float.intBitsToFloat(507237700 + 550565769),
            Float.intBitsToFloat(Integer.reverse(663600963) ^ -2109885980),
            Float.intBitsToFloat(735103850 ^ 1782631274)
        );
    }

    private static double id_5710(double var0, double var2) {
        double var4 = 0.0;
        int var8 = 0;
        int var6 = -876739142;
        var6 = Integer.rotateLeft(var6 * 2092296031, 6) ^ -357482904;
        int var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 149589236, 27)));

        while (true) {
            switch (Integer.rotateRight(var7, 27) ^ var6) {
                case -1908288317:
                    int var56 = Integer.rotateLeft(473116804 ^ var6, 6) - 1854963511;
                    if (Double.isFinite(var2)) {
                        try {
                            var8 += 3;
                            if ((-6420494471371973209L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = (int)(Integer.rotateLeft(var6 ^ -1557043175, 27) ^ 5639765985727587820L ^ 5639765985727587820L);
                        } catch (IllegalStateException var15) {
                            var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1557043175, 27)));
                        }

                        var8++;
                    } else {
                        try {
                            var8 += 3;
                            if ((1342776926910710399L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = Integer.rotateLeft(var6 ^ -120761660, 27);
                        } catch (UnsupportedOperationException var14) {
                            var7 = Integer.rotateLeft(var6 ^ -120761660, 27) ^ -1811450686 ^ -1811450686;
                        }
                    }
                    break;
                case -1885205900:
                    int var55 = Integer.rotateRight(-1590485278 ^ var6, 7) + -1987158887;

                    try {
                        var8 += 4;
                        if ((-1984107544238468357L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27);
                    } catch (IllegalStateException var10) {
                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27) ^ -565929016 ^ -565929016;
                    }

                    var8++;
                    break;
                case -1800699566:
                    int var52 = (Integer.rotateLeft(-754906827 ^ var6, 13) - -1854030682) * -754906827;
                    var52 = (int)(1275546772945824591L ^ var6 ^ -5521268994696704330L);
                    var7 = Integer.rotateLeft(var6 ^ 730166673, 27) ^ 324563532 ^ 324563532;
                    var52 = (Integer.rotateLeft(1409495576 ^ var6, 13) + 817934371) * 1409495577;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 149589236, 27)));
                    var8 -= 4;
                    break;
                case -1766885613:
                    int var50 = Integer.rotateRight(-1902271122 ^ var6, 4) - 1232381837;
                    var7 = (int)(Integer.rotateLeft(var6 ^ 149589236, 27) ^ 1574743946089666970L ^ 1574743946089666970L);
                    var50 = (Integer.rotateRight(-2127364777 ^ var6, 3) - -1450554172) * -2127364777;
                    var8 += 3;
                    break;
                case -1557043175:
                    int var48 = Integer.rotateRight(-1116526905 ^ var6, 10) - -179351212;
                    var4 = var0 * Double.longBitsToDouble(-1837688728725212527L ^ -2767682051777219951L)
                        + var2 * Double.longBitsToDouble(6579527429648192370L ^ 7250563774126396274L);
                    var7 = Integer.rotateLeft(var6 ^ 2005342321, 27) + -346991604 - -346991604;
                    var48 = Integer.rotateLeft(2039439296 ^ var6, 18) + -1128646789;
                    var7 = (int)(Integer.rotateLeft(var6 ^ 1024420787, 27) ^ 1114350200904581243L ^ 1114350200904581243L);
                    var8++;
                    break;
                case -1231522162:
                    int var44 = (Integer.rotateRight(1596142203 ^ var6, 14) + -1985954784) * 1596142203;
                    var7 = Integer.rotateLeft(var6 ^ 1591218735, 27) ^ 1340676856 ^ 1340676856;
                    var44 = Integer.rotateLeft(1644671457 ^ var6, 15) + -481547910;
                    var44 = (int)(-6866547026434921649L ^ var6 ^ -4411131686549918533L);
                    var44 = (int)(-5930591510461685996L ^ var6 ^ 7030806506309088949L);
                    var7 = Integer.rotateLeft(var6 ^ 149589236, 27) ^ 148327733 ^ 148327733;
                    var8++;
                    break;
                case -457740408:
                    int var40 = Integer.rotateRight(-865156541 ^ var6, 12) + -976804520;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ -1161139732, 27)));
                    var40 = (Integer.rotateRight(-1671385709 ^ var6, 6) + -200104952) * -1671385709;
                    var40 = (int)(-2569317390077435480L ^ var6 ^ 1987335197631583614L);
                    var7 = Integer.rotateLeft(var6 ^ 423010730, 27) + -1123827272 - -1123827272;
                    var40 = (int)(-6493880141319537249L ^ var6 ^ -3916713387415247341L);
                    var7 = Integer.rotateLeft(var6 ^ 149589236, 27) + -1503182371 - -1503182371;
                    break;
                case -257418689:
                    int var39 = (Integer.rotateLeft(226610224 ^ var6, 4) + -1491773173) * 226610225;

                    try {
                        var8 -= 5;
                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27) ^ -1057117749 ^ -1057117749;
                    } catch (IllegalArgumentException var11) {
                        var7 = (int)(Integer.rotateLeft(var6 ^ 149589236, 27) ^ 905605968744199871L ^ 905605968744199871L);
                    }
                    break;
                case -120761660:
                    int var37 = (Integer.rotateRight(254012307 ^ var6, 4) + -642308600) * 254012307;
                    var4 = 0.0;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 1024420787, 27)));
                    var37 = (Integer.rotateLeft(-479887048 ^ var6, 15) + -1918352125) * -479887047;
                    break;
                case 149589236:
                    int var33 = Integer.rotateLeft(2123019116 ^ var6, 18) - 1462327631;
                    if (Double.isFinite(var0)) {
                        var33 = (int)(1924195467180988130L ^ var6 ^ -4153854009433417543L);
                        var7 = Integer.rotateLeft(var6 ^ -1169908971, 27) + 1832212607 - 1832212607;
                        var33 = (int)(6163550037373364336L ^ var6 ^ 6144041614202832579L);
                        var7 = (int)(Integer.rotateLeft(var6 ^ -1908288317, 27) ^ 3569833343052671827L ^ 3569833343052671827L);
                    } else {
                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 1896945238, 27)));
                        var33 = Integer.rotateRight(606788930 ^ var6, 7) + 1703832121;
                        var7 = Integer.rotateLeft(var6 ^ -120761660, 27);
                        var8 -= 4;
                    }
                    break;
                case 193183481:
                    int var32 = (Integer.rotateLeft(-1036468368 ^ var6, 11) + -1992503861) * -1036468367;

                    try {
                        var8 += 3;
                        if ((4883400946744632663L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 149589236, 27)));
                    } catch (IllegalStateException var9) {
                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27) ^ 631704827 ^ 631704827;
                    }
                    break;
                case 342318933:
                    int var30 = (Integer.rotateRight(482174679 ^ var6, 6) - 2135757636) * 482174679;
                    var7 = (int)(Integer.rotateLeft(var6 ^ -1672523120, 27) ^ 7468380623963824986L ^ 7468380623963824986L);
                    var30 = (Integer.rotateLeft(-2068128688 ^ var6, 3) + 385764587) * -2068128687;

                    try {
                        var8 += 3;
                        var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 149589236, 27)));
                    } catch (ArithmeticException var12) {
                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27) ^ 724672859 ^ 724672859;
                    }
                    break;
                case 609336066:
                    int var28 = Integer.rotateRight(1144890567 ^ var6, 11) - 1205113684;
                    var28 = (int)(5687912685025710695L ^ var6 ^ -1038136367413383154L);
                    var7 = (int)(Integer.rotateLeft(var6 ^ 149589236, 27) ^ -773905649251456474L ^ -773905649251456474L);
                    break;
                case 1015102624:
                    int var27 = (Integer.rotateLeft(917793532 ^ var6, 9) - -1539927105) * 917793533;

                    try {
                        if ((7023428744434530705L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = (int)(Integer.rotateLeft(var6 ^ 149589236, 27) ^ -4562430113815734314L ^ -4562430113815734314L);
                    } catch (IllegalStateException var13) {
                        var7 = Integer.rotateLeft(var6 ^ 149589236, 27) + 244726621 - 244726621;
                    }

                    var8 -= 2;
                    break;
                case 1024420787:
                    return var4;
                case 1401619652:
                    int var25 = Integer.rotateRight(-1210190558 ^ var6, 9) + 1212042841;
                    var7 = Integer.rotateLeft(var6 ^ 149589236, 27);
                    var25 = (Integer.rotateRight(601991474 ^ var6, 7) + 1555110985) * 601991475;
                    var8--;
                    break;
                default:
                    int var10000 = (Integer.rotateRight(-1878538273 ^ var6, 5) - 1968100156) * -1878538273;
                    var7 = Integer.reverse(Integer.reverse(Integer.rotateLeft(var6 ^ 149589236, 27)));
            }
        }
    }

    private Cls_772 id_10616(class_1309 var1, Cls_772 var2) {
        class_243 var3 = var1.method_18798();
        class_243 var4 = mc.field_1724.method_18798();
        double var5 = var1.method_23317() - var1.field_6014;
        double var7 = var1.method_23318() - var1.field_6036;
        double var9 = var1.method_23321() - var1.field_5969;
        double var11 = id_5710(var5, var3.field_1352);
        double var13 = id_5710(var7, var3.field_1351);
        double var15 = id_5710(var9, var3.field_1350);
        double var17 = (var11 - var4.field_1352) * 1.0;
        double var19 = (var13 - var4.field_1351) * 1.0;
        double var21 = (var15 - var4.field_1350) * 1.0;
        double var23 = Math.hypot(var17, var21);
        if (var23 > 1.25) {
            double var25 = 1.25 / var23;
            var17 *= var25;
            var21 *= var25;
        }

        var19 = class_3532.method_15350(var19, -0.8, 0.8);
        if (Double.isFinite(var17) && Double.isFinite(var19) && Double.isFinite(var21)) {
            class_238 var28 = var1.method_5829();
            class_243 var26 = new class_243(
                (var28.field_1323 + var28.field_1320) * 0.5 + var17,
                (var28.field_1322 + var28.field_1325) * 0.5 + var19,
                (var28.field_1321 + var28.field_1324) * 0.5 + var21
            );
            return id_0406.id_3326(var26);
        } else {
            return var2;
        }
    }

    private static CallSite ivcugpwz(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ a8uf9kucsl ^ var1.hashCode() ^ var5 + nz8qwk1 ^ var8 * 1497818959 ^ a8uf9kucsl, 24) ^ nz8qwk1
                );
            }

            String[] var9 = smvcdvrf8vsui(new String(var7));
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

    private static float Cls_450(float var0, float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        int var8 = 0;
        int var6 = 1248769315;
        var6 = Integer.rotateLeft(var6 * -1824373481, 27) ^ 1445710570;
        var6 = Float.floatToIntBits(var0) ^ var6;
        var6 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var6, 21);
        int var7 = (int)(var6 ^ 1502224803 ^ 8018119453674715605L ^ 8018119453674715605L);

        while (true) {
            switch (var7 ^ var6) {
                case 1502224798:
                    int var78 = Integer.rotateRight(288058219 ^ var6, 5) + 413114672;
                    var4 *= Float.intBitsToFloat(Integer.reverse(-229400231) ^ -1533258795);
                    var78 = (int)(5863381625365178607L ^ var6 ^ 2917039879327649644L);
                    var7 = (int)(var6 ^ 1502224799 ^ 2555774146342250960L ^ 2555774146342250960L);
                    var8 += 3;
                    break;
                case 1502224799:
                    int var76 = Integer.rotateRight(-1599002650 ^ var6, 7) - 2043769877;
                    var5 = var4;
                    var76 = (int)(-9096748069638129454L ^ var6 ^ 5392883861145431634L);
                    var7 = (var6 ^ 1502224804) + 1652780922 - 1652780922;
                    var8 += 2;
                    break;
                case 1502224800:
                    int var75 = (Integer.rotateRight(-344781514 ^ var6, 16) - -2025047867) * -344781513;
                    var3 = Math.min(var2, Math.abs(var1) * Float.intBitsToFloat(672843339 ^ 397806214) + Float.intBitsToFloat(891653783 + 175796585));
                    var4 = class_3532.method_15363(var0, -var3, var3);
                    if (!(id_3154(var1) > 2.0F)) {
                        try {
                            var8 += 4;
                            if ((-190906779401891977L ^ var6 | 1L) == 0L) {
                                throw new UnsupportedOperationException();
                            }

                            var7 = var6 ^ 1502224799 ^ -1381115277 ^ -1381115277;
                        } catch (UnsupportedOperationException var16) {
                            var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224799));
                        }
                    } else {
                        try {
                            var8 += 5;
                            if ((-2902315059941728407L ^ var6 | 1L) == 0L) {
                                throw new IllegalStateException();
                            }

                            var7 = var6 ^ 1502224801 ^ 586779123 ^ 586779123;
                        } catch (IllegalStateException var15) {
                            var7 = (var6 ^ 1502224801) + 1749062860 - 1749062860;
                        }

                        var8++;
                    }
                    break;
                case 1502224801:
                    int var72 = (Integer.rotateRight(-1509459270 ^ var6, 7) + 524647361) * -1509459269;
                    if (Math.signum(var4) == Math.signum(var1)) {
                        var72 = (int)(-4207033565475841308L ^ var6 ^ -4037780641491835158L);
                        var7 = var6 ^ -62026742;
                        var72 = (int)(2946469493597691484L ^ var6 ^ 1277239329896266774L);
                        var7 = (int)(var6 ^ 1502224799 ^ 5099497500673884040L ^ 5099497500673884040L);
                        var8 += 4;
                    } else {
                        try {
                            if ((8424988777316539901L ^ var6 | 1L) == 0L) {
                                throw new IllegalArgumentException();
                            }

                            var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224798));
                        } catch (IllegalArgumentException var17) {
                            var7 = var6 ^ 1502224798 ^ 2135481756 ^ 2135481756;
                        }

                        var8 -= 4;
                    }
                    break;
                case 1502224802:
                    int var70 = Integer.rotateRight(-814576730 ^ var6, 12) - 591169621;
                    var5 = 0.0F;
                    var7 = var6 ^ -1036031975 ^ -2111225818 ^ -2111225818;
                    var70 = Integer.rotateLeft(950364108 ^ var6, 10) - -530239249;
                    var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224804));
                    var8--;
                    break;
                case 1502224803:
                    int var67 = Integer.rotateRight(-728708881 ^ var6, 13) - -1041894356;
                    if (Float.isFinite(var0)) {
                        try {
                            var8 -= 5;
                            var7 = (var6 ^ 1502224800) + 868263726 - 868263726;
                        } catch (IllegalStateException var18) {
                            var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224800));
                        }

                        var8 -= 2;
                    } else {
                        var67 = (int)(-2013561419099308168L ^ var6 ^ 3777762511065343437L);
                        var7 = Integer.reverse(Integer.reverse(var6 ^ 1016899135));
                        var67 = (int)(-3495086836294747139L ^ var6 ^ 1685546583952470828L);
                        var7 = (int)(var6 ^ 1502224802 ^ 6937956678090442955L ^ 6937956678090442955L);
                        var8 += 3;
                    }
                    break;
                case 1502224804:
                    return var5;
                case 1502224805:
                    int var63 = (Integer.rotateLeft(576117457 ^ var6, 7) + 753016458) * 576117457;
                    var63 = (int)(-2241538156894295217L ^ var6 ^ 1488583825305398297L);
                    var5 = 0.0F;
                    var63 = (int)(-5735966744792334519L ^ var6 ^ 8950172903873498394L);
                    var7 = (int)(var6 ^ -1456756631 ^ -7219685126423358397L ^ -7219685126423358397L);
                    var63 = (int)(7801601782920058232L ^ var6 ^ 5443023125872080216L);
                    var7 = (int)(var6 ^ 1502224804 ^ 3284658914408413999L ^ 3284658914408413999L);
                    var8 += 3;
                    break;
                case 1502224806:
                    int var61 = (Integer.rotateLeft(-697335600 ^ var6, 13) + -69322645) * -697335599;
                    var7 = (int)(var6 ^ -1433485503 ^ -1365880629698255714L ^ -1365880629698255714L);
                    var61 = (Integer.rotateRight(-1388907181 ^ var6, 8) + -33205176) * -1388907181;

                    try {
                        var8 -= 5;
                        var7 = var6 ^ 1502224803 ^ -1128251463 ^ -1128251463;
                    } catch (ArithmeticException var14) {
                        var7 = (var6 ^ 1502224803) + 941863579 - 941863579;
                    }

                    var8 += 3;
                    break;
                case 1502224807:
                    int var58 = Integer.rotateLeft(254105261 ^ var6, 4) - -639427026;
                    var58 = (int)(-3632161276423771313L ^ var6 ^ 887353275051423486L);
                    var7 = (int)(var6 ^ -978522389 ^ -1762025638749670017L ^ -1762025638749670017L);
                    var58 = Integer.rotateRight(-1825601822 ^ var6, 5) + -685837159;
                    var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224803));
                    var8 += 2;
                    break;
                case 1502224808:
                    int var55 = Integer.rotateLeft(-1681213880 ^ var6, 6) + -504778253;
                    var55 = (int)(-3384239507109760612L ^ var6 ^ 8449390006062944192L);
                    var7 = (int)(var6 ^ 191932781 ^ 480445860244895387L ^ 480445860244895387L);
                    var55 = (int)(-7783222626208757768L ^ var6 ^ 2158550943163386409L);
                    var7 = var6 ^ 1502224803;
                    break;
                case 1502224809:
                    int var54 = (Integer.rotateLeft(2007763960 ^ var6, 17) + -2110582205) * 2007763961;

                    try {
                        var8--;
                        if ((-4165768537841500933L ^ var6 | 1L) == 0L) {
                            throw new IllegalArgumentException();
                        }

                        var7 = (int)(var6 ^ 1502224803 ^ -2234945939934980599L ^ -2234945939934980599L);
                    } catch (IllegalArgumentException var13) {
                        var7 = var6 ^ 1502224803;
                    }
                    break;
                case 1502224810:
                    int var52 = (Integer.rotateLeft(-1208734191 ^ var6, 9) + 1257190218) * -1208734191;
                    var52 = (int)(8450582677942496079L ^ var6 ^ -204769634585852068L);

                    try {
                        var8 += 2;
                        if ((-4154592269627536443L ^ var6 | 1L) == 0L) {
                            throw new IllegalStateException();
                        }

                        var7 = var6 ^ 1502224803 ^ 2075554008 ^ 2075554008;
                    } catch (IllegalStateException var12) {
                        var7 = var6 ^ 1502224803;
                    }

                    var8 += 3;
                    break;
                case 1502224811:
                    int var50 = Integer.rotateLeft(-1486759456 ^ var6, 7) + 1228341595;
                    var7 = var6 ^ 2067539668;
                    var50 = (Integer.rotateLeft(1649494744 ^ var6, 15) + -332026013) * 1649494745;

                    try {
                        var8 += 4;
                        var7 = var6 ^ 1502224803 ^ 1492205889 ^ 1492205889;
                    } catch (ArithmeticException var11) {
                        var7 = (int)(var6 ^ 1502224803 ^ -498516864109964205L ^ -498516864109964205L);
                    }

                    var8 += 2;
                    break;
                case 1502224812:
                    int var46 = (Integer.rotateLeft(1684356025 ^ var6, 15) + 748673698) * 1684356025;
                    var46 = (int)(-6424501948584236209L ^ var6 ^ -2992497803928215426L);
                    var46 = (int)(-4253756080065386950L ^ var6 ^ -4345109814186990530L);
                    var7 = var6 ^ -424053987 ^ -586272117 ^ -586272117;
                    var46 = (int)(7410308370639665346L ^ var6 ^ -7703419693005840260L);
                    var7 = (int)(var6 ^ 1502224803 ^ 466150040519717134L ^ 466150040519717134L);
                    var8 -= 3;
                    break;
                case 1502224813:
                    int var43 = (Integer.rotateLeft(-222639331 ^ var6, 17) - 1761359806) * -222639331;
                    var43 = (int)(3461127502415850319L ^ var6 ^ 3976822619427687873L);
                    var7 = Integer.reverse(Integer.reverse(var6 ^ -2090221671));
                    var43 = (Integer.rotateRight(-1666521253 ^ var6, 6) + -49306816) * -1666521253;
                    var7 = Integer.reverse(Integer.reverse(var6 ^ 1502224803));
                    var8--;
                    break;
                case 1502224814:
                    int var41 = (Integer.rotateLeft(518573976 ^ var6, 6) + -1030831453) * 518573977;
                    var7 = var6 ^ -1459733108;
                    var41 = Integer.rotateRight(-1411592022 ^ var6, 8) + -736435247;
                    var7 = (var6 ^ 1502224803) + 356752644 - 356752644;
                    var8++;
                    break;
                case 1502224815:
                    int var39 = Integer.rotateLeft(966213441 ^ var6, 10) + -38909926;
                    var39 = (int)(-349713433621107889L ^ var6 ^ -2339475857959527526L);

                    try {
                        if ((135176337417764229L ^ var6 | 1L) == 0L) {
                            throw new ArithmeticException();
                        }

                        var7 = var6 ^ 1502224803;
                    } catch (ArithmeticException var10) {
                        var7 = var6 ^ 1502224803;
                    }

                    var8 -= 3;
                    break;
                case 1502224816:
                    int var37 = (Integer.rotateRight(899928567 ^ var6, 9) - -2093741020) * 899928567;
                    var7 = var6 ^ -1040737193;
                    var37 = (Integer.rotateLeft(859539024 ^ var6, 9) + 949150443) * 859539025;
                    var7 = (var6 ^ 1502224803) + -1483831708 - -1483831708;
                    break;
                case 1502224817:
                    int var35 = Integer.rotateLeft(-1999235711 ^ var6, 4) + -1773520422;
                    var35 = (int)(5360615873274243919L ^ var6 ^ -8500400148202309352L);

                    try {
                        var8 += 3;
                        if ((-980772475477814043L ^ var6 | 1L) == 0L) {
                            throw new NoSuchElementException();
                        }

                        var7 = var6 ^ 1502224803;
                    } catch (NoSuchElementException var9) {
                        var7 = (var6 ^ 1502224803) + 2019487284 - 2019487284;
                    }
                    break;
                default:
                    int var10000 = Integer.rotateRight(731322927 ^ var6, 8) - 1269418732;
                    var7 = var6 ^ 1502224803;
            }
        }
    }

    private static float id_10617(float var0, float var1, float var2, float var3) {
        float var4 = Math.min(var1, 4.0F + Math.abs(var0) * 0.82F);
        float var5 = class_3532.method_15363(var0 * var2, -var4, var4);
        return class_3532.method_15363(var3 + var5, -var1, var1);
    }

    private static float id_10618(float var0, float var1) {
        try {
            int var3 = -2133861609;
            var3 = Integer.rotateLeft(var3 * 896745511, 26) ^ 1281879238;
            var3 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var3, 19);
            int var4 = var3 ^ 1327734344;
            if ((var4 ^ var3) != 1327734344) {
                int var10000 = (-806599329 ^ var3) + -721797;
            }

            if ((918 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (Math.abs(var1) < Float.intBitsToFloat(-1493083349 ^ -1706190874)) {
            return class_3532.method_15363(var0, Float.intBitsToFloat(1611285322 - -1588129769), Float.intBitsToFloat(Cls_771(202722890 ^ -1087996556, 24)));
        }

        float var2 = var1 - var0;
        return Math.abs(var2) > Math.abs(var1) + 1.0F ? id_10623(var0, -Math.abs(var1), Math.abs(var1)) : var0;
    }

    private static float id_3154(float var0) {
        int var1 = id_2597.id_9449(1373413299);
        int var2 = var1 ^ -125012547;
        if ((var2 ^ var1) != -125012547) {
            int var10000 = Integer.rotateRight(-1454314994 ^ var1, 8) - -2060847379;
        }

        return Math.abs(var0);
    }

    private static String[] id_10620(String var0) {
        int var1 = 1428483947;
        var1 = Integer.rotateLeft(var1 * 1728338913, 10) ^ 1184055659;
        int var2 = var1 ^ 1544005072;
        if ((var2 ^ var1) != 1544005072) {
            int var10000 = (153307835 ^ var1) + -1010904307;
        }

        return var0.split("\u0005\u0014", -1);
    }

    private static float id_10622(Cls_209 var0) {
        int var1 = -1366230988;
        var1 = Integer.rotateLeft(var1 * 621266127, 19) ^ -519948461;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ -394974318;
        if ((var2 ^ var1) != -394974318) {
            int var10000 = (1189467046 ^ var1) + 324396284;
        }

        return var0.id_4197();
    }

    private static float id_10621(float var0, float var1, float var2) {
        int var3 = -1987304862;
        var3 = Integer.rotateLeft(var3 * 959981913, 13) ^ -1802455917;
        var3 = Float.floatToIntBits(var1) ^ var3;
        var3 = Integer.rotateLeft(Float.floatToIntBits(var2) ^ var3, 29);
        int var4 = var3 ^ 1373054442;
        if ((var4 ^ var3) != 1373054442) {
            int var10000 = (-665122936 ^ var3) - 522066016;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    private static int id_9633(int var0) {
        int var1 = -2146576401;
        var1 = Integer.rotateLeft(var1 * 663344539, 25) ^ -815155600;
        var1 = Integer.rotateLeft(var0 ^ var1, 8);
        int var2 = var1 ^ -1941146851;
        if ((var2 ^ var1) != -1941146851) {
            int var10000 = (205628658 ^ var1) + -795240343;
        }

        return Integer.reverse(var0);
    }

    private static void id_10615(Cls_718 var0) {
        int var1 = 467589126;
        var1 = Integer.rotateLeft(var1 * -1387192369, 20) ^ 21875051;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1543517004;
        if ((var2 ^ var1) != 1543517004) {
            int var10000 = (1205791562 ^ var1) + -1516681554;
        }

        var0.id_0401();
    }

    private static float id_10623(float var0, float var1, float var2) {
        int var3 = -1854267905;
        var3 = Integer.rotateLeft(var3 * 1126863495, 15) ^ 845853483;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ -1668012121;
        if ((var4 ^ var3) != -1668012121) {
            int var10000 = (233716312 ^ var3) + -1217715764;
        }

        return class_3532.method_15363(var0, var1, var2);
    }
}
